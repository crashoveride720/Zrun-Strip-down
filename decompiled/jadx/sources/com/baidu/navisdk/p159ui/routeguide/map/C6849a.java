package com.baidu.navisdk.p159ui.routeguide.map;

import android.os.Bundle;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.comapi.base.C4543c;
import com.baidu.navisdk.comapi.mapcontrol.BNMapController;
import com.baidu.navisdk.comapi.mapcontrol.BNMapObserver;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.interfaces.C4678c;
import com.baidu.navisdk.framework.interfaces.InterfaceC4704l;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.C4913s;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.module.abtest.model.C4941j;
import com.baidu.navisdk.module.powersavemode.C5231f;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.module.pronavi.model.C5256l;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.asr.C6741d;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6769b;
import com.baidu.navisdk.p159ui.routeguide.asr.xdvoice.busi.C6771d;
import com.baidu.navisdk.p159ui.routeguide.control.C6803d;
import com.baidu.navisdk.p159ui.routeguide.control.C6807h;
import com.baidu.navisdk.p159ui.routeguide.control.C6817m;
import com.baidu.navisdk.p159ui.routeguide.control.C6818n;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6929b0;
import com.baidu.navisdk.p159ui.routeguide.model.C6949t;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.poisearch.C5412c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.pronavi.page.InterfaceC5919b;
import com.baidu.navisdk.util.common.C7269i0;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.tts.client.SpeechSynthesizer;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.map.a */
/* JADX INFO: loaded from: classes3.dex */
public class C6849a implements BNMapObserver {

    /* JADX INFO: renamed from: a */
    private final BNavigatorLogic f32535a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5919b f32536b;

    /* JADX INFO: renamed from: c */
    private int f32537c = -1;

    /* JADX INFO: renamed from: d */
    private int f32538d = 0;

    /* JADX INFO: renamed from: e */
    private C5978b f32539e;

    public C6849a(BNavigatorLogic bNavigatorLogic, InterfaceC5919b interfaceC5919b) {
        this.f32535a = bNavigatorLogic;
        this.f32536b = interfaceC5919b;
        this.f32539e = bNavigatorLogic.mo28780f();
    }

