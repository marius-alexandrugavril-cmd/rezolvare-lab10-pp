package ro.tuiasi.pp.lab10.chain

import kotlinx.coroutines.delay

class ExecutiveHandler : Handler() {
    override suspend fun handleRequest(request: String, level: String): String {
        return if (level.equals("Executive", ignoreCase = true)) {
            delay(200)
            "Executive a rezolvat cererea: $request"
        } else {
            nextHandler?.handleRequest(request, level) ?: "Cerere nerezolvată."
        }
    }
}