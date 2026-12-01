package p417jh;

import p580qg.C17673h;
import p580qg.C17678m;
import p614rp.C18248r0;
import p732xg.C20164a;

/* JADX INFO: renamed from: jh.j */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC14909j {

    /* JADX INFO: renamed from: a */
    public final C20164a f81088a;

    /* JADX INFO: renamed from: b */
    public final C14918s f81089b;

    public AbstractC14909j(C20164a c20164a) {
        this.f81088a = c20164a;
        this.f81089b = new C14918s(c20164a);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC14909j m77332a(C20164a c20164a) {
        if (c20164a.m95401h(1)) {
            return new C14906g(c20164a);
        }
        if (!c20164a.m95401h(2)) {
            return new C14910k(c20164a);
        }
        int iM77358g = C14918s.m77358g(c20164a, 1, 4);
        if (iM77358g == 4) {
            return new C14900a(c20164a);
        }
        if (iM77358g == 5) {
            return new C14901b(c20164a);
        }
        int iM77358g2 = C14918s.m77358g(c20164a, 1, 5);
        if (iM77358g2 == 12) {
            return new C14902c(c20164a);
        }
        if (iM77358g2 == 13) {
            return new C14903d(c20164a);
        }
        switch (C14918s.m77358g(c20164a, 1, 7)) {
            case 56:
                return new C14904e(c20164a, "310", "11");
            case 57:
                return new C14904e(c20164a, "320", "11");
            case 58:
                return new C14904e(c20164a, "310", "13");
            case 59:
                return new C14904e(c20164a, "320", "13");
            case 60:
                return new C14904e(c20164a, "310", "15");
            case 61:
                return new C14904e(c20164a, "320", "15");
            case 62:
                return new C14904e(c20164a, "310", "17");
            case 63:
                return new C14904e(c20164a, "320", "17");
            default:
                C18248r0.m88772a("unknown decoder: ".concat(String.valueOf(c20164a)));
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final C14918s m77333b() {
        return this.f81089b;
    }

    /* JADX INFO: renamed from: c */
    public final C20164a m77334c() {
        return this.f81088a;
    }

    /* JADX INFO: renamed from: d */
    public abstract String mo77326d() throws C17678m, C17673h;
}
