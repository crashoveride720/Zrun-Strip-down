package p567q2;

import java.util.HashSet;

/* JADX INFO: renamed from: q2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C17591x {

    /* JADX INFO: renamed from: a */
    public static final HashSet<String> f89871a = new HashSet<>();

    /* JADX INFO: renamed from: b */
    public static String f89872b = "media3.common";

    /* JADX INFO: renamed from: a */
    public static synchronized void m85906a(String str) {
        if (f89871a.add(str)) {
            f89872b += ", " + str;
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized String m85907b() {
        return f89872b;
    }
}
