package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.jieli.jl_rcsp.constant.Command;
import java.util.Objects;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.wu */
/* JADX INFO: loaded from: classes4.dex */
public final class C9615wu {

    /* JADX INFO: renamed from: o */
    public static final Object f59351o = new Object();

    /* JADX INFO: renamed from: p */
    public static final C9332p9 f59352p;

    /* JADX INFO: renamed from: b */
    @Deprecated
    public Object f59354b;

    /* JADX INFO: renamed from: d */
    public long f59356d;

    /* JADX INFO: renamed from: e */
    public long f59357e;

    /* JADX INFO: renamed from: f */
    public long f59358f;

    /* JADX INFO: renamed from: g */
    public boolean f59359g;

    /* JADX INFO: renamed from: h */
    public boolean f59360h;

    /* JADX INFO: renamed from: i */
    public C9178l4 f59361i;

    /* JADX INFO: renamed from: j */
    public boolean f59362j;

    /* JADX INFO: renamed from: k */
    public long f59363k;

    /* JADX INFO: renamed from: l */
    public long f59364l;

    /* JADX INFO: renamed from: m */
    public int f59365m;

    /* JADX INFO: renamed from: n */
    public int f59366n;

    /* JADX INFO: renamed from: a */
    public Object f59353a = f59351o;

    /* JADX INFO: renamed from: c */
    public C9332p9 f59355c = f59352p;

    static {
        qz5 qz5Var = new qz5();
        qz5Var.m54901a("androidx.media3.common.Timeline");
        qz5Var.m54902b(Uri.EMPTY);
        f59352p = qz5Var.m54903c();
        String str = m93.f52494a;
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
        Integer.toString(7, 36);
        Integer.toString(8, 36);
        Integer.toString(9, 36);
        Integer.toString(10, 36);
        Integer.toString(11, 36);
        Integer.toString(12, 36);
        Integer.toString(13, 36);
        Integer.toString(14, 36);
    }

    /* JADX INFO: renamed from: a */
    public final C9615wu m57604a(Object obj, C9332p9 c9332p9, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, C9178l4 c9178l4, long j13, long j14, int i10, int i11, long j15) {
        this.f59353a = obj;
        if (c9332p9 == null) {
            c9332p9 = f59352p;
        }
        this.f59355c = c9332p9;
        this.f59354b = null;
        this.f59356d = -9223372036854775807L;
        this.f59357e = -9223372036854775807L;
        this.f59358f = -9223372036854775807L;
        this.f59359g = z10;
        this.f59360h = z11;
        this.f59361i = c9178l4;
        this.f59363k = 0L;
        this.f59364l = j14;
        this.f59365m = 0;
        this.f59366n = 0;
        this.f59362j = false;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m57605b() {
        return this.f59361i != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C9615wu.class.equals(obj.getClass())) {
            C9615wu c9615wu = (C9615wu) obj;
            if (Objects.equals(this.f59353a, c9615wu.f59353a) && Objects.equals(this.f59355c, c9615wu.f59355c) && Objects.equals(this.f59361i, c9615wu.f59361i) && this.f59356d == c9615wu.f59356d && this.f59357e == c9615wu.f59357e && this.f59358f == c9615wu.f59358f && this.f59359g == c9615wu.f59359g && this.f59360h == c9615wu.f59360h && this.f59362j == c9615wu.f59362j && this.f59364l == c9615wu.f59364l && this.f59365m == c9615wu.f59365m && this.f59366n == c9615wu.f59366n) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.f59353a.hashCode() + Command.CMD_GET_DEVICE_CONFIG_INFO) * 31) + this.f59355c.hashCode();
        C9178l4 c9178l4 = this.f59361i;
        int iHashCode2 = ((iHashCode * 961) + (c9178l4 == null ? 0 : c9178l4.hashCode())) * 31;
        long j10 = this.f59356d;
        int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f59357e;
        int i11 = (i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f59358f;
        int i12 = ((((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f59359g ? 1 : 0)) * 31) + (this.f59360h ? 1 : 0)) * 31) + (this.f59362j ? 1 : 0);
        long j13 = this.f59364l;
        return ((((((i12 * 961) + ((int) (j13 ^ (j13 >>> 32)))) * 31) + this.f59365m) * 31) + this.f59366n) * 31;
    }
}
