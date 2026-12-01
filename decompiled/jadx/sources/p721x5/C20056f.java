package p721x5;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* JADX INFO: renamed from: x5.f */
/* JADX INFO: loaded from: classes.dex */
public class C20056f implements InterfaceC20069s {

    /* JADX INFO: renamed from: a */
    public static final String[] f99546a = new String[0];

    @Override // p721x5.InterfaceC20069s
    /* JADX INFO: renamed from: a */
    public String[] mo95166a() {
        return f99546a;
    }

    @Override // p721x5.InterfaceC20069s
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p721x5.InterfaceC20069s
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p721x5.InterfaceC20069s
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
