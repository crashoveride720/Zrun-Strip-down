package dj;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: renamed from: dj.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C13128n {

    /* JADX INFO: renamed from: a */
    public static long f73822a;

    /* JADX INFO: renamed from: a */
    public static boolean m70575a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f73822a < 1500) {
            return true;
        }
        f73822a = jCurrentTimeMillis;
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static void m70576b(Context context, String str) {
        if (m70575a()) {
            return;
        }
        Toast.makeText(context.getApplicationContext(), str, 0).show();
    }
}
