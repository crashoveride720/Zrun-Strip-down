package p745y2;

/* JADX INFO: renamed from: y2.u2 */
/* JADX INFO: loaded from: classes.dex */
public final class C20502u2 extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final int f101071a;

    public C20502u2(int i10) {
        super(m96798a(i10));
        this.f101071a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static String m96798a(int i10) {
        if (i10 == 1) {
            return "Player release timed out.";
        }
        if (i10 != 2) {
            return i10 != 3 ? "Undefined timeout." : "Detaching surface timed out.";
        }
        return "Setting foreground mode timed out.";
    }
}
