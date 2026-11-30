package com.cycode.plugin

import com.cycode.plugin.cli.models.scanResult.iac.IacDetectionDetails
import com.cycode.plugin.cli.models.scanResult.restoreLeadingSlash
import com.cycode.plugin.cli.models.scanResult.sast.SastDetectionDetails
import org.junit.Assert.assertEquals
import org.junit.Test
import java.io.File

class DetectionPathTest {
    private fun iac(fileName: String) = IacDetectionDetails(
        info = "",
        failureType = "",
        infraProvider = "",
        lineInFile = 1,
        startPosition = 0,
        endPosition = 0,
        filePath = "",
        fileName = fileName,
        description = null,
        remediationGuidelines = null,
        customRemediationGuidelines = null,
        policyDisplayName = null,
    )

    private fun sast(filePath: String) = SastDetectionDetails(
        externalScannerId = "",
        lineInFile = 1,
        startPosition = 0,
        endPosition = 0,
        fileName = "",
        filePath = filePath,
        cwe = emptyList(),
        owasp = emptyList(),
        category = "",
        languages = emptyList(),
        description = "",
        policyDisplayName = "",
        remediationGuidelines = null,
        customRemediationGuidelines = null,
    )

    @Test
    fun iacPathWithoutTheLeadingSlashGetsOne() {
        // the async scan flow returns the backend's path as it is
        assertEquals(
            "/Users/me/git/NodeGoat/Dockerfile",
            iac("Users/me/git/NodeGoat/Dockerfile").getFilepath()
        )
    }

    @Test
    fun iacAbsolutePathIsKept() {
        assertEquals(
            "/Users/me/git/NodeGoat/Dockerfile",
            iac("/Users/me/git/NodeGoat/Dockerfile").getFilepath()
        )
    }

    @Test
    fun restoreLeadingSlashAddsOnlyWhenMissing() {
        assertEquals("/Users/me/a.js", restoreLeadingSlash("Users/me/a.js"))
        assertEquals("/Users/me/a.js", restoreLeadingSlash("/Users/me/a.js"))
    }

    @Test
    fun restoreLeadingSlashKeepsPathsThatAreAbsoluteOnThisOs() {
        val absolute = File("/Users/me/a.js").absolutePath
        assertEquals(absolute, restoreLeadingSlash(absolute))
    }

    @Test
    fun sastAndIacShareTheRule() {
        assertEquals("/Users/me/a.js", sast("Users/me/a.js").getFilepath())
        assertEquals("/Users/me/a.js", sast("/Users/me/a.js").getFilepath())
    }
}
