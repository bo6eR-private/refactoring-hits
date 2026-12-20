package com.example.mobilevisualprogramming.blocks

import androidx.compose.runtime.Composable
import com.example.mobilevisualprogramming.main.VariableData
import androidx.compose.runtime.*

interface ExecutableBlock {
    fun execute()
}

abstract class Block(open val variable: VariableData)
{
    companion object {
        private const val UNASSIGNED_ID = -1

        public const val LOW_PRECEDENCE = 1
        public const val HIGH_PRECEDENCE = 2
        public const val UNKNOWN_PRECEDENCE = 0
    }

    var id by mutableIntStateOf(UNASSIGNED_ID)

    @Composable
    abstract fun Render()
}