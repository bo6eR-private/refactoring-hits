package com.example.mobilevisualprogramming.blocks.expressions

import com.example.mobilevisualprogramming.main.VariableData
import java.util.Stack

object ExpressionEvaluator {

    fun evaluate(
        expression: String,
        variables: List<VariableData>
    ): Int {
        val replaced = Regex("[a-zA-Z_]\\w*").replace(expression) {
            val name = it.value
            variables.find { variable -> variable.name == name }?.value?.toString()
                ?: throw IllegalArgumentException("Переменная '$name' не объявлена")
        }

        if (Regex("[^0-9+\\-*/%().\\s]").containsMatchIn(replaced)) {
            throw IllegalArgumentException("Недопустимые символы в выражении")
        }

        return evaluateRPN(toRPN(replaced))
    }

    private fun toRPN(expression: String): List<String> {
        val output = mutableListOf<String>()
        val stack = Stack<String>()
        val tokens = expression
            .replace(" ", "")
            .split(Regex("(?<=[+\\-*/%()])|(?=[+\\-*/%()])"))

        for (token in tokens) {
            when {
                token.matches(Regex("\\d+")) -> output.add(token)

                token in listOf("+", "-", "*", "/", "%") -> {
                    while (
                        stack.isNotEmpty() &&
                        stack.peek() != "(" &&
                        precedence(stack.peek()) >= precedence(token)
                    ) {
                        output.add(stack.pop())
                    }
                    stack.push(token)
                }

                token == "(" -> stack.push(token)

                token == ")" -> {
                    while (stack.isNotEmpty() && stack.peek() != "(") {
                        output.add(stack.pop())
                    }

                    if (stack.isEmpty()) {
                        throw IllegalArgumentException("Несбалансированные скобки")
                    }

                    stack.pop()
                }

                token.isNotEmpty() -> {
                    throw IllegalArgumentException("Некорректный элемент: $token")
                }
            }
        }

        while (stack.isNotEmpty()) {
            val operator = stack.pop()

            if (operator == "(") {
                throw IllegalArgumentException("Несбалансированные скобки")
            }

            output.add(operator)
        }

        return output
    }

    private fun precedence(operator: String): Int = when (operator) {
        "+", "-" -> 1
        "*", "/", "%" -> 2
        else -> 0
    }

    private fun evaluateRPN(rpn: List<String>): Int {
        val stack = Stack<Int>()

        for (token in rpn) {
            when {
                token.matches(Regex("\\d+")) -> stack.push(token.toInt())

                token in listOf("+", "-", "*", "/", "%") -> {
                    if (stack.size < 2) {
                        throw IllegalArgumentException("Некорректное выражение")
                    }

                    val b = stack.pop()
                    val a = stack.pop()

                    val result = when (token) {
                        "+" -> a + b
                        "-" -> a - b
                        "*" -> a * b
                        "/" -> {
                            if (b == 0) throw ArithmeticException("Деление на ноль")
                            a / b
                        }
                        "%" -> {
                            if (b == 0) throw ArithmeticException("Деление на ноль")
                            a % b
                        }
                        else -> error("Неизвестный оператор")
                    }

                    stack.push(result)
                }

                else -> throw IllegalArgumentException("Неизвестный элемент: $token")
            }
        }

        if (stack.size != 1) {
            throw IllegalArgumentException("Некорректное выражение")
        }

        return stack.pop()
    }
}