package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: renamed from: androidx.core.view.d0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0766d0 {
    /* JADX INFO: renamed from: a */
    public static boolean m4130a(MotionEvent motionEvent, int i10) {
        return (motionEvent.getSource() & i10) == i10;
    }
}
