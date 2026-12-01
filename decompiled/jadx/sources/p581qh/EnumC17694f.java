package p581qh;

import p614rp.C18246q0;

/* JADX INFO: renamed from: qh.f */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC17694f {
    L(1),
    M(0),
    Q(3),
    H(2);


    /* JADX INFO: renamed from: f */
    public static final EnumC17694f[] f90381f;

    /* JADX INFO: renamed from: a */
    public final int f90383a;

    static {
        EnumC17694f enumC17694f = L;
        EnumC17694f enumC17694f2 = M;
        EnumC17694f enumC17694f3 = Q;
        f90381f = new EnumC17694f[]{enumC17694f2, enumC17694f, H, enumC17694f3};
    }

    EnumC17694f(int i10) {
        this.f90383a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC17694f m86290a(int i10) {
        if (i10 >= 0) {
            EnumC17694f[] enumC17694fArr = f90381f;
            if (i10 < enumC17694fArr.length) {
                return enumC17694fArr[i10];
            }
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int m86291b() {
        return this.f90383a;
    }
}
