package p014aj;

import android.annotation.TargetApi;
import android.view.View;

/* JADX INFO: renamed from: aj.a */
/* JADX INFO: loaded from: classes2.dex */
public class C0236a {
    /* JADX INFO: renamed from: a */
    public static void m1154a(View view, Runnable runnable) {
        m1155b(view, runnable);
    }

    @TargetApi(16)
    /* JADX INFO: renamed from: b */
    public static void m1155b(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }
}
