package com.baidu.navisdk.module.pronavi.model;

import android.content.Context;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.util.SystemInfoUtil;
import com.baidu.platform.comapi.UIMsg;
import java.util.Arrays;

/* JADX INFO: renamed from: com.baidu.navisdk.module.pronavi.model.l */
/* JADX INFO: loaded from: classes2.dex */
public class C5256l {

    /* JADX INFO: renamed from: h */
    public static final int[] f25696h = {40, BNExpandConstraintLayout.MIN_DISTANCE, UIMsg.MsgDefine.RENDER_STATE_FIRST_TILE};

    /* JADX INFO: renamed from: i */
    private static C5256l f25697i;

    /* JADX INFO: renamed from: a */
    public boolean f25698a = false;

    /* JADX INFO: renamed from: b */
    public boolean f25699b = false;

    /* JADX INFO: renamed from: c */
    public boolean f25700c = true;

    /* JADX INFO: renamed from: d */
    public boolean f25701d = false;

    /* JADX INFO: renamed from: e */
    public int f25702e = -1;

    /* JADX INFO: renamed from: f */
    public int f25703f = 0;

    /* JADX INFO: renamed from: g */
    public int[] f25704g = new int[3];

    private C5256l() {
    }

    /* JADX INFO: renamed from: f */
    public static C5256l m25012f() {
        if (f25697i == null) {
            f25697i = new C5256l();
        }
        return f25697i;
    }

    /* JADX INFO: renamed from: a */
    public int m25013a() {
        int iM23228b;
        C5044f.g0 g0Var = C5044f.m23195c().f24115a;
        if (g0Var != null && (iM23228b = g0Var.m23228b()) > 0) {
            return iM23228b;
        }
        return 1000;
    }

    /* JADX INFO: renamed from: b */
    public int[] m25015b() {
        if (C5044f.m23195c().f24143o) {
            if (this.f25698a) {
                return this.f25704g;
            }
            C5044f.g0 g0Var = C5044f.m23195c().f24115a;
            if (g0Var != null) {
                return g0Var.m23229c();
            }
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a == null) {
            LogUtil.m37974e("RGMultiRouteModel", "context is null");
            return f25696h;
        }
        String strM38134a = C7269i0.m38129a(contextM20959a).m38134a("sp_rg_instant_last_cloud_pstlabeldis_value", (String) null);
        if (strM38134a == null || strM38134a.length() == 0) {
            LogUtil.m37974e("RGMultiRouteModel", "labelDis is null");
            return f25696h;
        }
        try {
            String[] strArrSplit = strM38134a.substring(1, strM38134a.length() - 1).split(SystemInfoUtil.COMMA);
            int length = strArrSplit.length;
            if (length != 3) {
                return f25696h;
            }
            int[] iArr = new int[3];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = Integer.valueOf(strArrSplit[i10].trim()).intValue();
            }
            return iArr;
        } catch (Exception unused) {
            LogUtil.m37974e("RGMultiRouteModel", "Exception labelDis");
            return f25696h;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m25016c() {
        if (C5044f.m23195c().f24143o) {
            if (this.f25698a) {
                return this.f25700c;
            }
            C5044f.g0 g0Var = C5044f.m23195c().f24115a;
            if (g0Var != null) {
                return g0Var.m23230d();
            }
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null) {
            LogUtil.m37974e("RGMultiRouteModel", "context not null");
            return C7269i0.m38129a(contextM20959a).m38137a("sp_rg_instant_last_cloud_open_state", true);
        }
        LogUtil.m37974e("RGMultiRouteModel", "context is null");
        return true;
    }

    /* JADX INFO: renamed from: d */
    public void m25017d() {
        m25014a(!C4820j.m21710e() ? BNSettingManager.isMultiRouteEnable() : m25016c());
    }

    /* JADX INFO: renamed from: e */
    public void m25018e() {
        C5044f.g0 g0Var = C5044f.m23195c().f24115a;
        if (g0Var == null) {
            LogUtil.m37974e("RGMultiRouteModel", "MultiRoadConfig is null");
            return;
        }
        this.f25700c = g0Var.m23230d();
        int[] iArrM23229c = g0Var.m23229c();
        this.f25704g = iArrM23229c;
        if (iArrM23229c == null || iArrM23229c.length != 3) {
            return;
        }
        Context contextM20959a = C4665a.m20958c().m20959a();
        if (contextM20959a != null) {
            C7269i0.m38129a(contextM20959a).m38144b("sp_rg_instant_last_cloud_open_state", this.f25700c);
            C7269i0.m38129a(contextM20959a).m38143b("sp_rg_instant_last_cloud_pstlabeldis_value", Arrays.toString(this.f25704g));
        }
        this.f25698a = true;
        m25017d();
    }

    /* JADX INFO: renamed from: a */
    public void m25014a(boolean z10) {
        BNRouteGuider.getInstance().updateInstantConfigParams(!z10, m25015b(), m25013a());
    }
}
