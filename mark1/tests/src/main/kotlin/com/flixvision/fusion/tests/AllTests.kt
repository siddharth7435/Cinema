package com.flixvision.fusion.tests

/**
 * Entry point for the Mark I core unit tests.
 *
 * Run with: mark1/tools/test.sh
 */
fun main() {
    println("Mark I — pure-JVM core unit tests")
    println("===========================================================")

    languageTests()
    timelineMapTests()
    compatibilityGateTests()
    modeASelectorTests()
    syncPolicyTests()
    fallbackPolicyTests()
    fusionPlannerTests()

    val code = TestRunner.summary()
    if (code != 0) kotlin.system.exitProcess(code)
}
