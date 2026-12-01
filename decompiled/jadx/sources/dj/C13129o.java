package dj;

/* JADX INFO: renamed from: dj.o */
/* JADX INFO: loaded from: classes2.dex */
public class C13129o {
    /* JADX INFO: renamed from: a */
    public static int m70577a(Object obj) {
        return m70578b(obj, 0);
    }

    /* JADX INFO: renamed from: b */
    public static int m70578b(Object obj, int i10) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(".") ? Integer.valueOf(strTrim.substring(0, strTrim.lastIndexOf("."))).intValue() : Integer.valueOf(strTrim).intValue();
            } catch (Exception unused) {
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static long m70579c(Object obj) {
        return m70580d(obj, 0L);
    }

    /* JADX INFO: renamed from: d */
    public static long m70580d(Object obj, long j10) {
        if (obj != null) {
            try {
                String strTrim = obj.toString().trim();
                return strTrim.contains(".") ? Long.valueOf(strTrim.substring(0, strTrim.lastIndexOf("."))).longValue() : Long.valueOf(strTrim).longValue();
            } catch (Exception unused) {
            }
        }
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public static String m70581e(Object obj) {
        try {
            return obj.toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
