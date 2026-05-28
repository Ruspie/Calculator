package org.example.controller;

import org.example.model.Expression;
import org.example.service.MathService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ExpressionController {

    private final MathService mathService;

    public ExpressionController(MathService mathService) {
        this.mathService = mathService;
    }

    @GetMapping("/mathoper")
    public String greetingForm(Model model) {
        model.addAttribute("expression", new Expression());
        return "operations";
    }

    @PostMapping("/mathoper")
    public String greetingSubmit(@ModelAttribute Expression expression, Model model) throws Exception {
        String input = expression.getExpr();

        if (input == null || input.trim().isEmpty()) {
            model.addAttribute("error", "Вы ничего не ввели");
            return "operations";
        }

        double result;
        try {
            result = mathService.getResult(input);
        } catch (Exception e) {
            model.addAttribute("error", e.getLocalizedMessage());
            return "operations";
        }

        model.addAttribute("result", result);

        return "operations";
    }
}
