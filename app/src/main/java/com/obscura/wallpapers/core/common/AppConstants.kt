package com.obscura.wallpapers.core.common

import com.obscura.wallpapers.BuildConfig

object AppConstants {
    private val baseUrl = BuildConfig.LEGAL_BASE_URL.trimEnd('/')

    val PRIVACY_POLICY_URL = "$baseUrl/obscura/h5/PrivacyPolicy.html"
    val TERMS_OF_SERVICE_URL = "$baseUrl/obscura/h5/UseOfTerms.html"
    val USER_AGREEMENT_URL = "$baseUrl/obscura/h5/Useragreement.html"

    val CHILD_PROTECTION_URL = "$baseUrl/obscura/h5/ChildProtectionAgreement.html"
}
