package com.baidu.navisdk.p159ui.util;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.util.j */
/* JADX INFO: loaded from: classes3.dex */
public class C7088j extends ContextWrapper {

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.j$a */
    public class a extends ContextWrapper {
        public a(Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            return str.equals("window") ? new b(C7088j.this, (WindowManager) getBaseContext().getSystemService("window")) : super.getSystemService(str);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.util.j$b */
    public class b implements WindowManager {

        /* JADX INFO: renamed from: a */
        private WindowManager f34566a;

        public b(C7088j c7088j, WindowManager windowManager) {
            this.f34566a = windowManager;
        }

        @Override // android.view.ViewManager
        public void addView(View view, ViewGroup.LayoutParams layoutParams) {
            try {
                this.f34566a.addView(view, layoutParams);
            } catch (WindowManager.BadTokenException e10) {
                e10.printStackTrace();
            } catch (RuntimeException e11) {
                e11.printStackTrace();
            }
        }

        @Override // android.view.WindowManager
        public Display getDefaultDisplay() {
            return this.f34566a.getDefaultDisplay();
        }

        @Override // android.view.ViewManager
        public void removeView(View view) {
            this.f34566a.removeView(view);
        }

        @Override // android.view.WindowManager
        public void removeViewImmediate(View view) {
            this.f34566a.removeViewImmediate(view);
        }

        @Override // android.view.ViewManager
        public void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
            this.f34566a.updateViewLayout(view, layoutParams);
        }
    }

    public C7088j(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37842a() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        String str = Build.MODEL;
        return "SM-G9550".equals(str) || "SM-G9500".equals(str) || "SM-G9650".equals(str) || "MI 6".equals(str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        return new a(getBaseContext());
    }
}
