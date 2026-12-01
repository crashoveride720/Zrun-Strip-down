package com.artillery.wechat.helper;

import com.artillery.wechat.helper.C2770b0;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;
import p767yp.C20930c;

/* JADX INFO: renamed from: com.artillery.wechat.helper.b0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2770b0 {

    /* JADX INFO: renamed from: b */
    public static final a f13153b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final InterfaceC20227i f13154c = C20228j.m95603a(new InterfaceC16556a() { // from class: i8.a
        @Override // no.InterfaceC16556a
        public final Object invoke() {
            return C2770b0.m12022d();
        }
    });

    /* JADX INFO: renamed from: a */
    public volatile boolean f13155a;

    /* JADX INFO: renamed from: com.artillery.wechat.helper.b0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f13156a = new b();

        /* JADX INFO: renamed from: b */
        public static final C2770b0 f13157b = new C2770b0(null);

        /* JADX INFO: renamed from: a */
        public final C2770b0 m12028a() {
            return f13157b;
        }
    }

    public /* synthetic */ C2770b0(C15509j c15509j) {
        this();
    }

    /* JADX INFO: renamed from: d */
    public static final C2770b0 m12022d() {
        return b.f13156a.m12028a();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m12023a(boolean z10, OkHttpClient okHttpClient) {
        okHttpClient.getClass();
        C20930c.m98098g(okHttpClient).m98101j(z10);
        this.f13155a = true;
    }

    /* JADX INFO: renamed from: b */
    public final OkHttpClient m12024b() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MINUTES;
        return builder.connectTimeout(5L, timeUnit).readTimeout(5L, timeUnit).writeTimeout(5L, timeUnit).callTimeout(5L, timeUnit).addInterceptor(new HttpLoggingInterceptor(HttpLoggingInterceptor.Logger.DEFAULT).setLevel(HttpLoggingInterceptor.Level.NONE)).build();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m12025c() {
        if (!this.f13155a) {
            m12021a(this, false, null, 3, null);
        }
    }

    /* JADX INFO: renamed from: com.artillery.wechat.helper.b0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C2770b0 m12026a() {
            return m12027b();
        }

        /* JADX INFO: renamed from: b */
        public final C2770b0 m12027b() {
            return (C2770b0) C2770b0.f13154c.getValue();
        }

        public a() {
        }
    }

    public C2770b0() {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m12021a(C2770b0 c2770b0, boolean z10, OkHttpClient okHttpClient, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            okHttpClient = c2770b0.m12024b();
        }
        c2770b0.m12023a(z10, okHttpClient);
    }
}
