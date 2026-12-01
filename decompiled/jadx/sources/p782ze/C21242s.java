package p782ze;

import com.umeng.analytics.pro.C11759a0;
import org.bouncycastle.util.C17356a;
import p515od.C16755h;

/* JADX INFO: renamed from: ze.s */
/* JADX INFO: loaded from: classes4.dex */
public final class C21242s {
    /* JADX INFO: renamed from: a */
    public static void m99056a(boolean z10) {
        if (z10) {
            return;
        }
        C11759a0.m64510a();
    }

    /* JADX INFO: renamed from: b */
    public static int m99057b(int i10, int i11, String str) {
        String strM99061a;
        if (i10 >= 0 && i10 < i11) {
            return i10;
        }
        if (i10 < 0) {
            strM99061a = C21243t.m99061a("%s (%s) must not be negative", "index", Integer.valueOf(i10));
        } else {
            if (i11 < 0) {
                C16755h.m83887a(String.valueOf(i11).length() + 15, "negative size: ", i11);
                return 0;
            }
            strM99061a = C21243t.m99061a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IndexOutOfBoundsException(strM99061a);
    }

    /* JADX INFO: renamed from: c */
    public static int m99058c(int i10, int i11, String str) {
        if (i10 >= 0 && i10 <= i11) {
            return i10;
        }
        C17356a.m84810a(m99060e(i10, i11, "index"));
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public static void m99059d(int i10, int i11, int i12) {
        String strM99060e;
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            if (i10 < 0 || i10 > i12) {
                strM99060e = m99060e(i10, i12, "start index");
            } else {
                strM99060e = (i11 < 0 || i11 > i12) ? m99060e(i11, i12, "end index") : C21243t.m99061a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
            }
            throw new IndexOutOfBoundsException(strM99060e);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m99060e(int i10, int i11, String str) {
        if (i10 < 0) {
            return C21243t.m99061a("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return C21243t.m99061a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        C16755h.m83887a(String.valueOf(i11).length() + 15, "negative size: ", i11);
        return null;
    }
}
