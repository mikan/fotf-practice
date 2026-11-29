package io.github.mikan.fotf.zettai

import org.http4k.core.*
import org.http4k.routing.bind
import org.http4k.routing.path
import org.http4k.routing.routes

/** p55 2.3.1 最初の受け入れテスト */
class Zettai(val lists: Map<User, List<ToDoList>>) : HttpHandler {
    val routes = routes("/todo/{user}/{list}" bind Method.GET to ::showList)
    override fun invoke(req: Request): Response = routes(req)

    /** p60 2.5 ToDo リストをマップで提供する */
    private fun showList(request: Request): Response =
        request.let(::extractListData)
            .let(::fetchListContent)
            .let(::renderHtml)
            .let(::createResponse)

    private fun extractListData(request: Request): Pair<User, ListName> {
        val user = request.path("user").orEmpty()
        val list = request.path("list").orEmpty()
        return User(user) to ListName(list)
    }

    private fun fetchListContent(listId: Pair<User, ListName>): ToDoList =
        lists[listId.first]?.firstOrNull { it.listName == listId.second }
            ?: error("List unknown")

    private fun renderHtml(todoList: ToDoList): HtmlPage =
        HtmlPage(
            """
            <html>
            <body>
            <h1>Zettai</h1>
            <p>Here is the list <b>${'$'}list</b> of user <b>${'$'}user</b></p>
            </body>
            </html>
        """.trimIndent()
        )

    private fun renderItems(items: List<ToDoItem>) =
        items.map{
            """
                <tr><td>${it.description}</td></tr>
            """.trimIndent()
        }.joinToString("")

    private fun createResponse(html: HtmlPage): Response =
        Response(Status.OK).body(html.raw)
}
