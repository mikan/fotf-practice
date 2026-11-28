package io.github.mikan.fotf.examples.ch02.s2ss4

import io.github.mikan.fotf.examples.ch02.s2ss3.htmlPage
import org.http4k.core.HttpHandler
import org.http4k.core.Method.GET
import org.http4k.core.Method.POST
import org.http4k.core.Request
import org.http4k.core.Response
import org.http4k.core.Status.Companion.CREATED
import org.http4k.core.Status.Companion.OK
import org.http4k.routing.bind
import org.http4k.routing.routes
import org.http4k.server.Jetty
import org.http4k.server.asServer

/** p51 2.2.4 Http4k のドメイン固有言語 */
val app: HttpHandler = routes(
    "/greetings" bind GET to ::greetings,
    "/data" bind POST to ::receiveData
)

fun greetings(req: Request): Response = Response(OK).body(htmlPage)
fun receiveData(req: Request): Response = Response(CREATED)
    .body("Received: ${req.bodyString()}")

fun main() {
    app.asServer(Jetty(8080)).start()
}
