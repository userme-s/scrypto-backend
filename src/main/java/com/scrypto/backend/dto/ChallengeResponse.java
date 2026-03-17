package com.scrypto.backend.dto;

public class ChallengeResponse {

    private String challenge;

    public ChallengeResponse(String challenge) {
        this.challenge = challenge;
    }

    public String getChallenge() {
        return challenge;
    }
}
