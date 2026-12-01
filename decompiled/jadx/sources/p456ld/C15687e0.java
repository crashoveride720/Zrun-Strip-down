package p456ld;

/* JADX INFO: renamed from: ld.e0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15687e0 {
    /* JADX INFO: renamed from: a */
    public static int m80492a(int i10, int i11) {
        for (int i12 = 1; i12 <= 2; i12++) {
            int i13 = (i10 + i12) % 3;
            if (m80493b(i13, i11)) {
                return i13;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80493b(int i10, int i11) {
        if (i10 == 0) {
            return true;
        }
        if (i10 != 1) {
            return i10 == 2 && (i11 & 2) != 0;
        }
        return (i11 & 1) != 0;
    }
}
