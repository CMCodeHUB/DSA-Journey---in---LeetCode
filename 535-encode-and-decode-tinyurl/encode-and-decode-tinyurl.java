public class Codec {
    private static final String PREFIX = "http://tinyurl.com/";

    private String[] idToUrl;
    private int nextId;

    private int cap;
    private int mask;
    private byte[] used;
    private int[] hashes;
    private int[] ids;

    public Codec() {
        this.idToUrl = new String[64];
        this.nextId = 1;

        this.cap = 128;
        this.mask = cap - 1;
        this.used = new byte[cap];
        this.hashes = new int[cap];
        this.ids = new int[cap];
    }

    public String encode(String longUrl) {
        int existingId = lookupId(longUrl);
        if (existingId != 0) {
            return PREFIX + existingId;
        }

        if ((nextId << 1) >= cap) {
            rehash(cap << 1);
        }

        if (nextId == idToUrl.length) {
            String[] grown = new String[idToUrl.length << 1];
            for (int i = 1; i < nextId; i++) {
                grown[i] = idToUrl[i];
            }
            idToUrl = grown;
        }

        int id = nextId++;
        idToUrl[id] = longUrl;
        insertMapping(longUrl, id);
        return PREFIX + id;
    }

    public String decode(String shortUrl) {
        int len = shortUrl.length();
        int slashIdx = len - 1;
        while (slashIdx >= 0 && shortUrl.charAt(slashIdx) != '/') {
            slashIdx--;
        }

        int id = 0;
        for (int i = slashIdx + 1; i < len; i++) {
            id = id * 10 + (shortUrl.charAt(i) - '0');
        }

        return idToUrl[id];
    }

    private int lookupId(String target) {
        int h = hashUrl(target);
        int slot = h & mask;
        while (true) {
            if (used[slot] == 0) {
                return 0;
            }
            int storedId = ids[slot];
            if (hashes[slot] == h && equalsUrl(idToUrl[storedId], target)) {
                return storedId;
            }
            slot = (slot + 1) & mask;
        }
    }

    private void insertMapping(String url, int id) {
        int h = hashUrl(url);
        int slot = h & mask;
        while (used[slot] != 0) {
            slot = (slot + 1) & mask;
        }
        used[slot] = 1;
        hashes[slot] = h;
        ids[slot] = id;
    }

    private void rehash(int newCap) {
        int newMask = newCap - 1;
        byte[] newUsed = new byte[newCap];
        int[] newHashes = new int[newCap];
        int[] newIds = new int[newCap];

        for (int i = 0; i < cap; i++) {
            if (used[i] != 0) {
                int h = hashes[i];
                int id = ids[i];
                int slot = h & newMask;
                while (newUsed[slot] != 0) {
                    slot = (slot + 1) & newMask;
                }
                newUsed[slot] = 1;
                newHashes[slot] = h;
                newIds[slot] = id;
            }
        }

        cap = newCap;
        mask = newMask;
        used = newUsed;
        hashes = newHashes;
        ids = newIds;
    }

    private static int hashUrl(String s) {
        int h = 0;
        int len = s.length();
        for (int i = 0; i < len; i++) {
            h = h * 31 + s.charAt(i);
        }
        return h;
    }

    private static boolean equalsUrl(String a, String b) {
        int len = a.length();
        if (len != b.length()) {
            return false;
        }
        for (int i = 0; i < len; i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
