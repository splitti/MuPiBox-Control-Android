package de.mupibox.control.data.api

import de.mupibox.control.model.BoxEndpoint
import org.junit.Assert.*
import org.junit.Test

class CompanionLinksTest {
    @Test fun localUsesLiteralLanOriginOnly() {
        assertEquals("http://192.168.1.5:8090/app/", CompanionLinks.local(BoxEndpoint(name="Box", host="192.168.1.5")))
        assertEquals("http://[fd00::1]:8090/app/", CompanionLinks.local(BoxEndpoint(name="Box", host="fd00::1")))
        assertNull(CompanionLinks.local(BoxEndpoint(name="Box", host="mupibox.local")))
        assertNull(CompanionLinks.local(BoxEndpoint(name="Box", host="evil.example")))
        assertNull(CompanionLinks.local(BoxEndpoint(name="Box", host="user@localhost")))
        assertNull(CompanionLinks.local(BoxEndpoint(name="Box", host="localhost/path")))
        assertNull(CompanionLinks.local(BoxEndpoint(name="Box", host="8.8.8.8")))
        assertNull(CompanionLinks.local(BoxEndpoint(name="Box", host="0172.16.0.1")))
        assertEquals("https://app.mupibox.de/", CompanionLinks.hosted)
    }
}
