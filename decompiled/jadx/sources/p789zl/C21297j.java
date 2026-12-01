package p789zl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: zl.j */
/* JADX INFO: loaded from: classes5.dex */
public class C21297j {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f103159a;

    /* JADX INFO: renamed from: b */
    public static final SimpleDateFormat f103160b;

    /* JADX INFO: renamed from: c */
    public static final SimpleDateFormat f103161c;

    static {
        Locale locale = Locale.ENGLISH;
        f103159a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        f103160b = new SimpleDateFormat("yyyy-MM-dd", locale);
        f103161c = new SimpleDateFormat("HH:mm:ss", locale);
    }

    /* JADX INFO: renamed from: a */
    public static String m99242a(Date date, String str) {
        if (date == null) {
            return null;
        }
        if (str == null || str.length() == 0) {
            str = "yyyy-MM-dd HH:mm:ss";
        }
        return new SimpleDateFormat(str, Locale.ENGLISH).format(date);
    }

    /* JADX INFO: renamed from: b */
    public static Date m99243b() {
        return new Date();
    }
}
