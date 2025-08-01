package kappela.com.photos.data.dao

import androidx.room.*
import kappela.com.photos.data.entity.Photo

/**
 * DAO pour les opérations sur les photos
 * Interface qui définit les méthodes d'accès aux données Photo
 */
@Dao
interface PhotoDao {
    
    // Obtenir toutes les photos d'un utilisateur spécifique
    @Query("SELECT * FROM photos WHERE userId = :userId ORDER BY dateAdded DESC")
    suspend fun getPhotosByUserId(userId: Int): List<Photo>
    
    // Obtenir une photo par son ID
    @Query("SELECT * FROM photos WHERE id = :id")
    suspend fun getPhotoById(id: Int): Photo?
    
    // Compter le nombre de photos d'un utilisateur
    @Query("SELECT COUNT(*) FROM photos WHERE userId = :userId")
    suspend fun getPhotosCountByUserId(userId: Int): Int
    
    // Insérer une nouvelle photo
    @Insert
    suspend fun insertPhoto(photo: Photo): Long
    
    // Supprimer une photo
    @Delete
    suspend fun deletePhoto(photo: Photo)
    
    // Supprimer toutes les photos d'un utilisateur
    @Query("DELETE FROM photos WHERE userId = :userId")
    suspend fun deletePhotosByUserId(userId: Int)
}