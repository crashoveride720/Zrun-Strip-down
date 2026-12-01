package p732xg;

import p580qg.C17678m;

/* JADX INFO: renamed from: xg.i */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC20172i {

    /* JADX INFO: renamed from: a */
    public static AbstractC20172i f99856a = new C20169f();

    /* JADX WARN: Code duplicated, block: B:18:0x0035  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:55:0x0041 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x007e A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m95455a(C20165b c20165b, float[] fArr) throws C17678m {
        int iM95423l = c20165b.m95423l();
        int iM95420i = c20165b.m95420i();
        int length = fArr.length - 1;
        boolean z10 = true;
        for (int i10 = 0; i10 < length && z10; i10 += 2) {
            int i11 = (int) fArr[i10];
            int i12 = i10 + 1;
            int i13 = (int) fArr[i12];
            if (i11 < -1 || i11 > iM95423l || i13 < -1 || i13 > iM95420i) {
                throw C17678m.m86252a();
            }
            if (i11 == -1) {
                fArr[i10] = 0.0f;
            } else {
                if (i11 == iM95423l) {
                    fArr[i10] = iM95423l - 1;
                } else {
                    z10 = false;
                }
                if (i13 == -1) {
                    fArr[i12] = 0.0f;
                } else {
                    if (i13 == iM95420i) {
                        fArr[i12] = iM95420i - 1;
                    }
                }
                z10 = true;
            }
            z10 = true;
            if (i13 == -1) {
                fArr[i12] = 0.0f;
            } else {
                if (i13 == iM95420i) {
                    fArr[i12] = iM95420i - 1;
                }
            }
            z10 = true;
        }
        boolean z11 = true;
        for (int length2 = fArr.length - 2; length2 >= 0 && z11; length2 -= 2) {
            int i14 = (int) fArr[length2];
            int i15 = length2 + 1;
            int i16 = (int) fArr[i15];
            if (i14 < -1 || i14 > iM95423l || i16 < -1 || i16 > iM95420i) {
                throw C17678m.m86252a();
            }
            if (i14 == -1) {
                fArr[length2] = 0.0f;
            } else {
                if (i14 == iM95423l) {
                    fArr[length2] = iM95423l - 1;
                } else {
                    z11 = false;
                }
                if (i16 == -1) {
                    fArr[i15] = 0.0f;
                } else {
                    if (i16 == iM95420i) {
                        fArr[i15] = iM95420i - 1;
                    }
                }
                z11 = true;
            }
            z11 = true;
            if (i16 == -1) {
                fArr[i15] = 0.0f;
            } else {
                if (i16 == iM95420i) {
                    fArr[i15] = iM95420i - 1;
                }
            }
            z11 = true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC20172i m95456b() {
        return f99856a;
    }

    /* JADX INFO: renamed from: c */
    public abstract C20165b mo95449c(C20165b c20165b, int i10, int i11, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) throws C17678m;

    /* JADX INFO: renamed from: d */
    public abstract C20165b mo95450d(C20165b c20165b, int i10, int i11, C20174k c20174k) throws C17678m;
}
