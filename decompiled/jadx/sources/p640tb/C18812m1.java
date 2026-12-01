package p640tb;

/* JADX INFO: renamed from: tb.m1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18812m1 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f95579a;

    public C18812m1(int i10) {
        super(m91396a(i10));
        this.f95579a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m91396a(int i10) {
        if (i10 == 1) {
            return "Player release timed out.";
        }
        if (i10 != 2) {
            return i10 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
