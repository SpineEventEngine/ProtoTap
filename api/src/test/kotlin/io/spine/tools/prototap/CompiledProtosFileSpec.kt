/*
 * Copyright 2026 CodeMatters, Lda.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */

package io.spine.tools.prototap

import io.kotest.matchers.collections.shouldHaveSize
import io.kotest.matchers.shouldBe
import java.io.File
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

@DisplayName("`CompiledProtosFile` should")
internal class CompiledProtosFileSpec {

    companion object {

        private val classLoader = this::class.java.classLoader

        lateinit var file: CompiledProtosFile

        @BeforeAll
        @JvmStatic
        fun createSubject() {
            file = CompiledProtosFile(classLoader)
        }
    }

    @Test
    fun `tell if a resource file exists`() {
        file.exists() shouldBe true
    }

    @Test
    fun `list content`() {
        file.list() shouldHaveSize 3
    }

    @Test
    fun `create list of files`() {
        file.listFiles { File(it) } shouldHaveSize 3
    }
}
