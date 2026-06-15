# Periplus Shopping Cart, Automated Test

Automated test for the Periplus Online Bookstore shopping cart, built with Java, Selenium WebDriver, and TestNG.

---

## Requirements

- Java 11+
- Maven 3.6+
- Google Chrome (latest)

> ChromeDriver is managed automatically by **WebDriverManager**, no manual download needed.

---

## Project Structure

```
periplus-cart-test/
├── pom.xml
└── src/test/
    ├── java/com/periplus/
    │   ├── tests/
    │   │   ├── BaseTest.java          # WebDriver setup & teardown
    │   │   └── PeriplusCartTest.java  # Main test class
    │   └── pages/
    │       ├── LoginPage.java         # Page Object: login flow
    │       ├── SearchPage.java        # Page Object: search + add to cart
    │       └── CartPage.java          # Page Object: cart verification
    └── resources/
        └── testng.xml                 # TestNG suite configuration
```

---

## How to Run

### 1. Clone or extract the project

```bash
cd periplus-cart-test
```

### 2. Register a test account

Register at https://www.periplus.com/account/Register using an email address.

### 3. Run the tests

Pass your credentials as Maven properties:

```bash
mvn test "-Dtest.email=your@email.com" "-Dtest.password=yourpassword"
```

---

## Code Explanation

### `BaseTest.java`

The foundation for all test classes. Handles:
- Setting up ChromeDriver via WebDriverManager before each test class runs (`@BeforeClass`)
- Applying anti-bot Chrome options so Periplus does not block the automated browser
- Quitting the browser after all tests finish (`@AfterClass`)
- Exposing shared variables (`driver`, `wait`, `TEST_EMAIL`, `TEST_PASSWORD`) to child classes via `protected`

```java
// Credentials are read from Maven -D properties at runtime
protected static final String TEST_EMAIL    = System.getProperty("test.email", "");
protected static final String TEST_PASSWORD = System.getProperty("test.password", "");
```

### `LoginPage.java`

Page Object for the Periplus login page (`/account/Login`). Encapsulates all login-related selectors and logic so the test class does not need to know the page details.

Selectors used (based on actual Periplus HTML):
- Email field: `input[name="email"]`
- Password field: `input[name="password"]`
- Submit button: `#button-login`
- Login success indicator: `#nav-signin-text` (shows "Hi, [name]" in the header)

### `SearchPage.java`

Page Object for the search bar and product detail page. Handles:
- Typing a keyword into `#filter_name_desktop` and submitting
- Clicking the first result from the product grid
- Clicking the "Add to Cart" button (`button.btn-add-to-cart`)
- Waiting for the "Success add to cart" modal to confirm the item was added

### `CartPage.java`

Page Object for the cart page (`/checkout/cart`). Handles:
- Navigating directly to the cart URL
- Counting cart item rows (`div.row-cart-product`)
- Checking whether a product name appears in the cart (`p.product-name a`)
- Reading the cart badge count from the header (`span#cart_total`)

### `PeriplusCartTest.java`

The main test class. Extends `BaseTest` to inherit the WebDriver setup. Contains three `@Test` methods that run in order:

| Priority | Method | Description |
|---|---|---|
| 1 | `testLogin` | Login with valid credentials |
| 2 | `testSearchAndAddToCart` | Search "Atomic Habits" and add to cart |
| 3 | `testVerifyProductInCart` | Navigate to cart and assert product is present |

`dependsOnMethods` ensures that if login fails, the subsequent tests are automatically skipped rather than running against an unauthenticated session.

### `testng.xml`

Configures the TestNG test suite. Tells Maven Surefire which classes to run and in what order. Verbose mode set to 2 for detailed console output.

---

## Test Cases

| Test Case ID | Description | Type | Status |
|---|---|---|---|
| TC-CART-000 | Login with valid credentials | Automated | ✅ Automated |
| TC-CART-001 | Add a single in-stock product to cart | Automated | ✅ Automated |
| TC-CART-002 | Add multiple different products to cart | Functional | Manual |
| TC-CART-003 | Update product quantity in cart | Functional | Manual |
| TC-CART-004 | Remove a product from cart | Functional | Manual |
| TC-CART-005 | Cart persists after logout and login | Functional | Manual |
| TC-CART-006 | Add out-of-stock product to cart | Negative | Manual |
| TC-CART-007 | Cart badge count reflects correct item count | Functional | Manual |

> TC-CART-000 and TC-CART-001 are covered by the automated test. The remaining cases are documented as manual test cases per the test documentation in Step 2.1.