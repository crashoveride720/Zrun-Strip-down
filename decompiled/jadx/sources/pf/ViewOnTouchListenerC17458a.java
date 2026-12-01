package pf;

import android.R;
import android.app.Dialog;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* JADX INFO: renamed from: pf.a */
/* JADX INFO: loaded from: classes4.dex */
public class ViewOnTouchListenerC17458a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final Dialog f89038a;

    /* JADX INFO: renamed from: b */
    public final int f89039b;

    /* JADX INFO: renamed from: c */
    public final int f89040c;

    /* JADX INFO: renamed from: d */
    public final int f89041d;

    public ViewOnTouchListenerC17458a(Dialog dialog, Rect rect) {
        this.f89038a = dialog;
        this.f89039b = rect.left;
        this.f89040c = rect.top;
        this.f89041d = ViewConfiguration.get(dialog.getContext()).getScaledWindowTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View viewFindViewById = view.findViewById(R.id.content);
        int left = this.f89039b + viewFindViewById.getLeft();
        int width = viewFindViewById.getWidth() + left;
        int top = this.f89040c + viewFindViewById.getTop();
        if (new RectF(left, top, width, viewFindViewById.getHeight() + top).contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        if (motionEvent.getAction() == 1) {
            motionEventObtain.setAction(4);
        }
        if (Build.VERSION.SDK_INT < 28) {
            motionEventObtain.setAction(0);
            int i10 = this.f89041d;
            motionEventObtain.setLocation((-i10) - 1, (-i10) - 1);
        }
        view.performClick();
        return this.f89038a.onTouchEvent(motionEventObtain);
    }
}
