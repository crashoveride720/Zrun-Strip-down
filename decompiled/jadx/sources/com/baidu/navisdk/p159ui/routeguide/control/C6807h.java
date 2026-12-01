package com.baidu.navisdk.p159ui.routeguide.control;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.comapi.commontool.C4550d;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.comapi.routeplan.BNRoutePlaner;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.model.datastruct.C4917w;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.C6868e;
import com.baidu.navisdk.p159ui.routeguide.mapmode.subview.parkinglot.C6905c;
import com.baidu.navisdk.p159ui.routeguide.model.C6926a;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.utils.C7054f;
import com.baidu.navisdk.p159ui.util.C7086h;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.pronavi.base.logic.RGBaseLogicFrame;
import com.baidu.navisdk.pronavi.logic.func.routeplan.RGRoutePlanFunc;
import com.baidu.navisdk.pronavi.util.C6378a;
import com.baidu.navisdk.ugc.interaction.C6524c;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.logic.C7366h;
import com.baidu.navisdk.util.statistic.ProNaviStatItem;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.h */
/* JADX INFO: loaded from: classes3.dex */
public class C6807h {

    /* JADX INFO: renamed from: d */
    private static volatile C6807h f32268d;

    /* JADX INFO: renamed from: a */
    private C6868e f32269a;

    /* JADX INFO: renamed from: b */
    private boolean f32270b = false;

