/*
 * The only screen: a thank-you message and the support links.
 *
 * SPDX-License-Identifier: MIT
 */
package de.ngagesdk.phantomfund.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import de.ngagesdk.phantomfund.FundLink
import de.ngagesdk.phantomfund.R
import de.ngagesdk.phantomfund.fundLinks

@Composable
fun ThankYouScreen(onOpen: (FundLink) -> Unit, contentPadding: PaddingValues) {
    BoxWithConstraints(Modifier.fillMaxSize().padding(contentPadding)) {
        val screenHeight = maxHeight
        Column(
            Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Phone-sized column, centred vertically on tall screens (tablets).
            Column(
                Modifier.heightIn(min = screenHeight).widthIn(max = 560.dp).fillMaxWidth()
                    .padding(horizontal = 20.dp).padding(bottom = 24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Spacer(Modifier.height(16.dp))
                Image(painterResource(R.drawable.ghost), contentDescription = null, modifier = Modifier.size(112.dp))
                Spacer(Modifier.height(8.dp))
                Wordmark()
                Spacer(Modifier.height(20.dp))
                ThankYouCard()

                SectionTitle("Support the projects")
                PlainCard {
                    fundLinks.forEachIndexed { i, link ->
                        if (i > 0) {
                            HorizontalDivider(Modifier.padding(horizontal = 18.dp), color = MaterialTheme.colorScheme.outlineVariant)
                        }
                        FundRow(link) { onOpen(link) }
                    }
                }

                Spacer(Modifier.height(20.dp))
                Text(
                    "Every contribution, big or small, keeps the phantoms alive.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

/** "PhantomFund" set like the PhantomLink logo: heavy italic, second word in purple. */
@Composable
private fun Wordmark() {
    val purple = MaterialTheme.colorScheme.primary
    Text(
        buildAnnotatedString {
            append("Phantom")
            withStyle(SpanStyle(color = purple)) { append("Fund") }
        },
        fontSize = 34.sp,
        fontWeight = FontWeight.Black,
        fontStyle = FontStyle.Italic,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.semantics { heading(); contentDescription = "PhantomFund" },
    )
}

@Composable
private fun ThankYouCard() {
    Card(
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.Favorite, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(10.dp))
                Text(
                    "Thank you!",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Text(
                THANK_YOU,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}

const val THANK_YOU =
    "To everyone supporting the Phantom projects: you make it possible to keep developing and " +
        "maintaining PhantomLink and its sister project, PhantomKingdom. Your support funds their " +
        "development and keeps them running."

@Composable
private fun FundRow(link: FundLink, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth()
            .clickable(role = Role.Button, onClickLabel = "Open ${link.name}", onClick = onClick)
            .padding(horizontal = 18.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            Modifier.size(44.dp).background(MaterialTheme.colorScheme.secondaryContainer, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            val tint = MaterialTheme.colorScheme.onSecondaryContainer
            if (link.icon != null) {
                Icon(painterResource(link.icon), contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
            } else {
                Icon(Icons.Filled.Favorite, contentDescription = null, tint = tint, modifier = Modifier.size(22.dp))
            }
        }
        Spacer(Modifier.width(14.dp))
        Column(Modifier.weight(1f)) {
            Text(link.name, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Text(link.handle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(
            Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ThankYouPreview() {
    PhantomTheme(dark = false) {
        Box(Modifier.background(MaterialTheme.colorScheme.background)) {
            ThankYouScreen(onOpen = {}, contentPadding = PaddingValues())
        }
    }
}
