package com.cycode.plugin.cli.models.scanResult

import java.io.File

/**
 * The async scan flow passes the backend's path through as it is, and it can lack the leading slash
 * ("Users/me/project/Dockerfile"). SAST results always did; IaC results do since it moved to the same flow.
 * A path that already starts with a slash, or is absolute on this OS (e.g. "C:\x" on Windows), is kept.
 */
fun restoreLeadingSlash(path: String): String {
    return if (path.startsWith("/") || File(path).isAbsolute) path else "/$path"
}
