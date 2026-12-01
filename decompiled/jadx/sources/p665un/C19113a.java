package p665un;

import java.util.Locale;

/* JADX INFO: renamed from: un.a */
/* JADX INFO: loaded from: classes5.dex */
public class C19113a {

    /* JADX INFO: renamed from: a */
    public static Locale f96876a = Locale.CHINA;

    /* JADX INFO: renamed from: a */
    public static String m92547a(int i10) {
        String[] strArr = C19114b.f96879c;
        if (f96876a.equals(Locale.US)) {
            strArr = C19115c.f96883c;
        } else if (f96876a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C19116d.f96887c;
        }
        return (i10 <= 0 || i10 >= strArr.length) ? m92548b(1) : strArr[i10];
    }

    /* JADX INFO: renamed from: b */
    public static String m92548b(int i10) {
        String[] strArr = C19114b.f96880d;
        if (f96876a.equals(Locale.US)) {
            strArr = C19115c.f96884d;
        } else if (f96876a.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = C19116d.f96888d;
        }
        return (i10 < 0 || i10 >= strArr.length) ? "" : strArr[i10];
    }
}
