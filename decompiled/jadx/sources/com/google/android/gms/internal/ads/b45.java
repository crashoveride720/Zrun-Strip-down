package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import p278d8.C13026c;

/* JADX INFO: loaded from: classes4.dex */
public final class b45 implements ux4 {

    /* JADX INFO: renamed from: a */
    public final Context f44264a;

    /* JADX INFO: renamed from: b */
    public final List f44265b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public final ux4 f44266c;

    /* JADX INFO: renamed from: d */
    public ux4 f44267d;

    /* JADX INFO: renamed from: e */
    public ux4 f44268e;

    /* JADX INFO: renamed from: f */
    public ux4 f44269f;

    /* JADX INFO: renamed from: g */
    public ux4 f44270g;

    /* JADX INFO: renamed from: h */
    public ux4 f44271h;

    /* JADX INFO: renamed from: i */
    public ux4 f44272i;

    /* JADX INFO: renamed from: j */
    public ux4 f44273j;

    /* JADX INFO: renamed from: k */
    public ux4 f44274k;

    public b45(Context context, ux4 ux4Var) {
        this.f44264a = context.getApplicationContext();
        this.f44266c = ux4Var;
    }

    /* JADX INFO: renamed from: f */
    public static final void m46819f(ux4 ux4Var, ni5 ni5Var) {
        if (ux4Var != null) {
            ux4Var.mo46822a(ni5Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: I0 */
    public final Map mo46820I0() {
        ux4 ux4Var = this.f44274k;
        return ux4Var == null ? Collections.EMPTY_MAP : ux4Var.mo46820I0();
    }

    @Override // com.google.android.gms.internal.ads.ti5
    /* JADX INFO: renamed from: U0 */
    public final int mo46821U0(byte[] bArr, int i10, int i11) throws IOException {
        ux4 ux4Var = this.f44274k;
        ux4Var.getClass();
        return ux4Var.mo46821U0(bArr, i10, i11);
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: a */
    public final void mo46822a(ni5 ni5Var) {
        ni5Var.getClass();
        this.f44266c.mo46822a(ni5Var);
        this.f44265b.add(ni5Var);
        m46819f(this.f44267d, ni5Var);
        m46819f(this.f44268e, ni5Var);
        m46819f(this.f44269f, ni5Var);
        m46819f(this.f44270g, ni5Var);
        m46819f(this.f44271h, ni5Var);
        m46819f(this.f44272i, ni5Var);
        m46819f(this.f44273j, ni5Var);
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: b */
    public final long mo46823b(z15 z15Var) throws IOException {
        ux4 ux4Var;
        g64.m49637h(this.f44274k == null);
        Uri uri = z15Var.f60662a;
        String scheme = uri.getScheme();
        String str = m93.f52494a;
        String scheme2 = uri.getScheme();
        if (TextUtils.isEmpty(scheme2) || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f44267d == null) {
                    ib5 ib5Var = new ib5();
                    this.f44267d = ib5Var;
                    m46825e(ib5Var);
                }
                this.f44274k = this.f44267d;
            } else {
                this.f44274k = m46824d();
            }
        } else if ("asset".equals(scheme)) {
            this.f44274k = m46824d();
        } else if ("content".equals(scheme)) {
            if (this.f44269f == null) {
                ru4 ru4Var = new ru4(this.f44264a);
                this.f44269f = ru4Var;
                m46825e(ru4Var);
            }
            this.f44274k = this.f44269f;
        } else if ("rtmp".equals(scheme)) {
            if (this.f44270g == null) {
                try {
                    ux4 ux4Var2 = (ux4) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                    this.f44270g = ux4Var2;
                    m46825e(ux4Var2);
                } catch (ClassNotFoundException unused) {
                    t82.m56035c("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                } catch (Exception e10) {
                    C13026c.m70180a("Error instantiating RTMP extension", e10);
                    return 0L;
                }
                if (this.f44270g == null) {
                    this.f44270g = this.f44266c;
                }
            }
            this.f44274k = this.f44270g;
        } else if ("udp".equals(scheme)) {
            if (this.f44271h == null) {
                pi5 pi5Var = new pi5(2000, 8000);
                this.f44271h = pi5Var;
                m46825e(pi5Var);
            }
            this.f44274k = this.f44271h;
        } else if ("data".equals(scheme)) {
            if (this.f44272i == null) {
                sv4 sv4Var = new sv4();
                this.f44272i = sv4Var;
                m46825e(sv4Var);
            }
            this.f44274k = this.f44272i;
        } else {
            if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f44273j == null) {
                    li5 li5Var = new li5(this.f44264a);
                    this.f44273j = li5Var;
                    m46825e(li5Var);
                }
                ux4Var = this.f44273j;
            } else {
                ux4Var = this.f44266c;
            }
            this.f44274k = ux4Var;
        }
        return this.f44274k.mo46823b(z15Var);
    }

    /* JADX INFO: renamed from: d */
    public final ux4 m46824d() {
        if (this.f44268e == null) {
            lo4 lo4Var = new lo4(this.f44264a);
            this.f44268e = lo4Var;
            m46825e(lo4Var);
        }
        return this.f44268e;
    }

    /* JADX INFO: renamed from: e */
    public final void m46825e(ux4 ux4Var) {
        int i10 = 0;
        while (true) {
            List list = this.f44265b;
            if (i10 >= list.size()) {
                return;
            }
            ux4Var.mo46822a((ni5) list.get(i10));
            i10++;
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    /* JADX INFO: renamed from: j */
    public final void mo46826j() throws IOException {
        ux4 ux4Var = this.f44274k;
        if (ux4Var != null) {
            try {
                ux4Var.mo46826j();
            } finally {
                this.f44274k = null;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.ux4
    public final Uri zzc() {
        ux4 ux4Var = this.f44274k;
        if (ux4Var == null) {
            return null;
        }
        return ux4Var.zzc();
    }
}
