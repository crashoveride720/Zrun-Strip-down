package p642ti;

import android.annotation.TargetApi;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.p259uc.crashsdk.export.LogType;
import java.lang.reflect.Field;

/* JADX INFO: renamed from: ti.b */
/* JADX INFO: loaded from: classes2.dex */
public class C18890b {
    /* JADX INFO: renamed from: a */
    public static void m91833a(Activity activity, boolean z10, boolean z11) {
        if (z10 && z11) {
            activity.getWindow().getDecorView().setSystemUiVisibility(256);
            return;
        }
        if (!z10 && !z11) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        } else {
            if (z10 || !z11) {
                return;
            }
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        }
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: b */
    public static void m91834b(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        try {
            if (!z12) {
                View decorView = activity.getWindow().getDecorView();
                if (z13) {
                    decorView.setSystemUiVisibility(8192);
                    return;
                } else {
                    decorView.setSystemUiVisibility(0);
                    return;
                }
            }
            Window window = activity.getWindow();
            if (z10 && z11) {
                if (z13) {
                    window.getDecorView().setSystemUiVisibility(LogType.UNEXP_EXIT);
                    return;
                } else {
                    window.getDecorView().setSystemUiVisibility(256);
                    return;
                }
            }
            if (!z10 && !z11) {
                if (z13) {
                    window.getDecorView().setSystemUiVisibility(9472);
                    return;
                } else {
                    window.getDecorView().setSystemUiVisibility(1280);
                    return;
                }
            }
            if (z10 || !z11) {
                return;
            }
            if (z13) {
                window.getDecorView().setSystemUiVisibility(9472);
            } else {
                window.getDecorView().setSystemUiVisibility(1280);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m91835c(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14 = false;
        if (activity != null) {
            m91833a(activity, z10, z11);
            try {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                declaredField.setAccessible(true);
                declaredField2.setAccessible(true);
                int i10 = declaredField.getInt(null);
                int i11 = declaredField2.getInt(attributes);
                declaredField2.setInt(attributes, z13 ? i10 | i11 : (~i10) & i11);
                activity.getWindow().setAttributes(attributes);
                try {
                    if (C18891c.m91838a() < 7) {
                        return true;
                    }
                    m91834b(activity, z10, z11, z12, z13);
                    return true;
                } catch (Exception unused) {
                    z14 = true;
                    m91834b(activity, z10, z11, z12, z13);
                    return z14;
                }
            } catch (Exception unused2) {
            }
        }
        return z14;
    }

    /* JADX INFO: renamed from: d */
    public static void m91836d(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        int iM91839b = C18891c.m91839b();
        if (iM91839b == 1) {
            if (C18891c.m91840c() >= 7) {
                m91834b(activity, z10, z11, z12, z13);
                return;
            } else {
                m91837e(activity, z10, z11, z12, z13);
                return;
            }
        }
        if (iM91839b == 2) {
            m91835c(activity, z10, z11, z12, z13);
        } else {
            if (iM91839b != 3) {
                return;
            }
            m91834b(activity, z10, z11, z12, z13);
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m91837e(Activity activity, boolean z10, boolean z11, boolean z12, boolean z13) {
        m91833a(activity, z10, z11);
        Class<?> cls = activity.getWindow().getClass();
        try {
            Class<?> cls2 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            int i10 = cls2.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(cls2);
            Class cls3 = Integer.TYPE;
            cls.getMethod("setExtraFlags", cls3, cls3).invoke(activity.getWindow(), Integer.valueOf(z13 ? i10 : 0), Integer.valueOf(i10));
            return true;
        } catch (Exception unused) {
            m91834b(activity, z10, z11, z12, z13);
            return false;
        }
    }
}