    /* JADX INFO: renamed from: a */
    private boolean m35107a(int i10, int i11) {
        if (i10 != 2) {
            return false;
        }
        switch (i11) {
            case 513:
            case 514:
            case 515:
            case 516:
            case 517:
            case 518:
            case 520:
            case 521:
                return true;
            case 519:
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m35108b(int i10, int i11) {
        if (m35107a(i10, i11)) {
            int i12 = this.f32537c;
            if (520 == i12 && 513 == i11) {
                return;
            }
            if (519 == i11) {
                i11 = 518;
            }
            if (520 == i12 && 518 == i11) {
                return;
            }
            if (!(521 == i12 && 518 == i11) && 2 == i10) {
                if (i11 == i12) {
                    this.f32538d++;
                } else {
                    this.f32537c = i11;
                    this.f32538d = 1;
                }
                if (this.f32537c == 518 && this.f32538d == 2) {
                    C4505a.m19873a().m19879a(new C4488b("asr_e_c_map_scroll"));
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.baidu.navisdk.comapi.base.InterfaceC4542b
    public void update(C4543c c4543c, int i10, int i11, Object obj) {
        int i12;
        C6817m c6817mM37251g;
        C7008c c7008cM34236m;
        C6817m c6817mM37251g2;
        int i13;
        C5978b c5978b;
        C6817m c6817mM37251g3;
        C6817m c6817mM37251g4;
        C6817m c6817mM37251g5;
        C6817m c6817mM37251g6;
        C6817m c6817mM37251g7;
        C6817m c6817mM37251g8;
        C6817m c6817mM37251g9;
        C6817m c6817mM37251g10;
        C6817m c6817mM37251g11;
        if ((this.f32535a.m37143Q() && !C6929b0.m36405D().m36456y()) || 1 == i10 || i11 == 274) {
            m35108b(i10, i11);
            String str = RGFSMTable.FsmEvent.TOUCH_MAP;
            if (1 != i10) {
                str = RGFSMTable.FsmEvent.TOUCH_MAP;
                i12 = 2;
            } else {
                if (i11 != 257) {
                    if (i11 == 262) {
                        str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        m35109b(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK);
                    } else if (i11 == 265) {
                        str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        if (C6929b0.m36405D().m36456y()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_POI_BKG_LAYER return isyawing");
                            return;
                        }
                        if (!this.f32535a.m37143Q()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_POI_BKG_LAYER return hasCalcRouteOk false");
                            return;
                        }
                        if (C6771d.m34097k().m34075d() || C6769b.m34079b().m34080a().mo22758d()) {
                            return;
                        }
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                            C7008c c7008cM34236m2 = C6784b.m34169g0().m34236m();
                            if (c7008cM34236m2 == null || (c6817mM37251g3 = c7008cM34236m2.m37251g()) == null) {
                                return;
                            }
                            c6817mM37251g3.m34696a(i10, i11);
                            return;
                        }
                        MapItem mapItem = (MapItem) obj;
                        String str2 = mapItem.mUid;
                        LogUtil.m37974e("RouteGuide", "layerID = " + str2);
                        int iM26015a = C5412c.m26015a(str2);
                        if (iM26015a >= 0) {
                            this.f32535a.m37155a(iM26015a, mapItem.mBundleParams);
                        }
                    } else if (i11 == 272) {
                        str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        if (C5415a.m26041k().m26058h()) {
                            if (!C6784b.m34169g0().m34179I()) {
                                C6828x.m34987a().m35245a0();
                            }
                            C6828x.m34987a().m35288f0();
                            C6828x.m34987a().m35171J();
                            C5416b.m26061p().m26079e(false);
                            C5416b.m26061p().m26073b(false);
                            C5416b.m26061p().m26071a(false);
                            if (C5415a.m26041k().m26054e() > -1) {
                                BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
                                BNMapController.getInstance().updateLayer(4);
                                C5415a.m26041k().m26060j();
                            }
                        } else if (C5416b.m26061p().m26088m() || C5416b.m26061p().m26085j() || C5416b.m26061p().m26086k() || C5416b.m26061p().m26084i()) {
                            C6828x.m34987a().m35245a0();
                            C6828x.m34987a().m35288f0();
                            C6828x.m34987a().m35171J();
                            C5416b.m26061p().m26079e(false);
                            C5416b.m26061p().m26073b(false);
                            C5416b.m26061p().m26071a(false);
                            C5416b.m26061p().m26066a((C4918x) null);
                            C5416b.m26061p().m26068a((GeoPoint) null);
                            C5416b.m26061p().m26063a((C4878b) null);
                            C5412c.m26027b();
                            BNMapController.getInstance().showLayer(4, false);
                            BNMapController.getInstance().updateLayer(4);
                        } else if (C5416b.m26061p().m26089n()) {
                            C6828x.m34987a().m35283e0();
                            C5416b.m26061p().m26081f(false);
                            C5416b.m26061p().m26069a(null, null);
                            C5412c.m26027b();
                            BNMapController.getInstance().showLayer(4, false);
                            BNMapController.getInstance().updateLayer(4);
                        }
                    } else if (i11 == 274) {
                        i13 = BNMapObserver.EventMapView.EVENT_MAP_ANIMATION_FINISHED;
                    } else if (i11 == 277) {
                        str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        if (C6929b0.m36405D().m36456y()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_POI_LAYER return isyawing");
                            return;
                        }
                        if (!this.f32535a.m37143Q()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_POI_LAYER return hasCalcRouteOk false");
                            return;
                        }
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                            C7008c c7008cM34236m3 = C6784b.m34169g0().m34236m();
                            if (c7008cM34236m3 == null || (c6817mM37251g4 = c7008cM34236m3.m37251g()) == null) {
                                return;
                            }
                            c6817mM37251g4.m34696a(i10, i11);
                            return;
                        }
                        if (C5416b.m26061p().m26088m() || C5416b.m26061p().m26085j() || C5416b.m26061p().m26086k() || C5416b.m26061p().m26084i()) {
                            if (!C6784b.m34169g0().m34179I()) {
                                C6828x.m34987a().m35245a0();
                            }
                            C6828x.m34987a().m35288f0();
                            C6828x.m34987a().m35171J();
                            C5416b.m26061p().m26079e(false);
                            C5416b.m26061p().m26073b(false);
                            C5416b.m26061p().m26071a(false);
                            C5416b.m26061p().m26066a((C4918x) null);
                            C5416b.m26061p().m26068a((GeoPoint) null);
                            C5416b.m26061p().m26063a((C4878b) null);
                            BNMapController.getInstance().updateLayer(3);
                        }
                        if (C5416b.m26061p().m26089n()) {
                            C6828x.m34987a().m35283e0();
                            C5416b.m26061p().m26081f(false);
                            C5416b.m26061p().m26069a(null, null);
                            BNMapController.getInstance().updateLayer(3);
                        }
                    } else if (i11 == 521) {
                        str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RouteGuide", "update EVENT_CLICKED_CAR_LOGO:  " + C5232a.f25532j);
                        }
                        if (C5232a.f25532j == 2) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_CAR_LOGO return NE_Locate_Mode_RouteDemoGPS");
                            return;
                        }
                        if (C6929b0.m36405D().m36449r()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_CAR_LOGO return isNaviReady");
                            return;
                        }
                        if (C6929b0.m36405D().m36456y()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_CAR_LOGO return isyawing");
                            return;
                        }
                        if (!this.f32535a.m37143Q()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_CAR_LOGO return hasCalcRouteOk false");
                            return;
                        }
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                            C7008c c7008cM34236m4 = C6784b.m34169g0().m34236m();
                            if (c7008cM34236m4 == null || (c6817mM37251g5 = c7008cM34236m4.m37251g()) == null) {
                                return;
                            }
                            c6817mM37251g5.m34696a(i10, i11);
                            return;
                        }
                        if (C4820j.m21710e()) {
                            this.f32535a.m37200r0();
                        }
                    } else if (i11 == 530) {
                        str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RouteGuide", "update EVENT_CLICKED_INDOOR_PARK_SPACE:  " + C5232a.f25532j);
                        }
                        if (C5232a.f25532j == 2) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_INDOOR_PARK_SPACE return NE_Locate_Mode_RouteDemoGPS");
                            return;
                        }
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                            C7008c c7008cM34236m5 = C6784b.m34169g0().m34236m();
                            if (c7008cM34236m5 == null || (c6817mM37251g6 = c7008cM34236m5.m37251g()) == null) {
                                return;
                            }
                            c6817mM37251g6.m34696a(i10, i11);
                            return;
                        }
                        if (obj instanceof MapItem) {
                            MapItem mapItem2 = (MapItem) obj;
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_INDOOR_PARK_SPACE indoorPark, mapItem=" + mapItem2);
                            this.f32535a.m37162a(mapItem2.mTitle, mapItem2.mUid, mapItem2.mLatitudeMc, mapItem2.mLongitudeMc, mapItem2.mOnlineType);
                            return;
                        }
                    } else if (i11 != 514) {
                        if (i11 != 515) {
                            switch (i11) {
                                case 517:
                                    InterfaceC4704l interfaceC4704lM21161k = C4678c.m21147p().m21161k();
                                    if ((interfaceC4704lM21161k == null || interfaceC4704lM21161k.isNodeClick()) && obj != null && C5232a.f25532j != 2) {
                                        if (RouteGuideFSM.getInstance().getTopState() == null || !RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                                            Bundle bundle = (Bundle) obj;
                                            if (bundle.getSerializable("item") != null) {
                                                MapItem mapItem3 = (MapItem) bundle.getSerializable("item");
                                                m35109b(RGFSMTable.FsmEvent.MAP_MOVE);
                                                C6823s.m34780f0().m34815L();
                                                C5416b.m26061p().m26069a(new GeoPoint(mapItem3.mLongitude, mapItem3.mLatitude), null);
                                                C6828x.m34987a().m35155D1();
                                            }
                                            break;
                                        } else {
                                            C7008c c7008cM34236m6 = C6784b.m34169g0().m34236m();
                                            if (c7008cM34236m6 != null && (c6817mM37251g9 = c7008cM34236m6.m37251g()) != null) {
                                                c6817mM37251g9.m34696a(i10, i11);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                                case 518:
                                    if (C6929b0.m36405D().m36456y()) {
                                        LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE_AROUND_ELEMENT return isyawing");
                                        break;
                                    } else if (C5232a.f25532j != 2) {
                                        if (this.f32535a.m37143Q()) {
                                            if (RouteGuideFSM.getInstance().getTopState() == null || !RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                                                if (obj != null) {
                                                    MapItem mapItem4 = (MapItem) obj;
                                                    C4913s c4913s = new C4913s();
                                                    c4913s.f23444b = mapItem4.mUid;
                                                    c4913s.f23443a = mapItem4.mTitle.replace("\\", "");
                                                    c4913s.f23445c = mapItem4.mBundleParams.getInt("style_id", 0);
                                                    mapItem4.mBundleParams.getInt("dis", 0);
                                                    GeoPoint geoPointM38258a = C7286r.m38258a(mapItem4.mBundleParams.getString("geo", ""));
                                                    c4913s.f23446d = geoPointM38258a;
                                                    if (geoPointM38258a != null && geoPointM38258a.isValid()) {
                                                        this.f32535a.m37160a(c4913s);
                                                    } else {
                                                        LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE_AROUND_ELEMENT --> poi.mGeoPoint = " + c4913s.f23446d);
                                                    }
                                                }
                                                break;
                                            } else {
                                                C7008c c7008cM34236m7 = C6784b.m34169g0().m34236m();
                                                if (c7008cM34236m7 != null && (c6817mM37251g10 = c7008cM34236m7.m37251g()) != null) {
                                                    c6817mM37251g10.m34696a(i10, i11);
                                                    break;
                                                }
                                            }
                                        } else {
                                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE_AROUND_ELEMENT return hasCalcRouteOk false");
                                            break;
                                        }
                                    }
                                    break;
                                case 519:
                                    if (C5232a.f25532j != 2) {
                                        if (RouteGuideFSM.getInstance().getTopState() == null || !RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                                            if (obj instanceof MapItem) {
                                                this.f32535a.m37163a((String) null, true, ((MapItem) obj).mBundleParams);
                                            }
                                            C7411b.m39083r().m39087a("e.1.5", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, "1", null);
                                            break;
                                        } else {
                                            C7008c c7008cM34236m8 = C6784b.m34169g0().m34236m();
                                            if (c7008cM34236m8 != null && (c6817mM37251g11 = c7008cM34236m8.m37251g()) != null) {
                                                c6817mM37251g11.m34696a(i10, i11);
                                                break;
                                            }
                                        }
                                    }
                                    break;
                            }
                            return;
                        }
                        if (obj == null) {
                            return;
                        }
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE_UGC_ITEM pRGLocateMode: " + C5232a.f25532j);
                        }
                        if (C5232a.f25532j == 2) {
                            return;
                        }
                        if (!EnumC4802b.FUNC_UGC_DETAILS.m21675b()) {
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37973d("RouteGuide", "EVENT_CLICKED_ROUTE_UGC_ITEM: FUNC_UGC_DETAILS not enable");
                                return;
                            }
                            return;
                        }
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                            C7008c c7008cM34236m9 = C6784b.m34169g0().m34236m();
                            if (c7008cM34236m9 == null || (c6817mM37251g8 = c7008cM34236m9.m37251g()) == null) {
                                return;
                            }
                            c6817mM37251g8.m34696a(i10, i11);
                            return;
                        }
                        MapItem mapItem5 = (MapItem) obj;
                        Bundle bundle2 = mapItem5.mBundleParams;
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        if (!bundle2.containsKey("source")) {
                            bundle2.putInt("source", 3);
                        }
                        if (!bundle2.containsKey(MapItem.KEY_CHAT_ID)) {
                            bundle2.putString(MapItem.KEY_CHAT_ID, mapItem5.chatId);
                        }
                        bundle2.putInt("page", 1);
                        this.f32535a.m37163a(mapItem5.mUid, true, bundle2);
                        str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        i12 = 2;
                    } else {
                        if (C5415a.m26041k().m26058h()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE return by isRouteSearchMode");
                            return;
                        }
                        if (C6929b0.m36405D().m36449r()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE return isNaviReady");
                            return;
                        }
                        if (C6929b0.m36405D().m36456y()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE return isyawing");
                            return;
                        }
                        if (!this.f32535a.m37143Q()) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE return hasCalcRouteOk false");
                            return;
                        }
                        if (!EnumC4802b.FUNC_CLICK_SWITCH_ROUTE.m21675b()) {
                            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
                            if (enumC7268i.m38120d()) {
                                enumC7268i.m38122e("RouteGuide", "EVENT_CLICKED_ROUTE return FUNC_CLICK_SWITCH_ROUTE false");
                                return;
                            }
                            return;
                        }
                        if (C6828x.m34987a().f32544B) {
                            LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE return isLocalLimitPanelShow");
                            return;
                        }
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                            C7008c c7008cM34236m10 = C6784b.m34169g0().m34236m();
                            if (c7008cM34236m10 == null || (c6817mM37251g7 = c7008cM34236m10.m37251g()) == null) {
                                return;
                            }
                            c6817mM37251g7.m34696a(i10, i11);
                            return;
                        }
                        MapItem mapItem6 = (MapItem) obj;
                        LogUtil.m37974e("RouteGuide", "EVENT_CLICKED_ROUTE item= " + mapItem6.mItemID);
                        C5256l.m25012f().f25702e = mapItem6.mItemID;
                        C5256l.m25012f().f25703f = mapItem6.mCurRouteIdx;
                        if (C5256l.m25012f().f25701d) {
                            BNMapController.getInstance().setHighLightAvoidTrafficRoute(mapItem6.mItemID);
                        } else {
                            BNMapController.getInstance().setHighLightRoute(mapItem6.mItemID);
                        }
                        if (C4941j.m22615w().mo22593o() == 3) {
                            C6818n.m34704f().m34706a(C5256l.m25012f().f25702e);
                            BNMapController.getInstance().updateLayer(10);
                            BNMapController.getInstance().clearLayer(23);
                            if (mapItem6.mClickType == 1) {
                                C4941j.m22615w().m22618u();
                            } else {
                                C4941j.m22615w().m22617t();
                            }
                            str = RGFSMTable.FsmEvent.TOUCH_MAP;
                        } else {
                            m35109b(RGFSMTable.FsmEvent.TOUCH_MAP);
                            C6823s.m34780f0().m34815L();
                            int i14 = C5256l.m25012f().f25702e;
                            int i15 = C5256l.m25012f().f25703f;
                            int i16 = mapItem6.mClickType;
                            str = RGFSMTable.FsmEvent.TOUCH_MAP;
                            if (i14 == i15) {
                                if (i16 == 1) {
                                    C7411b.m39083r().m39087a("3.s.1", null, "", String.valueOf(mapItem6.mItemID));
                                } else {
                                    C7411b.m39083r().m39087a("3.s.2", null, "", String.valueOf(mapItem6.mItemID));
                                }
                                C5256l.m25012f().f25699b = false;
                                C6828x.m34987a().m35282e(true);
                            } else {
                                if (i16 == 1) {
                                    C7411b.m39083r().m39087a("3.s.1", "", null, String.valueOf(mapItem6.mItemID));
                                    if (C4941j.m22615w().mo22593o() == 1 || C4941j.m22615w().mo22593o() == 2) {
                                        C4941j.m22615w().m22618u();
                                    }
                                } else {
                                    C7411b.m39083r().m39087a("3.s.2", "", null, String.valueOf(mapItem6.mItemID));
                                    if (C4941j.m22615w().mo22593o() == 1 || C4941j.m22615w().mo22593o() == 2) {
                                        C4941j.m22615w().m22617t();
                                    }
                                }
                                C6828x.m34987a().m35358v1();
                                if (C7269i0.m38129a(C6784b.m34169g0().m34226e()).m38137a("sp_rg_instant_first_start_guide", true)) {
                                    C7269i0.m38129a(C6784b.m34169g0().m34226e()).m38144b("sp_rg_instant_first_start_guide", false);
                                    TTSPlayerControl.playTTS(JarUtils.getResources().getString(C4662R.string.nsdk_string_rg_switch_guide_tts_text), 0);
                                }
                            }
                        }
                        LogUtil.m37974e("RouteGuide", "CLICKED_ROUTE item=" + mapItem6.mItemID + "curIdx=" + mapItem6.mCurRouteIdx);
                        if (C6949t.m36781t().m36804j()) {
                            C6949t.m36781t().m36792a(this.f32535a.m37209w(), mapItem6.mItemID, null);
                        }
                    }
                    i12 = 2;
                } else {
                    i13 = 257;
                }
                if (i13 == i11 && (c5978b = this.f32539e) != null) {
                    c5978b.m20786j().m19141e("RGScaleLogoComponent").m19123a(10002).m19124a((Object) 1).m19126a();
                }
                C5978b c5978b2 = this.f32539e;
                if (c5978b2 != null) {
                    c5978b2.m29110c("RGScaleLogoComponent", 10001);
                }
                C6949t.m36781t().m36813s();
                C6803d.m34416j().m34420a(10);
                InterfaceC4704l interfaceC4704lM21161k2 = C4678c.m21147p().m21161k();
                if (interfaceC4704lM21161k2 != null) {
                    interfaceC4704lM21161k2.mo20014l(BNMapController.getInstance().getZoomLevel());
                }
                i12 = 2;
            }
            if (i12 == i10) {
                this.f32535a.m37210w0();
                C5978b c5978b3 = this.f32539e;
                if (c5978b3 != null) {
                    c5978b3.m20786j().m19141e("RGScaleLogoComponent").m19123a(10002).m19124a(Integer.valueOf(i12)).m19126a();
                }
                switch (i11) {
                    case 513:
                        LogUtil.m37974e("RouteGuide", "TYPE_GESTURE: EVENT_DOUBLE_TAP");
                        m35109b(RGFSMTable.FsmEvent.MAP_MOVE);
                        C6823s.m34780f0().m34815L();
                        C4505a.m19873a().m19879a(new C4488b("asr_e_c_map_double_tap"));
                        break;
                    case 514:
                        LogUtil.m37974e("RouteGuide", "TYPE_GESTURE: EVENT_SINGLE_TAP");
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer)) {
                            C7008c c7008cM34236m11 = C6784b.m34169g0().m34236m();
                            if (c7008cM34236m11 != null && (c6817mM37251g = c7008cM34236m11.m37251g()) != null) {
                                c6817mM37251g.m34696a(i10, i11);
                            }
                        } else {
                            if (C6823s.m34780f0().m34930m(112) || C6823s.m34780f0().m34928l(108)) {
                                C6741d.m33915k().m33933i();
                            }
                            m35109b(str);
                            C6823s.m34780f0().m34815L();
                        }
                        break;
                    case 515:
                        LogUtil.m37974e("RouteGuide", "EVENT_DOWN");
                        C6822r.m34746h().m34761g();
                        if (C5415a.m26041k().m26058h()) {
                            if (!C6784b.m34169g0().m34179I()) {
                                C6828x.m34987a().m35245a0();
                            }
                            C6828x.m34987a().m35288f0();
                            C6828x.m34987a().m35283e0();
                            C6828x.m34987a().m35171J();
                            BNMapController.getInstance().focusItem(4, C5415a.m26041k().m26054e(), false);
                            C5415a.m26041k().m26060j();
                        }
                        if (RouteGuideFSM.getInstance().getTopState() != null && RouteGuideFSM.getInstance().getTopState().equals(RGFSMTable.FsmState.DynamicLayer) && (c7008cM34236m = C6784b.m34169g0().m34236m()) != null && (c6817mM37251g2 = c7008cM34236m.m37251g()) != null) {
                            c6817mM37251g2.m34695a();
                        }
                        C6807h.m34492i().m34505h();
                        C5231f.m24805o().mo24787f();
                        break;
                    case 517:
                        LogUtil.m37974e("RouteGuide", "TYPE_GESTURE: EVENT_LONGPRESS");
                        if (C6823s.m34780f0().m34930m(112) || C6823s.m34780f0().m34928l(108)) {
                            C6741d.m33915k().m33933i();
                        }
                        m35109b(RGFSMTable.FsmEvent.MAP_MOVE);
                        C6823s.m34780f0().m34815L();
                        break;
                    case 518:
                        if (!this.f32535a.m37191m0()) {
                            if (LogUtil.LOGGABLE) {
                                LogUtil.m37974e("RouteGuide", "EVENT_SCROLL->导航进入onPause状态，不允许拖动地图！");
                                return;
                            }
                            return;
                        }
                        if (LogUtil.LOGGABLE) {
                            LogUtil.m37974e("RouteGuide", "EVENT_SCROLL");
                        }
                        if (C6823s.m34780f0().m34930m(112) || C6823s.m34780f0().m34928l(108)) {
                            C6741d.m33915k().m33933i();
                        }
                        m35109b(RGFSMTable.FsmEvent.MAP_MOVE);
                        C6823s.m34780f0().m34815L();
                        InterfaceC4704l interfaceC4704lM21161k3 = C4678c.m21147p().m21161k();
                        if (interfaceC4704lM21161k3 != null) {
                            interfaceC4704lM21161k3.mo19964X();
                        }
                        break;
                        break;
                    case 519:
                        LogUtil.m37974e("RouteGuide", "EVENT_OBVIOUS_MOVE");
                        m35109b(RGFSMTable.FsmEvent.MAP_MOVE);
                        C6823s.m34780f0().m34815L();
                        break;
                    case 520:
                        LogUtil.m37974e("RouteGuide", "TYPE_GESTURE: EVENT_DOUBLE_FINGER_ZOOM");
                        m35109b(RGFSMTable.FsmEvent.MAP_MOVE);
                        C6823s.m34780f0().m34815L();
                        break;
                }
            }
            InterfaceC5919b interfaceC5919b = this.f32536b;
            if (interfaceC5919b != null) {
                interfaceC5919b.update(c4543c, i10, i11, obj);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m35109b(String str) {
        InterfaceC5919b interfaceC5919b = this.f32536b;
        if (interfaceC5919b != null) {
            interfaceC5919b.mo28785a(str);
        } else {
            RouteGuideFSM.getInstance().run(str);
        }
    }
}
