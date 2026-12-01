package p695w5;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import p721x5.C20052b;
import p721x5.C20066p;
import p721x5.C20067q;
import p721x5.C20068r;
import p721x5.InterfaceC20069s;

/* JADX INFO: renamed from: w5.f */
/* JADX INFO: loaded from: classes.dex */
public class C19665f {

    /* JADX INFO: renamed from: a */
    public static final Uri f98280a = Uri.parse("*");

    /* JADX INFO: renamed from: b */
    public static final Uri f98281b = Uri.parse("");

    /* JADX INFO: renamed from: w5.f$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo57861a(WebView webView, C19663d c19663d, Uri uri, boolean z10, AbstractC19660a abstractC19660a);
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC19662c m94085a(WebView webView, String str, Set<String> set) {
        if (C20066p.f99580V.mo95162c()) {
            return m94090f(webView).m95180a(str, (String[]) set.toArray(new String[0]));
        }
        throw C20066p.m95172a();
    }

    /* JADX INFO: renamed from: b */
    public static void m94086b(WebView webView, String str, Set<String> set, a aVar) {
        if (!C20066p.f99579U.mo95162c()) {
            throw C20066p.m95172a();
        }
        m94090f(webView).m95181b(str, (String[]) set.toArray(new String[0]), aVar);
    }

    /* JADX INFO: renamed from: c */
    public static WebViewProviderBoundaryInterface m94087c(WebView webView) {
        return m94089e().createWebView(webView);
    }

    /* JADX INFO: renamed from: d */
    public static PackageInfo m94088d() {
        return C20052b.m95163a();
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC20069s m94089e() {
        return C20067q.m95177c();
    }

    /* JADX INFO: renamed from: f */
    public static C20068r m94090f(WebView webView) {
        return new C20068r(m94087c(webView));
    }

    /* JADX INFO: renamed from: g */
    public static String m94091g() {
        if (C20066p.f99582X.mo95162c()) {
            return m94089e().getStatics().getVariationsHeader();
        }
        throw C20066p.m95172a();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m94092h() {
        if (C20066p.f99576R.mo95162c()) {
            return m94089e().getStatics().isMultiProcessEnabled();
        }
        throw C20066p.m95172a();
    }

    /* JADX INFO: renamed from: i */
    public static void m94093i(WebView webView, String str) {
        if (!C20066p.f99579U.mo95162c()) {
            throw C20066p.m95172a();
        }
        m94090f(webView).m95182c(str);
    }

    /* JADX INFO: renamed from: j */
    public static void m94094j(WebView webView, boolean z10) {
        if (!C20066p.f99596f0.mo95162c()) {
            throw C20066p.m95172a();
        }
        m94090f(webView).m95183d(z10);
    }

    /* JADX INFO: renamed from: k */
    public static void m94095k(WebView webView, String str) {
        if (!C20066p.f99590c0.mo95162c()) {
            throw C20066p.m95172a();
        }
        m94090f(webView).m95184e(str);
    }
}
