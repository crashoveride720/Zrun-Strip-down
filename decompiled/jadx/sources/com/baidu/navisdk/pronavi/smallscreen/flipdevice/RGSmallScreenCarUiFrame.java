package com.baidu.navisdk.pronavi.smallscreen.flipdevice;

import android.content.res.Configuration;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.pronavi.InterfaceC4720h;
import com.baidu.navisdk.model.datastruct.C4899e;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.p159ui.adapter.C6633b;
import com.baidu.navisdk.p159ui.adapter.C6635c;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.pronavi.base.C5427b;
import com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.p154ui.guidepanel.component.RGGuidePanelSSComponent;
import com.baidu.navisdk.pronavi.smallscreen.bucket.RGSSLeftBucketComponent;
import com.baidu.navisdk.pronavi.smallscreen.bucket.RGSSRightBucketComponent;
import com.baidu.navisdk.pronavi.smallscreen.debug.RGSSTestDebugGateComponent;
import com.baidu.navisdk.pronavi.smallscreen.state.C5939b;
import com.baidu.navisdk.pronavi.smallscreen.state.C5940c;
import com.baidu.navisdk.pronavi.smallscreen.state.C5941d;
import com.baidu.navisdk.pronavi.smallscreen.uiframe.C5942a;
import com.baidu.navisdk.pronavi.smallscreen.uiframe.RGSmallScreenBaseUiFrame;
import com.baidu.navisdk.pronavi.viewangle.InterfaceC6382a;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.nplatform.comapi.map.InterfaceC7543h;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.jvm.internal.C15526s;
import p739xn.C20232n;

/* JADX INFO: loaded from: classes2.dex */
public final class RGSmallScreenCarUiFrame extends RGSmallScreenBaseUiFrame<C5942a> {

