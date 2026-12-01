package p630t1;

import com.baidu.p057b.C3582i;
import java.util.Objects;

/* JADX INFO: renamed from: t1.c */
/* JADX INFO: loaded from: classes.dex */
public class C18589c {
    /* JADX INFO: renamed from: a */
    public static boolean m89993a(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    /* JADX INFO: renamed from: b */
    public static int m89994b(Object... objArr) {
        return Objects.hash(objArr);
    }

    /* JADX INFO: renamed from: c */
    public static <T> T m89995c(T t10) {
        t10.getClass();
        return t10;
    }

    /* JADX INFO: renamed from: d */
    public static <T> T m89996d(T t10, String str) {
        if (t10 != null) {
            return t10;
        }
        C3582i.m15514a(str);
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m89997e(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
