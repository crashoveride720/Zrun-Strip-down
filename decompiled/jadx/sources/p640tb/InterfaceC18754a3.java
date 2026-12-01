package p640tb;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: tb.a3 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC18754a3 {
    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: A */
    static int m90922A(int i10) {
        return i10 & 7;
    }

    /* JADX INFO: renamed from: E */
    static int m90923E(int i10, int i11, int i12) {
        return m90925l(i10, i11, i12, 0, 128);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: j */
    static int m90924j(int i10) {
        return i10 & 128;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: l */
    static int m90925l(int i10, int i11, int i12, int i13, int i14) {
        return i10 | i11 | i12 | i13 | i14;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: m */
    static int m90926m(int i10) {
        return i10 & 32;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: n */
    static int m90927n(int i10) {
        return i10 & 24;
    }

    /* JADX INFO: renamed from: o */
    static int m90928o(int i10) {
        return m90923E(i10, 0, 0);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: s */
    static int m90929s(int i10) {
        return i10 & 64;
    }

    /* JADX INFO: renamed from: b */
    int mo45235b(C18822o1 c18822o1) throws C18835r;

    /* JADX INFO: renamed from: f */
    int mo90930f();

    String getName();

    /* JADX INFO: renamed from: w */
    int mo77033w() throws C18835r;
}
