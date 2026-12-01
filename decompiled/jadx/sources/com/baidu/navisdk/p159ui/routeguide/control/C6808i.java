package com.baidu.navisdk.p159ui.routeguide.control;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4673a0;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.jni.nativeif.JNIGuidanceControl;
import com.baidu.navisdk.model.datastruct.RoutePlanNode;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a;
import com.baidu.navisdk.module.pronavi.model.C5249e;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.AbstractC6874h;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.ViewOnClickListenerC6873g0;
import com.baidu.navisdk.p159ui.routeguide.model.C6928b;
import com.baidu.navisdk.p159ui.routeguide.model.C6938i;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.i */
/* JADX INFO: loaded from: classes3.dex */
public class C6808i implements InterfaceC5233a {

    /* JADX INFO: renamed from: a */
    private final C6928b f32273a;

    /* JADX INFO: renamed from: b */
    private boolean f32274b;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.i$a */
    public class a extends C6920u.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f32275a;

        public a(boolean z10) {
            this.f32275a = z10;
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: a */
        public void mo27475a() {
            C6808i.this.m34518b(false);
            if (this.f32275a) {
                C6784b.m34169g0().m34244u().m37278o();
            }
            C7411b.m39083r().m39087a("3.p.1", null, null, "");
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: b */
        public void mo27476b() {
            C6808i.this.m34518b(false);
            C7411b.m39083r().m39087a("3.p.1", null, "1", null);
            C6784b.m34169g0().m34219b0();
        }

        @Override // com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6920u.l
        /* JADX INFO: renamed from: c */
        public void mo27477c() {
            C7411b.m39083r().m39087a("3.p.1", null, SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null);
            C6808i.this.m34518b(false);
            if (this.f32275a) {
                C6784b.m34169g0().m34244u().m37278o();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.i$b */
    public class b implements InterfaceC4673a0 {
        public b(C6808i c6808i) {
        }

        @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4673a0
        /* JADX INFO: renamed from: k */
        public View[] mo21135k() {
            AbstractC6874h abstractC6874hM34665a;
            if (C6815k.m34664g().m34672c(1001)) {
                abstractC6874hM34665a = C6815k.m34664g().m34665a(1001);
            } else if (C6815k.m34664g().m34672c(1002)) {
                abstractC6874hM34665a = C6815k.m34664g().m34665a(1002);
            } else if (C6815k.m34664g().m34672c(1004)) {
                abstractC6874hM34665a = C6815k.m34664g().m34665a(1004);
            } else {
                abstractC6874hM34665a = C6815k.m34664g().m34672c(1005) ? C6815k.m34664g().m34665a(1005) : null;
            }
            if (abstractC6874hM34665a == null || abstractC6874hM34665a.mo35433e() == null || !abstractC6874hM34665a.mo35433e().isShown()) {
                return null;
            }
            return new View[]{abstractC6874hM34665a.mo35433e()};
        }
    }

    public C6808i() {
        new HandlerC7426a("RGArriveRemindController");
        this.f32274b = false;
        this.f32273a = new C6928b();
    }

    /* JADX INFO: renamed from: b */
    private void m34506b(C5249e c5249e) {
        if (c5249e.m24889s() == 3 || c5249e.m24889s() == 5) {
            C6828x.m34987a().m35278e(128).m35916c("即将到达" + c5249e.m24870f()).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_drawable_arrive_remind_exit)).m35921g(20000).mo23955g();
            return;
        }
        if (c5249e.m24889s() == 4 || c5249e.m24889s() == 7) {
            C6828x.m34987a().m35278e(128).m35916c("即将到达" + c5249e.m24880j()).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_drawable_arrive_remind_service_area)).m35921g(20000).mo23955g();
            return;
        }
        if (c5249e.m24889s() == 1) {
            C6828x.m34987a().m35278e(128).m35916c("即将到达" + c5249e.m24880j()).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_drawable_arrive_remind_toll_station)).m35921g(20000).mo23955g();
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m34507j() {
        if (RouteGuideFSM.getInstance().isBrowseState()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "allowViaCardDisplay -> isBrowseState,return false!");
            }
            return false;
        }
        if (C6741d.m33915k().m33928d()) {
            EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e("RGArriveRemindController - DestRemind", "allowViaCardDisplay -> isRoused,return false!");
            }
            return false;
        }
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null && c5978bM34245v.m29116g0()) {
            EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e("RGArriveRemindController - DestRemind", "allowViaCardDisplay -> ugc visible ,return false!");
            }
            return false;
        }
        if (c5978bM34245v == null || !c5978bM34245v.m29101W()) {
            return true;
        }
        EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
        if (enumC7268i4.m38120d()) {
            enumC7268i4.m38122e("RGArriveRemindController - DestRemind", "allowViaCardDisplay -> isHighwaySubscriptViewVisibilty ,return false!");
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m34508k() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", "handleUIForCard ->");
        }
        C6823s.m34780f0().m34862a(false, false, false);
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        if (c5978bM34245v != null) {
            c5978bM34245v.m29104a(false);
            c5978bM34245v.m29117h0();
            c5978bM34245v.m20786j().m19141e("RGNearbySearchComponent").m19123a(10002).m19126a();
        }
        C6828x.m34987a().m35213Y();
        if (C6938i.m36542u().m36568l()) {
            C6784b.m34169g0().m34249z();
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENLARGE_ROADMAP_HIDE);
        }
    }

    /* JADX INFO: renamed from: l */
    private Bitmap m34509l() {
        Bitmap bitmapDecodeByteArray;
        Bundle bundle = new Bundle();
        BNRouteGuider.getInstance().getDestStreetViewInfo(bundle);
        if (bundle.isEmpty()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "obtainStreetImage return !! data == null!");
            }
        } else {
            byte[] byteArray = bundle.getByteArray(RouteGuideParams.RGKey.ExpandMap.ImageBytes);
            if (byteArray != null && byteArray.length > 0) {
                EnumC7268i enumC7268i2 = EnumC7268i.PRO_NAV;
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e("RGArriveRemindController - DestRemind", "obtainStreetImage Image Buf is not Null!");
                }
                try {
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                } catch (OutOfMemoryError e10) {
                    EnumC7268i enumC7268i3 = EnumC7268i.PRO_NAV;
                    if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e("RGArriveRemindController - DestRemind", "obtainStreetImage Image crash : " + e10);
                    }
                    bitmapDecodeByteArray = null;
                }
                m34510a().m36400a(bitmapDecodeByteArray);
                return bitmapDecodeByteArray;
            }
            EnumC7268i enumC7268i4 = EnumC7268i.PRO_NAV;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e("RGArriveRemindController - DestRemind", "obtainStreetImage Image Buf is Null!");
            }
        }
        bitmapDecodeByteArray = null;
        m34510a().m36400a(bitmapDecodeByteArray);
        return bitmapDecodeByteArray;
    }

    /* JADX INFO: renamed from: a */
    public void m34513a(RoutePlanNode routePlanNode) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", "showArriveViaReminderCard--> RoutePlanNode = " + routePlanNode.toString());
        }
        if (BNSettingManager.isShowRemindDialog()) {
            if (!C6823s.m34780f0().m34878b(142)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveRemindController - DestRemind", "showArriveViaReminderCard allowOperableNotificationShow false");
                }
            } else if (routePlanNode != null) {
                m34508k();
                boolean z10 = routePlanNode.getPoiType() == 986112;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGArriveRemindController - DestRemind", "showArriveViaReminderCard--> isParkPoiType = " + z10);
                }
                if (z10) {
                    C6784b.m34169g0().m34244u().m37274c(false);
                }
                C6828x.m34987a().m35285f(142).m36277a("途经点已到达，是否结束导航？").m36303k(2).m36287c(RGFSMTable.FsmEvent.CONTINUE_NAVI).m36283b("结束导航").m36304k(false).m36290e(20000).m36276a(new a(z10)).mo23955g();
                m34518b(true);
                C7411b.m39083r().m39087a("3.p.1", "", null, null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34519c() {
        C6815k.m34664g().m34669b(1006);
    }

    /* JADX INFO: renamed from: d */
    public void m34520d() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", "hideArriveServiceAreaCard-> ");
        }
        C6815k.m34664g().m34669b(1004);
    }

    /* JADX INFO: renamed from: e */
    public void m34521e() {
        C6815k.m34664g().m34669b(1001);
    }

    /* JADX INFO: renamed from: f */
    public void m34522f() {
        m34521e();
        m34520d();
        m34519c();
    }

    /* JADX INFO: renamed from: g */
    public void m34523g() {
        C6815k.m34664g().m34669b(ARPMessageType.MSG_TYPE_MUSIC_RESET);
    }

    /* JADX INFO: renamed from: h */
    public boolean m34524h() {
        return this.f32274b;
    }

    /* JADX INFO: renamed from: i */
    public void m34525i() {
        ViewOnClickListenerC6873g0 viewOnClickListenerC6873g0 = new ViewOnClickListenerC6873g0();
        m34522f();
        C6815k.m34664g().m34667a(viewOnClickListenerC6873g0);
    }

    @Override // com.baidu.navisdk.module.pronavi.abs.InterfaceC5233a
    public void release() {
        C6928b c6928b = this.f32273a;
        if (c6928b != null) {
            c6928b.m36404e();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m34518b(boolean z10) {
        this.f32274b = z10;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC4673a0 m34517b() {
        return new b(this);
    }

    /* JADX INFO: renamed from: a */
    public void m34511a(int i10) {
        m34512a(i10, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m34512a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", "handleArriveViaReminderMsg--> index = " + i10);
        }
        if (!m34507j()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "handleArriveViaReminderMsg--> allowViaCardDisplay=false, return !");
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        if (JNIGuidanceControl.getInstance().getViaPoint(i10, bundle)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "handleArriveViaReminderMsg: index --> " + i10 + ", bundle: " + bundle);
            }
            GeoPoint geoPoint = new GeoPoint((int) (bundle.getDouble("x") * 100000.0d), (int) (bundle.getDouble("y") * 100000.0d));
            EnumC5120b enumC5120b = EnumC5120b.INSTANCE;
            if (enumC5120b.m23676c(geoPoint)) {
                m34510a().m36403d();
                C5119a c5119aM23670b = enumC5120b.m23670b(geoPoint);
                if (c5119aM23670b != null) {
                    c5119aM23670b.setPoiType(i11);
                    m34513a(c5119aM23670b);
                }
                InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
                if (interfaceC4704lM21161k != null) {
                    interfaceC4704lM21161k.mo20002g(i10);
                    return;
                }
                return;
            }
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "handleArriveViaReminderMsg: isViaNode --> false");
                return;
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", "handleArriveViaReminderMsg: Error --> GetViaPoint returns false");
        }
    }

    /* JADX INFO: renamed from: a */
    public C6928b m34510a() {
        return this.f32273a;
    }

    /* JADX INFO: renamed from: a */
    public void m34515a(boolean z10, RoutePlanNode routePlanNode) {
        String str;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", "DestRemind showArriveDestReminderCard -> hasDestPark = " + z10 + ", routePlanNode = " + routePlanNode);
        }
        if (routePlanNode != null) {
            C6828x.m34987a().m35278e(127).m35916c("即将到达" + routePlanNode.mName).m35914b(C7080b.m37806f(C4662R.drawable.nsdk_ic_dest_arrive_reminder)).m35921g(20000).mo23955g();
            boolean z11 = m34510a().m36401b() != null;
            if (!z10 && !z11) {
                str = "1";
            } else if (z10 && !z11) {
                str = SpeechSynthesizer.REQUEST_HTTP_DNS_ON;
            } else if (z10 || !z11) {
                str = (z10 && z11) ? "4" : "";
            } else {
                str = "3";
            }
            C7411b.m39083r().m39087a("3.p.2", str, null, null);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m34514a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", "DestRemind handleCardDisplay -> hasDestPark= " + z10);
        }
        Bitmap bitmapM34509l = m34509l();
        if (!z10 && this.f32273a.m36399a() <= 50 && bitmapM34509l == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "DestRemind 车点与终点距离<=50米，且没有停车场和目的地街景图,直接退出导航!");
            }
            C6784b.m34169g0().m34219b0();
            return;
        }
        RoutePlanNode routePlanNodeM22508g = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g();
        if (routePlanNodeM22508g == null) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "DestRemind 算路节点为null直接退出导航!");
            }
            C6784b.m34169g0().m34219b0();
            return;
        }
        m34515a(z10, routePlanNodeM22508g);
    }

    /* JADX INFO: renamed from: a */
    public boolean m34516a(C5249e c5249e) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("showArriveServiceAreaCard-> data: ");
            sb2.append(c5249e == null ? "null" : c5249e.toString());
            enumC7268i.m38122e("RGArriveRemindController - DestRemind", sb2.toString());
        }
        if (!m34507j()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveRemindController - DestRemind", "showArriveServiceAreaCard--> allowViaCardDisplay=false, return !");
            }
            return false;
        }
        if (c5249e == null) {
            return false;
        }
        m34522f();
        m34508k();
        m34506b(c5249e);
        C7411b.m39083r().m39087a("3.p.3.3", null, null, null);
        return true;
    }
}
