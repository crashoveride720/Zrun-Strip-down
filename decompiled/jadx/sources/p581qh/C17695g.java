package p581qh;

/* JADX INFO: renamed from: qh.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C17695g {

    /* JADX INFO: renamed from: c */
    public static final int[][] f90384c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* JADX INFO: renamed from: a */
    public final EnumC17694f f90385a;

    /* JADX INFO: renamed from: b */
    public final byte f90386b;

    public C17695g(int i10) {
        this.f90385a = EnumC17694f.m86290a((i10 >> 3) & 3);
        this.f90386b = (byte) (i10 & 7);
    }

    /* JADX INFO: renamed from: a */
    public static C17695g m86292a(int i10, int i11) {
        C17695g c17695gM86293b = m86293b(i10, i11);
        return c17695gM86293b != null ? c17695gM86293b : m86293b(i10 ^ 21522, i11 ^ 21522);
    }

    /* JADX INFO: renamed from: b */
    public static C17695g m86293b(int i10, int i11) {
        int iM86294e;
        int i12 = Integer.MAX_VALUE;
        int i13 = 0;
        for (int[] iArr : f90384c) {
            int i14 = iArr[0];
            if (i14 == i10 || i14 == i11) {
                return new C17695g(iArr[1]);
            }
            int iM86294e2 = m86294e(i10, i14);
            if (iM86294e2 < i12) {
                i13 = iArr[1];
                i12 = iM86294e2;
            }
            if (i10 != i11 && (iM86294e = m86294e(i11, i14)) < i12) {
                i13 = iArr[1];
                i12 = iM86294e;
            }
        }
        if (i12 <= 3) {
            return new C17695g(i13);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static int m86294e(int i10, int i11) {
        return Integer.bitCount(i10 ^ i11);
    }

    /* JADX INFO: renamed from: c */
    public byte m86295c() {
        return this.f90386b;
    }

    /* JADX INFO: renamed from: d */
    public EnumC17694f m86296d() {
        return this.f90385a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C17695g)) {
            return false;
        }
        C17695g c17695g = (C17695g) obj;
        return this.f90385a == c17695g.f90385a && this.f90386b == c17695g.f90386b;
    }

    public int hashCode() {
        return (this.f90385a.ordinal() << 3) | this.f90386b;
    }
}
