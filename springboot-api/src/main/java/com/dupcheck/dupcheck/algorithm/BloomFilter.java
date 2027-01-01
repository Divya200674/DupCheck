package com.dupcheck.dupcheck.algorithm;
import java.util.BitSet;

public class BloomFilter {

    BitSet bits;
    int size;
    int hashCount;

    public BloomFilter(int size, int hashCount) {
        this.size = size;
        this.hashCount = hashCount;
        bits = new BitSet(size);
    }

    public void add(String key) {

        for (int i = 0; i < hashCount; i++) {
            int index = getIndex(key, i);
            bits.set(index);
        }
    }

    public boolean mightContain(String key) {

        for (int i = 0; i < hashCount; i++) {
            int index = getIndex(key, i);

            if (!bits.get(index)) {
                return false;
            }
        }

        return true;
    }

    public int getIndex(String key, int i) {

    int hash1 = key.hashCode();

    int hash2 = 0x811c9dc5;

    for (int j = 0; j < key.length(); j++) {
        hash2 = hash2 ^ key.charAt(j);
        hash2 = hash2 * 0x01000193;
    }

    if (hash2 == 0) {
        hash2 = 1;
    }

    return Math.floorMod(hash1 + i * hash2, size);
}
    // Count the number of bits set to 1
    public int getSetBits() {
        return bits.cardinality();
    }

    public static void main(String[] args) {

        BloomFilter obj = new BloomFilter(1000, 4);

        obj.add("divya@gmail.com_AMAZON101");
        obj.add("abc@gmail.com_AMAZON101");

        System.out.println(obj.mightContain("divya@gmail.com_AMAZON101"));
        System.out.println(obj.mightContain("xyz@gmail.com_AMAZON101"));
    }
}
