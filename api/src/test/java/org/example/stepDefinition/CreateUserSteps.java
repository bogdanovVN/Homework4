package org.example.stepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.context.ContextKeys;
import org.example.context.ScenarioContext;
import org.example.models.UserPostResponse;
import org.example.testData.PrepareUserPostRequest;
import org.springframework.beans.factory.annotation.Value;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@RequiredArgsConstructor
public class CreateUserSteps {

    @Value("${api.createUser.path}")
    private String createUserPath;

    private final PrepareUserPostRequest prepareUserPostRequest;
    private final ScenarioContext scenarioContext;

    @When("I send a POST request to create a new user")
    public void postRequestIsExecutedViaCreateUserEndpoint() {
        UserPostResponse userPostResponse = prepareUserPostRequest.getCreateUserRequestSpecification()
                .when()
                .post(createUserPath)
                .then()
                .log()
                .all()
                .extract()
                .as(UserPostResponse.class);

        scenarioContext.setContext(ContextKeys.USER_RESPONSE, userPostResponse);
    }

    @Then("the user should be successfully created")
    public void verifyUserSuccessfullyCreated() {
        UserPostResponse userPostResponse =
                scenarioContext.getContext(ContextKeys.USER_RESPONSE, UserPostResponse.class);
        assertThat(userPostResponse.getCode()).isEqualTo(200);
    }
}
