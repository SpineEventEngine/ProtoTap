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

import io.spine.dependency.lib.Protobuf
import io.spine.dependency.local.Base
import io.spine.dependency.local.TestLib
import io.spine.dependency.local.ToolBase
import io.spine.gradle.publish.StandardJavaPublicationHandler
import org.gradle.api.file.DuplicatesStrategy.INCLUDE

dependencies {
    implementation(Protobuf.javaLib)
    implementation(Base.lib)?.because("`MessageOrBuilder.toJson()` is needed.")
    implementation(ToolBase.protoCode)?.because("`CodeGeneratorRequestWriter` is needed.")
    testImplementation(TestLib.lib)
}

tasks.jar {
    manifest {
        attributes(mapOf("Main-Class" to "io.spine.tools.prototap.protoc.Plugin"))
    }
    // Assemble "Fat-JAR" artifact containing all the dependencies.
    from(configurations.runtimeClasspath.map { classpath ->
        classpath.map {
            when {
                it.isDirectory -> it
                else -> zipTree(it)
            }
        }
    })
    exclude(
        // Protobuf files.
        "google/**",
    )
    archiveClassifier.set("exe")
    duplicatesStrategy = INCLUDE
}

// The executable JAR has the `exe` classifier, so the publication has no main artifact.
// Hence, the POM declares the `pom` packaging rather than the `jar` one set by
// `StandardJavaPublicationHandler`.
//
// We set the packaging in `afterEvaluate`, which runs after the one in which
// `SpinePublishing` creates the publication.
//
afterEvaluate {
    publishing {
        publications.named<MavenPublication>(StandardJavaPublicationHandler.PUBLICATION_NAME) {
            pom.packaging = "pom"
        }
    }
}
