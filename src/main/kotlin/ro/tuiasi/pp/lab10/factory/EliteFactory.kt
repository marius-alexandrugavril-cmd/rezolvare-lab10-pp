package ro.tuiasi.pp.lab10.factory

import ro.tuiasi.pp.lab10.chain.*

class EliteFactory : Factory {
    override fun getHandler(handlerType: String): Handler? {
        return when (handlerType.lowercase()) {
            "ceo" -> CEOHandler()
            "executive" -> ExecutiveHandler()
            "manager" -> ManagerHandler()
            else -> null
        }
    }
}