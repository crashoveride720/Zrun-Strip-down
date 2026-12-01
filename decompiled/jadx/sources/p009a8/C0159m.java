package p009a8;

/* JADX INFO: renamed from: a8.m */
/* JADX INFO: loaded from: classes.dex */
public class C0159m {

    /* JADX INFO: renamed from: b */
    public static int f649b = 0;

    /* JADX INFO: renamed from: c */
    public static int f650c = 255;

    /* JADX INFO: renamed from: a */
    public final int f651a;

    public C0159m(int i10) {
        this.f651a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m781b(C0159m c0159m) {
        return c0159m != null && c0159m.m783a() == f650c;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m782c(C0159m c0159m) {
        return c0159m != null && c0159m.m783a() == f649b;
    }

    /* JADX INFO: renamed from: a */
    public int m783a() {
        return this.f651a;
    }

    public String toString() {
        return String.valueOf(this.f651a);
    }
}