    /* JADX INFO: renamed from: c */
    private final Handler f32271c = new a("RGArriveDestParkController");

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.control.h$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                TTSPlayerControl.playTTS(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_arrive_find_park, Integer.valueOf(C6926a.m36387c().f33510a.size())), 0);
            } else if (i10 == 1) {
                C7411b.m39083r().m39089b("3.y.2.4");
                C6784b.m34169g0().m34219b0();
            } else {
                if (i10 != 2) {
                    return;
                }
                C6807h.this.m34496a(message.arg1);
            }
        }
    }

    private C6807h() {
    }

    /* JADX INFO: renamed from: i */
    public static C6807h m34492i() {
        if (f32268d == null) {
            synchronized (C6807h.class) {
                try {
                    if (f32268d == null) {
                        f32268d = new C6807h();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f32268d;
    }

    /* JADX INFO: renamed from: j */
    private void m34493j() {
        if (2 != C5232a.f25532j) {
            C4550d.m20144c().m20148a(C4665a.m20958c().m20959a(), System.currentTimeMillis() / 1000);
            C4550d.m20144c().m20147a(C4665a.m20958c().m20959a(), C4550d.f21790c);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m34494k() {
        m34500c();
        m34505h();
        this.f32269a = null;
        this.f32271c.removeMessages(0);
        this.f32271c.removeMessages(1);
        this.f32271c.removeMessages(2);
    }

    /* JADX INFO: renamed from: a */
    public void m34497a(boolean z10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveDestParkController - DestRemind", "showParkPopOnMap -> isArriveReminderCard=" + z10);
        }
        this.f32270b = true;
        GeoPoint geoPoint = ((C4927f) C4924c.m22463a().m22466a("RoutePlanModel")).m22508g().getGeoPoint();
        ArrayList<C4917w> arrayList = C6926a.m36387c().f33510a;
        int size = arrayList == null ? 0 : arrayList.size();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<GeoPoint> arrayList3 = new ArrayList<>();
        for (int i10 = 0; arrayList != null && i10 < size; i10++) {
            C4917w c4917w = arrayList.get(i10);
            if (c4917w != null) {
                arrayList2.add(c4917w.f23462c);
                arrayList3.add(c4917w.f23462c);
                arrayList3.add(m34491a(c4917w.f23462c, geoPoint));
            }
        }
        C5412c.m26023a((ArrayList<GeoPoint>) arrayList2, 9, 0, 0);
        BNMapController.getInstance().updateLayer(4);
        BNMapController.getInstance().showLayer(4, true);
        int iDip2px = ScreenUtil.getInstance().dip2px(25);
        int iDip2px2 = ScreenUtil.getInstance().dip2px(10);
        boolean z11 = C6828x.m34987a().m35144A() == 1;
        Rect rect = new Rect();
        C6378a c6378a = C6378a.f29433a;
        int iM31099d = c6378a.m31099d();
        int iM31101e = c6378a.m31101e();
        if (z11) {
            int iM36088a = C6905c.m36088a(arrayList, true);
            if (z10) {
                iM36088a = JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_292dp);
            }
            rect.left = iDip2px2;
            rect.top = iM31099d - iDip2px;
            rect.right = iM31101e - iDip2px2;
            rect.bottom = iM36088a + iDip2px2;
        } else {
            rect.left = iDip2px2;
            rect.top = iM31101e - iDip2px;
            rect.right = (iM31099d - m34498b()) - iDip2px2;
            rect.bottom = iDip2px2;
        }
        GeoPoint geoPointM38715a = C7366h.m38715a();
        if (geoPointM38715a != null && geoPointM38715a.isValid()) {
            arrayList3.add(geoPointM38715a);
            arrayList3.add(m34491a(geoPointM38715a, geoPoint));
        }
        arrayList3.add(geoPoint);
        C6821q.m34723c().m34728a(arrayList3, rect, z11);
    }

    /* JADX INFO: renamed from: b */
    public void m34499b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveDestParkController - DestRemind", "onParkDataFail");
        }
        m34505h();
        if (!C6926a.m36387c().f33513d) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveDestParkController - DestRemind", "onParkDataFail parkstate has exit");
                return;
            }
            return;
        }
        C7411b.m39083r().m39087a("3.y.2.1", "99", "" + i10, null);
        ProNaviStatItem.m38884L().m38918k(99);
        C6828x.m34987a().m35211X();
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34514a(false);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m34500c() {
        if (this.f32270b) {
            this.f32270b = false;
            C5412c.m26027b();
            C5412c.m26019a();
            C6926a.m36387c().m36388a();
            BNMapController.getInstance().updateLayer(4);
            BNMapController.getInstance().clearLayer(4);
            BNMapController.getInstance().showLayer(4, false);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m34501d() {
        m34494k();
        C6784b.m34169g0().m34219b0();
    }

    /* JADX INFO: renamed from: e */
    public void m34502e() {
        m34494k();
    }

    /* JADX INFO: renamed from: f */
    public void m34503f() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveDestParkController - DestRemind", "onParkDataReady");
        }
        if (!C6926a.m36387c().f33513d) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveDestParkController - DestRemind", "onParkDataReady parkstate has exit");
                return;
            }
            return;
        }
        C6828x.m34987a().m35211X();
        int size = C6926a.m36387c().f33510a.size();
        C7411b.m39083r().m39087a("3.y.2.1", "" + size, null, null);
        ProNaviStatItem.m38884L().m38918k(size);
        if (C6784b.m34169g0().m34236m() != null) {
            C6784b.m34169g0().m34236m().m37245b().m34514a(size > 0);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m34504g() {
        RGRoutePlanFunc rGRoutePlanFunc;
        m34493j();
        TTSPlayerControl.stopVoiceTTSOutput();
        C6784b.m34169g0().m34217b(false);
        C6929b0.m36405D().f33557r = false;
        if (C6926a.m36387c().f33511b < 0) {
            C6926a.m36387c().f33511b = 0;
        }
        ArrayList<C4917w> arrayList = C6926a.m36387c().f33510a;
        if (arrayList.size() == 0 || C6926a.m36387c().f33511b >= arrayList.size()) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGArriveDestParkController - DestRemind", "onReRoutePlanClick error outOfRange");
            }
            C6828x.m34987a().m35211X();
            C6784b.m34169g0().m34219b0();
            return;
        }
        C7054f.f34366a.m37679a(C6784b.m34169g0().m34233j(), "RGRouteGuideService", 600017);
        C4917w c4917w = arrayList.get(C6926a.m36387c().f33511b);
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_EXIT_ARRIVE_DEST);
        RGBaseLogicFrame rGBaseLogicFrameM34234k = C6784b.m34169g0().m34234k();
        if (rGBaseLogicFrameM34234k != null && (rGRoutePlanFunc = (RGRoutePlanFunc) rGBaseLogicFrameM34234k.m21969c("RGRoutePlanFunc")) != null) {
            rGRoutePlanFunc.m28244a(c4917w.f23469j, c4917w.f23462c, c4917w.f23472m);
        }
        C6815k.m34664g().m34669b(1000);
        m34494k();
        C6828x.m34987a().m35216Z0();
        if (C6784b.m34169g0().m34236m() != null) {
            C6808i c6808iM37245b = C6784b.m34169g0().m34236m().m37245b();
            c6808iM37245b.m34510a().m36402c();
            c6808iM37245b.m34510a().m36400a((Bitmap) null);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m34505h() {
        this.f32271c.removeMessages(1);
    }

    /* JADX INFO: renamed from: b */
    public int m34498b() {
        return JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_314dp);
    }

    /* JADX INFO: renamed from: a */
    public void m34495a() {
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGArriveDestParkController - DestRemind", "enterParkState");
        }
        BNRoutePlaner.getInstance().m20363o();
        C6828x.m34987a().m35269c0();
        BNRouteGuider.getInstance().stopRouteGuide();
        C6741d.m33915k().m33933i();
        C5231f.m24805o().mo24789h();
        if (RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.Voice)) {
            RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.VOICE_STATE_EXIT);
        }
        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.MSG_ENTER_ARRIVE_DEST);
        C6828x.m34987a().m35216Z0();
        C6524c.m32484a().m32504a(2);
        BNRoutePlaner.getInstance().m20368q(10);
    }

    /* JADX INFO: renamed from: a */
    private GeoPoint m34491a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        GeoPoint geoPoint3 = new GeoPoint();
        int longitudeE6 = (geoPoint2.getLongitudeE6() * 2) - geoPoint.getLongitudeE6();
        int latitudeE6 = (geoPoint2.getLatitudeE6() * 2) - geoPoint.getLatitudeE6();
        geoPoint3.setLongitudeE6(longitudeE6);
        geoPoint3.setLatitudeE6(latitudeE6);
        return geoPoint3;
    }

    /* JADX INFO: renamed from: a */
    public void m34496a(int i10) {
        ArrayList<C4917w> arrayList;
        if (C7086h.m37840a(500L) || (arrayList = C6926a.m36387c().f33510a) == null || arrayList.size() == 0 || i10 >= arrayList.size() || i10 < 0) {
            return;
        }
        C6926a.m36387c().m36389a(i10);
        if (this.f32269a == null) {
            this.f32269a = new C6868e();
        }
        C6815k.m34664g().m34675f();
        C6815k.m34664g().m34667a(this.f32269a);
        BNMapController.getInstance().focusItem(4, i10, true);
    }
}
