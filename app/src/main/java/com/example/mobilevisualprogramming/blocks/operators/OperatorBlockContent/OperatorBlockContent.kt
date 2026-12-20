package com.example.mobilevisualprogramming.blocks.operators.OperatorBlockContent

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.mobilevisualprogramming.blocks.VisualBlock

@Composable
fun OperatorBlockContent(
    title: String,
    blockId: Int,
    targetVarName: String,
    expression: String,
    error: String,
    onTargetVarNameChange: (String) -> Unit,
    onExpressionChange: (String) -> Unit
) {
    VisualBlock(
        title = title,
        modifier = Modifier.padding(8.dp),
        blockId = blockId
    ) {
        Column(modifier = Modifier.padding(8.dp)) {
            Text("Переменная:")

            TextField(
                value = targetVarName,
                onValueChange = onTargetVarNameChange,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("Выражение:")

            TextField(
                value = expression,
                onValueChange = onExpressionChange,
                modifier = Modifier.fillMaxWidth()
            )

            if (error.isNotEmpty()) {
                Text(text = error, color = Color.Red)
            }
        }
    }.Render()
}