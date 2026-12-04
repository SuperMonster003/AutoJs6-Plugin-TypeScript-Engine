package io.github.supermonster003.autojs6.plugin.typescript

import java.nio.charset.StandardCharsets
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Test

class R2DeclarationDistributionTest {

    @Test
    fun declarationReleaseIsExactlyThePluginRelease() {
        val descriptor =
            "{\"package\":\"autojs6-plugin-typescript-engine-declarations\"," +
                "\"version\":\"${BuildConfig.VERSION_NAME}\"}"
        R2DeclarationDistributionLoader.validateReleaseDescriptorForTesting(
            descriptor.toByteArray(StandardCharsets.UTF_8),
        )

        listOf(
            descriptor.replace(BuildConfig.VERSION_NAME, "0.0.0"),
            descriptor.replace(
                "autojs6-plugin-typescript-engine-declarations",
                "private-host-declarations",
            ),
            descriptor.dropLast(1) + ",\"extra\":true}",
        ).forEach { tampered ->
            assertThrows(IllegalArgumentException::class.java) {
                R2DeclarationDistributionLoader.validateReleaseDescriptorForTesting(
                    tampered.toByteArray(StandardCharsets.UTF_8),
                )
            }
        }
    }

    @Test
    fun nodeSourceIsReleaseBoundWithoutPrivateHostIdentity() {
        val descriptor =
            "{\"kind\":\"plugin-bundled-declaration-layer\"," +
                "\"releasePackage\":\"autojs6-plugin-typescript-engine-declarations\"," +
                "\"releaseVersion\":\"${BuildConfig.VERSION_NAME}\"," +
                "\"license\":\"MPL-2.0\"," +
                "\"licenseFile\":\"licenses/node/MPL-2.0.txt\"," +
                "\"noticeFile\":\"notices/node-source.txt\"}"
        R2DeclarationDistributionLoader.validateNodeSourceDescriptorForTesting(
            descriptor.toByteArray(StandardCharsets.UTF_8),
        )
        listOf("commit", "hostBuild", "repositoryIdentity", "gitBlobSha1").forEach { key ->
            assertFalse(descriptor.contains("\"$key\""))
        }

        listOf(
            descriptor.replace(BuildConfig.VERSION_NAME, "0.0.0"),
            descriptor.dropLast(1) + ",\"commit\":\"${"0".repeat(40)}\"}",
        ).forEach { tampered ->
            assertThrows(IllegalArgumentException::class.java) {
                R2DeclarationDistributionLoader.validateNodeSourceDescriptorForTesting(
                    tampered.toByteArray(StandardCharsets.UTF_8),
                )
            }
        }
    }

    @Test
    fun acceptsOnlyTheExactlyFrozenRhinoSourceIdentity() {
        R2DeclarationDistributionLoader.validateRhinoSourceDescriptorForTesting(
            RHINO_SOURCE.toByteArray(StandardCharsets.UTF_8),
        )

        val tamperedDescriptors = listOf(
            RHINO_SOURCE.replace(
                EXPECTED_RHINO_SOURCE,
                "https://registry.npmjs.org/@sm003/autojs6-dts/-/autojs6-dts-4.88.1.tgz",
            ),
            RHINO_SOURCE.replace("autojs6-rhino-modules-v3", "autojs6-rhino-modules-v2"),
            RHINO_SOURCE.replace(
                "\"kind\":\"npm-tarball-projection\"",
                "\"kind\":\"npm-tarball-projection-with-plugin-supplement\"",
            ),
            RHINO_SOURCE.replace(EXPECTED_RHINO_SHA1, "0".repeat(40)),
            RHINO_SOURCE.replace(EXPECTED_RHINO_SHA256, "0".repeat(64)),
            RHINO_SOURCE.replace(EXPECTED_RHINO_INTEGRITY, "sha512-AA=="),
            RHINO_SOURCE.replace(
                "\"noticeFile\":\"notices/rhino-source.txt\"",
                "\"noticeFile\":\"notices/rhino-source.txt\",\"extra\":true",
            ),
        )
        tamperedDescriptors.forEach { descriptor ->
            assertThrows(IllegalArgumentException::class.java) {
                R2DeclarationDistributionLoader.validateRhinoSourceDescriptorForTesting(
                    descriptor.toByteArray(StandardCharsets.UTF_8),
                )
            }
        }
    }

    @Test
    fun commonBindingRequiresExactKeysAndTheCompilerDistributionIdentity() {
        val common = commonDeclarations()
        val source = commonSource(common, COMPILER_DISTRIBUTION_FINGERPRINT)
        val binding = commonBinding(common, COMPILER_DISTRIBUTION_FINGERPRINT)

        R2DeclarationDistributionLoader.validateCommonSourceAndBindingForTesting(
            sourceBytes = source.toByteArray(StandardCharsets.UTF_8),
            bindingBytes = binding.toByteArray(StandardCharsets.UTF_8),
            common = common,
            compilerDistributionFingerprint = COMPILER_DISTRIBUTION_FINGERPRINT,
        )

        assertThrows(IllegalArgumentException::class.java) {
            R2DeclarationDistributionLoader.validateCommonSourceAndBindingForTesting(
                sourceBytes = source.replace(
                    COMPILER_DISTRIBUTION_FINGERPRINT,
                    ZERO_SHA256,
                ).toByteArray(StandardCharsets.UTF_8),
                bindingBytes = binding.toByteArray(StandardCharsets.UTF_8),
                common = common,
                compilerDistributionFingerprint = COMPILER_DISTRIBUTION_FINGERPRINT,
            )
        }
        assertThrows(IllegalArgumentException::class.java) {
            R2DeclarationDistributionLoader.validateCommonSourceAndBindingForTesting(
                sourceBytes = source.toByteArray(StandardCharsets.UTF_8),
                bindingBytes = binding.replace(
                    "\"totalBytes\":${common.files.single().size}",
                    "\"totalBytes\":${common.files.single().size},\"extra\":true",
                ).toByteArray(StandardCharsets.UTF_8),
                common = common,
                compilerDistributionFingerprint = COMPILER_DISTRIBUTION_FINGERPRINT,
            )
        }
        assertThrows(IllegalArgumentException::class.java) {
            R2DeclarationDistributionLoader.validateCommonSourceAndBindingForTesting(
                sourceBytes = source.toByteArray(StandardCharsets.UTF_8),
                bindingBytes = binding.replace(
                    COMPILER_DISTRIBUTION_FINGERPRINT,
                    ZERO_SHA256,
                ).toByteArray(StandardCharsets.UTF_8),
                common = common,
                compilerDistributionFingerprint = COMPILER_DISTRIBUTION_FINGERPRINT,
            )
        }
    }

