package dj;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: dj.e */
/* JADX INFO: loaded from: classes2.dex */
public class C13119e {

    /* JADX INFO: renamed from: a */
    public static SimpleDateFormat f73812a = new SimpleDateFormat("yyyyMMdd_HHmmssSS");

    /* JADX INFO: renamed from: a */
    public static int m70499a(long j10) {
        try {
            return (int) Math.abs(C13129o.m70579c(String.valueOf(System.currentTimeMillis()).substring(0, 10)) - j10);
        } catch (Exception e10) {
            e10.printStackTrace();
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m70500b(long j10) {
        long j11 = j10 / 60000;
        return String.format(Locale.getDefault(), "%02d:%02d", Long.valueOf(j11), Long.valueOf((j10 / 1000) - TimeUnit.MINUTES.toSeconds(j11)));
    }

    /* JADX INFO: renamed from: c */
    public static String m70501c() {
        return f73812a.format(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: d */
    public static String m70502d(String str) {
        return str + f73812a.format(Long.valueOf(System.currentTimeMillis()));
    }
}
