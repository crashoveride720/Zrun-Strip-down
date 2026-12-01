package com.google.android.gms.internal.ads;

import com.p259uc.crashsdk.export.LogType;
import java.nio.ByteOrder;
import java.util.Collections;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.o6 */
/* JADX INFO: loaded from: classes4.dex */
public final class C9292o6 {

    /* JADX INFO: renamed from: a */
    public final int f53678a;

    /* JADX INFO: renamed from: b */
    public final int f53679b;

    /* JADX INFO: renamed from: c */
    public final int f53680c;

    /* JADX INFO: renamed from: d */
    public final int f53681d;

    /* JADX INFO: renamed from: e */
    public final int f53682e;

    /* JADX INFO: renamed from: f */
    public final int f53683f;

    /* JADX INFO: renamed from: g */
    public final int f53684g;

    /* JADX INFO: renamed from: h */
    public final int f53685h;

    /* JADX INFO: renamed from: i */
    public final int f53686i;

    /* JADX INFO: renamed from: j */
    public final long f53687j;

    /* JADX INFO: renamed from: k */
    public final C9255n6 f53688k;

    /* JADX INFO: renamed from: l */
    public final C9524ue f53689l;

    public C9292o6(byte[] bArr, int i10) {
        gl2 gl2Var = new gl2(bArr, bArr.length);
        gl2Var.m49762f(i10 * 8);
        this.f53678a = gl2Var.m49766j(16);
        this.f53679b = gl2Var.m49766j(16);
        this.f53680c = gl2Var.m49766j(24);
        this.f53681d = gl2Var.m49766j(24);
        int iM49766j = gl2Var.m49766j(20);
        this.f53682e = iM49766j;
        this.f53683f = m53741f(iM49766j);
        this.f53684g = gl2Var.m49766j(3) + 1;
        int iM49766j2 = gl2Var.m49766j(5) + 1;
        this.f53685h = iM49766j2;
        this.f53686i = m53742g(iM49766j2);
        this.f53687j = gl2Var.m49767k(36);
        this.f53688k = null;
        this.f53689l = null;
    }

    /* JADX INFO: renamed from: f */
    public static int m53741f(int i10) {
        switch (i10) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case LogType.UNEXP_KNOWN_REASON /* 32000 */:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m53742g(int i10) {
        if (i10 == 8) {
            return 1;
        }
        if (i10 == 12) {
            return 2;
        }
        if (i10 == 16) {
            return 4;
        }
        if (i10 == 20) {
            return 5;
        }
        if (i10 != 24) {
            return i10 != 32 ? -1 : 7;
        }
        return 6;
    }

    /* JADX INFO: renamed from: a */
    public final long m53743a() {
        long j10 = this.f53687j;
        if (j10 == 0) {
            return -9223372036854775807L;
        }
        return (j10 * 1000000) / ((long) this.f53682e);
    }

    /* JADX INFO: renamed from: b */
    public final long m53744b(long j10) {
        String str = m93.f52494a;
        return Math.max(0L, Math.min((j10 * ((long) this.f53682e)) / 1000000, this.f53687j - 1));
    }

    /* JADX INFO: renamed from: c */
    public final lv5 m53745c(byte[] bArr, C9524ue c9524ue) {
        bArr[4] = -128;
        C9524ue c9524ueM53746d = m53746d(c9524ue);
        gt5 gt5Var = new gt5();
        gt5Var.m50022u0("audio/flac");
        int i10 = this.f53681d;
        if (i10 <= 0) {
            i10 = -1;
        }
        gt5Var.m50024v0(i10);
        gt5Var.m49995h(this.f53684g);
        gt5Var.m49999j(this.f53682e);
        gt5Var.m50001k(m93.m52708c(this.f53685h, ByteOrder.LITTLE_ENDIAN));
        gt5Var.m50028x0(Collections.singletonList(bArr));
        gt5Var.m50016r0(c9524ueM53746d);
        return gt5Var.m50013q();
    }

    /* JADX INFO: renamed from: d */
    public final C9524ue m53746d(C9524ue c9524ue) {
        C9524ue c9524ue2 = this.f53689l;
        return c9524ue2 == null ? c9524ue : c9524ue2.m56547f(c9524ue);
    }

    /* JADX INFO: renamed from: e */
    public final C9292o6 m53747e(C9255n6 c9255n6) {
        return new C9292o6(this.f53678a, this.f53679b, this.f53680c, this.f53681d, this.f53682e, this.f53684g, this.f53685h, this.f53687j, c9255n6, this.f53689l);
    }

    public C9292o6(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, C9255n6 c9255n6, C9524ue c9524ue) {
        this.f53678a = i10;
        this.f53679b = i11;
        this.f53680c = i12;
        this.f53681d = i13;
        this.f53682e = i14;
        this.f53683f = m53741f(i14);
        this.f53684g = i15;
        this.f53685h = i16;
        this.f53686i = m53742g(i16);
        this.f53687j = j10;
        this.f53688k = c9255n6;
        this.f53689l = c9524ue;
    }
}
