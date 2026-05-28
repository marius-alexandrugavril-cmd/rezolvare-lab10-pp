package ro.tuiasi.pp.lab10.factory

object FactoryProducer {
    fun getFactory(choice: String): Factory? {
        return when (choice.lowercase()) {
            "elite" -> EliteFactory()
            "worker" -> HappyWorkerFactory()
            else -> null
        }
    }
}