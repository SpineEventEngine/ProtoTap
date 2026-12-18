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

/**
 * Names for the resources ProtoTap produces.
 */
public object Names {

    /**
     * The ID of the ProtoTap Gradle Plugin.
     */
    public const val GRADLE_PLUGIN_ID: String = "io.spine.prototap"

    /**
     * The name of a Gradle project extension added by ProtoTap Gradle Plugin.
     */
    public const val GRADLE_EXTENSION_NAME: String = "prototap"

    /**
     * The name ProtoTap uses when passing itself to `protoc` compiler.
     */
    public const val PROTOC_PLUGIN_NAME: String = "prototap"

    /**
     * The name of the `testFixtures` source set used by default for
     * tapping Protobuf compiler.
     *
     * This constant is used if the `sourceSet` property of
     * the [prototap][GRADLE_EXTENSION_NAME] project extension
     * added by the ProtoTap Gradle Plugin is not specified.
     *
     * If a project does not apply the `java-test-fixtures` Gradle plugin, then
     * the [test][FALLBACK_SOURCE_SET_NAME] source set conventionally will be used.
     */
    public const val DEFAULT_SOURCE_SET_NAME: String = "testFixtures"

    /**
     * The name of the `test` source set that is used for tapping Protobuf compiler, if
     * the project does not have the [testFixtures][DEFAULT_SOURCE_SET_NAME] source set.
     *
     * If the project does not have the `test` source set either, a build time error will occur.
     */
    public const val FALLBACK_SOURCE_SET_NAME: String = "test"

    /**
     * The classifier used for the executable fat JAR of the ProtoTap `protoc` plugin archive.
     */
    public const val PROTOC_PLUGIN_CLASSIFIER: String = "exe"

    /**
     * The name of the `java-test-fixtures` plugin.
     */
    public const val TEST_FIXTURES_PLUGIN_NAME: String = "java-test-fixtures"
}
