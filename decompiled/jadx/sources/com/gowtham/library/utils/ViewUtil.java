package com.gowtham.library.utils;

import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.TypedValue;
import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.C15504g0;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewUtil {
    public static final ViewUtil INSTANCE = new ViewUtil();

    private ViewUtil() {
    }

    /* JADX INFO: renamed from: a */
    public static void m61699a(C15504g0 c15504g0, View view, View view2, View view3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        c15504g0.getClass();
        view.getClass();
        view2.getClass();
        if (c15504g0.f83328a) {
            return;
        }
        c15504g0.f83328a = true;
        ArrayList arrayList = new ArrayList();
        int top = view.getTop();
        ViewUtil viewUtil = INSTANCE;
        arrayList.add(new Rect(0, top - viewUtil.getToPx(20), view2.getWidth(), view.getBottom() + viewUtil.getToPx(20)));
        if (Build.VERSION.SDK_INT >= 29) {
            view2.setSystemGestureExclusionRects(arrayList);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m61700b(final View view, final C15504g0 c15504g0, final View view2) {
        view.getClass();
        c15504g0.getClass();
        view2.getClass();
        view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.gowtham.library.utils.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view3, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                ViewUtil.m61699a(c15504g0, view2, view, view3, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
    }

    public static final int dpToPx(int i10) {
        return (int) TypedValue.applyDimension(1, i10, Resources.getSystem().getDisplayMetrics());
    }

    public static final void systemGestureExclusionRects(final View view, final View view2) {
        view.getClass();
        view2.getClass();
        final C15504g0 c15504g0 = new C15504g0();
        view.post(new Runnable() { // from class: com.gowtham.library.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                ViewUtil.m61700b(view, c15504g0, view2);
            }
        });
    }

    public final int getToPx(Number number) {
        number.getClass();
        return (int) TypedValue.applyDimension(1, number.floatValue(), Resources.getSystem().getDisplayMetrics());
    }
}