    @Test
    fun packagedPathsAllowFrozenLicenseCaseButRejectAsciiCaseFoldCollisions() {
        R2DeclarationDistributionLoader.validatePackagedPathsForTesting(
            listOf("licenses/rhino/MPL-2.0.txt"),
        )

        assertThrows(IllegalArgumentException::class.java) {
            R2DeclarationDistributionLoader.validatePackagedPathsForTesting(
                listOf(
                    "licenses/rhino/MPL-2.0.txt",
                    "licenses/rhino/mpl-2.0.txt",
                ),
            )
        }
    }

    private fun commonDeclarations(): R2TrustedDeclarations {
        val text = "interface CommonDeclarationTest {}\n"
        val bytes = text.toByteArray(StandardCharsets.UTF_8)
        val file = R2TrustedDeclarationFile(
            archivePath = "declarations/lib.test.d.ts",
            fingerprintPath = "lib/lib.test.d.ts",
            size = bytes.size.toLong(),
            sha256 = R2Digests.sha256(bytes),
            text = text,
        )
        return R2TrustedDeclarations.create(
            fingerprint = R2TrustedDeclarations.fingerprint(listOf(file)),
            files = listOf(file),
        )
    }

    private fun commonSource(
        common: R2TrustedDeclarations,
        distributionFingerprint: String,
    ): String = """
        {
          "kind":"typescript-standard-libraries",
          "package":"typescript",
          "version":"${BuildConfig.TYPESCRIPT_VERSION}",
          "distributionAssetRoot":"typescript/${BuildConfig.TYPESCRIPT_VERSION}",
          "distributionManifest":"typescript/${BuildConfig.TYPESCRIPT_VERSION}/distribution.json",
          "bindingFile":"layers/common/binding.json",
          "distributionFingerprint":"$distributionFingerprint",
          "standardLibrariesFingerprint":"${common.fingerprint}",
          "fileCount":${common.files.size},
          "totalBytes":${common.files.sumOf(R2TrustedDeclarationFile::size)}
        }
    """.trimIndent()

    private fun commonBinding(
        common: R2TrustedDeclarations,
        distributionFingerprint: String,
    ): String = """
        {
          "schemaVersion":1,
          "package":"typescript",
          "version":"${BuildConfig.TYPESCRIPT_VERSION}",
          "distributionAssetRoot":"typescript/${BuildConfig.TYPESCRIPT_VERSION}",
          "distributionManifest":"typescript/${BuildConfig.TYPESCRIPT_VERSION}/distribution.json",
          "distributionFingerprint":"$distributionFingerprint",
          "standardLibrariesFingerprint":"${common.fingerprint}",
          "fileCount":${common.files.size},
          "totalBytes":${common.files.sumOf(R2TrustedDeclarationFile::size)}
        }
    """.trimIndent()

    private companion object {
        const val EXPECTED_RHINO_SOURCE =
            "https://registry.npmjs.org/@sm003/autojs6-dts/-/autojs6-dts-4.88.0.tgz"
        const val EXPECTED_RHINO_SHA1 = "80846439b938dc81307215032525c5d155284465"
        const val EXPECTED_RHINO_SHA256 =
            "f060671c2c469fc186fd33d0abc8d5cebba9a399e6ef47a29379a2525fc064c1"
        const val EXPECTED_RHINO_INTEGRITY =
            "sha512-TUIl1DEogJZ2s2Ed6SXHDeW9brpLQ6baVxpgYpipjDI6sQ9ecY" +
                "3YQuaw+vq9VKIN10AHar7MVcudKScKFG3lfw=="
        const val RHINO_SOURCE =
            "{\"kind\":\"npm-tarball-projection\",\"package\":\"@sm003/autojs6-dts\"," +
                "\"version\":\"4.88.0\",\"source\":\"$EXPECTED_RHINO_SOURCE\"," +
                "\"sha1\":\"$EXPECTED_RHINO_SHA1\",\"sha256\":\"$EXPECTED_RHINO_SHA256\"," +
                "\"integrity\":\"$EXPECTED_RHINO_INTEGRITY\"," +
                "\"conversion\":\"autojs6-rhino-modules-v3\",\"license\":\"MPL-2.0\"," +
                "\"licenseFile\":\"licenses/rhino/MPL-2.0.txt\"," +
                "\"noticeFile\":\"notices/rhino-source.txt\"}"
        const val COMPILER_DISTRIBUTION_FINGERPRINT =
            "3855b04b968db8a9529b60c96dd8b8ec94fa1ee040cac10a5ab569aa6e33f658"
        val ZERO_SHA256 = "0".repeat(64)
    }
}
