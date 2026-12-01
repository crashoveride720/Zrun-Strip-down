package p781zd;

import ae.C0195o;
import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.WebResourceResponse;
import java.io.InputStream;
import java.util.Map;
import p657ud.C19070s;

/* JADX INFO: renamed from: zd.e2 */
/* JADX INFO: loaded from: classes3.dex */
public class C21152e2 extends C21184m2 {
    public C21152e2() {
        super(null);
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: a */
    public final CookieManager mo98860a(Context context) {
        C19070s.m92441g();
        if (C21148d2.m98828i()) {
            return null;
        }
        try {
            return CookieManager.getInstance();
        } catch (Throwable th2) {
            int i10 = C21183m1.f102850b;
            C0195o.m905d("Failed to obtain CookieManager.", th2);
            C19070s.m92446l().m57512m(th2, "ApiLevelUtil.getCookieManager");
            return null;
        }
    }

    @Override // p781zd.C21184m2
    /* JADX INFO: renamed from: c */
    public final WebResourceResponse mo98861c(String str, String str2, int i10, String str3, Map map, InputStream inputStream) {
        return new WebResourceResponse(str, str2, i10, str3, map, inputStream);
    }
}
