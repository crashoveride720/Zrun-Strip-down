package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.hi */
/* JADX INFO: loaded from: classes4.dex */
public final class C9044hi implements InterfaceC9081ii {

    /* JADX INFO: renamed from: m */
    public static final int[] f49286m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

    /* JADX INFO: renamed from: n */
    public static final int[] f49287n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

    /* JADX INFO: renamed from: a */
    public final InterfaceC8919e6 f49288a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC9293o7 f49289b;

    /* JADX INFO: renamed from: c */
    public final C9229mi f49290c;

    /* JADX INFO: renamed from: d */
    public final int f49291d;

    /* JADX INFO: renamed from: e */
    public final byte[] f49292e;

    /* JADX INFO: renamed from: f */
    public final rq2 f49293f;

    /* JADX INFO: renamed from: g */
    public final int f49294g;

    /* JADX INFO: renamed from: h */
    public final lv5 f49295h;

    /* JADX INFO: renamed from: i */
    public int f49296i;

    /* JADX INFO: renamed from: j */
    public long f49297j;

    /* JADX INFO: renamed from: k */
    public int f49298k;

    /* JADX INFO: renamed from: l */
    public long f49299l;

    public C9044hi(InterfaceC8919e6 interfaceC8919e6, InterfaceC9293o7 interfaceC9293o7, C9229mi c9229mi) throws C8896dj {
        this.f49288a = interfaceC8919e6;
        this.f49289b = interfaceC9293o7;
        this.f49290c = c9229mi;
        int iMax = Math.max(1, c9229mi.f52624c / 10);
        this.f49294g = iMax;
        rq2 rq2Var = new rq2(c9229mi.f52627f);
        rq2Var.m55251T();
        int iM55251T = rq2Var.m55251T();
        this.f49291d = iM55251T;
        int i10 = c9229mi.f52623b;
        int i11 = c9229mi.f52625d;
        int i12 = (((i11 - (i10 * 4)) * 8) / (c9229mi.f52626e * i10)) + 1;
        if (iM55251T != i12) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 34 + String.valueOf(iM55251T).length());
            sb2.append("Expected frames per block: ");
            sb2.append(i12);
            sb2.append("; got: ");
            sb2.append(iM55251T);
            throw C8896dj.m48237b(sb2.toString(), null);
        }
        String str = m93.f52494a;
        int i13 = ((iMax + iM55251T) - 1) / iM55251T;
        this.f49292e = new byte[i11 * i13];
        this.f49293f = new rq2(i13 * (iM55251T + iM55251T) * i10);
        int i14 = ((c9229mi.f52624c * c9229mi.f52625d) * 8) / iM55251T;
        gt5 gt5Var = new gt5();
        gt5Var.m50022u0("audio/raw");
        gt5Var.m50010o0(i14);
        gt5Var.m50012p0(i14);
        gt5Var.m50024v0((iMax + iMax) * i10);
        gt5Var.m49995h(c9229mi.f52623b);
        gt5Var.m49997i(tg3.m56132b(c9229mi.f52628g));
        gt5Var.m49999j(c9229mi.f52624c);
        gt5Var.m50001k(2);
        this.f49295h = gt5Var.m50013q();
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9081ii
    /* JADX INFO: renamed from: a */
    public final void mo50342a(long j10) {
        this.f49296i = 0;
        this.f49297j = j10;
        this.f49298k = 0;
        this.f49299l = 0L;
    }

    @Override // com.google.android.gms.internal.ads.InterfaceC9081ii
    /* JADX INFO: renamed from: b */
    public final void mo50343b(int i10, long j10) {
        C9342pi c9342pi = new C9342pi(this.f49290c, this.f49291d, i10, j10);
        this.f49288a.mo46053z(c9342pi);
        InterfaceC9293o7 interfaceC9293o7 = this.f49289b;
        interfaceC9293o7.mo47478b(this.f49295h);
        interfaceC9293o7.mo53749c(c9342pi.mo46909k());
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f A[LOOP:0: B:6:0x0024->B:12:0x003f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:4:0x0021). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.google.android.gms.internal.ads.InterfaceC9081ii
    /* JADX INFO: renamed from: c */
    public final boolean mo50344c(com.google.android.gms.internal.ads.InterfaceC8845c6 r26, long r27) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.C9044hi.mo50344c(com.google.android.gms.internal.ads.c6, long):boolean");
    }

    /* JADX INFO: renamed from: d */
    public final void m50345d(int i10) {
        long jM52702W = this.f49297j + m93.m52702W(this.f49299l, 1000000L, this.f49290c.f52624c, RoundingMode.DOWN);
        int iM50347f = m50347f(i10);
        this.f49289b.mo47479e(jM52702W, 1, iM50347f, this.f49298k - iM50347f, null);
        this.f49299l += (long) i10;
        this.f49298k -= iM50347f;
    }

    /* JADX INFO: renamed from: e */
    public final int m50346e(int i10) {
        int i11 = this.f49290c.f52623b;
        return i10 / (i11 + i11);
    }

    /* JADX INFO: renamed from: f */
    public final int m50347f(int i10) {
        return (i10 + i10) * this.f49290c.f52623b;
    }
}
