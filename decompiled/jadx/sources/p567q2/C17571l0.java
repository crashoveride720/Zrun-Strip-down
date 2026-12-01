package p567q2;

import androidx.media3.common.C1072a;
import java.util.Arrays;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.l0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17571l0 {

    /* JADX INFO: renamed from: f */
    public static final String f89554f = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: g */
    public static final String f89555g = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: a */
    public final int f89556a;

    /* JADX INFO: renamed from: b */
    public final String f89557b;

    /* JADX INFO: renamed from: c */
    public final int f89558c;

    /* JADX INFO: renamed from: d */
    public final C1072a[] f89559d;

    /* JADX INFO: renamed from: e */
    public int f89560e;

    public C17571l0(String str, C1072a... c1072aArr) {
        C18598a.m90012a(c1072aArr.length > 0);
        this.f89557b = str;
        this.f89559d = c1072aArr;
        this.f89556a = c1072aArr.length;
        int iM85621j = C17549a0.m85621j(c1072aArr[0].f4704o);
        this.f89558c = iM85621j == -1 ? C17549a0.m85621j(c1072aArr[0].f4703n) : iM85621j;
        m85771f();
    }

    /* JADX INFO: renamed from: c */
    public static void m85766c(String str, String str2, String str3, int i10) {
        C18642w.m90340e("TrackGroup", "", new IllegalStateException("Different " + str + " combined in one TrackGroup: '" + str2 + "' (track 0) and '" + str3 + "' (track " + i10 + ")"));
    }

    /* JADX INFO: renamed from: d */
    public static String m85767d(String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* JADX INFO: renamed from: e */
    public static int m85768e(int i10) {
        return i10 | 16384;
    }

    /* JADX INFO: renamed from: a */
    public C1072a m85769a(int i10) {
        return this.f89559d[i10];
    }

    /* JADX INFO: renamed from: b */
    public int m85770b(C1072a c1072a) {
        int i10 = 0;
        while (true) {
            C1072a[] c1072aArr = this.f89559d;
            if (i10 >= c1072aArr.length) {
                return -1;
            }
            if (c1072a == c1072aArr[i10]) {
                return i10;
            }
            i10++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C17571l0.class == obj.getClass()) {
            C17571l0 c17571l0 = (C17571l0) obj;
            if (this.f89557b.equals(c17571l0.f89557b) && Arrays.equals(this.f89559d, c17571l0.f89559d)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m85771f() {
        String strM85767d = m85767d(this.f89559d[0].f4693d);
        int iM85768e = m85768e(this.f89559d[0].f4695f);
        int i10 = 1;
        while (true) {
            C1072a[] c1072aArr = this.f89559d;
            if (i10 >= c1072aArr.length) {
                return;
            }
            boolean zEquals = strM85767d.equals(m85767d(c1072aArr[i10].f4693d));
            C1072a[] c1072aArr2 = this.f89559d;
            if (!zEquals) {
                m85766c("languages", c1072aArr2[0].f4693d, c1072aArr2[i10].f4693d, i10);
                return;
            } else {
                if (iM85768e != m85768e(c1072aArr2[i10].f4695f)) {
                    m85766c("role flags", Integer.toBinaryString(this.f89559d[0].f4695f), Integer.toBinaryString(this.f89559d[i10].f4695f), i10);
                    return;
                }
                i10++;
            }
        }
    }

    public int hashCode() {
        if (this.f89560e == 0) {
            this.f89560e = ((527 + this.f89557b.hashCode()) * 31) + Arrays.hashCode(this.f89559d);
        }
        return this.f89560e;
    }

    public String toString() {
        return this.f89557b + ": " + Arrays.toString(this.f89559d);
    }

    public C17571l0(C1072a... c1072aArr) {
        this("", c1072aArr);
    }
}
