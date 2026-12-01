package p745y2;

import android.annotation.SuppressLint;
import androidx.media3.common.C1072a;

/* JADX INFO: renamed from: y2.x3 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20518x3 {

    /* JADX INFO: renamed from: y2.x3$a */
    public interface a {
        /* JADX INFO: renamed from: c */
        void mo74420c(InterfaceC20513w3 interfaceC20513w3);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: A */
    static int m96828A(int i10) {
        return i10 & 7;
    }

    /* JADX INFO: renamed from: D */
    static boolean m96829D(int i10, boolean z10) {
        int iM96828A = m96828A(i10);
        if (iM96828A != 4) {
            return z10 && iM96828A == 3;
        }
        return true;
    }

    /* JADX INFO: renamed from: F */
    static int m96830F(int i10, int i11, int i12, int i13) {
        return m96832M(i10, i11, i12, 0, 128, i13);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: I */
    static int m96831I(int i10) {
        return i10 & 3584;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: M */
    static int m96832M(int i10, int i11, int i12, int i13, int i14, int i15) {
        return i10 | i11 | i12 | i13 | i14 | i15;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: j */
    static int m96833j(int i10) {
        return i10 & 384;
    }

    /* JADX INFO: renamed from: l */
    static int m96834l(int i10, int i11, int i12, int i13, int i14) {
        return m96832M(i10, i11, i12, i13, i14, 0);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: m */
    static int m96835m(int i10) {
        return i10 & 32;
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: n */
    static int m96836n(int i10) {
        return i10 & 24;
    }

    /* JADX INFO: renamed from: o */
    static int m96837o(int i10) {
        return m96830F(i10, 0, 0, 0);
    }

    @SuppressLint({"WrongConstant"})
    /* JADX INFO: renamed from: s */
    static int m96838s(int i10) {
        return i10 & 64;
    }

    /* JADX INFO: renamed from: H */
    default void mo96417H(a aVar) {
    }

    /* JADX INFO: renamed from: b */
    int mo9055b(C1072a c1072a) throws C20471p0;

    /* JADX INFO: renamed from: f */
    int mo96434f();

    /* JADX INFO: renamed from: g */
    default void mo96435g() {
    }

    String getName();

    /* JADX INFO: renamed from: w */
    int mo69940w() throws C20471p0;
}
