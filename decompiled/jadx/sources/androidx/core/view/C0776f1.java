package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.ViewConfiguration;
import com.baidu.p055ar.constants.HttpConstants;
import java.util.Objects;
import p630t1.InterfaceC18596j;

/* JADX INFO: renamed from: androidx.core.view.f1 */
/* JADX INFO: loaded from: classes.dex */
public final class C0776f1 {

    /* JADX INFO: renamed from: androidx.core.view.f1$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static float m4165a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledHorizontalScrollFactor();
        }

        /* JADX INFO: renamed from: b */
        public static float m4166b(ViewConfiguration viewConfiguration) {
            return viewConfiguration.getScaledVerticalScrollFactor();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f1$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static boolean m4167a(ViewConfiguration viewConfiguration) {
            return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f1$c */
    public static class c {
        /* JADX INFO: renamed from: a */
        public static int m4168a(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMaximumFlingVelocity(i10, i11, i12);
        }

        /* JADX INFO: renamed from: b */
        public static int m4169b(ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
            return viewConfiguration.getScaledMinimumFlingVelocity(i10, i11, i12);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m4155a(Resources resources, int i10, InterfaceC18596j<Integer> interfaceC18596j, int i11) {
        int dimensionPixelSize;
        if (i10 != -1) {
            return (i10 == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i10)) < 0) ? i11 : dimensionPixelSize;
        }
        return interfaceC18596j.get().intValue();
    }

    /* JADX INFO: renamed from: b */
    public static int m4156b(Resources resources, String str, String str2) {
        return resources.getIdentifier(str, str2, HttpConstants.OS_TYPE_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static int m4157c(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return m4156b(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static int m4158d(Resources resources, int i10, int i11) {
        if (i10 == 4194304 && i11 == 26) {
            return m4156b(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen");
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public static float m4159e(ViewConfiguration viewConfiguration, Context context) {
        return a.m4165a(viewConfiguration);
    }

    /* JADX INFO: renamed from: f */
    public static int m4160f(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m4168a(viewConfiguration, i10, i11, i12);
        }
        if (!m4163i(i10, i11, i12)) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int iM4157c = m4157c(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return m4155a(resources, iM4157c, new InterfaceC18596j() { // from class: androidx.core.view.d1
            @Override // p630t1.InterfaceC18596j
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: g */
    public static int m4161g(Context context, final ViewConfiguration viewConfiguration, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 34) {
            return c.m4169b(viewConfiguration, i10, i11, i12);
        }
        if (!m4163i(i10, i11, i12)) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int iM4158d = m4158d(resources, i12, i11);
        Objects.requireNonNull(viewConfiguration);
        return m4155a(resources, iM4158d, new InterfaceC18596j() { // from class: androidx.core.view.e1
            @Override // p630t1.InterfaceC18596j
            public final Object get() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: h */
    public static float m4162h(ViewConfiguration viewConfiguration, Context context) {
        return a.m4166b(viewConfiguration);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m4163i(int i10, int i11, int i12) {
        InputDevice device = InputDevice.getDevice(i10);
        return (device == null || device.getMotionRange(i11, i12) == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m4164j(ViewConfiguration viewConfiguration, Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.m4167a(viewConfiguration);
        }
        Resources resources = context.getResources();
        int iM4156b = m4156b(resources, "config_showMenuShortcutsWhenKeyboardPresent", "bool");
        return iM4156b != 0 && resources.getBoolean(iM4156b);
    }
}
