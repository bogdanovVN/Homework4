package stepDefinition;

import Drivers.PlaywrightPageProvider;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.RequiredArgsConstructor;
import org.example.pages.HomePage;
import org.example.pages.ShoppingCartPage;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

@RequiredArgsConstructor
public class ShoppingCartSteps {

    private final PlaywrightPageProvider pageProvider;
    private final HomePage homePage;
    private final ShoppingCartPage shoppingCartPage;

    @When("the user adds the Backpack to the shopping cart")
    public void theUserAddsTheBackpackToTheShoppingCart() {
        pageProvider.getPage().getByTestId(homePage.Backpack).click();
    }

    @Then("the shopping cart should contain {int} item")
    public void theShoppingCartShouldContainItem(Integer expectedValue) {
        assertThat(
                pageProvider.getPage()
                        .getByTestId("shopping-cart-badge")
        ).hasText(String.valueOf(expectedValue));
    }

    @And("the user should see the {string} in the shopping cart")
    public void theUserShouldSeeTheBackpackInTheShoppingCart(String itemName) {
        Page page = pageProvider.getPage();
        page.getByTestId(homePage.ShoppingCartLink).click();
        assertThat(
                page.getByTestId(shoppingCartPage.CartList)
                        .getByTestId(shoppingCartPage.ItemName)
        ).hasText(itemName);
    }
}
