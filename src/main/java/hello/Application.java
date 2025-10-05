package hello;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@SpringBootApplication
@Controller
public class Application {

    @GetMapping("/")
    public String showCalculator() {
        return "calculator";
    }

    @PostMapping("/calculate")
    public String calculate(@RequestParam String expression, Model model) {
        try {
            String cleanedExpression = expression.trim(); // Видаляємо лише зайві пробіли на початку/кінці
            System.out.println("Received expression: " + expression);
            System.out.println("Cleaned expression: " + cleanedExpression);

            // Якщо немає оператора, припустимо додавання для двох чисел
            if (!cleanedExpression.contains("+") && !cleanedExpression.contains("-") && cleanedExpression.contains(" ")) {
                String[] parts = cleanedExpression.split("\\s+");
                if (parts.length == 2) {
                    cleanedExpression = parts[0] + "+" + parts[1]; // Припустимо 1+1
                }
            }

            Expression e = new ExpressionBuilder(cleanedExpression).build();
            double result = e.evaluate();
            String resultString = "Result: " + result;
            model.addAttribute("result", resultString);
            System.out.println("Computed result: " + resultString);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
            model.addAttribute("result", "Result: Помилка у виразі");
        }
        return "calculator";
    }

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}