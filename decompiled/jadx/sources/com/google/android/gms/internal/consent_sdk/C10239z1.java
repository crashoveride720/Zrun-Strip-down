package com.google.android.gms.internal.consent_sdk;

import android.webkit.WebView;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.z1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C10239z1 {

    /* JADX INFO: renamed from: a */
    public static Boolean f62197a;

    /* JADX INFO: renamed from: a */
    public static void m59489a(WebView webView, String str) {
        boolean zBooleanValue;
        synchronized (C10239z1.class) {
            if (f62197a == null) {
                try {
                    webView.evaluateJavascript("(function(){})()", null);
                    f62197a = Boolean.TRUE;
                } catch (IllegalStateException unused) {
                    f62197a = Boolean.FALSE;
                }
                zBooleanValue = f62197a.booleanValue();
            } else {
                zBooleanValue = f62197a.booleanValue();
            }
            throw th;
        }
        if (zBooleanValue) {
            webView.evaluateJavascript(str, null);
        } else {
            webView.loadUrl("javascript:".concat(str));
        }
    }
}
