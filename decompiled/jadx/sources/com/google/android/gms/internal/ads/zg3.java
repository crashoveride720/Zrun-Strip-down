package com.google.android.gms.internal.ads;

import android.webkit.WebView;
import p695w5.C19666g;

/* JADX INFO: loaded from: classes4.dex */
public final class zg3 {
    /* JADX INFO: renamed from: a */
    public static boolean m58698a(WebView webView) {
        try {
            if (!C19666g.m94096a("WEB_MESSAGE_LISTENER") || !vg3.m56966a(qh3.m54701a().m54702b()).m56967b()) {
                return false;
            }
            yg3.m58216b(webView);
            return true;
        } catch (Exception e10) {
            pi3.m54286a("Error during initialization of AttestationMessageListener", e10);
            return false;
        } catch (NoClassDefFoundError unused) {
            vf3.f58454a.getClass();
            return false;
        }
    }
}
