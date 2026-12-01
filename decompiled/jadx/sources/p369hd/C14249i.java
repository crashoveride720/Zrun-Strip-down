package p369hd;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.regex.Pattern;
import p456ld.C15681b0;
import p456ld.C15703m0;
import p640tb.C18798j2;

/* JADX INFO: renamed from: hd.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C14249i {

    /* JADX INFO: renamed from: a */
    public static final Pattern f78756a = Pattern.compile("^NOTE([ \t].*)?$");

    /* JADX INFO: renamed from: a */
    public static boolean m74965a(C15681b0 c15681b0) {
        String strM80451p = c15681b0.m80451p();
        return strM80451p != null && strM80451p.startsWith("WEBVTT");
    }

    /* JADX INFO: renamed from: b */
    public static float m74966b(String str) throws NumberFormatException {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    /* JADX INFO: renamed from: c */
    public static long m74967c(String str) throws NumberFormatException {
        String[] strArrM80588G0 = C15703m0.m80588G0(str, "\\.");
        long j10 = 0;
        for (String str2 : C15703m0.m80586F0(strArrM80588G0[0], SystemInfoUtil.COLON)) {
            j10 = (j10 * 60) + Long.parseLong(str2);
        }
        long j11 = j10 * 1000;
        if (strArrM80588G0.length == 2) {
            j11 += Long.parseLong(strArrM80588G0[1]);
        }
        return j11 * 1000;
    }

    /* JADX INFO: renamed from: d */
    public static void m74968d(C15681b0 c15681b0) throws C18798j2 {
        int iM80440e = c15681b0.m80440e();
        if (m74965a(c15681b0)) {
            return;
        }
        c15681b0.m80434P(iM80440e);
        String strValueOf = String.valueOf(c15681b0.m80451p());
        throw C18798j2.m91184a(strValueOf.length() != 0 ? "Expected WEBVTT. Got ".concat(strValueOf) : new String("Expected WEBVTT. Got "), null);
    }
}
