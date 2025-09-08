package com.fabriciodev.transactionapp.authorization;

import java.util.Collections;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.fabriciodev.transactionapp.transaction.Transaction;

@Service
public class AuthorizerService {

    private RestClient restClient;

    public AuthorizerService(RestClient.Builder builder) {
        this.restClient = builder.baseUrl("http://authorizerapp:8080/authorize").build();
    }

    public void authorize(Transaction transaction) {
        var response = restClient.post().body(Collections.emptyMap()).retrieve().toEntity(Authorization.class);

        if (response.getStatusCode().isError() || !response.getBody().isAuthorized()) {
            throw new UnauthorizedTransactionException("Unauthorized transaction!");
        }
    }
}
