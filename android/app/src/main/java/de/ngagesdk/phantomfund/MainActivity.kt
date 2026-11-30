/*
 * PhantomFund: says thank you to everyone supporting PhantomLink and
 * PhantomKingdom, and links to the places where they can help.
 *
 * SPDX-License-Identifier: MIT
 */
package de.ngagesdk.phantomfund

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import de.ngagesdk.phantomfund.ui.PhantomTheme
import de.ngagesdk.phantomfund.ui.ThankYouScreen

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PhantomTheme(isSystemInDarkTheme()) {
                Scaffold(containerColor = MaterialTheme.colorScheme.background) { padding ->
                    ThankYouScreen(onOpen = ::open, contentPadding = padding)
                }
            }
        }
    }

    private fun open(link: FundLink) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link.url)).addCategory(Intent.CATEGORY_BROWSABLE))
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, "No browser found. Visit ${link.handle}", Toast.LENGTH_LONG).show()
        }
    }
}
