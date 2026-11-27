package com.campus.lostfound.data.remote

import android.net.Uri
import com.campus.lostfound.data.model.Item
import com.campus.lostfound.data.model.ItemStatus
import com.campus.lostfound.data.model.ItemType
import com.campus.lostfound.data.model.User
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.util.UUID

class FirebaseService {

    private val auth: FirebaseAuth? by lazy {
        runCatching { FirebaseAuth.getInstance() }.getOrNull()
    }

    private val db: FirebaseFirestore? by lazy {
        runCatching { FirebaseFirestore.getInstance() }.getOrNull()
    }

    private val storage: FirebaseStorage? by lazy {
        runCatching { FirebaseStorage.getInstance() }.getOrNull()
    }

    fun isFirebaseAvailable(): Boolean = auth != null && db != null

    suspend fun register(user: User, password: String): String? {
        val authInstance = auth ?: return null
        val result = authInstance.createUserWithEmailAndPassword(user.email, password).await()
        val uid = result.user?.uid ?: return null

        val userMap = mapOf(
            "id" to user.id,
            "fullName" to user.fullName,
            "studentId" to user.studentId,
            "email" to user.email,
            "phone" to user.phone,
            "uid" to uid
        )
        db?.collection("users")?.document(uid)?.set(userMap)?.await()
        return uid
    }

    suspend fun login(email: String, password: String): String? {
        val authInstance = auth ?: return null
        val result = authInstance.signInWithEmailAndPassword(email, password).await()
        return result.user?.uid
    }

    suspend fun addItem(item: Item): String? {
        val firestore = db ?: return null
        val docRef = firestore.collection("items").document()
        val itemMap = mapOf(
            "id" to docRef.id,
            "name" to item.name,
            "category" to item.category,
            "description" to item.description,
            "location" to item.location,
            "date" to item.date,
            "imageUri" to item.imageUri,
            "type" to item.type.name,
            "status" to item.status.name,
            "reporterId" to item.reporterId,
            "reporterName" to item.reporterName,
            "reporterPhone" to item.reporterPhone,
            "createdAt" to item.createdAt
        )
        docRef.set(itemMap).await()
        return docRef.id
    }

    suspend fun uploadImage(fileUri: Uri): String? {
        val storageInstance = storage ?: return null
        val ref = storageInstance.reference.child("item_images/${UUID.randomUUID()}.jpg")
        ref.putFile(fileUri).await()
        return ref.downloadUrl.await().toString()
    }
}
