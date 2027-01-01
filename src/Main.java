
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

        // JVM WARM-UP
        HashSetBaseline warmHash = new HashSetBaseline();
        BloomFilter warmBloom = new BloomFilter(95860, 7);

        for (int i = 0; i < totalInserted; i++) {

            String email = "student" + i + "@gmail.com";

            warmHash.addApplication(email, "AMAZON101");

            String key = email + "_AMAZON101";
            warmBloom.add(key);
        }

        for (int i = 0; i < totalTests; i++) {

            String email = "student" + i + "@gmail.com";

            warmHash.checkApplication(email, "AMAZON101");

            String key = email + "_AMAZON101";
            warmBloom.mightContain(key);
        }

        // ACTUAL BENCHMARK

        for (int t = 0; t < trials; t++) {

            HashSetBaseline hash = new HashSetBaseline();
            BloomFilter bloom = new BloomFilter(95860, 7);

            // HASHSET INSERTION

            long start = System.nanoTime();

            for (int i = 0; i < totalInserted; i++) {

                String email = "student" + i + "@gmail.com";

                hash.addApplication(email, "AMAZON101");
            }

            totalHashInsert += System.nanoTime() - start;

            // BLOOM FILTER INSERTION

            start = System.nanoTime();

            for (int i = 0; i < totalInserted; i++) {

                String email = "student" + i + "@gmail.com";
                String key = email + "_AMAZON101";

                bloom.add(key);
            }

            totalBloomInsert += System.nanoTime() - start;

            // HASHSET SEARCH

            start = System.nanoTime();

            for (int i = 0; i < totalTests; i++) {

                String email = "student" + i + "@gmail.com";

                hash.checkApplication(email, "AMAZON101");
            }

            totalHashSearch += System.nanoTime() - start;

            // BLOOM FILTER SEARCH

            start = System.nanoTime();

            for (int i = 0; i < totalTests; i++) {

                String email = "student" + i + "@gmail.com";
                String key = email + "_AMAZON101";

                bloom.mightContain(key);
            }

            totalBloomSearch += System.nanoTime() - start;

            // FALSE POSITIVE TESTING

            for (int i = 0; i < totalTests; i++) {

                String email = "test" + i + "@gmail.com";
                String key = email + "_AMAZON101";

                boolean bloomResult = bloom.mightContain(key);

                boolean hashResult =
                    hash.checkApplication(email, "AMAZON101");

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

        System.out.println("Note: HashSet memory is not measured here.");

        System.out.println("\n--- ACCURACY ---");

        System.out.println("Total absent applications tested: "
            + (trials * totalTests));

        System.out.println("False positives: " + totalFalsePositives);

        System.out.println("False positive rate: "
            + falsePositiveRate + "%");

        System.out.println("=======================================");
    }
}
