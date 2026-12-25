package com.nononsenseapps.feeder.ui.compose.settings

import com.nononsenseapps.feeder.archmodel.OpenAISettings
import com.nononsenseapps.feeder.openai.canUseAsTranslationApi
import com.nononsenseapps.feeder.openai.isDeepL
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AIProviderPresetTest {
    @Test
    fun deepLPresetEnablesProtocolForCustomEndpoints() {
        val settings =
            AIProviderPreset.DEEPL
                .toSettings(OpenAISettings())
                .copy(
                    baseUrl = "https://translate-api.proton.me",
                    key = "proton-key",
                )

        assertTrue(settings.useDeepLProtocol)
        assertTrue(settings.isDeepL)
        assertTrue(settings.canUseAsTranslationApi)
    }

    @Test
    fun openAiPresetDisablesDeepLProtocol() {
        val settings =
            AIProviderPreset.OPENAI_COMPATIBLE.toSettings(
                OpenAISettings(
                    baseUrl = "https://translate-api.proton.me",
                    useDeepLProtocol = true,
                    key = "key",
                ),
            )

        assertFalse(settings.useDeepLProtocol)
        assertFalse(settings.isDeepL)
    }

    @Test
    fun customUrlAloneDoesNotEnableDeepLProtocol() {
        val settings =
            OpenAISettings(
                baseUrl = "https://translate-api.proton.me",
                key = "key",
            )

        assertFalse(settings.isDeepL)
    }
}
