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

package io.spine.tools.prototap.gradle

import io.spine.tools.gradle.project.sourceSets
import io.spine.tools.prototap.Names.DEFAULT_SOURCE_SET_NAME
import io.spine.tools.prototap.Names.FALLBACK_SOURCE_SET_NAME
import io.spine.tools.prototap.Names.GRADLE_EXTENSION_NAME
import io.spine.tools.prototap.Names.TEST_FIXTURES_PLUGIN_NAME
import org.gradle.api.Project
import org.gradle.api.provider.Property
import org.gradle.api.tasks.SourceSet
import org.gradle.kotlin.dsl.property

/**
 * An extension for a Gradle project that provides options for capturing Protobuf output.
 */
public class Extension(project: Project) {

    /**
     * The source set with proto files for installing the tap.
     *
     * If not specified the Gradle plugin would look for
     * the [testFixtures][DEFAULT_SOURCE_SET_NAME] source set.
     *
     * If it's not available, the plugin would look for
     * the [test][FALLBACK_SOURCE_SET_NAME] source set.
     *
     * If such a source set is not available either, a build time error will occur.
     */
    public val sourceSet: Property<SourceSet> = with(project) {
        objects.property<SourceSet>().convention(
            provider {
                findSourceSet()
            }
        )
    }

    /**
     * Tells if descriptor set file should be captured during the code generation process.
     *
     * The default value is `false`.
     */
    public val generateDescriptorSet: Property<Boolean> =
        project.objects.property<Boolean>().convention(false)
}

private fun Project.findSourceSet(): SourceSet {
    var sourceSet: SourceSet? = sourceSets.findByName(DEFAULT_SOURCE_SET_NAME)
    if (sourceSet == null) {
        sourceSet = sourceSets.findByName(FALLBACK_SOURCE_SET_NAME)
    }
    sourceSet?.let {
        return it
    }
    failWithMissingSourceSetError()
}

private fun Project.failWithMissingSourceSetError(): Nothing {
    // Use vars instead of direct constant references to make the text look closer to final output.
    val protoTap = GRADLE_EXTENSION_NAME
    val testFixtures = DEFAULT_SOURCE_SET_NAME
    val test = FALLBACK_SOURCE_SET_NAME
    val javaTestFixtures = TEST_FIXTURES_PLUGIN_NAME
    val propertyName = "$protoTap.sourceSet"
    error("""
         Unable to figure out a source set to be used by `$protoTap`.
         The project `$name` does not seem to have neither `$testFixtures` nor `$test` source sets.
         A source set is not specified directly via the `$propertyName` either.
         Please consider one of the following:
           1) Adding the `$javaTestFixtures` plugin to your project and using
              the `$testFixtures` source source set for Protobuf types for your tests.
           2) Adding the `$test` source set and putting stub proto files there.
           3) Specifying a custom source set directly via the `$propertyName` property.
        """.trimIndent()
    )
}
