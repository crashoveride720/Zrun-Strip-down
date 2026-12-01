package p620s4;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.regex.Pattern;
import p490n6.C16412h0;
import p567q2.C17555d0;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: s4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C18361h {

    /* JADX INFO: renamed from: a */
    public static final Pattern f93755a = Pattern.compile("^NOTE([ \t].*)?$");

    /* JADX INFO: renamed from: a */
    public static boolean m89144a(C18615i0 c18615i0) {
        String strM90134w = c18615i0.m90134w();
        return strM90134w != null && strM90134w.startsWith("WEBVTT");
    }

    /* JADX INFO: renamed from: b */
    public static float m89145b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: c */
    public static long m89146c(String str) {
        String[] strArrM90407b1 = C18643w0.m90407b1(str, "\\.");
        long j10 = 0;
        for (String str2 : C18643w0.m90404a1(strArrM90407b1[0], SystemInfoUtil.COLON)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrM90407b1.length == 2) {
            String strTrim = strArrM90407b1[1].trim();
            if (strTrim.length() != 3) {
                C16412h0.m82600a("Expected 3 decimal places, got: ".concat(strTrim));
                return 0L;
            }
            j11 += Long.parseLong(strTrim);
        }
        return j11 * 1000;
    }

    /* JADX INFO: renamed from: d */
    public static void m89147d(C18615i0 c18615i0) throws C17555d0 {
        int iM90120g = c18615i0.m90120g();
        if (m89144a(c18615i0)) {
            return;
        }
        c18615i0.m90112a0(iM90120g);
        throw C17555d0.m85644a("Expected WEBVTT. Got " + c18615i0.m90134w(), null);
    }
}
