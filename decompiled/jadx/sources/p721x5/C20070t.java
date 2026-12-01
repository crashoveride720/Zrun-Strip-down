package p721x5;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import p667up.C19142a;

/* JADX INFO: renamed from: x5.t */
/* JADX INFO: loaded from: classes.dex */
public class C20070t implements InterfaceC20069s {

    /* JADX INFO: renamed from: a */
    public final WebViewProviderFactoryBoundaryInterface f99623a;

    public C20070t(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f99623a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // p721x5.InterfaceC20069s
    /* JADX INFO: renamed from: a */
    public String[] mo95166a() {
        return this.f99623a.getSupportedFeatures();
    }

    @Override // p721x5.InterfaceC20069s
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) C19142a.m92620a(WebViewProviderBoundaryInterface.class, this.f99623a.createWebView(webView));
    }

    @Override // p721x5.InterfaceC20069s
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) C19142a.m92620a(ProfileStoreBoundaryInterface.class, this.f99623a.getProfileStore());
    }

    @Override // p721x5.InterfaceC20069s
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) C19142a.m92620a(StaticsBoundaryInterface.class, this.f99623a.getStatics());
    }
}
