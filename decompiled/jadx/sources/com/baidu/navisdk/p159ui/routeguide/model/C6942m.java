package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC1063x;
import androidx.lifecycle.C1014a0;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.framework.lifecycle.C4750d;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.utils.C7050b;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.m */
/* JADX INFO: loaded from: classes3.dex */
public class C6942m {

    /* JADX INFO: renamed from: w */
    private static C6942m f33681w;

    /* JADX INFO: renamed from: a */
    private boolean f33682a = false;

    /* JADX INFO: renamed from: b */
    private String f33683b = null;

    /* JADX INFO: renamed from: c */
    private String f33684c = null;

    /* JADX INFO: renamed from: d */
    private String f33685d = null;

    /* JADX INFO: renamed from: e */
    private String[] f33686e = null;

    /* JADX INFO: renamed from: f */
    private String f33687f = null;

    /* JADX INFO: renamed from: g */
    private int f33688g = -1;

    /* JADX INFO: renamed from: h */
    private int f33689h = -1;

    /* JADX INFO: renamed from: i */
    private String f33690i = null;

    /* JADX INFO: renamed from: j */
    private int f33691j = -1;

    /* JADX INFO: renamed from: k */
    private String f33692k = null;

    /* JADX INFO: renamed from: l */
    private int f33693l = -1;

    /* JADX INFO: renamed from: m */
    private String f33694m = "";

    /* JADX INFO: renamed from: n */
    private int f33695n = -1;

    /* JADX INFO: renamed from: o */
    private Bundle f33696o = new Bundle();

    /* JADX INFO: renamed from: p */
    private boolean f33697p = true;

    /* JADX INFO: renamed from: q */
    private String f33698q = null;

    /* JADX INFO: renamed from: r */
    private boolean f33699r = false;

    /* JADX INFO: renamed from: s */
    private C1014a0 f33700s = new C4750d(0);

    /* JADX INFO: renamed from: t */
    private C5249e f33701t;

    /* JADX INFO: renamed from: u */
    private C5249e f33702u;

    /* JADX INFO: renamed from: v */
    private int f33703v;

    /* JADX INFO: renamed from: w */
    public static C6942m m36610w() {
        if (f33681w == null) {
            f33681w = new C6942m();
        }
        return f33681w;
    }

