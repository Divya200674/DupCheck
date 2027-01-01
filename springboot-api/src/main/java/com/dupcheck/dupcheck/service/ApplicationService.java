
package com.dupcheck.dupcheck.service;

import org.springframework.stereotype.Service;
import com.dupcheck.dupcheck.algorithm.BloomFilter;
import com.dupcheck.dupcheck.algorithm.HashSetBaseline;

@Service
public class ApplicationService {

    BloomFilter bloomFilter;
    HashSetBaseline hashSet;

    public ApplicationService() {
        bloomFilter = new BloomFilter(95860, 7);
        hashSet = new HashSetBaseline();
    }

    public boolean addApplication(String email, String internshipId) {

        // Validate email
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        // Validate internship ID
        if (internshipId == null || internshipId.trim().isEmpty()) {
            throw new IllegalArgumentException("Internship ID cannot be empty");
        }

        // Remove unnecessary spaces
        email = email.trim();
        internshipId = internshipId.trim();

        String key = email.toLowerCase() + "_" + internshipId.toUpperCase();

        if (bloomFilter.mightContain(key)) {

            if (hashSet.checkApplication(email, internshipId)) {
                return false;
            }
        }

        bloomFilter.add(key);
        hashSet.addApplication(email, internshipId);

        return true;
    }

    public boolean checkApplication(String email, String internshipId) {

        // Validate email
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        // Validate internship ID
        if (internshipId == null || internshipId.trim().isEmpty()) {
            throw new IllegalArgumentException("Internship ID cannot be empty");
        }

        // Remove unnecessary spaces
        email = email.trim();
        internshipId = internshipId.trim();

        String key = email.toLowerCase() + "_" + internshipId.toUpperCase();

        if (!bloomFilter.mightContain(key)) {
            return false;
        }

        return hashSet.checkApplication(email, internshipId);
    }
}
