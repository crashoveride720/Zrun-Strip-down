package com.baidu.navisdk.pronavi.logic.base;

import android.app.Activity;
import android.text.TextUtils;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.config.C4627a;
import com.baidu.navisdk.framework.data.C4668a;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.AbstractC4922a;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5252h;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.pageframe.logic.C5397a;
import com.baidu.navisdk.pageframe.store.C5399b;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.C3582i;
import kotlin.jvm.internal.C15526s;
import p614rp.C18237m;

/* JADX INFO: renamed from: com.baidu.navisdk.pronavi.logic.base.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5758a extends C5397a {

    /* JADX INFO: renamed from: h */
    private final boolean f27686h;

    /* JADX INFO: renamed from: i */
    private final C5252h f27687i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5758a(Activity activity, C4668a c4668a, C5399b c5399b, boolean z10, C5252h c5252h) {
        super(activity, "RGLogicContext", c4668a, c5399b);
        activity.getClass();
        c4668a.getClass();
        c5399b.getClass();
        this.f27686h = z10;
        this.f27687i = c5252h;
    }

    /* JADX INFO: renamed from: a */
    public final C4330h m28075a(String str, int i10, Object obj, Object obj2, Object obj3) {
        str.getClass();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(m20784h(), "sendApi:" + str + ',' + i10 + obj);
        }
        return m20786j().m19141e(str).m19123a(i10).m19124a(obj).m19131b(obj2).m19136c(obj3).m19126a();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m28076c(String... strArr) {
        strArr.getClass();
        if (strArr.length == 0) {
            return false;
        }
        String strM28077k = m28077k();
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(getClass().getName(), "isCurrentState: " + strM28077k);
        }
        if (TextUtils.isEmpty(strM28077k)) {
            return false;
        }
        for (String str : strArr) {
            if (C15526s.m79938b(strM28077k, str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final String m28077k() {
        return RouteGuideFSM.getInstance().getCurrentState();
    }

    /* JADX INFO: renamed from: l */
    public RoutePlanNode m28078l() {
        RGRoutePlanFunc rGRoutePlanFunc;
        AbstractC4922a abstractC4922aM22466a = C4924c.m22463a().m22466a("RoutePlanModel");
        if (abstractC4922aM22466a == null) {
            C3582i.m15514a("null cannot be cast to non-null type com.baidu.navisdk.model.modelfactory.RoutePlanModel");
            return null;
        }
        C4927f c4927f = (C4927f) abstractC4922aM22466a;
        RoutePlanNode routePlanNodeM24965a = C6784b.m34169g0().m34240q().m24965a();
        if (routePlanNodeM24965a == null) {
            routePlanNodeM24965a = C6784b.m34169g0().m34240q().m24969b();
        }
        if (routePlanNodeM24965a == null) {
            RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
            routePlanNodeM24965a = (rGBaseLogicFrameM34234k == null || (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) == null) ? null : rGRoutePlanFunc.m28257v();
        }
        return routePlanNodeM24965a == null ? c4927f.m22508g() : routePlanNodeM24965a;
    }

    /* JADX INFO: renamed from: m */
    public final InterfaceC4704l m28079m() {
        return C4678c.m21147p().m21161k();
    }

    /* JADX INFO: renamed from: n */
    public final int m28080n() {
        return C6378a.f29433a.m31099d();
    }

    /* JADX INFO: renamed from: o */
    public final int m28081o() {
        return C6378a.f29433a.m31101e();
    }

    /* JADX INFO: renamed from: p */
    public final int m28082p() {
        C5252h c5252h = this.f27687i;
        if (c5252h != null) {
            return c5252h.m24975g();
        }
        return 1;
    }

    /* JADX INFO: renamed from: q */
    public boolean m28083q() {
        return this.f27686h;
    }

    /* JADX INFO: renamed from: r */
    public boolean m28084r() {
        return 2 == C5232a.f25532j;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m28085s() {
        if (this.f27686h) {
            return false;
        }
        C5252h c5252h = this.f27687i;
        return (c5252h == null || !c5252h.m24977i()) && !C4627a.m20760i().m20768c();
    }

    /* JADX INFO: renamed from: a */
    public final C4330h m28074a(String str, int i10, Object obj) {
        str.getClass();
        return m28072a(this, str, i10, obj, null, null, 24, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4330h m28072a(C5758a c5758a, String str, int i10, Object obj, Object obj2, Object obj3, int i11, Object obj4) {
        if (obj4 != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: sendApi");
            return null;
        }
        if ((i11 & 4) != 0) {
            obj = null;
        }
        if ((i11 & 8) != 0) {
            obj2 = null;
        }
        if ((i11 & 16) != 0) {
            obj3 = null;
        }
        return c5758a.m28075a(str, i10, obj, obj2, obj3);
    }

    /* JADX INFO: renamed from: a */
    public final C4330h m28073a(String str, int i10) {
        str.getClass();
        return m28072a(this, str, i10, null, null, null, 28, null);
    }
}
