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

import com.google.protobuf.gradle.protobuf
import io.spine.dependency.lib.GoogleApis
import io.spine.dependency.test.JUnit
import io.spine.dependency.lib.Protobuf
import io.spine.gradle.repo.standardToSpineSdk

buildscript {
    standardSpineSdkRepositories()
}

plugins {
    java
    id("com.google.protobuf")
    id("@PROTOTAP_PLUGIN_ID@") version "@PROTOTAP_VERSION@"
}

repositories {
    mavenLocal()
    standardToSpineSdk()
}

protobuf {
    protoc {
        artifact = io.spine.dependency.lib.Protobuf.compiler
    }
}

@Suppress(
    "UnstableApiUsage" /* testing suites feature */
)
testing {
    suites {
        val functionalTest by registering(JvmTestSuite::class) {
            useJUnitJupiter(JUnit.version)
            dependencies {
                implementation(Protobuf.javaLib)
                implementation(GoogleApis.commonProtos)
            }
        }
    }
}

val functionalTest: SourceSet by project.sourceSets.getting

prototap {
    sourceSet.set(functionalTest)
    generateDescriptorSet.set(true)
}

// Force Gradle to execute the `generateFunctionalTestProto` task, which otherwise
// "hang in the air" without dependencies because we don't have `main` and `test` source sets.
val generateFunctionalTestProto by tasks.getting
tasks.check {
    dependsOn(generateFunctionalTestProto)
}
