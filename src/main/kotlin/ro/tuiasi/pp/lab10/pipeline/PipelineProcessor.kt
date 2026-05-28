package ro.tuiasi.pp.lab10.pipeline

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.channels.ReceiveChannel
import kotlinx.coroutines.channels.produce
import kotlinx.coroutines.runBlocking

@OptIn(ExperimentalCoroutinesApi::class)
class PipelineProcessor {

    private fun CoroutineScope.multiplyStage(numbers: List<Int>, alpha: Int): ReceiveChannel<List<Int>> = produce {
        val multiplied = numbers.map { it * alpha }
        send(multiplied)
    }


    private fun CoroutineScope.sortStage(input: ReceiveChannel<List<Int>>): ReceiveChannel<List<Int>> = produce {
        for (list in input) {
            send(list.sorted())
        }
    }


    private suspend fun printStage(input: ReceiveChannel<List<Int>>) {
        for (list in input) {
            println("Rezultat final pipeline: $list")
        }
    }


    fun executePipeline(vector: List<Int>, alpha: Int) = runBlocking {
        println("Input original: $vector | Multiplicator (alpha): $alpha")
        val stage1 = multiplyStage(vector, alpha)
        val stage2 = sortStage(stage1)
        printStage(stage2)
    }
}