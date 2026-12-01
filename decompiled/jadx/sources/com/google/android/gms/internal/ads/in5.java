package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public interface in5 extends dn5 {
    /* JADX INFO: renamed from: A */
    boolean mo50774A();

    /* JADX INFO: renamed from: B */
    void mo50775B(ln5 ln5Var, lv5[] lv5VarArr, d06 d06Var, long j10, boolean z10, boolean z11, long j11, long j12, iy5 iy5Var) throws lj5;

    /* JADX INFO: renamed from: C */
    boolean mo45936C();

    /* JADX INFO: renamed from: D */
    d06 mo50776D();

    /* JADX INFO: renamed from: J0 */
    long mo50777J0();

    /* JADX INFO: renamed from: K0 */
    void mo50778K0();

    /* JADX INFO: renamed from: M0 */
    boolean mo50779M0();

    /* JADX INFO: renamed from: N0 */
    void mo50780N0();

    /* JADX INFO: renamed from: O0 */
    void mo50781O0() throws IOException;

    /* JADX INFO: renamed from: Q0 */
    default void mo50782Q0() {
    }

    /* JADX INFO: renamed from: b */
    void mo50783b(long j10, boolean z10) throws lj5;

    /* JADX INFO: renamed from: c */
    String mo45976c();

    /* JADX INFO: renamed from: d */
    void mo50784d(int i10, oq5 oq5Var, zp1 zp1Var);

    /* JADX INFO: renamed from: f */
    void mo50785f();

    /* JADX INFO: renamed from: g0 */
    default void mo45982g0() {
    }

    /* JADX INFO: renamed from: h */
    void mo45983h(long j10, long j11) throws lj5;

    /* JADX INFO: renamed from: i */
    int mo50786i();

    /* JADX INFO: renamed from: j */
    im5 mo50787j();

    /* JADX INFO: renamed from: k */
    int mo50788k();

    /* JADX INFO: renamed from: l */
    void mo50789l();

    /* JADX INFO: renamed from: n */
    void mo50790n(AbstractC9653xv abstractC9653xv);

    /* JADX INFO: renamed from: o */
    default boolean mo45986o(long j10) {
        return false;
    }

    /* JADX INFO: renamed from: p */
    kn5 mo50791p();

    /* JADX INFO: renamed from: q */
    default void mo45987q(float f10, float f11) throws lj5 {
    }

    /* JADX INFO: renamed from: s */
    void mo50792s(lv5[] lv5VarArr, d06 d06Var, long j10, long j11, iy5 iy5Var) throws lj5;

    /* JADX INFO: renamed from: t */
    void mo50793t() throws lj5;

    /* JADX INFO: renamed from: v */
    default long mo50794v(long j10, long j11) {
        if (mo50786i() == 1) {
            return (mo45936C() || mo45992z()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    /* JADX INFO: renamed from: z */
    boolean mo45992z();
}
