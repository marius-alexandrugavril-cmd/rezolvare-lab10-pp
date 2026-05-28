package ro.tuiasi.pp.lab10.chain

import kotlinx.coroutines.delay

class HappyWorkerHandler : Handler() {
    override suspend fun handleRequest(request: String, level: String): String {
        return if (level.equals("Worker", ignoreCase = true)) {
            delay(100)
            "HappyWorker a rezolvat cererea: $request"
        } else {
            nextHandler?.handleRequest(request, level) ?: "Cerere nerezolvată."
        }
    }
}