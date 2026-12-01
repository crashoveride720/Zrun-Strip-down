package com.google.android.gms.internal.ads;

import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.gb */
/* JADX INFO: loaded from: classes4.dex */
public final class C9000gb {

    /* JADX INFO: renamed from: a */
    public final C9665y6 f48242a;

    /* JADX INFO: renamed from: b */
    public final long f48243b;

    /* JADX INFO: renamed from: c */
    public final long f48244c;

    /* JADX INFO: renamed from: d */
    public final C8814bb f48245d;

    /* JADX INFO: renamed from: e */
    public final int f48246e;

    /* JADX INFO: renamed from: f */
    public final int f48247f;

    /* JADX INFO: renamed from: g */
    public final long[] f48248g;

    public C9000gb(C9665y6 c9665y6, long j10, long j11, long[] jArr, C8814bb c8814bb, int i10, int i11) {
        this.f48242a = new C9665y6(c9665y6);
        this.f48243b = j10;
        this.f48244c = j11;
        this.f48248g = jArr;
        this.f48245d = c8814bb;
        this.f48246e = i10;
        this.f48247f = i11;
    }

    /* JADX INFO: renamed from: a */
    public static C9000gb m49668a(C9665y6 c9665y6, rq2 rq2Var) {
        long[] jArr;
        int i10;
        int i11;
        int iM55258b = rq2Var.m55258b();
        int iM55264h = (iM55258b & 1) != 0 ? rq2Var.m55264h() : -1;
        long jM55256Y = (iM55258b & 2) != 0 ? rq2Var.m55256Y() : -1L;
        C8814bb c8814bbM46899b = null;
        if ((iM55258b & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr2[i12] = rq2Var.m55249R();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iM55258b & 8) != 0) {
            rq2Var.m55241J(4);
        }
        if (rq2Var.m55234C() >= 24) {
            String strM55267k = rq2Var.m55267k(9, StandardCharsets.UTF_8);
            rq2Var.m55241J(2);
            c8814bbM46899b = C8814bb.m46899b(Float.intBitsToFloat(rq2Var.m55258b()), rq2Var.m55250S(), rq2Var.m55250S());
            rq2Var.m55241J(2);
            int iM55254W = rq2Var.m55254W();
            int i13 = iM55254W >> 12;
            int iMax = iM55254W & 4095;
            if (strM55267k.startsWith("LAME") || strM55267k.startsWith("Lavf") || strM55267k.startsWith("Lavc")) {
                i13 += BNMapObserver.EventMapView.EVENT_CLICKED_DEST_NODE_BUBBLE;
                iMax = Math.max(0, iMax - 529);
            }
            i10 = i13;
            i11 = iMax;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new C9000gb(c9665y6, iM55264h, jM55256Y, jArr, c8814bbM46899b, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public final long m49669b() {
        int i10;
        long j10 = this.f48243b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        C9665y6 c9665y6 = this.f48242a;
        long j11 = c9665y6.f60111g;
        int i11 = this.f48246e;
        long j12 = j10 * j11;
        if (i11 != -1 && (i10 = this.f48247f) != -1) {
            j12 -= (long) (i11 + i10);
        }
        if (j12 > 0) {
            return m93.m52700U(j12 - 1, c9665y6.f60108d);
        }
        return -9223372036854775807L;
    }
}
