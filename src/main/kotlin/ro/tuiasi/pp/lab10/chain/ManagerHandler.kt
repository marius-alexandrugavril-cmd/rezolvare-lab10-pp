package ro.tuiasi.pp.lab10.chain

import kotlinx.coroutines.delay

class ManagerHandler : Handler() {
    override suspend fun handleRequest(request: String, level: String): String {
        return if (level.equals("Manager", ignoreCase = true)) {
            delay(150)
            "Manager a rezolvat cererea: $request"
        } else {
            nextHandler?.handleRequest(request, level) ?: "Cerere nerezolvată."
        }
    }
}