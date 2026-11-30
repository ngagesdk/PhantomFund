//
// The only screen: a thank-you message and the support links.
//
// SPDX-License-Identifier: MIT
//

import SwiftUI

let thankYouText = "To everyone supporting the Phantom projects: you make it possible to keep developing and maintaining PhantomLink and its sister project, PhantomKingdom. Your support funds their development and keeps them running."

struct ContentView: View {
    var body: some View {
        GeometryReader { geo in
            ScrollView {
                VStack(spacing: 0) {
                    Image("Ghost")
                        .resizable()
                        .scaledToFit()
                        .frame(width: 112, height: 112)
                        .accessibilityHidden(true)
                        .padding(.top, 16)
                    Wordmark()
                        .padding(.top, 8)
                    ThankYouCard()
                        .padding(.top, 20)

                    SectionTitle(text: "Support the projects")
                    PlainCard {
                        ForEach(Array(FundLink.all.enumerated()), id: \.element.id) { index, link in
                            if index > 0 {
                                Rectangle()
                                    .fill(Palette.outlineVariant)
                                    .frame(height: 1)
                                    .padding(.horizontal, 18)
                            }
                            FundRow(link: link)
                        }
                    }

                    Text("Every contribution, big or small, keeps the phantoms alive.")
                        .font(.footnote)
                        .foregroundStyle(Palette.onSurfaceVariant)
                        .multilineTextAlignment(.center)
                        .padding(.top, 20)
                }
                .padding(.horizontal, 20)
                .padding(.bottom, 24)
                .frame(maxWidth: 560) // keep a phone-sized column on iPad
                .frame(maxWidth: .infinity)
                .frame(minHeight: geo.size.height) // centred vertically on tall screens
            }
        }
        .background(Palette.background.ignoresSafeArea())
        .tint(Palette.primary)
    }
}

/// "PhantomFund" set like the PhantomLink logo: heavy italic, second word in purple.
private struct Wordmark: View {
    var body: some View {
        HStack(spacing: 0) {
            Text("Phantom").foregroundStyle(Palette.onSurface)
            Text("Fund").foregroundStyle(Palette.primary)
        }
        .font(.system(size: 34, weight: .black))
        .italic()
        .accessibilityElement(children: .ignore)
        .accessibilityLabel("PhantomFund")
        .accessibilityAddTraits(.isHeader)
    }
}

private struct ThankYouCard: View {
    var body: some View {
        VStack(alignment: .leading, spacing: 8) {
            HStack(spacing: 10) {
                Image(systemName: "heart.fill")
                    .foregroundStyle(Palette.primary)
                    .accessibilityHidden(true)
                Text("Thank you!")
                    .font(.title2.weight(.semibold))
                    .accessibilityAddTraits(.isHeader)
            }
            Text(thankYouText)
                .font(.body)
                .fixedSize(horizontal: false, vertical: true)
        }
        .foregroundStyle(Palette.onPrimaryContainer)
        .frame(maxWidth: .infinity, alignment: .leading)
        .padding(22)
        .background(Palette.primaryContainer, in: RoundedRectangle(cornerRadius: 24, style: .continuous))
    }
}

private struct SectionTitle: View {
    let text: String

    var body: some View {
        Text(text)
            .font(.subheadline.weight(.semibold))
            .foregroundStyle(Palette.onSurfaceVariant)
            .frame(maxWidth: .infinity, alignment: .leading)
            .padding(.horizontal, 4)
            .padding(.top, 20)
            .padding(.bottom, 8)
            .accessibilityAddTraits(.isHeader)
    }
}

private struct PlainCard<Content: View>: View {
    @ViewBuilder var content: Content

    var body: some View {
        let shape = RoundedRectangle(cornerRadius: 24, style: .continuous)
        VStack(spacing: 0) { content }
            .padding(.vertical, 6)
            .background(Palette.surfaceContainerLow)
            .clipShape(shape)
            .overlay(shape.strokeBorder(Palette.outlineVariant, lineWidth: 1))
    }
}

private struct FundRow: View {
    let link: FundLink
    @Environment(\.openURL) private var openURL

    var body: some View {
        Button {
            openURL(link.url)
        } label: {
            HStack(spacing: 14) {
                Image(systemName: link.symbol)
                    .font(.system(size: 18, weight: .semibold))
                    .foregroundStyle(Palette.onSecondaryContainer)
                    .frame(width: 44, height: 44)
                    .background(Palette.secondaryContainer, in: Circle())
                    .accessibilityHidden(true)
                VStack(alignment: .leading, spacing: 2) {
                    Text(link.name)
                        .font(.headline)
                        .foregroundStyle(Palette.onSurface)
                    Text(link.handle)
                        .font(.footnote)
                        .foregroundStyle(Palette.onSurfaceVariant)
                }
                Spacer(minLength: 8)
                Image(systemName: "chevron.right")
                    .font(.system(size: 14, weight: .semibold))
                    .foregroundStyle(Palette.onSurfaceVariant)
                    .accessibilityHidden(true)
            }
            .padding(.horizontal, 18)
            .padding(.vertical, 12)
            .contentShape(Rectangle())
        }
        .buttonStyle(RowButtonStyle())
        .accessibilityLabel(link.name)
        .accessibilityHint("Opens \(link.handle)")
    }
}

/// Highlights the whole row while pressed, like the ripple on Android.
private struct RowButtonStyle: ButtonStyle {
    func makeBody(configuration: Configuration) -> some View {
        configuration.label
            .background(configuration.isPressed ? Palette.surfaceContainerHigh : Color.clear)
    }
}

#Preview {
    ContentView()
}
