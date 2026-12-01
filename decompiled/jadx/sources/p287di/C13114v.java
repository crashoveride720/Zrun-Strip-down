package p287di;

import android.os.Looper;
import p614rp.C18248r0;

/* JADX INFO: renamed from: di.v */
/* JADX INFO: loaded from: classes4.dex */
public class C13114v {
    /* JADX INFO: renamed from: a */
    public static void m70484a() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        C18248r0.m88772a("Must be called from the main thread.");
    }
}
