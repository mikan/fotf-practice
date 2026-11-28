package io.github.mikan.fotf.exercises.ch01

import strikt.api.expectThat
import strikt.assertions.isEqualTo
import kotlin.random.Random
import kotlin.test.Test

/** p43 演習1.3: 1を加算するテスト */
class Ex3Test {
    fun randomNatural() = Random.nextInt(from = 1, until = 100_000_000)

    // Original code: uberto/fotf exercises/src/test/kotlin/com/ubertob/fotf/exercises/chapter1/E03_AdditionTest.kt
    @Test
    fun `adding Y is equal to adding one Y times`() {
        repeat(100) {
            val x = randomNatural()
            val y = Random.nextInt(1, 100)
            val ones = List(y) { 1 }
            val z = ones.fold(x) { acc, one -> acc + one }
            expectThat(z).isEqualTo(x + y)
        }
    }
}
