package com.zijun.zrun.p266ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.kongzue.dialogx.interfaces.ScrollController;

/* JADX INFO: loaded from: classes5.dex */
public final class SCWebView extends WebView implements ScrollController {

    /* JADX INFO: renamed from: a */
    public boolean f72828a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SCWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    public final boolean getLockScroll() {
        return this.f72828a;
    }

    @Override // com.kongzue.dialogx.interfaces.ScrollController
    public int getScrollDistance() {
        return getScrollY();
    }

    @Override // com.kongzue.dialogx.interfaces.ScrollController
    public boolean isCanScroll() {
        return true;
    }

    @Override // com.kongzue.dialogx.interfaces.ScrollController
    public boolean isLockScroll() {
        return this.f72828a;
    }

    @Override // com.kongzue.dialogx.interfaces.ScrollController
    public void lockScroll(boolean z10) {
        this.f72828a = z10;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        if (this.f72828a) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setLockScroll(boolean z10) {
        this.f72828a = z10;
    }
}
