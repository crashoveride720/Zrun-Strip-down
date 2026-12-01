package com.baidu.navisdk.p159ui.routeguide.subview.hud;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.statistics.C4591b;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6941l;
import com.baidu.navisdk.p159ui.routeguide.model.C6942m;
import com.baidu.navisdk.p159ui.routeguide.subview.AbstractC7031b;
import com.baidu.navisdk.pronavi.data.p138vm.C5618y;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.p055ar.util.SystemInfoUtil;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7032a extends AbstractC7031b {

    /* JADX INFO: renamed from: a */
    private ViewOnClickListenerC7033b f34230a;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.subview.hud.a$a */
    public class a implements DialogInterface.OnDismissListener {
        public a(C7032a c7032a) {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            BNMapController.getInstance().onResume();
        }
    }

    public C7032a(Activity activity, View view, boolean z10) {
        this.f34230a = null;
        this.f34230a = new ViewOnClickListenerC7033b(activity, C4662R.style.HudDialog, z10);
        m37460e();
        this.f34230a.setOnDismissListener(new a(this));
    }

    /* JADX INFO: renamed from: a */
    public void m37450a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.getInt(RouteGuideParams.RGKey.HUDInfo.UpdateType, -1) == 2) {
            m37454b(bundle);
            return;
        }
        int i10 = bundle.getInt(RouteGuideParams.RGKey.HUDInfo.ResId, -1);
        if (-1 != i10) {
            LogUtil.m37974e(RGFSMTable.FsmState.HUD, "setTurnIcon ===> " + i10);
            this.f34230a.m37484b(i10);
        }
        String strM36412a = C6929b0.m36405D().m36412a(bundle.getInt(RouteGuideParams.RGKey.HUDInfo.RemainDist, -1));
        if (strM36412a == null) {
            Bundle bundle2 = new Bundle();
            BNRouteGuider.getInstance().getSimpleMapInfo(bundle2);
            if (TextUtils.isEmpty(strM36412a) && bundle2.containsKey(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist)) {
                int i11 = bundle2.getInt(RouteGuideParams.RGKey.SimpleGuideInfo.RemainDist);
                StringBuilder sb2 = new StringBuilder();
                C7283p0.m38219a(i11, C7283p0.a.ZH, sb2);
                strM36412a = sb2.toString();
            }
        }
        if (strM36412a != null) {
            LogUtil.m37974e(RGFSMTable.FsmState.HUD, "setRemainDistance ===> ".concat(strM36412a));
            this.f34230a.m37495g(strM36412a);
        }
        String string = bundle.getString(RouteGuideParams.RGKey.HUDInfo.NextRoad);
        if (string == null || string.length() == 0) {
            string = JarUtils.getResources().getString(C4662R.string.nsdk_string_navi_no_name_road);
        }
        LogUtil.m37974e(RGFSMTable.FsmState.HUD, "setDirectRoadName ===> " + string);
        this.f34230a.m37497h(string);
        String string2 = bundle.getString(RouteGuideParams.RGKey.HUDInfo.Direction);
        if (string2 != null) {
            LogUtil.m37974e(RGFSMTable.FsmState.HUD, "setDirection ===> ".concat(string2));
            this.f34230a.m37487c(string2);
        }
        boolean z10 = bundle.getBoolean(RouteGuideParams.RGKey.HUDInfo.Straight);
        C6941l.m36597f().m36605c(z10);
        if (z10) {
            if (strM36412a != null) {
                this.f34230a.m37481a(strM36412a);
            }
            String string3 = bundle.getString(RouteGuideParams.RGKey.HUDInfo.CurrentRoad);
            if (string3 != null) {
                this.f34230a.m37485b(string3);
            }
        }
        m37459d();
    }

    /* JADX INFO: renamed from: b */
    public void m37454b(Bundle bundle) {
        int i10 = bundle.getInt(RouteGuideParams.RGKey.HUDInfo.ExitDirection);
        if (C6942m.m36610w().m36622b(i10)) {
            this.f34230a.m37479a(i10);
        }
        int i11 = bundle.getInt(RouteGuideParams.RGKey.HUDInfo.EixtRemainDistance);
        if (i11 >= 0) {
            this.f34230a.m37493f(C6929b0.m36405D().m36412a(i11));
        }
        String string = bundle.getString(RouteGuideParams.RGKey.HUDInfo.ExitICode);
        if (C7283p0.m38228d(string)) {
            C6941l.m36597f().m36601a(false);
        } else {
            C6941l.m36597f().m36601a(true);
            this.f34230a.m37489d(string);
        }
        String string2 = bundle.getString(RouteGuideParams.RGKey.HUDInfo.ExitDirectionName);
        if (!C7283p0.m38228d(string2)) {
            String[] strArrSplit = string2.split(SystemInfoUtil.COMMA);
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : strArrSplit) {
                stringBuffer.append(" ");
                stringBuffer.append(str);
            }
            this.f34230a.m37491e(stringBuffer.toString());
            return;
        }
        String string3 = bundle.getString(RouteGuideParams.RGKey.HUDInfo.ExitNextRoad);
        if (!C7283p0.m38228d(string3)) {
            this.f34230a.m37491e(string3);
            return;
        }
        String string4 = C6929b0.m36405D().m36435g().getString("road_name");
        if (C7283p0.m38228d(string4)) {
            return;
        }
        this.f34230a.m37491e(string4);
    }

    /* JADX INFO: renamed from: c */
    public void m37456c() {
        C4591b.m20535f().m20542a(C4665a.m20958c().m20959a(), "410283", "410283");
        this.f34230a.show();
        m37460e();
        LogUtil.m37974e(RGFSMTable.FsmState.HUD, "mHudDialog isShowing: " + this.f34230a.isShowing());
        BNMapController.getInstance().onPause();
        C6741d.m33915k().m33921a();
    }

    /* JADX INFO: renamed from: d */
    public void m37459d() {
        try {
            int i10 = C5232a.f25532j;
            if (i10 == 1 || i10 == 5) {
                this.f34230a.m37494f(false);
            }
            if (C6941l.m36597f().m36607d()) {
                LogUtil.m37974e(RGFSMTable.FsmState.HUD, "showSuitableView-> isYaw()");
                this.f34230a.m37496g(true);
                return;
            }
            this.f34230a.m37496g(false);
            if (!C6941l.m36598g()) {
                if (C6941l.m36597f().m36606c()) {
                    m37455b(true);
                    m37458c(false);
                    this.f34230a.m37486b(false);
                    return;
                } else {
                    m37455b(false);
                    m37458c(true);
                    this.f34230a.m37486b(false);
                    return;
                }
            }
            if (C6941l.m36597f().m36604b()) {
                m37455b(false);
                m37458c(false);
                this.f34230a.m37486b(true);
                this.f34230a.m37492e(true);
                return;
            }
            m37455b(false);
            m37458c(false);
            this.f34230a.m37486b(true);
            this.f34230a.m37492e(false);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public void m37460e() {
        Bundle bundleM36634m = C6941l.m36598g() ? C6942m.m36610w().m36634m() : C6929b0.m36405D().m36435g();
        if (bundleM36634m != null) {
            Bundle bundleM36600a = C6941l.m36598g() ? C6941l.m36597f().m36600a(bundleM36634m) : C6941l.m36597f().m36602b(bundleM36634m);
            C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
            C5618y.b value = c5978bM34245v != null ? ((C5618y) c5978bM34245v.mo25969c(C5618y.class)).m27381d().getValue() : null;
            m37457c(bundleM36600a);
            m37451a(value);
            m37461f();
            m37459d();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m37461f() {
        ViewOnClickListenerC7033b viewOnClickListenerC7033b = this.f34230a;
        if (viewOnClickListenerC7033b != null) {
            viewOnClickListenerC7033b.m37483b();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m37457c(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        m37450a(bundle);
    }

    /* JADX INFO: renamed from: c */
    public void m37458c(boolean z10) {
        this.f34230a.m37488c(z10);
    }

    /* JADX INFO: renamed from: b */
    public void m37453b() {
        ViewOnClickListenerC7033b viewOnClickListenerC7033b = this.f34230a;
        if (viewOnClickListenerC7033b != null) {
            viewOnClickListenerC7033b.m37478a();
            if (C6941l.m36597f().m36607d()) {
                m37459d();
            } else {
                m37460e();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m37455b(boolean z10) {
        this.f34230a.m37482a(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m37449a() {
        ViewOnClickListenerC7033b viewOnClickListenerC7033b = this.f34230a;
        if (viewOnClickListenerC7033b == null || !viewOnClickListenerC7033b.isShowing()) {
            return;
        }
        try {
            this.f34230a.dismiss();
            BNMapController.getInstance().onResume();
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("mHudDialog dismiss", e10);
            }
        }
        C6741d.m33915k().m33932h();
    }

    /* JADX INFO: renamed from: a */
    public void m37452a(boolean z10) {
        this.f34230a.m37490d(z10);
    }

    /* JADX INFO: renamed from: a */
    public void m37451a(C5618y.b bVar) {
        ViewOnClickListenerC7033b viewOnClickListenerC7033b = this.f34230a;
        if (viewOnClickListenerC7033b != null) {
            viewOnClickListenerC7033b.m37480a(bVar);
        }
    }
}
