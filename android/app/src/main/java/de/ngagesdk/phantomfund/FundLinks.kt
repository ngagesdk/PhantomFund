/*
 * The places where people can support the Phantom projects.
 *
 * SPDX-License-Identifier: MIT
 */
package de.ngagesdk.phantomfund

import androidx.annotation.DrawableRes

data class FundLink(
    val name: String,
    val handle: String,
    val url: String,
    /** null: use the heart icon. */
    @DrawableRes val icon: Int?,
)

val fundLinks = listOf(
    FundLink("GitHub Sponsors", "github.com/sponsors/mupfdev", "https://github.com/sponsors/mupfdev", null),
    FundLink("Buy Me a Coffee", "buymeacoffee.com/mupf.dev", "https://buymeacoffee.com/mupf.dev", R.drawable.ic_cup),
    FundLink("Ko-fi", "ko-fi.com/mupfdev", "https://ko-fi.com/mupfdev", R.drawable.ic_cup),
)
