package com.google.android.gms.internal.ads;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.google.android.gms.internal.ads.cl */
/* JADX INFO: loaded from: classes4.dex */
public final class C8860cl {
    /* JADX INFO: renamed from: a */
    public static C9268nj m47823a(C8785ak c8785ak) {
        long j10;
        boolean z10;
        long j11;
        long j12;
        long j13;
        long j14;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Map map = c8785ak.f42808c;
        if (map == null) {
            return null;
        }
        String str = (String) map.get("Date");
        long jM47824b = str != null ? m47824b(str) : 0L;
        String str2 = (String) map.get("Cache-Control");
        int i10 = 0;
        if (str2 != null) {
            String[] strArrSplit = str2.split(SystemInfoUtil.COMMA, 0);
            z10 = false;
            j11 = 0;
            j12 = 0;
            while (i10 < strArrSplit.length) {
                String strTrim = strArrSplit[i10].trim();
                if (strTrim.equals("no-cache") || strTrim.equals("no-store")) {
                    return null;
                }
                if (strTrim.startsWith("max-age=")) {
                    try {
                        j12 = Long.parseLong(strTrim.substring(8));
                    } catch (Exception unused) {
                    }
                } else if (strTrim.startsWith("stale-while-revalidate=")) {
                    j11 = Long.parseLong(strTrim.substring(23));
                } else if (strTrim.equals("must-revalidate") || strTrim.equals("proxy-revalidate")) {
                    z10 = true;
                }
                i10++;
            }
            j10 = 0;
            i10 = 1;
        } else {
            j10 = 0;
            z10 = false;
            j11 = 0;
            j12 = 0;
        }
        String str3 = (String) map.get("Expires");
        long jM47824b2 = str3 != null ? m47824b(str3) : j10;
        String str4 = (String) map.get("Last-Modified");
        long jM47824b3 = str4 != null ? m47824b(str4) : j10;
        String str5 = (String) map.get("ETag");
        if (i10 != 0) {
            long j15 = (j12 * 1000) + jCurrentTimeMillis;
            j14 = z10 ? j15 : (j11 * 1000) + j15;
            j13 = j15;
        } else {
            j13 = (jM47824b <= j10 || jM47824b2 < jM47824b) ? j10 : (jM47824b2 - jM47824b) + jCurrentTimeMillis;
            j14 = j13;
        }
        C9268nj c9268nj = new C9268nj();
        c9268nj.f53356a = c8785ak.f42807b;
        c9268nj.f53357b = str5;
        c9268nj.f53361f = j13;
        c9268nj.f53360e = j14;
        c9268nj.f53358c = jM47824b;
        c9268nj.f53359d = jM47824b3;
        c9268nj.f53362g = map;
        c9268nj.f53363h = c8785ak.f42809d;
        return c9268nj;
    }

    /* JADX INFO: renamed from: b */
    public static long m47824b(String str) {
        try {
            return m47826d("EEE, dd MMM yyyy HH:mm:ss zzz").parse(str).getTime();
        } catch (ParseException e10) {
            if ("0".equals(str) || "-1".equals(str)) {
                C9418rk.m55136a("Unable to parse dateStr: %s, falling back to 0", str);
                return 0L;
            }
            C9418rk.m55139d(e10, "Unable to parse dateStr: %s, falling back to 0", str);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m47825c(long j10) {
        return m47826d("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(j10));
    }

    /* JADX INFO: renamed from: d */
    public static SimpleDateFormat m47826d(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        return simpleDateFormat;
    }
}
