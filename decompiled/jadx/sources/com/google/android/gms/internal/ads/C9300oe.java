package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.oe */
/* JADX INFO: loaded from: classes4.dex */
public final class C9300oe {

    /* JADX INFO: renamed from: a */
    public final rq2 f53820a = new rq2();

    /* JADX INFO: renamed from: b */
    public final int[] f53821b = new int[256];

    /* JADX INFO: renamed from: c */
    public boolean f53822c;

    /* JADX INFO: renamed from: d */
    public int f53823d;

    /* JADX INFO: renamed from: e */
    public int f53824e;

    /* JADX INFO: renamed from: f */
    public int f53825f;

    /* JADX INFO: renamed from: g */
    public int f53826g;

    /* JADX INFO: renamed from: h */
    public int f53827h;

    /* JADX INFO: renamed from: i */
    public int f53828i;

    /* JADX INFO: renamed from: a */
    public final g81 m53818a() {
        int i10;
        if (this.f53823d == 0 || this.f53824e == 0 || this.f53827h == 0 || this.f53828i == 0) {
            return null;
        }
        rq2 rq2Var = this.f53820a;
        if (rq2Var.m55235D() == 0 || rq2Var.m55237F() != rq2Var.m55235D() || !this.f53822c) {
            return null;
        }
        rq2Var.m55238G(0);
        int i11 = this.f53827h * this.f53828i;
        int[] iArr = new int[i11];
        int i12 = 0;
        while (i12 < i11) {
            int iM55249R = rq2Var.m55249R();
            if (iM55249R != 0) {
                i10 = i12 + 1;
                iArr[i12] = this.f53821b[iM55249R];
            } else {
                int iM55249R2 = rq2Var.m55249R();
                if (iM55249R2 != 0) {
                    int iM55249R3 = iM55249R2 & 63;
                    if ((iM55249R2 & 64) != 0) {
                        iM55249R3 = (iM55249R3 << 8) | rq2Var.m55249R();
                    }
                    int i13 = iM55249R2 & 128;
                    int[] iArr2 = this.f53821b;
                    i10 = iM55249R3 + i12;
                    Arrays.fill(iArr, i12, i10, i13 == 0 ? iArr2[0] : iArr2[rq2Var.m55249R()]);
                }
            }
            i12 = i10;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, this.f53827h, this.f53828i, Bitmap.Config.ARGB_8888);
        f71 f71Var = new f71();
        f71Var.m49073c(bitmapCreateBitmap);
        f71Var.m49079i(this.f53825f / this.f53823d);
        f71Var.m49080j(0);
        f71Var.m49076f(this.f53826g / this.f53824e, 0);
        f71Var.m49077g(0);
        f71Var.m49083m(this.f53827h / this.f53823d);
        f71Var.m49084n(this.f53828i / this.f53824e);
        return f71Var.m49088r();
    }

    /* JADX INFO: renamed from: b */
    public final void m53819b() {
        this.f53823d = 0;
        this.f53824e = 0;
        this.f53825f = 0;
        this.f53826g = 0;
        this.f53827h = 0;
        this.f53828i = 0;
        this.f53820a.m55279z(0);
        this.f53822c = false;
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ void m53820c(rq2 rq2Var, int i10) {
        if (i10 % 5 != 2) {
            return;
        }
        rq2Var.m55241J(2);
        int[] iArr = this.f53821b;
        Arrays.fill(iArr, 0);
        int i11 = 0;
        for (int i12 = i10 / 5; i11 < i12; i12 = i12) {
            int iM55249R = rq2Var.m55249R();
            int iM55249R2 = rq2Var.m55249R();
            int iM55249R3 = rq2Var.m55249R();
            int iM55249R4 = rq2Var.m55249R();
            int iM55249R5 = rq2Var.m55249R();
            double d10 = iM55249R2;
            int i13 = iM55249R3 + ErrorCode.ERR_OUTPUT_EXCEPTION;
            int i14 = iM55249R4 + ErrorCode.ERR_OUTPUT_EXCEPTION;
            int i15 = iM55249R5 << 24;
            String str = m93.f52494a;
            double d11 = i13;
            double d12 = i14;
            iArr[iM55249R] = (Math.max(0, Math.min((int) (d10 + (1.402d * d11)), 255)) << 16) | i15 | (Math.max(0, Math.min((int) ((d10 - (0.34414d * d12)) - (d11 * 0.71414d)), 255)) << 8) | Math.max(0, Math.min((int) (d10 + (d12 * 1.772d)), 255));
            i11++;
        }
        this.f53822c = true;
    }

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ void m53821d(rq2 rq2Var, int i10) {
        int iM55254W;
        if (i10 < 4) {
            return;
        }
        rq2Var.m55241J(3);
        int i11 = i10 - 4;
        if ((rq2Var.m55249R() & 128) != 0) {
            if (i11 < 7 || (iM55254W = rq2Var.m55254W()) < 4) {
                return;
            }
            this.f53827h = rq2Var.m55250S();
            this.f53828i = rq2Var.m55250S();
            this.f53820a.m55279z(iM55254W - 4);
            i11 = i10 - 11;
        }
        rq2 rq2Var2 = this.f53820a;
        int iM55237F = rq2Var2.m55237F();
        int iM55235D = rq2Var2.m55235D();
        if (iM55237F >= iM55235D || i11 <= 0) {
            return;
        }
        int iMin = Math.min(i11, iM55235D - iM55237F);
        rq2Var.m55243L(rq2Var2.m55239H(), iM55237F, iMin);
        rq2Var2.m55238G(iM55237F + iMin);
    }

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void m53822e(rq2 rq2Var, int i10) {
        if (i10 < 19) {
            return;
        }
        this.f53823d = rq2Var.m55250S();
        this.f53824e = rq2Var.m55250S();
        rq2Var.m55241J(11);
        this.f53825f = rq2Var.m55250S();
        this.f53826g = rq2Var.m55250S();
    }
}
