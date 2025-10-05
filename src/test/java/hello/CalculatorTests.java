package hello;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CalculatorTests {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testValidExpression() {
        ResponseEntity<String> response = restTemplate.postForEntity(
                "/calculate?expression=1+1",
                null,
                String.class
        );
        String body = response.getBody();
        assertTrue(body != null && body.contains("Result: 2.0"), "Expected valid result 2.0 for 1+1");
    }

    /*@Test
    public void testInvalidResult() {
        ResponseEntity<String> response = restTemplate.postForEntity(
                "/calculate?expression=5-1",
                null,
                String.class
        );
        String body = response.getBody();
        assertTrue(body != null && body.contains("Result: 2.0"), "Expected invalid result 2.0 for 5-1");
    }*/
}