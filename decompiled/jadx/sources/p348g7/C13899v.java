package p348g7;

import java.util.Locale;
import p687vo.C19614g0;

/* JADX INFO: renamed from: g7.v */
/* JADX INFO: loaded from: classes.dex */
public final class C13899v {

    /* JADX INFO: renamed from: a */
    public static final C13899v f77221a = new C13899v();

    /* JADX INFO: renamed from: a */
    public final String m73695a(String str) {
        if (C19614g0.m93923o0(str)) {
            return null;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String str2 = (String) C13900w.f77222a.get(lowerCase);
        return str2 == null ? C13901x.m73698a(lowerCase) : str2;
    }

    /* JADX INFO: renamed from: b */
    public final String m73696b(String str) {
        if (C19614g0.m93923o0(str)) {
            return null;
        }
        return m73695a(C19614g0.m93894Z0(C19614g0.m93898b1(C19614g0.m93914j1(C19614g0.m93914j1(str, '#', null, 2, null), '?', null, 2, null), '/', null, 2, null), '.', ""));
    }
}
