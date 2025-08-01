package junit;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Test;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestInstance;

@TestInstance(TestInstance.Lifecycle.PER_CLASS) // Needed for @BeforeAll/@AfterAll on non-static methods
public class CalculationsTest {

    Calculator calculator;

    // Runs once before all tests
    @BeforeAll
    void setupAll() {
        System.out.println("[BeforeAll] - Starting Calculator Tests");
    }

    // Runs before each test
    @BeforeEach
    void setup() {
        calculator = new Calculator();
        System.out.println("[BeforeEach] - Creating new Calculator object");
    }

    // Normal test
    @Test
    void testSimpleSum() {
        double result = calculator.sumOfTwoNumber(10, 20);
        assertEquals(30.0, result, 0.0001);
        System.out.println("testSimpleSum executed");
    }

    // Parameterized test to test multiple inputs
    @ParameterizedTest
    @CsvSource({
        "10, 5, 15",
        "-10, -5, -15",
        "0, 0, 0",
        "100.5, 99.5, 200.0",
        "-20, 30, 10"
    })
    void testSumWithMultipleInputs(double a, double b, double expected) {
        double result = calculator.sumOfTwoNumber(a, b);
        assertEquals(expected, result, 0.0001);
        System.out.println("Parameterized test with input: " + a + ", " + b);
    }

    //Negative test to show failed assertion (optional)
    @Test 
    void testFailureExample() {
        double result = calculator.sumOfTwoNumber(5, 5);
        assertNotEquals(20.0, result, 0.0001); // Should pass since 10 != 20
    }

    //Runs after each test
    @AfterEach
    void tearDown() {
        System.out.println("[AfterEach] - Test completed");
    }

    // Runs once after all tests
    @AfterAll  
    void tearDownAll() {
        System.out.println("[AfterAll] - All Calculator Tests Completed");
    }
}
