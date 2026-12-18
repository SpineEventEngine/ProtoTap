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

import io.spine.tools.prototap.Names.PROTOC_PLUGIN_NAME
import java.nio.file.Path
import java.nio.file.Paths
import kotlin.io.path.pathString

/**
 * Constants and utility functions for calculating directory and file names
 * used by ProtoTap Gradle and `protoc` plugins.
 *
 * This object may also be useful for users of ProtoTap to obtain its output.
 */
public object Paths {

    /**
     * The name of the subdirectory for collecting files.
     */
    public const val TARGET_DIR: String = PROTOC_PLUGIN_NAME

    /**
     * The simple name of the `CodeGeneratorRequest` class.
     */
    private const val SIMPLE_CLASS_NAME = "CodeGeneratorRequest"

    /**
     * The name of the file containing `CodeGeneratorRequest` message obtained
     * by the ProtoTap `protoc` plugins.
     */
    public const val CODE_GENERATOR_REQUEST_FILE: String = "$SIMPLE_CLASS_NAME.binpb"

    /**
     * The name of the JSON version of the `CodeGeneratorRequest` message created
     * in the same directory with the binary version of the file for debug purposes.
     */
    public const val CODE_GENERATOR_REQUEST_JSON_FILE: String = "$SIMPLE_CLASS_NAME.pb.json"

    /**
     * The name of the descriptor set file obtained by the ProtoTap Gradle plugin.
     */
    public const val DESCRIPTOR_SET_FILE: String = "FileDescriptorSet.binpb"

    /**
     * The list of full file names compiled by `protoc`.
     */
    public const val COMPILED_PROTOS_FILE: String = "CompiledProtoFiles.txt"

    /**
     * Obtains the path to the intermediate directory for storing some of the intercepted
     * files before they are copied to the [outputRoot] directory.
     *
     * @param buildDir The path to the `build` directory of the project.
     */
    public fun interimDir(buildDir: String): Path =
        Paths.get("$buildDir/$TARGET_DIR")

    /**
     * Obtains the path to the root directory into which ProtoTap puts all the intercepted files.
     *
     * By convention, it is a subdirectory named [TARGET_DIR] placed under
     * `$buildDir/resources/test` of a Gradle project.
     *
     * @param buildDir The path to the `build` directory of the project.
     */
    public fun outputRoot(buildDir: String): Path =
        Paths.get("$buildDir/resources/test/$TARGET_DIR")

    /**
     * Obtains a full path to the file with given [shortFileName] under
     * the given [buildDir] of a Gradle project.
     *
     * By convention, the file is placed under the [TARGET_DIR] directory,
     * which is created under `$buildDir/resources/test/`.
     *
     * @param buildDir The path to the `build` directory of the project.
     * @param shortFileName The name of the file under the [outputRoot] directory.
     */
    public fun outputFile(buildDir: String, shortFileName: String): String =
        outputRoot(buildDir).resolve(shortFileName).pathString
}
