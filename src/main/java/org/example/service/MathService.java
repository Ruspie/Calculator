package org.example.service;

import org.springframework.stereotype.Service;

@Service
public class MathService {

    public MathService() {
    }

    public double getResult(String input) {
        // Удаляем все пробелы
        input = input.replaceAll("\\s+", "");

        // Проверяем корректность регулярным выражением: [число][операция][число]
        if (!input.matches("\\d+(\\.\\d+)?[+\\-*/]\\d+(\\.\\d+)?")) {
            throw new IllegalArgumentException("Неверный формат примера. Используйте формат: 2+2");
        }

        String op = "";
        if (input.contains("+")) op = "+";
        else if (input.contains("-")) op = "-";
        else if (input.contains("*")) op = "*";
        else if (input.contains("/")) op = "/";

        String[] parts = input.split("\\" + op);
        double num1 = Double.parseDouble(parts[0]);
        double num2 = Double.parseDouble(parts[1]);
        double result = 0;

        switch (op) {
            case "+":
                result = num1 + num2;
                break;
            case "-":
                result = num1 - num2;
                break;
            case "*":
                result = num1 * num2;
                break;
            case "/":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    throw new IllegalArgumentException("Ошибка: Деление на ноль!");
                }
        }

        return result;

    }
}
