package dev.thebjoredcraft.wumpook.test.remote

import dev.thebjoredcraft.wumpook.api.DiscordClient


suspend fun main() {
    val webhook = DiscordClient(
        "https://discord.com/api/webhooks/WEBHOOK_ID/WEBHOOK_TOKEN"
    )

    webhook.sendComponents {
        container(accentColor = 0xED4245) {
            section {
                textDisplay("## Titel")
                thumbnail("https://example.com/head.png")
            }
            separator()
            actionRow {
                linkButton("https://example.com", label = "Öffnen")
            }
        }
    }
}