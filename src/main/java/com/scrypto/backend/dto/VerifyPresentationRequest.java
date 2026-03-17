package com.scrypto.backend.dto;

import java.util.List;
import java.util.Map;

public class VerifyPresentationRequest {
    private String challenge;
    private Presentation presentation;

    public String getChallenge() { return challenge; }
    public void setChallenge(String challenge) { this.challenge = challenge; }

    public Presentation getPresentation() { return presentation; }
    public void setPresentation(Presentation presentation) { this.presentation = presentation; }

    // VP 내부 구조 (명세서 최소 형태)
    public static class Presentation {
        private String id;
        private String type;
        private List<Object> verifiableCredential;
        private Proof proof;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        public List<Object> getVerifiableCredential() { return verifiableCredential; }
        public void setVerifiableCredential(List<Object> verifiableCredential) { this.verifiableCredential = verifiableCredential; }

        public Proof getProof() { return proof; }
        public void setProof(Proof proof) { this.proof = proof; }
    }

    public static class Proof {
        private String type;
        private String challenge;
        private String verificationMethod;
        private String signature;
        private String domain; // Go 코드에서 domain도 쓰는 경우가 있어서 넣음(없어도 됨)

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        public String getChallenge() { return challenge; }
        public void setChallenge(String challenge) { this.challenge = challenge; }

        public String getVerificationMethod() { return verificationMethod; }
        public void setVerificationMethod(String verificationMethod) { this.verificationMethod = verificationMethod; }

        public String getSignature() { return signature; }
        public void setSignature(String signature) { this.signature = signature; }

        public String getDomain() { return domain; }
        public void setDomain(String domain) { this.domain = domain; }
    }
}
