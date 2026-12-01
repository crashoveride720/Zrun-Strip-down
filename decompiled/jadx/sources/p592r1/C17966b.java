package p592r1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: r1.b */
/* JADX INFO: loaded from: classes.dex */
public class C17966b {
    /* JADX INFO: renamed from: a */
    public static Handler m87582a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
