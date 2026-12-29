package com.splitmate.architecture

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class LayerDependencyTest {

    private val root = File("src/main/java/com/splitmate")

    private val pure = listOf("kotlin.", "kotlinx.coroutines.", "java.")

    @Test
    fun `domain depends only on itself`() =
        assertImports("domain", pure + "com.splitmate.domain.")

    @Test
    fun `application depends only on domain`() =
        assertImports("application", pure + "com.splitmate.domain." + "com.splitmate.application.")

    @Test
    fun `presentation does not know data`() =
        assertNoReference("presentation", "com.splitmate.data.")

    @Test
    fun `data does not know presentation`() =
        assertNoReference("data", "com.splitmate.presentation.")

    private fun sources(layer: String): List<File> {
        val files = File(root, layer).walk().filter { it.extension == "kt" }.toList()
        assertTrue("no sources found for $layer", files.isNotEmpty())
        return files
    }

    private fun assertImports(layer: String, allowed: List<String>) {
        val violations = sources(layer).flatMap { file ->
            file.readLines()
                .filter { it.startsWith("import ") }
                .map { it.removePrefix("import ").trim() }
                .filterNot { name -> allowed.any(name::startsWith) }
                .map { "${file.name}: $it" }
        }
        assertEquals(emptyList<String>(), violations)
    }

    private fun assertNoReference(layer: String, forbidden: String) {
        val violations = sources(layer)
            .filter { forbidden in it.readText() }
            .map { it.name }
        assertEquals(emptyList<String>(), violations)
    }
}