    /* JADX INFO: renamed from: x */
    private void m36611x() {
        int i10;
        if (!this.f33699r) {
            if (this.f33703v <= 0 && (i10 = this.f33688g) >= 20000) {
                this.f33703v = i10;
                EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e(RGFSMTable.FsmState.Highway, "满足20公里，开始计算行驶路程");
                }
            }
            int i11 = this.f33703v;
            if (i11 != 0) {
                if (i11 - this.f33688g >= 2000) {
                    this.f33699r = true;
                    EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e(RGFSMTable.FsmState.Highway, "满足条件，mini面板允许显示");
                    }
                }
                EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(RGFSMTable.FsmState.Highway, "已经行走" + (this.f33703v - this.f33688g) + "米");
                }
            }
        }
        if (this.f33703v == 0 || this.f33688g >= 18000) {
            return;
        }
        this.f33703v = 0;
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e(RGFSMTable.FsmState.Highway, "离下一机动点路程小于18km mDriveDistance = 0");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36615a(Bundle bundle) {
        if (bundle == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayModel", "updateData=null");
                return;
            }
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayModel", "updateData=" + bundle);
        }
        this.f33684c = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ExitIC);
        this.f33685d = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ExitICCode);
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("tanglianghui", "updateData: exitCode = " + this.f33685d);
        }
        String str = this.f33685d;
        if (str != null && str.trim().length() == 0) {
            this.f33685d = null;
        }
        Bundle bundle2 = this.f33696o;
        String str2 = this.f33685d;
        if (str2 == null) {
            str2 = "";
        }
        bundle2.putString(RouteGuideParams.RGKey.HighWayInfo.ExitICCode, str2);
        String string = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ExitDirectionName, "");
        if (string == null || string.trim().length() <= 0) {
            this.f33686e = null;
        } else {
            this.f33686e = string.trim().split(SystemInfoUtil.COMMA);
        }
        this.f33696o.putString(RouteGuideParams.RGKey.HighWayInfo.ExitDirectionName, string);
        String string2 = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ExitNextRoadName, "");
        this.f33687f = string2;
        this.f33696o.putString(RouteGuideParams.RGKey.HighWayInfo.ExitNextRoadName, string2);
        int i10 = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.ExitRemainDist, -1);
        this.f33688g = i10;
        if (i10 >= 0) {
            this.f33696o.putInt(RouteGuideParams.RGKey.HighWayInfo.ExitRemainDist, i10);
        }
        this.f33689h = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.HIGHWAY_EXIT_GP_ADD_DIST, -1);
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayModel", "updateData: " + this.f33689h);
        }
        int i11 = this.f33689h;
        if (i11 >= 0) {
            this.f33696o.putInt(RouteGuideParams.RGKey.HighWayInfo.HIGHWAY_EXIT_GP_ADD_DIST, i11);
        } else {
            this.f33689h = this.f33688g + BNRouteGuider.getInstance().getAddDist();
        }
        bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.ExitTotalDist, -1);
        bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.ExitDirection, -1);
        bundle.getString(RouteGuideParams.RGKey.HighWayInfo.NextExitIC);
        String string3 = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.NextExitDirectionName);
        if (string3 != null && string3.trim().length() > 0) {
            string3.trim().split(SystemInfoUtil.COMMA);
        }
        bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.NextExitRemainDist, -1);
        this.f33690i = null;
        if (bundle.containsKey(RouteGuideParams.RGKey.HighWayInfo.ServiceName)) {
            this.f33690i = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.ServiceName);
        }
        this.f33691j = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.ServiceRemainDist, -1);
        this.f33692k = null;
        if (bundle.containsKey(RouteGuideParams.RGKey.HighWayInfo.NextServiceName)) {
            this.f33692k = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.NextServiceName);
        }
        this.f33693l = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.NextServiceRemainDist, -1);
        InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
        if (interfaceC4704lM21161k != null) {
            interfaceC4704lM21161k.mo19978a(this.f33690i, this.f33691j, this.f33692k, this.f33693l);
        }
        this.f33694m = null;
        if (bundle.containsKey(RouteGuideParams.RGKey.HighWayInfo.NextGateName)) {
            this.f33694m = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.NextGateName);
        }
        this.f33695n = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.NextGateRemainDist, -1);
        bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.NextGateTotalDist, -1);
        boolean z10 = bundle.getInt(RouteGuideParams.RGKey.HighWayInfo.HideInfo, 1) != 1;
        this.f33697p = z10;
        this.f33696o.putBoolean(RouteGuideParams.RGKey.HighWayInfo.HideInfo, z10);
        this.f33698q = bundle.getString(RouteGuideParams.RGKey.HighWayInfo.CurRoadName);
        if (C7050b.m37611s() && EnumC4802b.FUNC_SUPPORT_HIGHWAY_MINI_PANEL.m21675b()) {
            m36611x();
        } else {
            m36643v();
        }
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayModel", "updateData: exitIcCode = " + this.f33696o.getString(RouteGuideParams.RGKey.HighWayInfo.ExitICCode));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m36620b(Bundle bundle) {
        if (bundle == null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGHighwayModel", "updateEntryData=null");
            }
            this.f33683b = null;
            return;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("RGHighwayModel", "updateEntryData=" + bundle.toString());
        }
        this.f33683b = bundle.getString("highway_in_roadname");
        bundle.getInt("highway_in_remain_dist");
    }

    /* JADX INFO: renamed from: c */
    public AbstractC1063x m36623c() {
        return this.f33700s;
    }

    /* JADX INFO: renamed from: d */
    public String m36625d() {
        return this.f33698q;
    }

    /* JADX INFO: renamed from: e */
    public String m36626e() {
        String str = this.f33685d;
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: f */
    public String[] m36627f() {
        String[] strArr = this.f33686e;
        if (strArr != null && strArr.length > 0) {
            return strArr;
        }
        if (TextUtils.isEmpty(this.f33687f)) {
            return null;
        }
        return new String[]{this.f33687f};
    }

    /* JADX INFO: renamed from: g */
    public int m36628g() {
        return this.f33689h;
    }

    /* JADX INFO: renamed from: h */
    public String m36629h() {
        return this.f33684c;
    }

    /* JADX INFO: renamed from: i */
    public int m36630i() {
        return this.f33688g;
    }

    /* JADX INFO: renamed from: j */
    public String m36631j() {
        if (this.f33688g < 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(this.f33688g, C7283p0.a.ZH, sb2);
        return m36609b(sb2.toString());
    }

    /* JADX INFO: renamed from: k */
    public String m36632k() {
        return this.f33694m;
    }

    /* JADX INFO: renamed from: l */
    public int m36633l() {
        return this.f33695n;
    }

    /* JADX INFO: renamed from: m */
    public Bundle m36634m() {
        return this.f33696o;
    }

    /* JADX INFO: renamed from: n */
    public String m36635n() {
        return this.f33692k;
    }

    /* JADX INFO: renamed from: o */
    public int m36636o() {
        return this.f33693l;
    }

    /* JADX INFO: renamed from: p */
    public String m36637p() {
        return this.f33690i;
    }

    /* JADX INFO: renamed from: q */
    public int m36638q() {
        return this.f33691j;
    }

    /* JADX INFO: renamed from: r */
    public C5249e m36639r() {
        return this.f33701t;
    }

    /* JADX INFO: renamed from: s */
    public boolean m36640s() {
        return this.f33682a;
    }

    /* JADX INFO: renamed from: t */
    public boolean m36641t() {
        return this.f33697p;
    }

    /* JADX INFO: renamed from: u */
    public void m36642u() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayModel", "reset");
        }
        this.f33683b = null;
        this.f33684c = null;
        this.f33685d = null;
        this.f33686e = null;
        this.f33687f = null;
        this.f33688g = -1;
        this.f33689h = -1;
        this.f33690i = null;
        this.f33691j = -1;
        this.f33692k = null;
        this.f33693l = -1;
        this.f33694m = "";
        this.f33695n = -1;
        this.f33682a = false;
        m36643v();
    }

    /* JADX INFO: renamed from: v */
    public void m36643v() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGHighwayModel", "resetMiniPanelData");
        }
        this.f33703v = 0;
        this.f33699r = false;
    }

    /* JADX INFO: renamed from: c */
    public void m36624c(int i10) {
    }

    /* JADX INFO: renamed from: b */
    public void m36621b(C5249e c5249e) {
        this.f33701t = c5249e;
    }

    /* JADX INFO: renamed from: b */
    public C5249e m36619b() {
        return this.f33702u;
    }

    /* JADX INFO: renamed from: b */
    public boolean m36622b(int i10) {
        return i10 == 1 || i10 == 8 || i10 == 2;
    }

    /* JADX INFO: renamed from: b */
    private String m36609b(String str) {
        if (C7283p0.m38228d(str)) {
            return str;
        }
        if (str.endsWith(".0公里")) {
            return str.replace(".0公里", "公里");
        }
        return str.endsWith(".0km") ? str.replace(".0km", "km") : str;
    }

    /* JADX INFO: renamed from: a */
    public void m36618a(boolean z10) {
        this.f33682a = z10;
        if (z10) {
            return;
        }
        m36643v();
    }

    /* JADX INFO: renamed from: a */
    public void m36616a(C5249e c5249e) {
        this.f33702u = c5249e;
    }

    /* JADX INFO: renamed from: a */
    public Drawable m36612a(int i10, boolean z10) {
        if (i10 == 1) {
            return C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_highway_straight_arrow);
        }
        if (i10 == 2) {
            return C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_highway_right_arrow);
        }
        if (i10 != 8) {
            return null;
        }
        return C7080b.m37806f(C4662R.drawable.nsdk_drawable_rg_highway_left_arrow);
    }

    /* JADX INFO: renamed from: a */
    public String m36613a() {
        String[] strArrM36627f = m36627f();
        if (strArrM36627f != null) {
            if (strArrM36627f.length < 1 || TextUtils.isEmpty(strArrM36627f[0])) {
                return null;
            }
            int length = strArrM36627f.length;
            StringBuilder sb2 = new StringBuilder(strArrM36627f[0]);
            for (int i10 = 1; i10 < length; i10++) {
                sb2.append(" ");
                sb2.append(strArrM36627f[i10]);
            }
            return sb2.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m36614a(int i10) {
        if (i10 == 0) {
            return this.f33683b;
        }
        if (i10 == 1) {
            return this.f33694m;
        }
        if (i10 == 2) {
            return this.f33690i;
        }
        if (i10 == 3) {
            return this.f33692k;
        }
        if (i10 != 4) {
            return null;
        }
        String[] strArrM36627f = m36627f();
        if (strArrM36627f != null && strArrM36627f.length != 0) {
            StringBuilder sb2 = new StringBuilder(strArrM36627f[0]);
            for (int i11 = 1; i11 < strArrM36627f.length; i11++) {
                sb2.append(" ");
                sb2.append(strArrM36627f[i11]);
            }
            return sb2.toString();
        }
        return this.f33687f;
    }

    /* JADX INFO: renamed from: a */
    public void m36617a(String str) {
        this.f33698q = str;
    }
}
