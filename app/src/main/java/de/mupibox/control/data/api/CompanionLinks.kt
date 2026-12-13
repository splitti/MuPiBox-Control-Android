package de.mupibox.control.data.api

import de.mupibox.control.model.BoxEndpoint
import java.net.URI

/**
 * Open the existing paired parent application in the system browser.
 * No bearer, password, pairing code or WebView bridge crosses this boundary.
 * Only literal LAN addresses are used for HTTP handoff: the system browser
 * does not share the native HTTP client's LAN-only DNS guard.
 */
object CompanionLinks {
    const val hosted = "https://app.mupibox.de/"

    fun local(box: BoxEndpoint): String? = runCatching {
        val endpoint = LocalEndpointValidator.validate(box).getOrThrow()
        val host = endpoint.host
        require(host.all { it in "0123456789abcdefABCDEF.:" })
        require(host.contains('.') || host.contains(':'))
        // Browsers interpret leading-zero IPv4 segments as octal.
        // Accept only canonical dotted decimal before opening a local URL.
        if (!host.contains(':')) {
            val parts = host.split('.')
            require(parts.size == 4 && parts.all {
                val n = it.toIntOrNull()
                n != null && n in 0..255 && n.toString() == it
            })
        }
        val uri = URI(if (endpoint.https) "https" else "http", null, host, endpoint.port, "/app/", null, null)
        require(uri.host != null && uri.userInfo == null && uri.rawQuery == null && uri.rawFragment == null)
        uri.toASCIIString()
    }.getOrNull()
}
