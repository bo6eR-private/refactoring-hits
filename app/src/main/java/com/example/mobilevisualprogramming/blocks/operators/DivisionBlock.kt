package com.example.mobilevisualprogramming.blocks.operators

import com.example.mobilevisualprogramming.main.VariableData

class DivisionBlock(
    availableVariables: List<VariableData>
) : OperatorBlock(availableVariables) {
    override val operatorSymbol = "/"

    override fun getOperatorTitle(): String = "Деление (/)"
}