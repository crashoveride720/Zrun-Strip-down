package p581qh;

import p614rp.C18246q0;

/* JADX INFO: renamed from: qh.h */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC17696h {
    TERMINATOR(new int[]{0, 0, 0}, 0),
    NUMERIC(new int[]{10, 12, 14}, 1),
    ALPHANUMERIC(new int[]{9, 11, 13}, 2),
    STRUCTURED_APPEND(new int[]{0, 0, 0}, 3),
    BYTE(new int[]{8, 16, 16}, 4),
    ECI(new int[]{0, 0, 0}, 7),
    KANJI(new int[]{8, 10, 12}, 8),
    FNC1_FIRST_POSITION(new int[]{0, 0, 0}, 5),
    FNC1_SECOND_POSITION(new int[]{0, 0, 0}, 9),
    HANZI(new int[]{8, 10, 12}, 13);


    /* JADX INFO: renamed from: a */
    public final int[] f90398a;

    /* JADX INFO: renamed from: b */
    public final int f90399b;

    EnumC17696h(int[] iArr, int i10) {
        this.f90398a = iArr;
        this.f90399b = i10;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC17696h m86297a(int i10) {
        if (i10 == 0) {
            return TERMINATOR;
        }
        if (i10 == 1) {
            return NUMERIC;
        }
        if (i10 == 2) {
            return ALPHANUMERIC;
        }
        if (i10 == 3) {
            return STRUCTURED_APPEND;
        }
        if (i10 == 4) {
            return BYTE;
        }
        if (i10 == 5) {
            return FNC1_FIRST_POSITION;
        }
        if (i10 == 7) {
            return ECI;
        }
        if (i10 == 8) {
            return KANJI;
        }
        if (i10 == 9) {
            return FNC1_SECOND_POSITION;
        }
        if (i10 == 13) {
            return HANZI;
        }
        C18246q0.m88765a();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int m86298b() {
        return this.f90399b;
    }

    /* JADX INFO: renamed from: c */
    public int m86299c(C17698j c17698j) {
        char c10;
        int iM86310j = c17698j.m86310j();
        if (iM86310j <= 9) {
            c10 = 0;
        } else {
            c10 = iM86310j <= 26 ? (char) 1 : (char) 2;
        }
        return this.f90398a[c10];
    }
}
