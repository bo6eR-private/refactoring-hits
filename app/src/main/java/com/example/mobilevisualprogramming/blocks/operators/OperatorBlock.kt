package com.example.mobilevisualprogramming.blocks.operators

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mobilevisualprogramming.blocks.Block
import com.example.mobilevisualprogramming.blocks.VisualBlock
import com.example.mobilevisualprogramming.main.VariableData
import java.util.*
import com.example.mobilevisualprogramming.blocks.expressions.ExpressionEvaluator

abstract class OperatorBlock(
    var availableVariables: List<VariableData>
) : Block(variable = VariableData("")) {
    var targetVarName by mutableStateOf("") // Название переменной для изменения
    var expression by mutableStateOf("")    // Выражение для операции
    var error by mutableStateOf("")         // Сообщение об ошибке

    protected abstract val operatorSymbol: String

    // Проверка скобок
    protected fun isBracketsValid(s: String): Boolean {
        var balance = 0
        for (char in s) {
            when (char) {
                '(' -> balance++
                ')' -> {
                    balance--
                    if (balance < 0) return false
                }
            }
        }
        return balance == 0
    }

    // Вычисление выражения
    protected fun evaluateExpression(): Int {
        val fullExpression = "$targetVarName $operatorSymbol ($expression)"
        return ExpressionEvaluator.evaluate(fullExpression, availableVariables)
    }

    fun execute(): Boolean {
        error = ""
        return try {
            validateInputs()
            val result = evaluateExpression()

            // Находим переменную по имени и обновляем ее значение
            val targetVariable = availableVariables.find { it.name == targetVarName }
            if (targetVariable != null) {
                targetVariable.value = result
                true
            } else {
                error = "Ошибка: Переменная '$targetVarName' не найдена"
                false
            }
        } catch (e: Exception) {
            error = "Ошибка: ${e.message}"
            false
        }
    }

    @Composable
    override fun Render() {
        VisualBlock(
            title = getOperatorTitle(),
            modifier = Modifier.padding(8.dp),
            blockId = id
        ) {
            Column(modifier = Modifier.padding(8.dp)) {
                Text("Переменная:")
                TextField(
                    value = targetVarName,
                    onValueChange = { targetVarName = it },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Выражение:")
                TextField(
                    value = expression,
                    onValueChange = { expression = it },
                    modifier = Modifier.fillMaxWidth()
                )

                if (error.isNotEmpty()) {
                    Text(text = error, color = Color.Red)
                }
            }
        }.Render()
    }

    protected fun validateInputs() {
        if (targetVarName.isBlank()) {
            throw IllegalArgumentException("Введите название переменной")
        }
        if (expression.isBlank()) {
            throw IllegalArgumentException("Введите выражение")
        }
        if (!isBracketsValid(expression)) {
            throw IllegalArgumentException("Несбалансированные скобки")
        }
    }

    protected abstract fun getOperatorTitle(): String
}