package p372hg;

import android.os.IBinder;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: hg.b */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC14318b {

    /* JADX INFO: renamed from: hg.b$a */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract AbstractC14318b mo75087a();

        /* JADX INFO: renamed from: b */
        public abstract a mo75088b(Map<String, String> map);

        /* JADX INFO: renamed from: c */
        public abstract a mo75089c(String str);

        /* JADX INFO: renamed from: d */
        public abstract a mo75090d(String str);

        /* JADX INFO: renamed from: e */
        public abstract a mo75091e(IBinder iBinder);
    }

    /* JADX INFO: renamed from: a */
    public static a m75082a() {
        C14356u c14356u = new C14356u();
        c14356u.mo75088b(Collections.EMPTY_MAP);
        return c14356u;
    }

    /* JADX INFO: renamed from: b */
    public abstract Map<String, String> mo75083b();

    /* JADX INFO: renamed from: c */
    public abstract String mo75084c();

    /* JADX INFO: renamed from: d */
    public abstract String mo75085d();

    /* JADX INFO: renamed from: e */
    public abstract IBinder mo75086e();
}
