package com.una.authdemo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions

class ProfileActivity : AppCompatActivity() {
    private lateinit var client: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).build()
        client = GoogleSignIn.getClient(this, gso)

        val account = GoogleSignIn.getLastSignedInAccount(this)
        if (account == null) {
            backToLogin()
            return
        }

        // Header info
        findViewById<TextView>(R.id.tvGreeting).text = "¡Hola, ${account.displayName}!"
        findViewById<TextView>(R.id.tvEmailHeader).text = account.email

        // Card info
        findViewById<TextView>(R.id.tvFullName).text = "Nombre completo: ${account.displayName}"
        findViewById<TextView>(R.id.tvEmail).text = "Correo: ${account.email}"
        findViewById<TextView>(R.id.tvId).text = "ID Google: ${account.id?.take(15)}..."

        Glide.with(this)
            .load(account.photoUrl)
            .placeholder(R.drawable.ic_person)
            .circleCrop()
            .into(findViewById(R.id.ivAvatar))

        // Logout actions
        val logoutListener = View.OnClickListener {
            client.signOut().addOnCompleteListener {
                backToLogin()
            }
        }

        findViewById<View>(R.id.ivHeaderLogout).setOnClickListener(logoutListener)
        findViewById<View>(R.id.btnLogoutContainer).setOnClickListener(logoutListener)
    }

    private fun backToLogin() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
