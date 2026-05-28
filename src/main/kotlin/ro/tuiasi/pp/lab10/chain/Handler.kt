package ro.tuiasi.pp.lab10.chain

abstract class Handler(var nextHandler: Handler? = null) {

    abstract suspend fun handleRequest(request: String, level: String): String
}   