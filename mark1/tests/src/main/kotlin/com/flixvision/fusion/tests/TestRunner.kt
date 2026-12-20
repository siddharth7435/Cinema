package com.flixvision.fusion.tests

/**
 * Minimal dependency-free test runner.
 *
 * The sandbox has no access to Maven Central or Gradle, so JUnit cannot be
 * fetched. This runner provides just enough for the Mark I core tests and is
 * executed for real by `mark1/tools/test.sh`.
 */
object TestRunner {

    private val failures = mutableListOf<String>()
    private val passes = mutableListOf<String>()
    var count: Int = 0
        private set

    fun test(name: String, block: () -> Unit) {
        count++
        try {
            block()
            passes += name
        } catch (t: Throwable) {
            failures += "$name -> ${t.message}"
        }
    }

    fun fail(message: String): Nothing = throw AssertionError(message)

    fun assertEquals(expected: Any?, actual: Any?, message: String = "") {
        if (expected != actual) {
            throw AssertionError("expected <$expected> but was <$actual> $message")
        }
    }

    fun assertNotEquals(unexpected: Any?, actual: Any?, message: String = "") {
        if (unexpected == actual) {
            throw AssertionError("expected a value other than <$unexpected> $message")
        }
    }

    fun assertNear(expected: Double, actual: Double, tolerance: Double, message: String = "") {
        if (kotlin.math.abs(expected - actual) > tolerance) {
            throw AssertionError("expected ~$expected but was $actual (tolerance $tolerance) $message")
        }
    }

    fun assertTrue(value: Boolean, message: String = "") {
        if (!value) throw AssertionError("expected true: $message")
    }

    fun assertFalse(value: Boolean, message: String = "") {
        if (value) throw AssertionError("expected false: $message")
    }

    fun assertNull(value: Any?, message: String = "") {
        if (value != null) throw AssertionError("expected null but was <$value> $message")
    }

    fun assertNotNull(value: Any?, message: String = "") {
        if (value == null) throw AssertionError("expected non-null: $message")
    }

    fun summary(): Int {
        println()
        println("---------------------------------------------------------------")
        println("Mark I core tests: ${passes.size} passed, ${failures.size} failed, $count total")
        if (failures.isNotEmpty()) {
            println("---------------------------------------------------------------")
            failures.forEach { println("FAIL $it") }
        }
        println("---------------------------------------------------------------")
        return if (failures.isEmpty()) 0 else 1
    }
}
