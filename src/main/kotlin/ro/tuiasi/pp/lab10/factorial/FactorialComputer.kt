package ro.tuiasi.pp.lab10.factorial

import kotlinx.coroutines.*
import java.math.BigInteger

class FactorialComputer {


    suspend fun calculateFactorial(n: Int): BigInteger = withContext(Dispatchers.Default) {
        var result = BigInteger.ONE
        for (i in 2..n) {
            result = result.multiply(BigInteger.valueOf(i.toLong()))

            yield()
        }
        result
    }


    suspend fun computeMultipleConcurrent(numbers: List<Int>): Map<Int, BigInteger> = coroutineScope {

        val deferredResults = numbers.map { n ->
            async {
                val fact = calculateFactorial(n)
                n to fact
            }
        }


        deferredResults.awaitAll().toMap()
    }
}