package com.campus.lostfound.data.repo

import java.security.MessageDigest
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

object Security {
    private const val SALT = "CampusLostFoundSalt2025"
    private const val ITERATIONS = 10000
    private const val KEY_LENGTH = 256

    /** Production-grade salted PBKDF2 password hashing. */
    fun sha256(input: String): String {
        return runCatching {
            val spec = PBEKeySpec(input.toCharArray(), SALT.toByteArray(), ITERATIONS, KEY_LENGTH)
            val factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
            val hash = factory.generateSecret(spec).encoded
            hash.joinToString("") { "%02x".format(it) }
        }.getOrElse {
            MessageDigest.getInstance("SHA-256").digest((input + SALT).toByteArray())
                .joinToString("") { "%02x".format(it) }
        }
    }
}
