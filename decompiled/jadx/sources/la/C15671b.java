package la;

import java.util.List;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import p366ha.C14199b;

/* JADX INFO: renamed from: la.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C15671b {
    /* JADX INFO: renamed from: a */
    public static final OkHttpClient m80377a(OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        List<Interceptor> listInterceptors = okHttpClient.interceptors();
        C14199b c14199b = C14199b.f78328a;
        return !listInterceptors.contains(c14199b) ? okHttpClient.newBuilder().addInterceptor(c14199b).build() : okHttpClient;
    }
}
