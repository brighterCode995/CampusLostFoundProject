package com.campus.lostfound

import com.campus.lostfound.data.model.Item
import com.campus.lostfound.data.model.ItemStatus
import com.campus.lostfound.data.model.ItemType
import com.campus.lostfound.data.model.User
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test

class ModelsTest {

    @Test
    fun testUserCreation() {
        val user = User(
            id = 1L,
            fullName = "Test User",
            studentId = "STU-1234",
            email = "test@campus.edu",
            phone = "+1234567890",
            passwordHash = "hash123"
        )
        assertEquals(1L, user.id)
        assertEquals("Test User", user.fullName)
        assertEquals("test@campus.edu", user.email)
    }

    @Test
    fun testItemCreation() {
        val item = Item(
            id = 100L,
            name = "Calculated Physics Textbook",
            category = "Books",
            description = "Left in Science Lab B",
            location = "Science Lab",
            date = "15 May 2025",
            imageUri = null,
            type = ItemType.FOUND,
            status = ItemStatus.FOUND,
            reporterId = 1L,
            reporterName = "Test User",
            reporterPhone = "+1234567890"
        )
        assertNotNull(item)
        assertEquals(ItemType.FOUND, item.type)
        assertEquals(ItemStatus.FOUND, item.status)
        assertEquals("Books", item.category)
    }
}
