package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.google.android.material.internal.y */
/* JADX INFO: loaded from: classes4.dex */
public class C10414y {

    /* JADX INFO: renamed from: com.google.android.material.internal.y$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static Rect m60797a(WindowManager windowManager) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            Rect rect = new Rect();
            rect.right = point.x;
            rect.bottom = point.y;
            return rect;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.internal.y$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Rect m60798a(WindowManager windowManager) {
            return windowManager.getCurrentWindowMetrics().getBounds();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Rect m60796a(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return Build.VERSION.SDK_INT >= 30 ? b.m60798a(windowManager) : a.m60797a(windowManager);
    }
}
