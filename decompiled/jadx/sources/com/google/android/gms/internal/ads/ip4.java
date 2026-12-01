package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ip4 {

    /* JADX INFO: renamed from: a */
    public final long[] f50025a;

    /* JADX INFO: renamed from: b */
    public final long[] f50026b;

    /* JADX INFO: renamed from: c */
    public final long[] f50027c;

    public ip4(ip4 ip4Var) {
        this.f50025a = Arrays.copyOf(ip4Var.f50025a, 10);
        this.f50026b = Arrays.copyOf(ip4Var.f50026b, 10);
        this.f50027c = Arrays.copyOf(ip4Var.f50027c, 10);
    }

    /* JADX INFO: renamed from: a */
    public static ip4 m50811a(ip4 ip4Var, hp4 hp4Var) {
        ip4 ip4Var2 = hp4Var.f49390a;
        long[] jArr = ip4Var.f50025a;
        long[] jArr2 = ip4Var2.f50025a;
        long[] jArr3 = hp4Var.f49391b;
        sp4.m55794e(jArr, jArr2, jArr3);
        long[] jArr4 = ip4Var.f50026b;
        long[] jArr5 = ip4Var2.f50026b;
        long[] jArr6 = ip4Var2.f50027c;
        sp4.m55794e(jArr4, jArr5, jArr6);
        sp4.m55794e(ip4Var.f50027c, jArr6, jArr3);
        return ip4Var;
    }

    /* JADX INFO: renamed from: b */
    public final byte[] m50812b() {
        long[] jArr = new long[10];
        long[] jArr2 = new long[10];
        long[] jArr3 = new long[10];
        int[] iArr = sp4.f56541a;
        long[] jArr4 = new long[10];
        long[] jArr5 = new long[10];
        long[] jArr6 = new long[10];
        long[] jArr7 = new long[10];
        long[] jArr8 = new long[10];
        long[] jArr9 = new long[10];
        long[] jArr10 = new long[10];
        long[] jArr11 = new long[10];
        long[] jArr12 = new long[10];
        long[] jArr13 = new long[10];
        long[] jArr14 = this.f50027c;
        sp4.m55795f(jArr4, jArr14);
        sp4.m55795f(jArr13, jArr4);
        sp4.m55795f(jArr12, jArr13);
        sp4.m55794e(jArr5, jArr12, jArr14);
        sp4.m55794e(jArr6, jArr5, jArr4);
        sp4.m55795f(jArr12, jArr6);
        sp4.m55794e(jArr7, jArr12, jArr5);
        sp4.m55795f(jArr12, jArr7);
        sp4.m55795f(jArr13, jArr12);
        sp4.m55795f(jArr12, jArr13);
        sp4.m55795f(jArr13, jArr12);
        sp4.m55795f(jArr12, jArr13);
        sp4.m55794e(jArr8, jArr12, jArr7);
        sp4.m55795f(jArr12, jArr8);
        sp4.m55795f(jArr13, jArr12);
        for (int i10 = 2; i10 < 10; i10 += 2) {
            sp4.m55795f(jArr12, jArr13);
            sp4.m55795f(jArr13, jArr12);
        }
        sp4.m55794e(jArr9, jArr13, jArr8);
        sp4.m55795f(jArr12, jArr9);
        sp4.m55795f(jArr13, jArr12);
        for (int i11 = 2; i11 < 20; i11 += 2) {
            sp4.m55795f(jArr12, jArr13);
            sp4.m55795f(jArr13, jArr12);
        }
        sp4.m55794e(jArr12, jArr13, jArr9);
        sp4.m55795f(jArr13, jArr12);
        sp4.m55795f(jArr12, jArr13);
        for (int i12 = 2; i12 < 10; i12 += 2) {
            sp4.m55795f(jArr13, jArr12);
            sp4.m55795f(jArr12, jArr13);
        }
        sp4.m55794e(jArr10, jArr12, jArr8);
        sp4.m55795f(jArr12, jArr10);
        sp4.m55795f(jArr13, jArr12);
        for (int i13 = 2; i13 < 50; i13 += 2) {
            sp4.m55795f(jArr12, jArr13);
            sp4.m55795f(jArr13, jArr12);
        }
        sp4.m55794e(jArr11, jArr13, jArr10);
        sp4.m55795f(jArr13, jArr11);
        sp4.m55795f(jArr12, jArr13);
        for (int i14 = 2; i14 < 100; i14 += 2) {
            sp4.m55795f(jArr13, jArr12);
            sp4.m55795f(jArr12, jArr13);
        }
        sp4.m55794e(jArr13, jArr12, jArr11);
        sp4.m55795f(jArr12, jArr13);
        sp4.m55795f(jArr13, jArr12);
        for (int i15 = 2; i15 < 50; i15 += 2) {
            sp4.m55795f(jArr12, jArr13);
            sp4.m55795f(jArr13, jArr12);
        }
        sp4.m55794e(jArr12, jArr13, jArr10);
        sp4.m55795f(jArr13, jArr12);
        sp4.m55795f(jArr12, jArr13);
        sp4.m55795f(jArr13, jArr12);
        sp4.m55795f(jArr12, jArr13);
        sp4.m55795f(jArr13, jArr12);
        sp4.m55794e(jArr, jArr13, jArr6);
        sp4.m55794e(jArr2, this.f50025a, jArr);
        sp4.m55794e(jArr3, this.f50026b, jArr);
        byte[] bArrM55797h = sp4.m55797h(jArr3);
        bArrM55797h[31] = (byte) ((kp4.m51879f(jArr2) << 7) ^ bArrM55797h[31]);
        return bArrM55797h;
    }

    public ip4() {
        this(new long[10], new long[10], new long[10]);
    }

    public ip4(hp4 hp4Var) {
        this();
        m50811a(this, hp4Var);
    }

    public ip4(long[] jArr, long[] jArr2, long[] jArr3) {
        this.f50025a = jArr;
        this.f50026b = jArr2;
        this.f50027c = jArr3;
    }
}
