
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        int totalInserted = 10000;
        int totalTests = 10000;
        int trials = 5;

        long totalHashInsert = 0;
        long totalBloomInsert = 0;
        long totalHashSearch = 0;
        long totalBloomSearch = 0;

        int totalFalsePositives = 0;

        // PREPARE COMMON INPUT DATA

        String[] insertedKeys = new String[totalInserted];
        String[] absentKeys = new String[totalTests];

        for (int i = 0; i < totalInserted; i++) {
            insertedKeys[i] = "student" + i + "@gmail.com_AMAZON101";
        }

        for (int i = 0; i < totalTests; i++) {
            absentKeys[i] = "test" + i + "@gmail.com_AMAZON101";
        }

        // JVM WARM-UP

        HashSet<String> warmHash = new HashSet<>();
        BloomFilter warmBloom = new BloomFilter(95860, 7);

        for (String key : insertedKeys) {
            warmHash.add(key);
            warmBloom.add(key);
        }

        for (String key : insertedKeys) {
            warmHash.contains(key);
            warmBloom.mightContain(key);
        }

        // ACTUAL BENCHMARK

        for (int t = 0; t < trials; t++) {

            HashSet<String> hash = new HashSet<>();
            BloomFilter bloom = new BloomFilter(95860, 7);

            // HASHSET INSERTION

            long start = System.nanoTime();

            for (String key : insertedKeys) {
                hash.add(key);
            }

            totalHashInsert += System.nanoTime() - start;

            // BLOOM FILTER INSERTION

            start = System.nanoTime();

            for (String key : insertedKeys) {
                bloom.add(key);
            }

            totalBloomInsert += System.nanoTime() - start;

            // HASHSET SEARCH

            start = System.nanoTime();

            for (String key : insertedKeys) {
                hash.contains(key);
            }

            totalHashSearch += System.nanoTime() - start;

            // BLOOM FILTER SEARCH

            start = System.nanoTime();

            for (String key : insertedKeys) {
                bloom.mightContain(key);
            }

            totalBloomSearch += System.nanoTime() - start;

            // FALSE POSITIVE TESTING

            for (String key : absentKeys) {

                boolean bloomResult = bloom.mightContain(key);
                boolean hashResult = hash.contains(key);

                if (bloomResult && !hashResult) {
                    totalFalsePositives++;
                }
            }
        }

        // AVERAGES

        double avgHashInsert =
            totalHashInsert / (trials * 1_000_000.0);

        double avgBloomInsert =
            totalBloomInsert / (trials * 1_000_000.0);

        double avgHashSearch =
            totalHashSearch / (trials * 1_000_000.0);

        double avgBloomSearch =
            totalBloomSearch / (trials * 1_000_000.0);

        // THROUGHPUT

        double hashInsertThroughput =
            (totalInserted * 1_000_000_000.0) /
            (totalHashInsert / (double) trials);

        double bloomInsertThroughput =
            (totalInserted * 1_000_000_000.0) /
            (totalBloomInsert / (double) trials);

        double hashSearchThroughput =
            (totalTests * 1_000_000_000.0) /
            (totalHashSearch / (double) trials);

        double bloomSearchThroughput =
            (totalTests * 1_000_000_000.0) /
            (totalBloomSearch / (double) trials);

        // FALSE POSITIVE RATE

        double falsePositiveRate =
            (totalFalsePositives * 100.0) /
            (trials * totalTests);

        // RESULTS

        System.out.println("========== BENCHMARK RESULTS ==========");

        System.out.println("Trials: " + trials);
        System.out.println("Inserted applications per trial: " + totalInserted);

        System.out.println("\n--- AVERAGE INSERTION TIME ---");
        System.out.println("HashSet: " + avgHashInsert + " ms");
        System.out.println("Bloom Filter: " + avgBloomInsert + " ms");

        System.out.println("\n--- AVERAGE SEARCH TIME ---");
        System.out.println("HashSet: " + avgHashSearch + " ms");
        System.out.println("Bloom Filter: " + avgBloomSearch + " ms");

        System.out.println("\n--- THROUGHPUT ---");

        System.out.println("HashSet Insertion: "
            + hashInsertThroughput + " operations/second");

        System.out.println("Bloom Filter Insertion: "
            + bloomInsertThroughput + " operations/second");

        System.out.println("HashSet Search: "
            + hashSearchThroughput + " operations/second");

        System.out.println("Bloom Filter Search: "
            + bloomSearchThroughput + " operations/second");

        System.out.println("\n--- MEMORY ---");

        System.out.println("Bloom Filter theoretical bit storage: "
            + (95860 / 8.0) + " bytes");

        System.out.println("HashSet memory: Not measured");

        System.out.println("\n--- ACCURACY ---");

        System.out.println("Total absent applications tested: "
            + (trials * totalTests));

        System.out.println("False positives: " + totalFalsePositives);

        System.out.println("False positive rate: "
            + falsePositiveRate + "%");

        System.out.println("=======================================");
    }
}
