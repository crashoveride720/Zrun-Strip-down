package com.baidu.navisdk.ugc.utils;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.o */
/* JADX INFO: loaded from: classes2.dex */
public class C6624o {

    /* JADX INFO: renamed from: com.baidu.navisdk.ugc.utils.o$a */
    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f31318a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f31319b;

        public a(View view, int i10) {
            this.f31318a = view;
            this.f31319b = i10;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            View view2 = this.f31318a;
            Drawable drawable = view2 instanceof ImageView ? ((ImageView) view2).getDrawable() : null;
            if (drawable == null) {
                drawable = this.f31318a.getBackground();
            }
            if (drawable == null) {
                return false;
            }
            if (motionEvent.getAction() == 0) {
                drawable.setColorFilter(this.f31319b, PorterDuff.Mode.MULTIPLY);
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                drawable.clearColorFilter();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m33298a(View view, View view2, int i10) {
        if (view2 == null || view == null) {
            return;
        }
        view.setOnTouchListener(new a(view2, i10));
    }
}
