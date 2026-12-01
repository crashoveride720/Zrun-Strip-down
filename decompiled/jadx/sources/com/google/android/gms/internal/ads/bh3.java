package com.google.android.gms.internal.ads;

import android.content.Context;
import com.amazon.privacypass.PrivacyPass;
import com.amazon.privacypass.VerificationContext;
import com.amazon.privacypass.callback.AttestAPICallback;
import com.baidu.navisdk.p159ui.widget.BNWebViewClient;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class bh3 implements ug3 {

    /* JADX INFO: renamed from: a */
    public final Context f44473a;

    /* JADX INFO: renamed from: b */
    public final ch3 f44474b;

    public bh3(Context context) {
        this.f44473a = context;
        this.f44474b = ch3.m47779a(context);
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m46989b(String str) {
        try {
            new URL(str);
            return str.startsWith(BNWebViewClient.URL_HTTPS_PREFIX) || str.startsWith(BNWebViewClient.URL_HTTP_PREFIX);
        } catch (MalformedURLException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.ug3
    /* JADX INFO: renamed from: a */
    public final void mo46990a(sg3 sg3Var) {
        if (!this.f44474b.m47781c()) {
            vf3.f58454a.getClass();
            return;
        }
        if (sg3Var.m55662a() == null) {
            vf3.f58454a.getClass();
            return;
        }
        String str = (String) sg3Var.m55662a().get("verifierurl");
        String str2 = (String) sg3Var.m55662a().get("version");
        if (str2 == null || str2.trim().isEmpty()) {
            str2 = "1.0";
        }
        if (str == null || str.trim().isEmpty()) {
            vf3.f58454a.getClass();
            return;
        }
        if (!m46989b(str)) {
            vf3.f58454a.getClass();
            return;
        }
        vf3.f58454a.getClass();
        try {
            PrivacyPass.getInstance(this.f44473a).attest(new VerificationContext(Collections.singletonList(str)), (AttestAPICallback) null, str2);
        } catch (IllegalArgumentException e10) {
            pi3.m54286a("Attestation failed: Invalid input parameters", e10);
        } catch (Exception e11) {
            pi3.m54286a("Attestation failed: unexpected error", e11);
        }
    }

    @Override // com.google.android.gms.internal.ads.ug3
    /* JADX INFO: renamed from: j */
    public final List mo46991j() {
        return Collections.singletonList("1.0");
    }

    @Override // com.google.android.gms.internal.ads.ug3
    /* JADX INFO: renamed from: k */
    public final String mo46992k() {
        return "FireTVFOSDAT";
    }

    @Override // com.google.android.gms.internal.ads.ug3
    /* JADX INFO: renamed from: p */
    public final ah3 mo46993p() {
        return ah3.NATIVE;
    }
}
