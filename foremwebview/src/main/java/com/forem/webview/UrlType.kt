package com.forem.webview

/** Enum corresponding to different types of url possible w.r.t. host url. */
enum class UrlType {
    /** Links which are part of a particular forem. */
    HOST_LINK,

    /** Links which need to be overridden to load in same webView. */
    OVERRIDE_LINK,

    /** Links which need to be opened in oauthWebView with a different user agent. */
    OAUTH_LINK,

    /** Links which need to be opened via email intent. */
    EMAIL_LINK,

    /** Links which are opened externally via third-party apps. */
    THIRD_PARTY_LINK
}
