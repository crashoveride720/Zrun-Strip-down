package p671v2;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p631t2.C18598a;
import p631t2.C18642w;

/* JADX INFO: renamed from: v2.x */
/* JADX INFO: loaded from: classes.dex */
public final class C19200x {

    /* JADX INFO: renamed from: a */
    public static final Pattern f97096a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b */
    public static final Pattern f97097b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* JADX INFO: renamed from: a */
    public static String m92730a(long j10, long j11) {
        if (j10 == 0 && j11 == -1) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("bytes=");
        sb2.append(j10);
        sb2.append("-");
        if (j11 != -1) {
            sb2.append((j10 + j11) - 1);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static long m92731b(String str, String str2) {
        long j10;
        if (TextUtils.isEmpty(str)) {
            j10 = -1;
        } else {
            try {
                j10 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                C18642w.m90339d("HttpUtil", "Unexpected Content-Length [" + str + "]");
                j10 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j10;
        }
        Matcher matcher = f97096a.matcher(str2);
        if (!matcher.matches()) {
            return j10;
        }
        try {
            long j11 = (Long.parseLong((String) C18598a.m90016e(matcher.group(2))) - Long.parseLong((String) C18598a.m90016e(matcher.group(1)))) + 1;
            if (j10 < 0) {
                return j11;
            }
            if (j10 == j11) {
                return j10;
            }
            C18642w.m90344i("HttpUtil", "Inconsistent headers [" + str + "] [" + str2 + "]");
            return Math.max(j10, j11);
        } catch (NumberFormatException unused2) {
            C18642w.m90339d("HttpUtil", "Unexpected Content-Range [" + str2 + "]");
            return j10;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m92732c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f97097b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) C18598a.m90016e(matcher.group(1)));
        }
        return -1L;
    }
}
