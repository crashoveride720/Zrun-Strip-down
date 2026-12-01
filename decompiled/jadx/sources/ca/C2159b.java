package ca;

import android.annotation.SuppressLint;
import android.content.Context;
import ga.InterfaceC13928a;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.C15526s;
import la.C15670a;
import la.C15671b;
import no.InterfaceC16567l;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpUtils;
import okhttp3.internal.cache.DiskLruCache;
import p303ea.C13323b;
import p366ha.InterfaceC14200c;
import p391ia.InterfaceC14576a;
import p391ia.InterfaceC14577b;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ca.b */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"StaticFieldLeak"})
public final class C2159b {

    /* JADX INFO: renamed from: b */
    public static Context f9802b;

    /* JADX INFO: renamed from: e */
    public static C13323b f9805e;

    /* JADX INFO: renamed from: a */
    public static final C2159b f9801a = new C2159b();

    /* JADX INFO: renamed from: c */
    public static String f9803c = "";

    /* JADX INFO: renamed from: d */
    public static OkHttpClient f9804d = C15670a.m80376d(new OkHttpClient.Builder()).build();

    /* JADX INFO: renamed from: f */
    public static boolean f9806f = true;

    /* JADX INFO: renamed from: g */
    public static String f9807g = "NET_LOG";

    /* JADX INFO: renamed from: h */
    public static ConcurrentLinkedQueue<WeakReference<Call>> f9808h = new ConcurrentLinkedQueue<>();

    /* JADX INFO: renamed from: i */
    public static InterfaceC13928a f9809i = InterfaceC13928a.f77238a;

    /* JADX INFO: renamed from: j */
    public static InterfaceC14577b f9810j = InterfaceC14577b.f79780a;

    /* JADX INFO: renamed from: k */
    public static InterfaceC14576a f9811k = InterfaceC14576a.f79778a;

    /* JADX INFO: renamed from: a */
    public final Context m9164a() {
        Context context = f9802b;
        if (context != null) {
            return context;
        }
        C15526s.m79949m("app");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC13928a m9165b() {
        return f9809i;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m9166c() {
        return f9806f;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC14577b m9167d() {
        return f9810j;
    }

    /* JADX INFO: renamed from: e */
    public final C13323b m9168e() {
        return f9805e;
    }

    /* JADX INFO: renamed from: f */
    public final String m9169f() {
        return f9803c;
    }

    /* JADX INFO: renamed from: g */
    public final OkHttpClient m9170g() {
        return f9804d;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC14200c m9171h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final ConcurrentLinkedQueue<WeakReference<Call>> m9172i() {
        return f9808h;
    }

    /* JADX INFO: renamed from: j */
    public final String m9173j() {
        return f9807g;
    }

    /* JADX INFO: renamed from: k */
    public final void m9174k(String str, Context context, InterfaceC16567l<? super OkHttpClient.Builder, C20221e0> interfaceC16567l) {
        str.getClass();
        interfaceC16567l.getClass();
        f9803c = str;
        if (context != null) {
            f9801a.m9175l(context);
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        interfaceC16567l.invoke(builder);
        m9178o(C15670a.m80376d(builder).build());
    }

    /* JADX INFO: renamed from: l */
    public final void m9175l(Context context) {
        context.getClass();
        f9802b = context;
    }

    /* JADX INFO: renamed from: m */
    public final void m9176m(InterfaceC13928a interfaceC13928a) {
        interfaceC13928a.getClass();
        f9809i = interfaceC13928a;
    }

    /* JADX INFO: renamed from: n */
    public final void m9177n(boolean z10) {
        f9806f = z10;
    }

    /* JADX INFO: renamed from: o */
    public final void m9178o(OkHttpClient okHttpClient) {
        C13323b c13323b;
        okHttpClient.getClass();
        OkHttpClient okHttpClientM80377a = C15671b.m80377a(okHttpClient);
        f9804d = okHttpClientM80377a;
        Cache cache = okHttpClientM80377a.cache();
        if (cache != null) {
            DiskLruCache diskLruCache = OkHttpUtils.diskLruCache(cache);
            diskLruCache.getClass();
            c13323b = new C13323b(diskLruCache);
        } else {
            c13323b = null;
        }
        f9805e = c13323b;
    }

    /* JADX INFO: renamed from: p */
    public final void m9179p(String str) {
        str.getClass();
        f9807g = str;
    }
}
