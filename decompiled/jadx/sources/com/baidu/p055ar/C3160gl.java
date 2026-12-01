package com.baidu.p055ar;

/* JADX INFO: renamed from: com.baidu.ar.gl */
/* JADX INFO: loaded from: classes.dex */
public class C3160gl {

    /* JADX INFO: renamed from: uW */
    private static volatile InterfaceC3156gh f15021uW;

    /* JADX INFO: renamed from: uX */
    private static volatile InterfaceC3155gg f15022uX;

    /* JADX INFO: renamed from: eH */
    public static boolean m13864eH() {
        return true;
    }

    /* JADX INFO: renamed from: eI */
    private static boolean m13865eI() {
        return true;
    }

    /* JADX INFO: renamed from: eJ */
    public static InterfaceC3156gh m13866eJ() {
        if (f15021uW != null) {
            return f15021uW;
        }
        if (m13864eH() && f15021uW == null) {
            f15021uW = (InterfaceC3156gh) C3276kr.m14520cq("com.baidu.ar.gk");
        }
        return f15021uW;
    }

    /* JADX INFO: renamed from: eK */
    public static InterfaceC3155gg m13867eK() {
        if (f15022uX != null) {
            return f15022uX;
        }
        if (m13865eI() && f15022uX == null) {
            f15022uX = (InterfaceC3155gg) C3276kr.m14520cq("com.baidu.ar.gj");
        }
        return f15022uX;
    }

    public static void release() {
        if (f15021uW != null) {
            f15021uW.release();
            f15021uW = null;
        }
        if (f15022uX != null) {
            f15022uX.release();
            f15022uX = null;
        }
    }
}
