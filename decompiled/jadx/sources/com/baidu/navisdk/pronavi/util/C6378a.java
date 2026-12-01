package com.baidu.navisdk.pronavi.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.baidu.navisdk.comapi.setting.BNCommSettingManager;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.comapi.setting.SettingParams;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.C4666b;
import com.baidu.navisdk.module.cloudconfig.C5032a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.util.C7085g;
import com.baidu.navisdk.util.common.C7290t;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.util.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C6378a {

    /* JADX INFO: renamed from: b */
    private static boolean f29434b;

    /* JADX INFO: renamed from: c */
    private static boolean f29435c;

    /* JADX INFO: renamed from: d */
    private static int f29436d;

    /* JADX INFO: renamed from: e */
    private static int f29437e;

    /* JADX INFO: renamed from: h */
    private static boolean f29440h;

    /* JADX INFO: renamed from: i */
    private static boolean f29441i;

    /* JADX INFO: renamed from: a */
    public static final C6378a f29433a = new C6378a();

    /* JADX INFO: renamed from: f */
    private static int f29438f = ScreenUtil.getInstance().getWidthPixels();

    /* JADX INFO: renamed from: g */
    private static int f29439g = ScreenUtil.getInstance().getHeightPixels();

    private C6378a() {
    }

    /* JADX INFO: renamed from: b */
    private final boolean m31085b(int i10) {
        return i10 == 1 || i10 == 7 || i10 == 12;
    }

    /* JADX INFO: renamed from: p */
    private final boolean m31086p() {
        return C6784b.m34169g0().m34175E() && !C4627a.m20760i().m20768c();
    }

    /* JADX INFO: renamed from: q */
    private final boolean m31087q() {
        return ((float) ScreenUtil.getInstance().getWidthPixels()) / ((float) ScreenUtil.getInstance().getHeightPixels()) > C5032a.m23099b().m23100a("carlink_wide_screen", 2.4f);
    }

    /* JADX INFO: renamed from: r */
    private final boolean m31088r() {
        return C6784b.m34169g0().m34176F() && !C4627a.m20760i().m20768c() && C7290t.m38292h();
    }

    /* JADX INFO: renamed from: a */
    public final Configuration m31093a(Configuration configuration, Activity activity) {
        Resources resources;
        configuration.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("transformConfigurationIfNeed: ");
            sb2.append(configuration);
            sb2.append(", ");
            sb2.append(C4666b.m21094y());
            sb2.append(", ");
            sb2.append(ScreenUtil.getInstance().getStatusBarHeightFullScreen(activity));
            sb2.append(", ");
            sb2.append((activity == null || (resources = activity.getResources()) == null) ? null : resources.getDisplayMetrics());
            sb2.append((char) 65292);
            sb2.append(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_1000dp));
            enumC7268i.m38122e("RGScreenConfigUtil", sb2.toString());
        }
        if (!C5032a.m23099b().m23105a("is_open_wide_screen", true)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGScreenConfigUtil", "close wide screen adaption");
            }
            int i10 = configuration.orientation;
            f29436d = i10;
            f29437e = i10;
            f29435c = false;
            f29434b = false;
            f29441i = false;
            return configuration;
        }
        f29434b = f29435c;
        boolean zM31084a = m31084a(configuration);
        f29435c = zM31084a;
        if (zM31084a) {
            f29441i = C7085g.f34560a.m37836a(activity);
        }
        int i11 = configuration.orientation;
        f29436d = i11;
        boolean z10 = f29435c;
        int i12 = z10 ? 2 : i11;
        f29437e = i12;
        if (z10 && i11 != i12) {
            if (enumC7268i.m38120d()) {
                StringBuilder sb3 = new StringBuilder("transformConfigurationIfNeed requestedOrientation: ");
                sb3.append(activity != null ? Integer.valueOf(activity.getRequestedOrientation()) : null);
                enumC7268i.m38122e("RGScreenConfigUtil", sb3.toString());
            }
            m31083a(activity, f29436d);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenConfigUtil", "transformConfigurationIfNeed: sys:" + f29436d + ", ui:" + f29437e);
        }
        if (configuration.orientation == f29437e) {
            return configuration;
        }
        Configuration configuration2 = new Configuration(configuration);
        configuration2.orientation = f29437e;
        return configuration2;
    }

    /* JADX INFO: renamed from: c */
    public final int m31098c(Context context) {
        context.getClass();
        return ScreenUtil.getInstance().getDefaultWidth(context);
    }

    /* JADX INFO: renamed from: d */
    public final int m31099d() {
        return f29437e == f29436d ? ScreenUtil.getInstance().getHeightPixels() : ScreenUtil.getInstance().getWidthPixels();
    }

    /* JADX INFO: renamed from: e */
    public final void m31102e(Context context) {
        context.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenConfigUtil", "initScreenConfig: ");
        }
        ScreenUtil.getInstance().init(context);
    }

    /* JADX INFO: renamed from: f */
    public final int m31103f() {
        return m31082a(this, null, 1, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m31106g(Context context) {
        C7085g c7085g = C7085g.f34560a;
        f29440h = c7085g.m37838c(context);
        if (m31088r()) {
            f29440h = C5032a.m23099b().m23105a("hicar_use_icarmode", false);
        } else if (m31086p()) {
            boolean zM23105a = C5032a.m23099b().m23105a("carlink_use_icarmode", true);
            f29440h = zM23105a;
            if (zM23105a && m31087q()) {
                f29440h = false;
            }
        } else if (m31107h()) {
            f29440h = C5032a.m23099b().m23105a("carlife_use_icarmode", true);
        } else if (c7085g.m37837b(context)) {
            f29440h = true;
        }
        BNCommSettingManager.getInstance().setICar(f29440h);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenConfigUtil", "RGFoldableDeviceUtil, isFoldableDevice:" + f29441i + ", isICar:" + f29440h);
        }
        if (enumC7268i.m38117c() && BNSettingManager.getBoolean(SettingParams.Key.ICAR_PHONE_SWITCH, false)) {
            f29440h = true;
        }
    }

    /* JADX INFO: renamed from: h */
    public final boolean m31107h() {
        return C4627a.m20760i().m20768c();
    }

    /* JADX INFO: renamed from: i */
    public final boolean m31108i() {
        return C4627a.m20760i().m20768c() || C6784b.m34169g0().m34175E();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m31109j() {
        return f29441i && f29435c != f29434b;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m31110k() {
        return f29440h;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m31111l() {
        if (BNSettingManager.isLargeScreenDebugEnabled()) {
            return true;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGScreenConfigUtil", "mRootViewWidth: " + f29438f + ", mRootViewHeight: " + f29439g);
        }
        int i10 = f29438f;
        return i10 > 0 && f29436d == 2 && ((double) (((float) f29439g) / ((float) i10))) >= 2.5d;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m31112m() {
        return f29437e != 2;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m31113n() {
        return f29435c;
    }

    /* JADX INFO: renamed from: o */
    public final void m31114o() {
    }

    /* JADX INFO: renamed from: f */
    public final boolean m31104f(Context context) {
        return f29441i;
    }

    /* JADX INFO: renamed from: c */
    public final int m31097c() {
        return ScreenUtil.getInstance().getAbsoluteHeight();
    }

    /* JADX INFO: renamed from: b */
    public final int m31096b(Context context) {
        context.getClass();
        return ScreenUtil.getInstance().getDefaultHeight(context);
    }

    /* JADX INFO: renamed from: b */
    public final int m31095b() {
        if (f29437e == f29436d) {
            return f29438f;
        }
        return f29439g;
    }

    /* JADX INFO: renamed from: d */
    public final int m31100d(Context context) {
        return ScreenUtil.getInstance().getStatusBarHeightFullScreen(context);
    }

    /* JADX INFO: renamed from: e */
    public final int m31101e() {
        if (f29437e == f29436d) {
            return ScreenUtil.getInstance().getWidthPixels();
        }
        return ScreenUtil.getInstance().getHeightPixels();
    }

    /* JADX INFO: renamed from: g */
    public final int m31105g() {
        return f29437e;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m31084a(Configuration configuration) {
        int i10;
        int i11 = configuration.screenHeightDp;
        if (i11 != 0 && (i10 = configuration.screenWidthDp) != 0) {
            float f10 = i10;
            float f11 = i11;
            float f12 = ((f10 * 1.0f) / f11) * 1.0f;
            float f13 = ((f11 * 1.0f) / f10) * 1.0f;
            float fM23100a = C5032a.m23099b().m23100a("wide_screen_scale", 0.8f);
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                StringBuilder sb2 = new StringBuilder("isWideScreen = ");
                sb2.append(f12 >= fM23100a && f13 >= fM23100a);
                sb2.append(" screenWidthDp = ");
                sb2.append(configuration.screenWidthDp);
                sb2.append(" screenHeightDp = ");
                sb2.append(configuration.screenHeightDp);
                sb2.append(" portScale = ");
                sb2.append(f12);
                sb2.append(" landScale = ");
                sb2.append(f13);
                enumC7268i.m38122e("RGScreenConfigUtil", sb2.toString());
            }
            if (f12 >= fM23100a && f13 >= fM23100a) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final int m31089a() {
        if (f29437e == f29436d) {
            return f29439g;
        }
        return f29438f;
    }

    /* JADX INFO: renamed from: a */
    public final int m31092a(Context context) {
        context.getClass();
        return context.getResources().getConfiguration().orientation;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m31094a(int i10, int i11) {
        if (i10 == 0 || i11 == 0) {
            return false;
        }
        if (i10 == f29438f && f29439g == i11) {
            return false;
        }
        f29438f = i10;
        f29439g = i11;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return true;
        }
        enumC7268i.m38122e("RGScreenConfigUtil", "updateRootViewSize: " + f29438f + ':' + f29439g);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private final void m31083a(Activity activity, int i10) {
        if (activity != null && m31085b(activity.getRequestedOrientation())) {
            int i11 = activity.getResources().getDisplayMetrics().heightPixels;
            int i12 = activity.getResources().getDisplayMetrics().widthPixels;
            if (i10 == 2) {
                if (i12 < i11) {
                    f29436d = 1;
                }
            } else if (i11 < i12) {
                f29436d = 2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m31082a(C6378a c6378a, Activity activity, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            activity = C4665a.m20958c().m20961b();
        }
        return c6378a.m31091a(activity);
    }

    /* JADX INFO: renamed from: a */
    public final int m31091a(Activity activity) {
        return ScreenUtil.getInstance().getStatusBarHeight(activity);
    }

    /* JADX INFO: renamed from: a */
    public final int m31090a(int i10) {
        return (int) ((ScreenUtil.getInstance().getDensity() * i10) + 0.5f);
    }
}
