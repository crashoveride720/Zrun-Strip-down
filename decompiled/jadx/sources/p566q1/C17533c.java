package p566q1;

import android.os.Build;
import android.os.Bundle;

/* JADX INFO: renamed from: q1.c */
/* JADX INFO: loaded from: classes.dex */
public final class C17533c {

    /* JADX INFO: renamed from: q1.c$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static <T> T m85570a(Bundle bundle, String str, Class<T> cls) {
            return (T) bundle.getParcelable(str, cls);
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> T m85569a(Bundle bundle, String str, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return (T) a.m85570a(bundle, str, cls);
        }
        T t10 = (T) bundle.getParcelable(str);
        if (cls.isInstance(t10)) {
            return t10;
        }
        return null;
    }
}
