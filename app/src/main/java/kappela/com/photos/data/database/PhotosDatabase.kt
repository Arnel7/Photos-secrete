package kappela.com.photos.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import android.content.Context
import kappela.com.photos.data.dao.PhotoDao
import kappela.com.photos.data.dao.UserDao
import kappela.com.photos.data.entity.Photo
import kappela.com.photos.data.entity.User

/**
 * Base de données Room principale de l'application
 * Contient les entités User et Photo avec leurs DAOs
 */
@Database(
    entities = [User::class, Photo::class],
    version = 1,
    exportSchema = false
)
abstract class PhotosDatabase : RoomDatabase() {
    
    // Méthodes abstraites pour obtenir les DAOs
    abstract fun userDao(): UserDao
    abstract fun photoDao(): PhotoDao
    
    companion object {
        @Volatile
        private var INSTANCE: PhotosDatabase? = null
        
        /**
         * Obtient l'instance unique de la base de données (Singleton)
         */
        fun getDatabase(context: Context): PhotosDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PhotosDatabase::class.java,
                    "photos_database"
                )
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Créer le superadmin par défaut lors de la première création
                        db.execSQL(
                            "INSERT INTO users (loginId, password, role) VALUES ('admin', 'admin123', 'superadmin')"
                        )
                    }
                })
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}