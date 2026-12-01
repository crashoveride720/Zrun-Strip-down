package com.baidu.mapapi.map;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeDismissView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    WearMapView.OnDismissCallback f18938a;

    /* JADX INFO: renamed from: com.baidu.mapapi.map.SwipeDismissView$a */
    public class C3818a implements SwipeDismissTouchListener.DismissCallbacks {
        public C3818a() {
        }

        @Override // com.baidu.mapapi.map.SwipeDismissTouchListener.DismissCallbacks
        public boolean canDismiss(Object obj) {
            return true;
        }

        @Override // com.baidu.mapapi.map.SwipeDismissTouchListener.DismissCallbacks
        public void onDismiss(View view, Object obj) {
            WearMapView.OnDismissCallback onDismissCallback = SwipeDismissView.this.f18938a;
            if (onDismissCallback == null) {
                return;
            }
            onDismissCallback.onDismiss();
        }

        @Override // com.baidu.mapapi.map.SwipeDismissTouchListener.DismissCallbacks
        public void onNotify() {
            WearMapView.OnDismissCallback onDismissCallback = SwipeDismissView.this.f18938a;
            if (onDismissCallback == null) {
                return;
            }
            onDismissCallback.onNotify();
        }
    }

    public SwipeDismissView(Context context, View view) {
        super(context);
        this.f18938a = null;
        m16879a(context, view);
    }

    /* JADX INFO: renamed from: a */
    public void m16879a(Context context, View view) {
        setOnTouchListener(new SwipeDismissTouchListener(view, new Object(), new C3818a()));
    }

    public void setCallback(WearMapView.OnDismissCallback onDismissCallback) {
        this.f18938a = onDismissCallback;
    }

    public SwipeDismissView(Context context, AttributeSet attributeSet, View view) {
        super(context, attributeSet);
        this.f18938a = null;
        m16879a(context, view);
    }

    public SwipeDismissView(Context context, AttributeSet attributeSet, int i10, View view) {
        super(context, attributeSet, i10);
        this.f18938a = null;
        m16879a(context, view);
    }
}
