package com.campus.lostfound

import com.campus.lostfound.data.repo.Security
import org.junit.Assert.*
import org.junit.Test

class SecurityTest {

    @Test
    fun testSha256Hashing() {
        val rawPassword = "password123"
        val hash1 = Security.sha256(rawPassword)
        val hash2 = Security.sha256(rawPassword)

        assertNotNull(hash1)
        assertTrue(hash1.isNotBlank())
        assertEquals("Hashes for the same input should be identical", hash1, hash2)
    }

    @Test
    fun testDifferentInputProducesDifferentHash() {
        val hash1 = Security.sha256("password123")
        val hash2 = Security.sha256("differentPassword")

        assertNotEquals("Hashes for different inputs should not be equal", hash1, hash2)
    }
}
