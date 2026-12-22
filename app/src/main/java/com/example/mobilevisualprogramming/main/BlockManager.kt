package com.example.mobilevisualprogramming.main

import com.example.mobilevisualprogramming.blocks.Block
import com.example.mobilevisualprogramming.blocks.operators.OperatorBlock

class BlockManager {
    fun updateBlockIds(blocks: List<Block>): Int {
        val sortedBlocks = blocks.sortedBy { it.variable.position.x }

        sortedBlocks.forEachIndexed { index, block ->
            block.id = index + 1
        }

        return blocks.size + 1
    }

    fun updateAvailableVariables(
        blocks: List<Block>,
        variables: List<VariableData>
    ) {
        blocks.filterIsInstance<OperatorBlock>().forEach {
            it.availableVariables = variables
        }
    }
}