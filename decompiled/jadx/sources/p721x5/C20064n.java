package p721x5;

import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
import p667up.C19142a;
import p695w5.C19663d;
import p695w5.C19665f;

/* JADX INFO: renamed from: x5.n */
/* JADX INFO: loaded from: classes.dex */
public class C20064n implements WebMessageListenerBoundaryInterface {

    /* JADX INFO: renamed from: a */
    public final C19665f.a f99557a;

    public C20064n(C19665f.a aVar) {
        this.f99557a = aVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z10, InvocationHandler invocationHandler2) {
        C19663d c19663dM95171b = C20063m.m95171b((WebMessageBoundaryInterface) C19142a.m92620a(WebMessageBoundaryInterface.class, invocationHandler));
        if (c19663dM95171b != null) {
            this.f99557a.mo57861a(webView, c19663dM95171b, uri, z10, C20058h.m95168b(invocationHandler2));
        }
    }
}
