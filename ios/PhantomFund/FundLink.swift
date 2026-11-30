//
// The places where people can support the Phantom projects.
//
// SPDX-License-Identifier: MIT
//

import Foundation

struct FundLink: Identifiable {
    let name: String
    let handle: String
    let url: URL
    let symbol: String

    var id: String { name }

    static let all: [FundLink] = [
        FundLink(name: "GitHub Sponsors", handle: "github.com/sponsors/mupfdev",
                 url: URL(string: "https://github.com/sponsors/mupfdev")!, symbol: "heart.fill"),
        FundLink(name: "Buy Me a Coffee", handle: "buymeacoffee.com/mupf.dev",
                 url: URL(string: "https://buymeacoffee.com/mupf.dev")!, symbol: "cup.and.saucer.fill"),
        FundLink(name: "Ko-fi", handle: "ko-fi.com/mupfdev",
                 url: URL(string: "https://ko-fi.com/mupfdev")!, symbol: "cup.and.saucer.fill"),
    ]
}
