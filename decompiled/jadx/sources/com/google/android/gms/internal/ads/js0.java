package com.google.android.gms.internal.ads;

import ae.C0195o;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import p657ud.C19070s;
import p680vd.C19327a0;
import p680vd.C19466x;
import p781zd.C21150e0;
import p781zd.C21154f0;
import p781zd.C21158g0;
import p781zd.C21183m1;

/* JADX INFO: loaded from: classes4.dex */
public final class js0 {

    /* JADX INFO: renamed from: r */
    public static final boolean f50953r;

    /* JADX INFO: renamed from: a */
    public final Context f50954a;

    /* JADX INFO: renamed from: b */
    public final String f50955b;

    /* JADX INFO: renamed from: c */
    public final VersionInfoParcel f50956c;

    /* JADX INFO: renamed from: d */
    public final o40 f50957d;

    /* JADX INFO: renamed from: e */
    public final r40 f50958e;

    /* JADX INFO: renamed from: f */
    public final C21158g0 f50959f;

    /* JADX INFO: renamed from: g */
    public final long[] f50960g;

    /* JADX INFO: renamed from: h */
    public final String[] f50961h;

    /* JADX INFO: renamed from: i */
    public boolean f50962i;

    /* JADX INFO: renamed from: j */
    public boolean f50963j;

    /* JADX INFO: renamed from: k */
    public boolean f50964k;

    /* JADX INFO: renamed from: l */
    public boolean f50965l;

    /* JADX INFO: renamed from: m */
    public boolean f50966m;

    /* JADX INFO: renamed from: n */
    public nr0 f50967n;

    /* JADX INFO: renamed from: o */
    public boolean f50968o;

    /* JADX INFO: renamed from: p */
    public boolean f50969p;

    /* JADX INFO: renamed from: q */
    public long f50970q;

    static {
        f50953r = C19466x.m93629h().nextInt(100) < ((Integer) C19327a0.m93451c().m58502d(b40.f43416De)).intValue();
    }

    public js0(Context context, VersionInfoParcel versionInfoParcel, String str, r40 r40Var, o40 o40Var) {
        C21154f0 c21154f0 = new C21154f0();
        c21154f0.m98862a("min_1", Double.MIN_VALUE, 1.0d);
        c21154f0.m98862a("1_5", 1.0d, 5.0d);
        c21154f0.m98862a("5_10", 5.0d, 10.0d);
        c21154f0.m98862a("10_20", 10.0d, 20.0d);
        c21154f0.m98862a("20_30", 20.0d, 30.0d);
        c21154f0.m98862a("30_max", 30.0d, Double.MAX_VALUE);
        this.f50959f = c21154f0.m98863b();
        this.f50962i = false;
        this.f50963j = false;
        this.f50964k = false;
        this.f50965l = false;
        this.f50970q = -1L;
        this.f50954a = context;
        this.f50956c = versionInfoParcel;
        this.f50955b = str;
        this.f50958e = r40Var;
        this.f50957d = o40Var;
        String str2 = (String) C19327a0.m93451c().m58502d(b40.f44152u0);
        if (str2 == null) {
            this.f50961h = new String[0];
            this.f50960g = new long[0];
            return;
        }
        String[] strArrSplit = TextUtils.split(str2, SystemInfoUtil.COMMA);
        int length = strArrSplit.length;
        this.f50961h = new String[length];
        this.f50960g = new long[length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.f50960g[i10] = Long.parseLong(strArrSplit[i10]);
            } catch (NumberFormatException e10) {
                int i11 = C21183m1.f102850b;
                C0195o.m908g("Unable to parse frame hash target time number.", e10);
                this.f50960g[i10] = -1;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m51468a(nr0 nr0Var) {
        r40 r40Var = this.f50958e;
        i40.m50581a(r40Var, this.f50957d, "vpc2");
        this.f50962i = true;
        r40Var.m54948d("vpn", nr0Var.mo47314g());
        this.f50967n = nr0Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m51469b() {
        if (!this.f50962i || this.f50963j) {
            return;
        }
        i40.m50581a(this.f50958e, this.f50957d, "vfr2");
        this.f50963j = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m51470c() {
        if (!f50953r || this.f50968o) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("type", "native-player-metrics");
        bundle.putString("request", this.f50955b);
        bundle.putString("player", this.f50967n.mo47314g());
        for (C21150e0 c21150e0 : this.f50959f.m98869b()) {
            String str = c21150e0.f102794a;
            String strValueOf = String.valueOf(str);
            bundle.putString("fps_c_".concat(strValueOf), Integer.toString(c21150e0.f102798e));
            String strValueOf2 = String.valueOf(str);
            bundle.putString("fps_p_".concat(strValueOf2), Double.toString(c21150e0.f102797d));
        }
        int i10 = 0;
        while (true) {
            long[] jArr = this.f50960g;
            if (i10 >= jArr.length) {
                C19070s.m92441g().m98854R(this.f50954a, this.f50956c.afmaVersion, "gmob-apps", bundle, true);
                this.f50968o = true;
                return;
            }
            String str2 = this.f50961h[i10];
            if (str2 != null) {
                Long lValueOf = Long.valueOf(jArr[i10]);
                new StringBuilder(lValueOf.toString().length() + 3);
                bundle.putString("fh_".concat(lValueOf.toString()), str2);
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m51471d(nr0 nr0Var) {
        if (this.f50964k && !this.f50965l) {
            if (C21183m1.m98904m() && !this.f50965l) {
                C21183m1.m98902k("VideoMetricsMixin first frame");
            }
            i40.m50581a(this.f50958e, this.f50957d, "vff2");
            this.f50965l = true;
        }
        long jNanoTime = C19070s.m92449o().nanoTime();
        if (this.f50966m && this.f50969p) {
            long j10 = this.f50970q;
            if (j10 != -1) {
                this.f50959f.m98868a(1000000000 / (jNanoTime - j10));
            }
        }
        this.f50969p = this.f50966m;
        this.f50970q = jNanoTime;
        long jLongValue = ((Long) C19327a0.m93451c().m58502d(b40.f44170v0)).longValue();
        long jMo47321n = nr0Var.mo47321n();
        int i10 = 0;
        while (true) {
            String[] strArr = this.f50961h;
            if (i10 >= strArr.length) {
                return;
            }
            if (strArr[i10] == null && jLongValue > Math.abs(jMo47321n - this.f50960g[i10])) {
                int i11 = 8;
                Bitmap bitmap = nr0Var.getBitmap(8, 8);
                long j11 = 63;
                long j12 = 0;
                int i12 = 0;
                while (i12 < i11) {
                    int i13 = 0;
                    while (i13 < i11) {
                        int pixel = bitmap.getPixel(i13, i12);
                        j12 |= ((Color.blue(pixel) + Color.red(pixel)) + Color.green(pixel) > 128 ? 1L : 0L) << ((int) j11);
                        j11--;
                        i13++;
                        i11 = 8;
                    }
                    i12++;
                    i11 = 8;
                }
                strArr[i10] = String.format("%016X", Long.valueOf(j12));
                return;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m51472e() {
        this.f50966m = true;
        if (!this.f50963j || this.f50964k) {
            return;
        }
        i40.m50581a(this.f50958e, this.f50957d, "vfp2");
        this.f50964k = true;
    }

    /* JADX INFO: renamed from: f */
    public final void m51473f() {
        this.f50966m = false;
    }
}
