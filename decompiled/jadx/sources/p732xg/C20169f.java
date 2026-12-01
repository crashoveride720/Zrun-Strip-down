package p732xg;

import p580qg.C17678m;

/* JADX INFO: renamed from: xg.f */
/* JADX INFO: loaded from: classes4.dex */
public final class C20169f extends AbstractC20172i {
    @Override // p732xg.AbstractC20172i
    /* JADX INFO: renamed from: c */
    public C20165b mo95449c(C20165b c20165b, int i10, int i11, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22, float f23, float f24, float f25) throws C17678m {
        return mo95450d(c20165b, i10, i11, C20174k.m95461b(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21, f22, f23, f24, f25));
    }

    @Override // p732xg.AbstractC20172i
    /* JADX INFO: renamed from: d */
    public C20165b mo95450d(C20165b c20165b, int i10, int i11, C20174k c20174k) throws C17678m {
        if (i10 <= 0 || i11 <= 0) {
            throw C17678m.m86252a();
        }
        C20165b c20165b2 = new C20165b(i10, i11);
        int i12 = i10 * 2;
        float[] fArr = new float[i12];
        for (int i13 = 0; i13 < i11; i13++) {
            float f10 = i13 + 0.5f;
            for (int i14 = 0; i14 < i12; i14 += 2) {
                fArr[i14] = (i14 / 2) + 0.5f;
                fArr[i14 + 1] = f10;
            }
            c20174k.m95466f(fArr);
            AbstractC20172i.m95455a(c20165b, fArr);
            for (int i15 = 0; i15 < i12; i15 += 2) {
                try {
                    if (c20165b.m95417f((int) fArr[i15], (int) fArr[i15 + 1])) {
                        c20165b2.m95425n(i15 / 2, i13);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw C17678m.m86252a();
                }
            }
        }
        return c20165b2;
    }
}
