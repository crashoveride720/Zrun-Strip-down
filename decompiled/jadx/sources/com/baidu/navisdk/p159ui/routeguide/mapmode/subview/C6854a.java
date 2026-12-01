package com.baidu.navisdk.p159ui.routeguide.mapmode.subview;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.statistic.userop.C7411b;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.mapmode.subview.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6854a {

    /* JADX INFO: renamed from: c */
    private static C6854a f32624c;

    /* JADX INFO: renamed from: a */
    private boolean f32625a = false;

    /* JADX INFO: renamed from: b */
    private boolean f32626b = false;

    /* JADX INFO: renamed from: a */
    public void m35417a(int i10, boolean z10, boolean z11, View... viewArr) {
        if (this.f32625a) {
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            int i11 = z10 ? statusBarHeight : 0;
            if (!z11) {
                statusBarHeight = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        if (m35414a(i10)) {
                            marginLayoutParams.leftMargin = i11;
                            marginLayoutParams.rightMargin = statusBarHeight;
                        } else {
                            marginLayoutParams.leftMargin = 0;
                            marginLayoutParams.rightMargin = 0;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35421b(int i10, boolean z10, boolean z11, View... viewArr) {
        if (this.f32625a) {
            int statusBarHeight = ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
            int i11 = z10 ? statusBarHeight : 0;
            if (!z11) {
                statusBarHeight = 0;
            }
            for (View view : viewArr) {
                if (view != null) {
                    if (m35414a(i10)) {
                        view.setPadding(i11, 0, statusBarHeight, 0);
                    } else {
                        view.setPadding(0, 0, 0, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m35424c(Activity activity) {
        WindowInsets rootWindowInsets;
        if (this.f32626b) {
            return;
        }
        this.f32626b = true;
        if (C6784b.m34169g0().m34243t() == 2) {
            this.f32625a = false;
            return;
        }
        if (activity.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism")) {
            this.f32625a = true;
        } else if (Build.VERSION.SDK_INT >= 28 && (rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets()) != null && rootWindowInsets.getDisplayCutout() != null) {
            this.f32625a = true;
            C7411b.m39083r().m39089b("1.z");
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "是否是异形屏：" + this.f32625a);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m35422b(Activity activity) {
        if (!this.f32626b || this.f32625a || activity == null) {
            return;
        }
        this.f32626b = false;
        m35424c(activity);
    }

    /* JADX INFO: renamed from: b */
    public boolean m35423b() {
        return this.f32625a && !C6378a.f29433a.m31113n();
    }

    /* JADX INFO: renamed from: a */
    public void m35418a(Activity activity) {
        this.f32626b = false;
        m35424c(activity);
    }

    /* JADX INFO: renamed from: a */
    public void m35419a(boolean z10) {
        this.f32625a = z10;
    }

    /* JADX INFO: renamed from: a */
    public int m35416a() {
        if (!this.f32625a || C6378a.f29433a.m31113n()) {
            return 0;
        }
        return ScreenUtil.getInstance().getStatusBarHeight(C6784b.m34169g0().m34220c());
    }

    /* JADX INFO: renamed from: a */
    public void m35420a(View... viewArr) {
        for (View view : viewArr) {
            if (view != null) {
                view.setPadding(0, 0, 0, 0);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m35414a(int i10) {
        return i10 == 2 && !C6378a.f29433a.m31113n();
    }

    /* JADX INFO: renamed from: c */
    public static C6854a m35415c() {
        if (f32624c == null) {
            synchronized (C6854a.class) {
                try {
                    if (f32624c == null) {
                        f32624c = new C6854a();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32624c;
    }
}
