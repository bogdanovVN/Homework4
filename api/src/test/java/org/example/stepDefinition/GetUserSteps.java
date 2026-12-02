package org.example.stepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.context.ContextKeys;
import org.example.context.ScenarioContext;
import org.example.models.UserGetResponse;
import org.example.models.UserPostRequest;
import org.example.testData.PrepareUserGetResponse;
import org.springframework.beans.factory.annotation.Value;

import static org.assertj.core.api.Assertions.assertThat;

@RequiredArgsConstructor
public class GetUserSteps {

    @Value("${api.getUser.path}")
    private String getUserPath;

    private final PrepareUserGetResponse prepareUserGetResponse;
    private final ScenarioContext scenarioContext;

    @When("I request the created user by username")
    public void requestCreatedUserByUsername() {
        UserPostRequest createdUser =
                scenarioContext.getContext(ContextKeys.USER_REQUEST, UserPostRequest.class);

        UserGetResponse userGetResponse = prepareUserGetResponse.getUserRequestSpecification(createdUser.getUsername())
                .when()
                .get(getUserPath)
                .then()
                .log()
                .all()
                .extract()
                .as(UserGetResponse.class);

        scenarioContext.setContext(ContextKeys.USER_GET_RESPONSE, userGetResponse);
    }

    @Then("the returned user should match the created user")
    public void verifyReturnedUserMatchesCreatedUser() {
        UserPostRequest createdUser =
                scenarioContext.getContext(ContextKeys.USER_REQUEST, UserPostRequest.class);
        UserGetResponse returnedUser =
                scenarioContext.getContext(ContextKeys.USER_GET_RESPONSE, UserGetResponse.class);

        assertThat(returnedUser)
                .usingRecursiveComparison()
                .isEqualTo(createdUser);
    }
}
