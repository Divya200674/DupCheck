
public class Main {

    public static void main(String[] args) {

        HashSetBaseline hash = new HashSetBaseline();
        BloomFilter bloom = new BloomFilter(1000, 4);

        String[] emails = {
            "divya@gmail.com",
            "abc@gmail.com",
            "divya@gmail.com",
            "xyz@gmail.com"
        };

        String[] internships = {
            "AMAZON101",
            "AMAZON101",
            "AMAZON101",
            "GOOGLE101"
        };

        System.out.println("---- APPLICATION TESTING ----");

        for (int i = 0; i < emails.length; i++) {

            String key = emails[i].toLowerCase() + "_"
                       + internships[i].toUpperCase();

            boolean hashDuplicate =
                !hash.addApplication(emails[i], internships[i]);

            boolean bloomDuplicate = bloom.mightContain(key);

            bloom.add(key);

            System.out.println("Application: " + key);
            System.out.println("HashSet Duplicate: " + hashDuplicate);
            System.out.println("Bloom Filter Possibly Present: " + bloomDuplicate);
            System.out.println("--------------------------------");
        }

        System.out.println("\n---- FALSE POSITIVE TESTING ----");

        int falsePositives = 0;
        int totalTests = 1000;

        for (int i = 0; i < totalTests; i++) {

            String key = "test" + i + "@gmail.com_AMAZON101";

            if (bloom.mightContain(key)) {
                falsePositives++;
            }
        }

        double rate = (falsePositives * 100.0) / totalTests;

        System.out.println("Total test applications: " + totalTests);
        System.out.println("False positives: " + falsePositives);
        System.out.println("False positive rate: " + rate + "%");
    }
}
