package la;

import ca.C2159b;
import ga.InterfaceC13928a;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import p366ha.C14199b;

/* JADX INFO: renamed from: la.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C15670a {
    /* JADX INFO: renamed from: a */
    public static final OkHttpClient.Builder m80373a(OkHttpClient.Builder builder, InterfaceC13928a interfaceC13928a) {
        builder.getClass();
        interfaceC13928a.getClass();
        C2159b.f9801a.m9176m(interfaceC13928a);
        return builder;
    }

    /* JADX INFO: renamed from: b */
    public static final OkHttpClient.Builder m80374b(OkHttpClient.Builder builder, boolean z10, String str) {
        builder.getClass();
        str.getClass();
        C2159b c2159b = C2159b.f9801a;
        c2159b.m9177n(z10);
        c2159b.m9179p(str);
        return builder;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ OkHttpClient.Builder m80375c(OkHttpClient.Builder builder, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = C2159b.f9801a.m9173j();
        }
        return m80374b(builder, z10, str);
    }

    /* JADX INFO: renamed from: d */
    public static final OkHttpClient.Builder m80376d(OkHttpClient.Builder builder) {
        builder.getClass();
        List<Interceptor> listInterceptors = builder.interceptors();
        C14199b c14199b = C14199b.f78328a;
        if (!listInterceptors.contains(c14199b)) {
            builder.addInterceptor(c14199b);
        }
        return builder;
    }
}
