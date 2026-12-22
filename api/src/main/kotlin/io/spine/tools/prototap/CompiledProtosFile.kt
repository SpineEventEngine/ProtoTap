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

import io.spine.io.Resource
import io.spine.tools.prototap.Names.PROTOC_PLUGIN_NAME
import io.spine.tools.prototap.Paths.COMPILED_PROTOS_FILE

/**
 * Utility class for working with a [COMPILED_PROTOS_FILE] created by ProtoTap.
 *
 * @param classLoader The classloader of the classes in resources of which ProtoTap
 *   creates the [COMPILED_PROTOS_FILE].
 */
public class CompiledProtosFile(classLoader: ClassLoader) {

    private val fileList: Resource by lazy {
        Resource.file("$PROTOC_PLUGIN_NAME/$COMPILED_PROTOS_FILE", classLoader)
    }

    /**
     * Verifies if the resource file with the list of compiled porto files exists.
     */
    public fun exists(): Boolean = fileList.exists()

    /**
     * Read the lines from the file, filtering out blank ones.
     */
    public fun list(): List<String> =
        fileList.read()
            .lines()
            .filter { it.isNotBlank() }

    /**
     * Creates a list of files of the type [F] by applying
     * the [block] for each line of the file.
     */
    public fun <F : Any> listFiles(block: (String) -> F): List<F> =
        list().map(block)
}
