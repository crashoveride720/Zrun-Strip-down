package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: renamed from: androidx.core.view.s */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class C0826s {

    /* JADX INFO: renamed from: a */
    public final GestureDetector f3847a;

    public C0826s(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f3847a = new GestureDetector(context, onGestureListener, handler);
    }

    /* JADX INFO: renamed from: a */
    public boolean m4295a(MotionEvent motionEvent) {
        return this.f3847a.onTouchEvent(motionEvent);
    }

    public C0826s(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }
}
