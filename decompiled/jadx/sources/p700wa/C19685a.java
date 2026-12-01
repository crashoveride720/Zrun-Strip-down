package p700wa;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import com.baidu.p055ar.constants.HttpConstants;
import p614rp.C18237m;

/* JADX INFO: renamed from: wa.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C19685a {
    /* JADX INFO: renamed from: a */
    public static final void m94162a(Activity activity, boolean z10) {
        activity.getClass();
        Window window = activity.getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        int i10 = z10 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193);
        Window window2 = activity.getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setSystemUiVisibility(i10);
    }

    /* JADX INFO: renamed from: b */
    public static final int m94163b(Context context) {
        if (context == null) {
            return 0;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", HttpConstants.OS_TYPE_VALUE);
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        Resources system = Resources.getSystem();
        system.getClass();
        return (int) TypedValue.applyDimension(1, 24, system.getDisplayMetrics());
    }

    @SuppressLint({"ObsoleteSdkInt"})
    /* JADX INFO: renamed from: c */
    public static final void m94164c(Activity activity, int i10, Boolean bool) {
        activity.getClass();
        if (i10 != 0) {
            activity.getWindow().clearFlags(67108864);
            Window window = activity.getWindow();
            window.getClass();
            View decorView = window.getDecorView();
            decorView.getClass();
            decorView.getSystemUiVisibility();
            Window window2 = activity.getWindow();
            window2.getClass();
            View decorView2 = window2.getDecorView();
            decorView2.getClass();
            decorView2.setSystemUiVisibility(0);
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            Window window3 = activity.getWindow();
            window3.getClass();
            window3.setStatusBarColor(i10);
        } else {
            activity.getWindow().clearFlags(67108864);
            Window window4 = activity.getWindow();
            window4.getClass();
            View decorView3 = window4.getDecorView();
            decorView3.getClass();
            int systemUiVisibility = decorView3.getSystemUiVisibility() | 1280;
            Window window5 = activity.getWindow();
            window5.getClass();
            View decorView4 = window5.getDecorView();
            decorView4.getClass();
            decorView4.setSystemUiVisibility(systemUiVisibility);
            activity.getWindow().addFlags(Integer.MIN_VALUE);
            Window window6 = activity.getWindow();
            window6.getClass();
            window6.setStatusBarColor(i10);
        }
        if (bool != null) {
            m94162a(activity, bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m94165d(Activity activity, View view, Boolean bool) {
        activity.getClass();
        view.getClass();
        Drawable background = view.getBackground();
        if (background instanceof ColorDrawable) {
            m94164c(activity, ((ColorDrawable) background).getColor(), bool);
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m94166e(Activity activity, int i10, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            bool = null;
        }
        m94164c(activity, i10, bool);
    }

    /* JADX INFO: renamed from: f */
    public static final void m94167f(View view, boolean z10) {
        int i10;
        view.getClass();
        if (view instanceof RelativeLayout) {
            C18237m.m88688a("Unsupported set statusPadding for RelativeLayout");
            return;
        }
        int iM94163b = m94163b(view.getContext());
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null && (i10 = layoutParams.height) > 0) {
            layoutParams.height = i10 + iM94163b;
        }
        if (z10) {
            if (view.getPaddingTop() < iM94163b) {
                return;
            }
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() - iM94163b, view.getPaddingRight(), view.getPaddingBottom());
        } else {
            if (view.getPaddingTop() >= iM94163b) {
                return;
            }
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop() + iM94163b, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m94168g(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        m94167f(view, z10);
    }
}
