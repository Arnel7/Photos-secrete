package kappela.com.photos

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import kappela.com.photos.data.database.PhotosDatabase
import kappela.com.photos.data.entity.User
import kappela.com.photos.ui.screens.LoginScreen
import kappela.com.photos.ui.screens.SuperAdminScreen
import kappela.com.photos.ui.screens.GalleryScreen
import kappela.com.photos.ui.theme.PhotosTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    
    private lateinit var database: PhotosDatabase
    
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val allGranted = permissions.values.all { it }
        if (!allGranted) {
            finish()
        }
    }
    
    private val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { selectedImageUri ->
            lifecycleScope.launch {
                currentUserId?.let { userId ->
                    val newPhoto = kappela.com.photos.data.entity.Photo(
                        userId = userId,
                        imagePath = selectedImageUri.toString(),
                        name = "Photo ${System.currentTimeMillis()}"
                    )
                    database.photoDao().insertPhoto(newPhoto)
                    refreshPhotos(userId)
                    showSuccessMessage("Image ajoutée avec succès")
                }
            }
        }
    }
    
    private var currentUserId: Int? = null
    private var refreshPhotos: suspend (Int) -> Unit = {}
    private var showSuccessMessage: (String) -> Unit = {}
    private var showAdminSuccessMessage: (String) -> Unit = {}
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        database = PhotosDatabase.getDatabase(this)
        requestPermissions()
        
        setContent {
            PhotosTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .systemBarsPadding(),
                    color = Color.Transparent
                ) {
                    PhotosApp()
                }
            }
        }
    }
    
    private fun requestPermissions() {
        val permissions = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            arrayOf(Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.CAMERA)
        } else {
            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.CAMERA)
        }
        
        val needsPermission = permissions.any {
            ContextCompat.checkSelfPermission(this, it) != PackageManager.PERMISSION_GRANTED
        }
        
        if (needsPermission) {
            requestPermissionLauncher.launch(permissions)
        }
    }
    
    @Composable
    fun PhotosApp() {
        var currentUser by remember { mutableStateOf<User?>(null) }
        var users by remember { mutableStateOf<List<User>>(emptyList()) }
        var photos by remember { mutableStateOf<List<kappela.com.photos.data.entity.Photo>>(emptyList()) }
        var loginError by remember { mutableStateOf<String?>(null) }
        var successMessage by remember { mutableStateOf<String?>(null) }
        var adminSuccessMessage by remember { mutableStateOf<String?>(null) }

        if (currentUser == null) {
            LoginScreen(
                onLoginClick = { loginId, password ->
                    lifecycleScope.launch {
                        val user = database.userDao().getUserByCredentials(loginId, password)
                        if (user != null) {
                            currentUser = user
                            loginError = null
                            if (user.role == "superadmin") {
                                users = database.userDao().getAllUsers()
                            } else {
                                photos = database.photoDao().getPhotosByUserId(user.id)
                            }
                        } else {
                            loginError = "Identifiants incorrects. Veuillez réessayer."
                        }
                    }
                },
                errorMessage = loginError
            )
        } else {
            if (currentUser!!.role == "superadmin") {
                showAdminSuccessMessage = { message ->
                    adminSuccessMessage = message
                }
                
                SuperAdminScreen(
                    users = users,
                    successMessage = adminSuccessMessage,
                    onAddUser = { username, password ->
                        lifecycleScope.launch {
                            val newUser = User(
                                loginId = username,
                                password = password,
                                role = "user"
                            )
                            database.userDao().insertUser(newUser)
                            users = database.userDao().getAllUsers()
                            showAdminSuccessMessage("Utilisateur ajouté avec succès")
                        }
                    },
                    onDeleteUser = { user ->
                        lifecycleScope.launch {
                            database.userDao().deleteUser(user)
                            users = database.userDao().getAllUsers()
                        }
                    },
                    onDismissSuccess = { adminSuccessMessage = null },
                    onLogout = { currentUser = null }
                )
            } else {
                currentUserId = currentUser!!.id
                refreshPhotos = { userId ->
                    photos = database.photoDao().getPhotosByUserId(userId)
                }
                showSuccessMessage = { message ->
                    successMessage = message
                }
                
                GalleryScreen(
                    user = currentUser!!,
                    photos = photos,
                    successMessage = successMessage,
                    onAddPhoto = {
                        imagePickerLauncher.launch("image/*")
                    },
                    onDeletePhoto = { photo ->
                        lifecycleScope.launch {
                            database.photoDao().deletePhoto(photo)
                            photos = database.photoDao().getPhotosByUserId(currentUser!!.id)
                        }
                    },
                    onDismissSuccess = { successMessage = null },
                    onLogout = { 
                        currentUser = null
                        currentUserId = null
                    }
                )
            }
        }
    }
}