package io.github.mikan.fotf.zettai

import org.http4k.core.*
import org.http4k.routing.bind
import org.http4k.routing.path
import org.http4k.routing.routes
import org.http4k.server.Jetty
import org.http4k.server.asServer

/** p52 2.3 Zettai の開発を始める */
fun main() {
    val app: HttpHandler = routes(
        "/todo/{user}/{list}" bind Method.GET to ::showList
    )
    app.asServer(Jetty(8080)).start()
}

fun showList(req: Request): Response {
    val user: String? = req.path("user")
    val list: String? = req.path("list")
    val htmlPage = """
        <html>
        <body>
        <h1>Zettai</h1>
        <p>Here is the list <b>$list</b> of user <b>$user</b></p>
        </body>
        </html>
    """.trimIndent()
    return Response(Status.OK).body(htmlPage)
}

/** p59 2.4.1 関数を組み合わせる */
fun extractListData(request: Request): Pair<User, ListName> = TODO()
fun fetchListContent(listId: Pair<User, ListName>): ToDoList = TODO()
fun renderHtml(list: ToDoList): HtmlPage = TODO()
fun createResponse(html: HtmlPage): Response = TODO()
fun getToDoList(request: Request): Response =
    request
        .let(::extractListData)
        .let(::fetchListContent)
        .let(::renderHtml)
        .let(::createResponse)
