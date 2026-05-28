package ro.tuiasi.pp.lab10.chain

import kotlinx.coroutines.delay

class CEOHandler : Handler() {
    override suspend fun handleRequest(request: String, level: String): String {
        return if (level.equals("CEO", ignoreCase = true)) {
            delay(300) // Simulare procesare
            "CEO a rezolvat cererea: $request"
        } else {
            nextHandler?.handleRequest(request, level) ?: "Cerere nerezolvată - a ajuns la capătul lanțului."
        }
    }
}