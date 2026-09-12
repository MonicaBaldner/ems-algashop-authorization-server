package com.algaworks.algashop.authorization_server.domain.model.user;

public interface VerificationTokenHasher {
    String generate();
    String hash(String plainToken);
    boolean isEqual(String hashed, String plainToken);
}
