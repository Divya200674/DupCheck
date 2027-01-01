
package com.dupcheck.dupcheck.model;

public class ApplicationResponse {

    private String message;
    private boolean duplicate;

    public ApplicationResponse(String message, boolean duplicate) {
        this.message = message;
        this.duplicate = duplicate;
    }

    public String getMessage() {
        return message;
    }

    public boolean isDuplicate() {
        return duplicate;
    }
}
