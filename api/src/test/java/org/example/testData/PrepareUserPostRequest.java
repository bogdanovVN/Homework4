package org.example.testData;

import com.github.javafaker.Faker;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import lombok.RequiredArgsConstructor;
import org.example.context.ContextKeys;
import org.example.context.ScenarioContext;
import org.example.models.UserPostRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PrepareUserPostRequest {

    @Value("${api.base.url}")
    private String baseApiUrl;

    private final Faker faker = new Faker();
    private final ScenarioContext scenarioContext;

    public RequestSpecification getCreateUserRequestSpecification() {

        UserPostRequest userPostRequest = prepareRequest();

        scenarioContext.setContext(
                ContextKeys.USER_REQUEST, userPostRequest
        );

        return RestAssured.given()
                .baseUri(baseApiUrl)
                .contentType(ContentType.JSON)
                .body(userPostRequest);
    }

    private UserPostRequest prepareRequest() {
        return UserPostRequest.builder()
                .username(faker.name().username())
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .email(faker.internet().emailAddress())
                .password(faker.internet().password(8, 16))
                .phone("+359" + faker.number().digits(9))
                .userStatus(0)
                .build();
    }
}