package p640tb;

import java.util.HashSet;

/* JADX INFO: renamed from: tb.l1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18807l1 {

    /* JADX INFO: renamed from: a */
    public static final HashSet<String> f95532a = new HashSet<>();

    /* JADX INFO: renamed from: b */
    public static String f95533b = "goog.exo.core";

    /* JADX INFO: renamed from: a */
    public static synchronized void m91339a(String str) {
        if (f95532a.add(str)) {
            String str2 = f95533b;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
            sb2.append(str2);
            sb2.append(", ");
            sb2.append(str);
            f95533b = sb2.toString();
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m91340b() {
        return f95533b;
    }
}
