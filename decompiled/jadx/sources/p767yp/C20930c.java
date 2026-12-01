package p767yp;

import aq.C1333c;
import aq.EnumC1331a;
import aq.InterfaceC1334d;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import okhttp3.OkHttpClient;
import p036bq.InterfaceC2062a;
import p268cq.C12907a;
import p379hq.AbstractC14426j;
import p444kq.C15579m;
import p490n6.C16412h0;

/* JADX INFO: renamed from: yp.c */
/* JADX INFO: loaded from: classes6.dex */
public class C20930c {

    /* JADX INFO: renamed from: f */
    public static final C20930c f102145f = new C20930c();

    /* JADX INFO: renamed from: a */
    public OkHttpClient f102146a;

    /* JADX INFO: renamed from: d */
    public InterfaceC1334d f102149d;

    /* JADX INFO: renamed from: b */
    public InterfaceC2062a f102147b = C12907a.m69745b();

    /* JADX INFO: renamed from: c */
    public List<String> f102148c = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: e */
    public C1333c f102150e = new C1333c(EnumC1331a.ONLY_NETWORK);

    /* JADX INFO: renamed from: a */
    public static InterfaceC1334d m98092a() {
        InterfaceC1334d interfaceC1334d = f102145f.f102149d;
        if (interfaceC1334d != null) {
            return interfaceC1334d;
        }
        C16412h0.m82600a("Call 'setCache(File,long)' method to set the cache directory and size before using the cache");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C1333c m98093b() {
        return new C1333c(f102145f.f102150e);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC2062a m98094c() {
        return f102145f.f102147b;
    }

    /* JADX INFO: renamed from: d */
    public static OkHttpClient m98095d() {
        return new OkHttpClient.Builder().build();
    }

    /* JADX INFO: renamed from: e */
    public static List<String> m98096e() {
        return f102145f.f102148c;
    }

    /* JADX INFO: renamed from: f */
    public static OkHttpClient m98097f() {
        C20930c c20930c = f102145f;
        if (c20930c.f102146a == null) {
            m98098g(m98095d());
        }
        return c20930c.f102146a;
    }

    /* JADX INFO: renamed from: g */
    public static C20930c m98098g(OkHttpClient okHttpClient) {
        C20930c c20930c = f102145f;
        c20930c.f102146a = okHttpClient;
        return c20930c;
    }

    /* JADX INFO: renamed from: h */
    public static void m98099h(AbstractC14426j<?> abstractC14426j) {
        if (abstractC14426j.mo75326b()) {
            f102145f.getClass();
        }
    }

    /* JADX INFO: renamed from: i */
    public static String m98100i(String str) throws IOException {
        f102145f.getClass();
        return str;
    }

    /* JADX INFO: renamed from: j */
    public C20930c m98101j(boolean z10) {
        return m98102k(z10, false, -1);
    }

    /* JADX INFO: renamed from: k */
    public C20930c m98102k(boolean z10, boolean z11, int i10) {
        C15579m.m80065s(z10, z11, i10);
        return this;
    }
}
