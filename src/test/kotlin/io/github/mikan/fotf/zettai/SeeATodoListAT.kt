package io.github.mikan.fotf.zettai

import org.http4k.client.JettyClient
import org.http4k.core.Method
import org.http4k.core.Request
import org.http4k.core.Status
import org.http4k.server.Jetty
import org.http4k.server.asServer
import strikt.api.expectThat
import strikt.assertions.isEqualTo
import kotlin.test.Test
import kotlin.test.fail

/** p54 2.3.1 最初の受け入れテスト */
class SeeATodoListAT {
    @Test
    fun `List owners can see their lists`() {
        val user = "frank"
        val listName = "shopping"
        val foodToBuy = listOf("carrots", "apples", "milk")
        startTheApplication(user, listName, foodToBuy)
        val list = getToDoList(user, listName)
        expectThat(list.listName.name).isEqualTo(listName)
        expectThat(list.items.map { it.description }).isEqualTo(foodToBuy)
    }
}

fun getToDoList(user: String, listName: String): ToDoList {
    val client = JettyClient()
    val request = Request(Method.GET, "http://localhost:8081/todo/$user/$listName")
    val response = client(request)
    return if (response.status == Status.OK)
        parseResponse(response.bodyString())
    else
        fail(response.toMessage())
}

fun parseResponse(html: String): ToDoList = TODO("parse e response")

fun startTheApplication(user: String, listName: String, items: List<String>) {
    val server = Zettai(mapOf()).asServer(Jetty(8081)) // テスト用のポート番号
    // TODO: ユーザーとリストのフィクスチャを設定する
}
