package com.baidu.navisdk.p159ui.routeguide.model;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.constant.C5236a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.subview.util.C7035b;
import com.baidu.navisdk.pronavi.data.model.C5464g;
import com.baidu.navisdk.pronavi.data.p138vm.C5528h;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.model.b0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6929b0 {

    /* JADX INFO: renamed from: A */
    public static boolean f33533A;

    /* JADX INFO: renamed from: y */
    private static C6929b0 f33538y;

    /* JADX INFO: renamed from: h */
    private String f33547h;

    /* JADX INFO: renamed from: i */
    private String f33548i;

    /* JADX INFO: renamed from: j */
    public HashMap<String, Integer> f33549j;

    /* JADX INFO: renamed from: k */
    private Map<String, String> f33550k;

    /* JADX INFO: renamed from: q */
    public boolean f33556q;

    /* JADX INFO: renamed from: t */
    private int f33559t;

    /* JADX INFO: renamed from: u */
    private final C6940k f33560u;

    /* JADX INFO: renamed from: v */
    private boolean f33561v;

    /* JADX INFO: renamed from: z */
    public static Bundle f33539z = new Bundle();

    /* JADX INFO: renamed from: B */
    public static boolean f33534B = false;

    /* JADX INFO: renamed from: C */
    public static boolean f33535C = false;

    /* JADX INFO: renamed from: D */
    public static boolean f33536D = false;

    /* JADX INFO: renamed from: E */
    public static int f33537E = 0;

    /* JADX INFO: renamed from: a */
    private int f33540a = -1;

    /* JADX INFO: renamed from: b */
    private final Bundle f33541b = new Bundle();

    /* JADX INFO: renamed from: c */
    private boolean f33542c = false;

    /* JADX INFO: renamed from: d */
    private boolean f33543d = false;

    /* JADX INFO: renamed from: e */
    private boolean f33544e = false;

    /* JADX INFO: renamed from: f */
    private boolean f33545f = false;

    /* JADX INFO: renamed from: g */
    private int f33546g = 0;

    /* JADX INFO: renamed from: l */
    private boolean f33551l = false;

    /* JADX INFO: renamed from: m */
    private boolean f33552m = false;

    /* JADX INFO: renamed from: n */
    private boolean f33553n = false;

    /* JADX INFO: renamed from: o */
    private boolean f33554o = false;

    /* JADX INFO: renamed from: p */
    private boolean f33555p = false;

    /* JADX INFO: renamed from: r */
    public boolean f33557r = false;

    /* JADX INFO: renamed from: s */
    public boolean f33558s = false;

    /* JADX INFO: renamed from: w */
    private boolean f33562w = false;

    /* JADX INFO: renamed from: x */
    private boolean f33563x = false;

    private C6929b0() {
        m36417a(C5236a.f25543a);
        this.f33547h = "";
        this.f33548i = "";
        this.f33560u = new C6940k();
    }

    /* JADX INFO: renamed from: D */
    public static C6929b0 m36405D() {
        if (f33538y == null) {
            f33538y = new C6929b0();
        }
        return f33538y;
    }

    /* JADX INFO: renamed from: g */
    private void m36406g(String str) {
        this.f33547h = this.f33548i;
        this.f33548i = str;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "mLastIconName = " + this.f33547h + ", mCurIconName = " + this.f33548i);
        }
    }

    /* JADX INFO: renamed from: A */
    public void m36407A() {
        C5464g c5464g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "resetTrafficLightsCount: ");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) {
            return;
        }
        c5464g.m26457h();
    }

    /* JADX INFO: renamed from: B */
    public void m36408B() {
        C5464g c5464g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide VIA_ETA", "resetViaEtaData()");
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) {
            return;
        }
        c5464g.m26455f();
    }

    /* JADX INFO: renamed from: C */
    public Bundle m36409C() {
        this.f33541b.putInt("updatetype", 1);
        String string = f33539z.getString("road_name");
        String string2 = f33539z.getString("icon_name");
        int i10 = f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
        int i11 = f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.StartDist);
        boolean z10 = f33539z.getBoolean("remain_dist_hide", false);
        this.f33562w = z10;
        this.f33541b.putBoolean("remain_dist_hide", z10);
        boolean z11 = f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.Straight, 0) > 0;
        this.f33544e = z11;
        this.f33541b.putBoolean(RouteGuideParams.RGKey.SimpleGuideInfo.Straight, z11);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("test", "nextRoad = " + string);
        }
        this.f33549j.get(RouteGuideParams.gTurnIconName[0]).getClass();
        if (string2 != null && this.f33549j.containsKey(string2)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "updateGuideInfo==   iconName=".concat(string2));
            }
            this.f33541b.putInt("resid", this.f33549j.get(string2).intValue());
            this.f33541b.putString("icon_name", string2);
            m36406g(string2);
        }
        if (string != null) {
            if (string.contains(SystemInfoUtil.COMMA)) {
                string = string.replace(SystemInfoUtil.COMMA, " ");
            }
            this.f33541b.putString("road_name", string);
        }
        String string3 = f33539z.getString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName);
        if (string3 != null) {
            this.f33541b.putString(RouteGuideParams.RGKey.SimpleGuideInfo.CurRoadName, string3);
        }
        this.f33541b.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, i10);
        this.f33541b.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.StartDist, i11);
        this.f33560u.m36587a(f33539z, this.f33549j);
        this.f33541b.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.NextTurnKind, this.f33560u.m36590c());
        this.f33546g = 0;
        if (f33539z.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TurnKind)) {
            this.f33546g = f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TurnKind);
        }
        this.f33541b.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.TurnKind, this.f33546g);
        this.f33545f = false;
        if (f33539z.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.isRightRudder)) {
            this.f33545f = f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.isRightRudder) == 1;
        }
        String string4 = f33539z.getString(RouteGuideParams.RGKey.SimpleGuideInfo.IndoorParkFloor);
        if (!TextUtils.isEmpty(string4)) {
            this.f33541b.putString(RouteGuideParams.RGKey.SimpleGuideInfo.IndoorParkFloor, string4);
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "RGSimpleGuideModel.updateNextGuideInfo() mNextTurnKind=" + this.f33560u + "， mTurnKind=" + this.f33546g + ", floor=" + string4);
        }
        return this.f33541b;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m36410a(String str, int i10, String str2, int i11, int i12, int i13, String str3) {
        try {
            this.f33541b.putInt("updatetype", 1);
            int iIntValue = C5236a.f25543a[1];
            if (str != null && this.f33549j.containsKey(str)) {
                iIntValue = this.f33549j.get(str).intValue();
            }
            this.f33541b.putInt("resid", iIntValue);
            this.f33541b.putString("icon_name", str);
            this.f33541b.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, i10);
            Bundle bundle = this.f33541b;
            if (str2 == null) {
                bundle.putString("road_name", "");
            } else {
                bundle.putString("road_name", str2);
            }
            this.f33541b.putInt(RouteGuideParams.RGKey.SimpleGuideInfo.TurnKind, i13);
            if (!TextUtils.isEmpty(str3)) {
                this.f33541b.putString(RouteGuideParams.RGKey.SimpleGuideInfo.IndoorParkFloor, str3);
            }
            ProNaviStatItem.m38884L().m38900a(i11);
            m36418b(i11, i12);
            f33539z.putAll(m36437h());
            f33539z.putAll(this.f33541b);
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "getDataFromRouteResult err:" + e10.getMessage());
            }
        }
        return f33539z;
    }

    /* JADX INFO: renamed from: b */
    public Bundle m36418b(int i10, int i11) {
        C5464g c5464g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "updateTotalRemainDistAndTime() nDist=" + i10 + ", nTime=" + i11);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) {
            return new Bundle();
        }
        c5464g.m26451b(i10, i11);
        return c5464g.m26453d().m36537a();
    }

    /* JADX INFO: renamed from: c */
    public void m36425c(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "setIsPreYawing = " + z10);
        }
        this.f33551l = z10;
    }

    /* JADX INFO: renamed from: d */
    public Drawable m36426d(String str) {
        int iIntValue = this.f33549j.get(RouteGuideParams.gTurnIconName[0]).intValue();
        if (str != null && this.f33549j.containsKey(str)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RouteGuide", "updateGuideInfo==   iconName=".concat(str));
            }
            iIntValue = this.f33549j.get(str).intValue();
        }
        return JarUtils.getResources().getDrawable(iIntValue);
    }

    /* JADX INFO: renamed from: e */
    public Drawable m36430e() {
        Drawable drawable;
        int iIntValue;
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getFirstRouteGuideInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "getFuzzyNextTurn - bundle : " + bundle);
        }
        String string = bundle.getString("icon_name", "turn_back.png");
        if (string == null || !this.f33549j.containsKey(string) || (iIntValue = this.f33549j.get(string).intValue()) == -1) {
            drawable = null;
        } else {
            drawable = C7035b.m37503a() ? JarUtils.getResources().getDrawable(iIntValue) : C7035b.m37501a(iIntValue);
        }
        m36405D().m36428d().m36586a(drawable, bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.NextNextRoadName));
        return drawable;
    }

    /* JADX INFO: renamed from: f */
    public String m36432f() {
        Bundle bundle = new Bundle();
        JNIGuidanceControl.getInstance().getFirstRouteGuideInfo(bundle);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "getFuzzyTV - bundle : " + bundle);
        }
        return bundle.getString(RouteGuideParams.RGKey.SimpleGuideInfo.PlanarName);
    }

    /* JADX INFO: renamed from: h */
    public Bundle m36437h() {
        C5464g c5464g;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) ? new Bundle() : c5464g.m26453d().m36537a();
    }

    /* JADX INFO: renamed from: i */
    public int m36439i() {
        C5464g c5464g;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) {
            return 0;
        }
        return c5464g.m26453d().f33641a;
    }

    /* JADX INFO: renamed from: j */
    public int m36441j() {
        C5464g c5464g;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) {
            return 0;
        }
        return c5464g.m26453d().f33642b;
    }

    /* JADX INFO: renamed from: k */
    public String m36442k() {
        C5528h c5528h;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v == null || (c5528h = (C5528h) c5978bM34245v.mo25969c(C5528h.class)) == null) ? "" : c5528h.m26893h();
    }

    /* JADX INFO: renamed from: l */
    public String m36443l() {
        if (TextUtils.isEmpty(this.f33548i)) {
            return "";
        }
        if (this.f33550k == null) {
            int iMin = Math.min(RouteGuideParams.gTurnIconName.length, RouteGuideParams.gVoiceTurnTypeDesc.length);
            this.f33550k = new HashMap(iMin, 1.0f);
            for (int i10 = 0; i10 < iMin; i10++) {
                this.f33550k.put(RouteGuideParams.gTurnIconName[i10], RouteGuideParams.gVoiceTurnTypeDesc[i10]);
            }
        }
        String string = this.f33541b.getString("icon_name");
        return !TextUtils.isEmpty(string) ? this.f33550k.get(string) : "";
    }

    /* JADX INFO: renamed from: m */
    public boolean m36444m() {
        if (C5232a.f25532j == 2) {
            return false;
        }
        return this.f33543d;
    }

    /* JADX INFO: renamed from: n */
    public boolean m36445n() {
        return this.f33554o;
    }

    /* JADX INFO: renamed from: o */
    public boolean m36446o() {
        return this.f33559t == 1;
    }

    /* JADX INFO: renamed from: p */
    public boolean m36447p() {
        if (C5232a.f25532j == 2) {
            return true;
        }
        return this.f33542c;
    }

    /* JADX INFO: renamed from: q */
    public boolean m36448q() {
        return this.f33540a == 0;
    }

    /* JADX INFO: renamed from: r */
    public boolean m36449r() {
        return this.f33555p;
    }

    /* JADX INFO: renamed from: s */
    public boolean m36450s() {
        return this.f33551l;
    }

    /* JADX INFO: renamed from: t */
    public boolean m36451t() {
        return this.f33553n;
    }

    /* JADX INFO: renamed from: u */
    public boolean m36452u() {
        return this.f33545f;
    }

    /* JADX INFO: renamed from: v */
    public boolean m36453v() {
        return this.f33561v;
    }

    /* JADX INFO: renamed from: w */
    public boolean m36454w() {
        return this.f33563x;
    }

    /* JADX INFO: renamed from: x */
    public boolean m36455x() {
        return this.f33544e;
    }

    /* JADX INFO: renamed from: y */
    public boolean m36456y() {
        return this.f33552m;
    }

    /* JADX INFO: renamed from: z */
    public void m36457z() {
        C5464g c5464g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "reset");
        }
        m36408B();
        m36407A();
        this.f33562w = false;
        this.f33544e = false;
        this.f33552m = false;
        this.f33554o = false;
        this.f33551l = false;
        this.f33555p = false;
        this.f33542c = false;
        this.f33543d = false;
        this.f33547h = "";
        this.f33548i = "";
        f33534B = false;
        f33535C = false;
        this.f33546g = 0;
        this.f33545f = false;
        this.f33557r = false;
        this.f33558s = false;
        this.f33563x = false;
        this.f33540a = -1;
        C6940k c6940k = this.f33560u;
        if (c6940k != null) {
            c6940k.m36592e();
        }
        Bundle bundle = f33539z;
        if (bundle != null) {
            bundle.clear();
        }
        Bundle bundle2 = this.f33541b;
        if (bundle2 != null) {
            bundle2.clear();
        }
        f33537E = 0;
        this.f33561v = false;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) {
            return;
        }
        c5464g.m26454e();
    }

    /* JADX INFO: renamed from: i */
    public void m36440i(boolean z10) {
        this.f33542c = z10;
    }

    /* JADX INFO: renamed from: c */
    public String m36424c(String str) {
        return JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_sg_go_nextroad, str);
    }

    /* JADX INFO: renamed from: c */
    public int m36423c() {
        return this.f33540a;
    }

    /* JADX INFO: renamed from: h */
    public void m36438h(boolean z10) {
        this.f33543d = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m36433f(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "engine updateRoadName --> " + str);
        }
    }

    /* JADX INFO: renamed from: g */
    public Bundle m36435g() {
        return this.f33541b;
    }

    /* JADX INFO: renamed from: g */
    public void m36436g(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "setIsYawing :" + z10);
        }
        this.f33552m = z10;
    }

    /* JADX INFO: renamed from: f */
    public void m36434f(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "随后-setIsShowFollowView isShowFollowView = " + z10);
        }
        this.f33563x = z10;
    }

    /* JADX INFO: renamed from: d */
    public C6929b0 m36427d(boolean z10) {
        this.f33553n = z10;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public C6940k m36428d() {
        return this.f33560u;
    }

    /* JADX INFO: renamed from: b */
    public void m36421b(int i10) {
        this.f33540a = i10;
    }

    /* JADX INFO: renamed from: b */
    public String m36419b() {
        C5528h c5528h;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v == null || (c5528h = (C5528h) c5978bM34245v.mo25969c(C5528h.class)) == null) ? "" : c5528h.m26892g();
    }

    /* JADX INFO: renamed from: b */
    public String m36420b(String str) {
        String strReplaceAll = str.replaceAll("\\s+", "");
        if (strReplaceAll == null) {
            return null;
        }
        if (strReplaceAll.endsWith("米")) {
            return strReplaceAll.substring(0, strReplaceAll.length() - 1);
        }
        if (strReplaceAll.endsWith("公里")) {
            return strReplaceAll.substring(0, strReplaceAll.length() - 2);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m36422b(boolean z10) {
        if (this.f33555p == z10) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "setIsNaviReady :" + z10);
        }
        this.f33555p = z10;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public int m36429e(String str) {
        HashMap<String, Integer> map = this.f33549j;
        int iIntValue = (map == null || str == null || !map.containsKey(str)) ? 0 : this.f33549j.get(str).intValue();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "getTurnIconRes() in=" + str + ", id=" + iIntValue);
        }
        return iIntValue;
    }

    /* JADX INFO: renamed from: e */
    public void m36431e(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "setIsShowExitMainRoadGuide: " + z10);
        }
        this.f33561v = z10;
    }

    /* JADX INFO: renamed from: a */
    public String m36411a() {
        C5528h c5528h;
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return (c5978bM34245v == null || (c5528h = (C5528h) c5978bM34245v.mo25969c(C5528h.class)) == null) ? "" : c5528h.m26889d();
    }

    /* JADX INFO: renamed from: a */
    public void m36417a(int[] iArr) {
        int length = RouteGuideParams.gTurnIconName.length;
        this.f33549j = new HashMap<>(length, 1.0f);
        for (int i10 = 0; i10 < length; i10++) {
            this.f33549j.put(RouteGuideParams.gTurnIconName[i10], Integer.valueOf(iArr[i10]));
        }
    }

    /* JADX INFO: renamed from: a */
    public String m36412a(int i10) {
        StringBuilder sb2 = new StringBuilder();
        C7283p0.m38219a(i10, C7283p0.a.ZH, sb2);
        return JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_sg_after_meters, sb2);
    }

    /* JADX INFO: renamed from: a */
    public String m36413a(String str) {
        String strReplaceAll = str.replaceAll("\\s+", "");
        if (strReplaceAll == null) {
            return null;
        }
        if (strReplaceAll.endsWith("米")) {
            return "米";
        }
        if (strReplaceAll.endsWith("公里")) {
            return "公里";
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m36416a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "setIsFakeYawing :" + z10);
        }
        this.f33554o = z10;
    }

    /* JADX INFO: renamed from: a */
    public void m36415a(Bundle bundle) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "setFirstRGInfo=" + bundle.toString());
        }
        this.f33559t = 0;
        int i10 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalTime, 0);
        int i11 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TotalDist, 0);
        int i12 = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist, 0);
        int i13 = bundle.getInt("resid", 0);
        String string = bundle.getString("icon_name", "turn_back.png");
        String string2 = bundle.getString("road_name");
        this.f33559t = bundle.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.MatchMode, 0);
        if (f33539z.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.TurnKind)) {
            this.f33546g = f33539z.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.TurnKind);
        }
        String string3 = f33539z.getString(RouteGuideParams.RGKey.SimpleGuideInfo.IndoorParkFloor);
        if ((i13 <= 0 || i10 <= 0) && !m36446o()) {
            return;
        }
        m36410a(string, i12, string2, i11, i10, this.f33546g, string3);
        this.f33557r = true;
    }

    /* JADX INFO: renamed from: a */
    public void m36414a(int i10, int i11) {
        C5464g c5464g;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RouteGuide", "updateRemainTrafficLights desCount: " + i10 + ", viaCount: " + i11);
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v == null || (c5464g = (C5464g) c5978bM34245v.m25968b(C5464g.class)) == null) {
            return;
        }
        c5464g.m26450b(i10);
        c5464g.m26447a(i11);
    }
}
