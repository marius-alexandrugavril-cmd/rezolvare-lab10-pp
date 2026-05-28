package ro.tuiasi.pp.lab10.factory

import ro.tuiasi.pp.lab10.chain.Handler
import ro.tuiasi.pp.lab10.chain.HappyWorkerHandler

class HappyWorkerFactory : Factory {
    override fun getHandler(handlerType: String): Handler? {
        return if (handlerType.lowercase() == "worker") {
            HappyWorkerHandler()
        } else null
    }
}