    /* JADX INFO: renamed from: w */
    private boolean f28124w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RGSmallScreenCarUiFrame(C5942a c5942a, View view, Bundle bundle) {
        super(c5942a, view);
        c5942a.getClass();
        this.f28124w = true;
        if (bundle != null) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(this.f34618a, "RGSmallScreenCarUiFrame init: " + bundle);
            }
            if (C15526s.m79938b("samsung", bundle.getString("device_type", ""))) {
                this.f28124w = false;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private final float m28845I() {
        return ((C5942a) this.f34623f).m26205u().mo39990a() * 0.9f;
    }

    /* JADX INFO: renamed from: J */
    private final C20232n<Float, Float> m28846J() {
        Float fValueOf = Float.valueOf(1.0f);
        DisplayMetrics displayMetrics = ((C5942a) this.f34623f).mo20774a().getResources().getDisplayMetrics();
        displayMetrics.getClass();
        float f10 = displayMetrics.density;
        int i10 = (int) ((displayMetrics.widthPixels / f10) + 0.5f);
        int i11 = (int) ((displayMetrics.heightPixels / f10) + 0.5f);
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        float f11 = iMax;
        float f12 = iMin;
        float f13 = f11 / f12;
        float f14 = f12 / 360.0f;
        float f15 = f11 / 360.0f;
        C20232n<Float, Float> c20232n = f13 > 1.3f ? new C20232n<>(fValueOf, Float.valueOf(f15 / f14)) : new C20232n<>(fValueOf, fValueOf);
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "calcFactor-> pair=" + c20232n + ", minDp=" + iMin + ", maxDp=" + iMax + ", rate=" + f13 + ", minSwFactor=" + f14 + ", maxSwFactor=" + f15);
        }
        return c20232n;
    }

    /* JADX INFO: renamed from: K */
    private final void m28847K() {
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        Drawable drawableCreateFromStream = null;
        InterfaceC4720h interfaceC4720hM37249e = c7008cM34236m != null ? c7008cM34236m.m37249e() : null;
        if (interfaceC4720hM37249e != null) {
            try {
                InputStream inputStreamOpen = C4665a.m20958c().m20959a().getAssets().open("car_icon_pip.png");
                drawableCreateFromStream = Drawable.createFromStream(inputStreamOpen, null);
                inputStreamOpen.close();
            } catch (IOException unused) {
            }
            if (drawableCreateFromStream != null) {
                interfaceC4720hM37249e.mo21258a(((BitmapDrawable) drawableCreateFromStream).getBitmap());
            }
        }
    }

    @Override // com.baidu.navisdk.pronavi.smallscreen.uiframe.RGSmallScreenBaseUiFrame
    /* JADX INFO: renamed from: E */
    public void mo28848E() {
        super.mo28848E();
        C c10 = this.f34623f;
        c10.getClass();
        m37906a(new RGSSLeftBucketComponent((C5978b) c10));
        C c11 = this.f34623f;
        c11.getClass();
        m37906a(new RGSSRightBucketComponent((C5978b) c11));
        C c12 = this.f34623f;
        c12.getClass();
        m37906a(new RGGuidePanelSSComponent((C5978b) c12));
        if (mo26138d().m26184I()) {
            return;
        }
        C c13 = this.f34623f;
        c13.getClass();
        m37906a(new RGSSTestDebugGateComponent((C5978b) c13));
    }

    @Override // com.baidu.navisdk.pronavi.smallscreen.uiframe.RGSmallScreenBaseUiFrame
    /* JADX INFO: renamed from: F */
    public void mo28849F() {
        super.mo28849F();
    }

    @Override // com.baidu.navisdk.pronavi.smallscreen.uiframe.RGSmallScreenBaseUiFrame
    /* JADX INFO: renamed from: G */
    public void mo28850G() {
        super.mo28850G();
    }

    /* JADX INFO: renamed from: H */
    public final void m28851H() {
        C5939b c5939b = new C5939b(this);
        m37929a(c5939b);
        m37930a(new C5941d(this), c5939b);
        m37930a(new C5940c(this), c5939b);
        m37933b(m37935c(RGFSMTable.FsmState.SimpleGuide));
    }

    @Override // com.baidu.navisdk.pronavi.smallscreen.uiframe.RGSmallScreenBaseUiFrame, com.baidu.navisdk.pronavi.p154ui.base.RGUiFrame, com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: a */
    public void mo26134a(Configuration configuration, View view) {
        configuration.getClass();
        view.getClass();
        super.mo26134a(configuration, view);
        InterfaceC7543h interfaceC7543hM26205u = ((C5942a) this.f34623f).m26205u();
        if (interfaceC7543hM26205u != null) {
            interfaceC7543hM26205u.mo39993a(configuration.orientation != 2);
        }
        InterfaceC6382a interfaceC6382aM26207w = ((C5942a) this.f34623f).m26207w();
        if (interfaceC6382aM26207w != null) {
            interfaceC6382aM26207w.mo28856a(this.f34626i, 1, (C5978b) this.f34623f, null);
            interfaceC6382aM26207w.mo28857a(this.f34626i, (C5978b) this.f34623f);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: c */
    public void mo26137c(BaseUiFrame<?> baseUiFrame) {
        InterfaceC4720h interfaceC4720hM37249e;
        super.mo26137c(baseUiFrame);
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        if (c7008cM34236m == null || (interfaceC4720hM37249e = c7008cM34236m.m37249e()) == null) {
            return;
        }
        interfaceC4720hM37249e.mo21260b();
    }

    /* JADX INFO: renamed from: d */
    public boolean m28852d(String str) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (!enumC7268i.m38120d()) {
            return false;
        }
        enumC7268i.m38122e(this.f34618a, "isSupportCurFsmState: " + str);
        return false;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: e */
    public void mo26140e(BaseUiFrame<?> baseUiFrame) {
        super.mo26140e(baseUiFrame);
        InterfaceC6382a interfaceC6382aM26207w = ((C5942a) this.f34623f).m26207w();
        if (interfaceC6382aM26207w != null) {
            interfaceC6382aM26207w.mo28856a(this.f34626i, 1, (C5978b) this.f34623f, null);
            interfaceC6382aM26207w.mo28857a(this.f34626i, (C5978b) this.f34623f);
        }
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: f */
    public void mo26141f(BaseUiFrame<?> baseUiFrame) {
        super.mo26141f(baseUiFrame);
        m28847K();
        C4338e.m19198E().m19233a(true);
    }

    @Override // com.baidu.navisdk.uiframe.ModularUiFrame
    /* JADX INFO: renamed from: g */
    public boolean mo28853g() {
        return this.f28124w;
    }

    @Override // com.baidu.navisdk.pronavi.p154ui.base.BaseUiFrame
    /* JADX INFO: renamed from: n */
    public HashMap<String, Object> mo26145n() {
        HashMap<String, Object> map = new HashMap<>(4, 1.0f);
        Boolean bool = Boolean.FALSE;
        map.put("compass", bool);
        map.put("dpiscale", Float.valueOf(m28845I()));
        map.put("map_2d_look", Boolean.TRUE);
        map.put("3dcarlogo", bool);
        map.put("clickRouteSwitch", bool);
        map.put("xiaoDu", bool);
        map.put("xiaoDuSceneaid", bool);
        map.put("ugcDetail", bool);
        map.put("isSimpleGuideModel", bool);
        map.put("isShowServiceAreaList", bool);
        return map;
    }

    @Override // com.baidu.navisdk.pronavi.state.RGUiStateFrame
    /* JADX INFO: renamed from: s */
    public void mo26146s() {
        super.mo26146s();
        HashMap<String, C4899e> mapM23147a = C5044f.m23195c().f24146p0.m23147a("flip");
        boolean zM23149b = C5044f.m23195c().f24146p0.m23149b("flip");
        HashMap<String, C4899e> mapM33341a = C6635c.f31361a.m33341a(mapM23147a);
        C c10 = this.f34623f;
        C5427b.a aVar = C5427b.f26470c;
        c10.getClass();
        ((C5942a) c10).m26190a(aVar.m26175a((C5978b) c10, ((C5942a) this.f34623f).mo26199o(), true, zM23149b, mapM33341a, m28846J()), RouteGuideFSM.getInstance(), BNMapController.getInstance().getMapController(), new C5930a(), new C6633b());
    }

    @Override // com.baidu.navisdk.pronavi.logic.p146i.InterfaceC5787b
    /* JADX INFO: renamed from: a */
    public boolean mo28264a(String str, Bundle bundle, String str2) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(this.f34618a, "interceptFsmState: " + str + ", " + bundle + ", " + str2);
        }
        return !m28852d(str2);
    }
}
