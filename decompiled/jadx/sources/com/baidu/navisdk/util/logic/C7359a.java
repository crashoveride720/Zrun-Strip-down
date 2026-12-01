package com.baidu.navisdk.util.logic;

import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.debug.SDKDebugFileUtil;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4906l;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.common.C7255b0;
import com.baidu.navisdk.util.common.C7261e0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.C7287r0;
import com.baidu.navisdk.util.common.LogUtil;
import com.hjq.permissions.Permission;

/* JADX INFO: renamed from: com.baidu.navisdk.util.logic.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7359a extends AbstractC7364f {

    /* JADX INFO: renamed from: i */
    private static final String f35097i = "a";

    /* JADX INFO: renamed from: j */
    private static C7359a f35098j;

    /* JADX INFO: renamed from: g */
    private LocationManager f35099g;

    /* JADX INFO: renamed from: h */
    private int f35100h = 1;

    private C7359a() {
    }

    /* JADX INFO: renamed from: a */
    public static int m38636a(int i10, String str) {
        if (i10 == 61) {
            return 1;
        }
        if (i10 == 161) {
            if ("wf".equalsIgnoreCase(str)) {
                return 2;
            }
            if ("cl".equalsIgnoreCase(str)) {
                return 3;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    private void m38637e(C4906l c4906l) {
        BNRouteGuider.getInstance().triggerGPSDataChange((int) (c4906l.f23359b * 100000.0d), (int) (c4906l.f23358a * 100000.0d), c4906l.f23360c, c4906l.f23362e, c4906l.f23363f, (float) c4906l.f23365h, c4906l.f23364g, c4906l.f23368k, c4906l.f23367j, 2, c4906l.f23372o, c4906l.m22379a());
    }

    /* JADX INFO: renamed from: j */
    public static synchronized C7359a m38638j() {
        try {
            if (f35098j == null) {
                f35098j = new C7359a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f35098j;
    }

    /* JADX INFO: renamed from: b */
    public void m38639b(C4906l c4906l) {
        int i10;
        if (C7255b0.m38006t() || c4906l == null) {
            return;
        }
        Bundle bundleM38264d = C7286r.m38264d(c4906l.f23359b, c4906l.f23358a);
        double d10 = bundleM38264d.getDouble("LLx");
        double d11 = bundleM38264d.getDouble("LLy");
        double d12 = c4906l.f23365h;
        float f10 = c4906l.f23360c;
        float f11 = c4906l.f23362e;
        float f12 = c4906l.f23363f;
        float f13 = c4906l.f23361d;
        int iM38636a = m38636a(c4906l.f23366i, c4906l.f23370m);
        int i11 = c4906l.f23369l;
        if (i11 == 1) {
            i10 = 1;
        } else {
            i10 = i11 == 0 ? 2 : 0;
        }
        if (this.f35100h >= 10) {
            this.f35100h = 1;
            LogUtil.m37974e("triggerStartLocationData:", "call");
        }
        this.f35100h++;
        BNRouteGuider.getInstance().triggerStartLocationData((int) (d10 * 100000.0d), (int) (d11 * 100000.0d), (float) d12, f10, f11, f12, f13, iM38636a, i10, c4906l.f23367j);
    }

    /* JADX INFO: renamed from: c */
    public void m38642c(C4906l c4906l) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(f35097i, "triggerGPSDataChangeForDriving   longitude:" + c4906l.f23359b + ", latitude:" + c4906l.f23358a + ", locType:" + c4906l.f23366i + ", satellitesNum:" + c4906l.f23364g);
            SDKDebugFileUtil.get(SDKDebugFileUtil.SYSLOC_FILENAME).add("Driving sysloc=long:" + c4906l.f23359b + ", lati:" + c4906l.f23358a + ", speed:" + c4906l.f23360c + ", direction:" + c4906l.f23362e + ", accuracy:" + c4906l.f23363f + ", bias:" + c4906l.f23361d + ", locType:" + c4906l.f23368k + ", satellitesNum:" + c4906l.f23364g + "isGcj true");
        }
        m38637e(c4906l);
    }

    /* JADX INFO: renamed from: d */
    public void m38643d(C4906l c4906l) {
        m38640b(null, c4906l);
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: f */
    public boolean mo38644f() {
        if (RouteGuideParams.getRouteGuideMode() != 2) {
            return m38691a() != null;
        }
        if (m38691a() == null) {
            return false;
        }
        return !"wf".equals(m38691a().f23370m);
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: g */
    public boolean mo38645g() {
        if (RouteGuideParams.getRouteGuideMode() != 2) {
            return C7287r0.m38267a(C4665a.m20958c().m20959a(), Permission.ACCESS_FINE_LOCATION) && C7287r0.m38267a(C4665a.m20958c().m20959a(), Permission.ACCESS_COARSE_LOCATION);
        }
        try {
            if (this.f35099g == null && m38641b(C4665a.m20958c().m20959a())) {
                this.f35099g = (LocationManager) C4665a.m20958c().m20959a().getSystemService("location");
            }
            return this.f35099g.isProviderEnabled("gps");
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.baidu.navisdk.util.logic.AbstractC7364f
    /* JADX INFO: renamed from: h */
    public boolean mo38646h() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public void m38640b(C4906l c4906l, C4906l c4906l2) {
        if (c4906l2 != null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(f35097i, "updateLocation " + c4906l2);
            }
            m38694a(c4906l, c4906l2);
            m38693a(c4906l2);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m38641b(Context context) {
        if (context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && -1 == packageManager.checkPermission(Permission.ACCESS_FINE_LOCATION, C7261e0.m38058g())) {
                    TipTool.onCreateToastDialog(context, C7080b.m37807g(C4662R.string.nsdk_string_error_gps_permission_fail));
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }
}
