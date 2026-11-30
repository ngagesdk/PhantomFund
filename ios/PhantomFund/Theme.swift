//
// Colours taken from the PhantomLink logo: purple, lime, black and white.
// Same palette as the PhantomLink Android app.
//
// SPDX-License-Identifier: MIT
//

import SwiftUI
import UIKit

enum Palette {
    static let primary = Color(light: 0x8A12D6, dark: 0xD7A6FF)
    static let primaryContainer = Color(light: 0xF1E3FF, dark: 0x5A1194)
    static let onPrimaryContainer = Color(light: 0x2E0050, dark: 0xF1E3FF)
    static let secondaryContainer = Color(light: 0xE8FBB4, dark: 0x3A4F00)
    static let onSecondaryContainer = Color(light: 0x162100, dark: 0xE8FBB4)
    static let background = Color(light: 0xFAF8FD, dark: 0x131016)
    static let onSurface = Color(light: 0x1C1A1F, dark: 0xECE6F0)
    static let onSurfaceVariant = Color(light: 0x5D5866, dark: 0xCBC3D3)
    static let surfaceContainerLow = Color(light: 0xFFFFFF, dark: 0x1C1820)
    static let surfaceContainerHigh = Color(light: 0xEFEAF4, dark: 0x2B2630)
    static let outlineVariant = Color(light: 0xE2DCE8, dark: 0x3A3540)
}

extension Color {
    /// A colour that follows the system light/dark appearance.
    init(light: UInt32, dark: UInt32) {
        self.init(uiColor: UIColor { traits in
            UIColor(rgb: traits.userInterfaceStyle == .dark ? dark : light)
        })
    }
}

private extension UIColor {
    convenience init(rgb: UInt32) {
        self.init(red: CGFloat((rgb >> 16) & 0xFF) / 255,
                  green: CGFloat((rgb >> 8) & 0xFF) / 255,
                  blue: CGFloat(rgb & 0xFF) / 255,
                  alpha: 1)
    }
}
