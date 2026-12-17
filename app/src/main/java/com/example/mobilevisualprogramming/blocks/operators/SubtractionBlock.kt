package com.example.mobilevisualprogramming.blocks.operators

import com.example.mobilevisualprogramming.main.VariableData

class SubtractionBlock(
    availableVariables: List<VariableData>
) : OperatorBlock(availableVariables) {
    override val operatorSymbol = "-"

    override fun getOperatorTitle(): String = "Вычитание (-)"
}