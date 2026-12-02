package org.example.testData;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PrepareUserGetResponse {

    @Value("${api.base.url}")
    private String baseApiUrl;

    public RequestSpecification getUserRequestSpecification(String username) {
        return RestAssured.given()
                .baseUri(baseApiUrl)
                .accept(ContentType.JSON)
                .pathParam("username", username);
    }
}
