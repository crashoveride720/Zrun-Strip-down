package p781zd;

import ae.C0195o;
import android.content.Context;
import android.os.StrictMode;
import com.google.android.gms.internal.ads.al0;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: zd.d1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21147d1 {
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static Object m98796a(Context context, Callable callable) {
        try {
            StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
            try {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
                return callable.call();
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        } catch (Throwable th2) {
            C0195o.m905d("Unexpected exception.", th2);
            al0.m46323c(context).mo46331b(th2, "StrictModeUtil.runWithLaxStrictMode");
            return null;
        }
    }
}
