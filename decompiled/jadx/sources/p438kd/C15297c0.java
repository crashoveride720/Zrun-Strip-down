package p438kd;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p456ld.C15678a;
import p456ld.C15710s;

/* JADX INFO: renamed from: kd.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C15297c0 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f82708a = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");

    /* JADX INFO: renamed from: b */
    public static final Pattern f82709b = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");

    /* JADX INFO: renamed from: a */
    public static String m79151a(long j10, long j11) {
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
    public static long m79152b(String str, String str2) {
        long j10;
        if (TextUtils.isEmpty(str)) {
            j10 = -1;
        } else {
            try {
                j10 = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 28);
                sb2.append("Unexpected Content-Length [");
                sb2.append(str);
                sb2.append("]");
                C15710s.m80711c("HttpUtil", sb2.toString());
                j10 = -1;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return j10;
        }
        Matcher matcher = f82708a.matcher(str2);
        if (!matcher.matches()) {
            return j10;
        }
        try {
            long j11 = (Long.parseLong((String) C15678a.m80393e(matcher.group(2))) - Long.parseLong((String) C15678a.m80393e(matcher.group(1)))) + 1;
            if (j10 < 0) {
                return j11;
            }
            if (j10 == j11) {
                return j10;
            }
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(str2).length());
            sb3.append("Inconsistent headers [");
            sb3.append(str);
            sb3.append("] [");
            sb3.append(str2);
            sb3.append("]");
            C15710s.m80717i("HttpUtil", sb3.toString());
            return Math.max(j10, j11);
        } catch (NumberFormatException unused2) {
            StringBuilder sb4 = new StringBuilder(String.valueOf(str2).length() + 27);
            sb4.append("Unexpected Content-Range [");
            sb4.append(str2);
            sb4.append("]");
            C15710s.m80711c("HttpUtil", sb4.toString());
            return j10;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m79153c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        Matcher matcher = f82709b.matcher(str);
        if (matcher.matches()) {
            return Long.parseLong((String) C15678a.m80393e(matcher.group(1)));
        }
        return -1L;
    }
}
