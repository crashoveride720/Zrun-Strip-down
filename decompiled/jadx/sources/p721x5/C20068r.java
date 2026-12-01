package p721x5;

import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p667up.C19142a;
import p695w5.C19665f;

/* JADX INFO: renamed from: x5.r */
/* JADX INFO: loaded from: classes.dex */
public class C20068r {

    /* JADX INFO: renamed from: a */
    public final WebViewProviderBoundaryInterface f99622a;

    public C20068r(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f99622a = webViewProviderBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public C20061k m95180a(String str, String[] strArr) {
        return C20061k.m95169a(this.f99622a.addDocumentStartJavaScript(str, strArr));
    }

    /* JADX INFO: renamed from: b */
    public void m95181b(String str, String[] strArr, C19665f.a aVar) {
        this.f99622a.addWebMessageListener(str, strArr, C19142a.m92622c(new C20064n(aVar)));
    }

    /* JADX INFO: renamed from: c */
    public void m95182c(String str) {
        this.f99622a.removeWebMessageListener(str);
    }

    /* JADX INFO: renamed from: d */
    public void m95183d(boolean z10) {
        this.f99622a.setAudioMuted(z10);
    }

    /* JADX INFO: renamed from: e */
    public void m95184e(String str) {
        this.f99622a.setProfile(str);
    }
}
