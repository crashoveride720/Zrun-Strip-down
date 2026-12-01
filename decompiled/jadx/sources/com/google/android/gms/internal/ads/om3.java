package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public final class om3 extends gm3 {

    /* JADX INFO: renamed from: a */
    public z64<Integer> f53970a;

    /* JADX INFO: renamed from: b */
    public z64<Integer> f53971b;

    /* JADX INFO: renamed from: c */
    public im3 f53972c;

    /* JADX INFO: renamed from: d */
    public HttpURLConnection f53973d;

    public om3(z64<Integer> z64Var, z64<Integer> z64Var2, im3 im3Var) {
        this.f53970a = z64Var;
        this.f53971b = z64Var2;
        this.f53972c = im3Var;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Integer m53939j() {
        return -1;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Integer m53940k() {
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public static void m53941m(HttpURLConnection httpURLConnection) {
        hm3.m50391b();
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m53941m(this.f53973d);
    }

    /* JADX INFO: renamed from: l */
    public HttpURLConnection m53942l(im3 im3Var, final int i10, final int i11) throws IOException {
        this.f53970a = new z64() { // from class: com.google.android.gms.internal.ads.km3
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return Integer.valueOf(i10);
            }
        };
        this.f53971b = new z64() { // from class: com.google.android.gms.internal.ads.lm3
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return Integer.valueOf(i11);
            }
        };
        this.f53972c = im3Var;
        return m53943n();
    }

    /* JADX INFO: renamed from: n */
    public HttpURLConnection m53943n() throws IOException {
        hm3.m50390a(((Integer) this.f53970a.mo46013k()).intValue(), ((Integer) this.f53971b.mo46013k()).intValue());
        im3 im3Var = this.f53972c;
        im3Var.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) im3Var.mo50761k();
        this.f53973d = httpURLConnection;
        return httpURLConnection;
    }

    public om3() {
        this(new z64() { // from class: com.google.android.gms.internal.ads.mm3
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return om3.m53940k();
            }
        }, new z64() { // from class: com.google.android.gms.internal.ads.jm3
            @Override // com.google.android.gms.internal.ads.z64
            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Object mo46013k() {
                return om3.m53939j();
            }
        }, null);
    }
}
