package com.baidu.navisdk.p159ui.routeguide.map;

import android.text.TextUtils;
import com.baidu.navisdk.apicenter.C4330h;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.model.datastruct.C4918x;
import com.baidu.navisdk.model.datastruct.C4919y;
import com.baidu.navisdk.model.datastruct.chargestation.C4878b;
import com.baidu.navisdk.model.datastruct.destrec.C4893i;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4926e;
import com.baidu.navisdk.module.nearbysearch.model.C5119a;
import com.baidu.navisdk.module.nearbysearch.model.EnumC5120b;
import com.baidu.navisdk.module.pronavi.C5232a;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.p159ui.routeguide.control.C6817m;
import com.baidu.navisdk.p159ui.routeguide.control.C6822r;
import com.baidu.navisdk.p159ui.routeguide.control.C6823s;
import com.baidu.navisdk.p159ui.routeguide.control.C6828x;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.navisdk.p159ui.routeguide.fsm.RouteGuideFSM;
import com.baidu.navisdk.p159ui.routeguide.model.C6932d;
import com.baidu.navisdk.p159ui.routeguide.navicenter.BNavigatorLogic;
import com.baidu.navisdk.p159ui.routeguide.navicenter.C7008c;
import com.baidu.navisdk.poisearch.model.C5415a;
import com.baidu.navisdk.poisearch.model.C5416b;
import com.baidu.navisdk.pronavi.data.model.C5474o;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.nplatform.comapi.MapItem;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.baidu.tts.client.SpeechSynthesizer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.routeguide.map.b */
/* JADX INFO: loaded from: classes3.dex */
public class C6850b implements BNDynamicOverlay.OnClickListener {

    /* JADX INFO: renamed from: a */
    private final BNavigatorLogic f32540a;

    public C6850b(BNavigatorLogic bNavigatorLogic) {
        this.f32540a = bNavigatorLogic;
    }

    /* JADX INFO: renamed from: a */
    public void m35110a(int i10, String str, MapItem mapItem) {
        List<C4919y> listM22473d;
        C4918x c4918x;
        GeoPoint geoPoint;
        if (C5415a.m26041k().m26058h() && (listM22473d = ((C4926e) C4924c.m22463a().m22466a("PoiSearchModel")).m22473d()) != null && listM22473d.size() >= 1) {
            int i11 = 0;
            C4919y c4919y = listM22473d.get(0);
            if (c4919y == null) {
                return;
            }
            ArrayList<C4918x> arrayListM22436g = c4919y.m22436g();
            if (arrayListM22436g == null) {
                c4918x = null;
                break;
            }
            int i12 = 0;
            while (true) {
                if (i12 >= arrayListM22436g.size()) {
                    c4918x = null;
                    break;
                }
                c4918x = arrayListM22436g.get(i12);
                if (c4918x != null && c4918x.f23479B == i10) {
                    i11 = i12;
                    break;
                }
                i12++;
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicOverlayClickListener", "handleBkgClick searchPoi = " + c4918x);
            }
            if (c4918x == null || (geoPoint = c4918x.f23491k) == null || !geoPoint.isValid()) {
                return;
            }
            if (TextUtils.isEmpty(c4918x.f23487g)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDynamicOverlayClickListener", "handleBkgClick return searchPoi mAddress is null");
                }
            } else if (EnumC5120b.INSTANCE.m23676c(c4918x.f23491k)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDynamicOverlayClickListener", "handleBkgClick return isViaPoint");
                }
            } else {
                C7411b.m39083r().m39087a("3.5.3.4", "", null, null);
                C5416b.m26061p().m26068a(c4918x.f23491k);
                C5416b.m26061p().m26066a(c4918x);
                C6822r.m34746h().m34750a(c4918x.f23479B);
                C6828x.m34987a().m35367y1();
                C5415a.m26041k().m26051c(i11);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay.OnClickListener
    public void onClicked(int i10, int i11, String str, MapItem mapItem) {
        Object[] objArr;
        String strValueOf;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicOverlayClickListener", "onClickDynamicOverlay --> key = " + i10 + ", id = " + i11 + ", sid = " + str);
        }
        C7008c c7008cM34236m = C6784b.m34169g0().m34236m();
        C6817m c6817mM37251g = c7008cM34236m != null ? c7008cM34236m.m37251g() : null;
        int iOrdinal = 1;
        if (!RouteGuideFSM.getInstance().isTopState(RGFSMTable.FsmState.DynamicLayer)) {
            objArr = false;
        } else if (c6817mM37251g != null && c6817mM37251g.m34701a(i10, i11, str, mapItem)) {
            return;
        } else {
            objArr = true;
        }
        if (i10 == 974) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicOverlayClickListener", "DEST_REC_LAYER --> sid = " + str);
            }
            if (C5415a.m26041k().m26058h() || TextUtils.isEmpty(str)) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDynamicOverlayClickListener", "DEST_REC_LAYER --> isRouteSearchMode");
                    return;
                }
                return;
            }
            Object[] objArr2 = c6817mM37251g != null && (c6817mM37251g.m34700a(0) || c6817mM37251g.m34700a(9) || c6817mM37251g.m34700a(10));
            if (objArr == true && c6817mM37251g != null && objArr2 != true) {
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("RGDynamicOverlayClickListener", "DEST_REC_LAYER --> isNotInDefaultOrParkingType");
                    return;
                }
                return;
            }
            if (c6817mM37251g != null && c6817mM37251g.m34700a(10)) {
                C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
                if (c5978bM34245v != null) {
                    C4330h c4330hM19126a = c5978bM34245v.m20786j().m19141e("RGParkingLotListComponent").m19123a(8).m19132b("uid", str).m19126a();
                    boolean z10 = c4330hM19126a != null && c4330hM19126a.m19165b("ret");
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGDynamicOverlayClickListener", "DEST_REC_LAYER --> isPoiInParkingList = " + z10);
                    }
                    if (!z10) {
                        return;
                    }
                }
                C5416b.m26061p().m26064a((C4893i) null);
                C6823s.m34780f0().m34946z();
            }
            int i12 = mapItem.mClickTag;
            if (c6817mM37251g != null) {
                c6817mM37251g.m34699a(str, i12);
                return;
            }
            return;
        }
        if (i10 == 981) {
            m35110a(i11, str, mapItem);
            return;
        }
        if (i10 != 994) {
            if (i10 == 1005 && C5232a.f25532j != 2) {
                if (!EnumC4802b.FUNC_SERVICE_AREA_LIST_PANEL.m21675b()) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("RGDynamicOverlayClickListener", "onClicked: SERVICE_AREA FUNC_SERVICE_AREA_LIST_PANEL false");
                        return;
                    }
                    return;
                } else {
                    if (RGFSMTable.FsmState.DynamicLayer == RouteGuideFSM.getInstance().getTopState()) {
                        RouteGuideFSM.getInstance().run(RGFSMTable.FsmEvent.EXIT_DYNAMIC_LAYER);
                    }
                    if (C6784b.m34169g0().m34245v() != null) {
                        C6784b.m34169g0().m34245v().m20786j().m19141e("RGHighwaySubscribeComponent").m19123a(1).m19124a((Object) mapItem.mItemSID).m19126a();
                    }
                    C7411b.m39083r().m39089b("11.0.1.1642");
                    return;
                }
            }
            return;
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicOverlayClickListener", "ROUTE_AROUND_NE_CS_BUBBLE --> sid = " + str);
        }
        if (2 == C5232a.f25532j) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicOverlayClickListener", "ROUTE_AROUND_NE_CS_BUBBLE: isMockNav");
                return;
            }
            return;
        }
        if (C5415a.m26041k().m26058h() || TextUtils.isEmpty(str)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicOverlayClickListener", "ROUTE_AROUND_NE_CS_BUBBLE: isRouteSearchMode");
                return;
            }
            return;
        }
        Object[] objArr3 = c6817mM37251g != null && (c6817mM37251g.m34700a(0) || c6817mM37251g.m34700a(6));
        if (objArr == true && c6817mM37251g != null && objArr3 != true) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicOverlayClickListener", "ROUTE_AROUND_NE_CS_BUBBLE TYPE_SHOW_CAR_SUBSCRIBE_ADD_VIA_POINT_VIEW");
                return;
            }
            return;
        }
        C4878b c4878bM36465c = C6932d.m36465c(str);
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("RGDynamicOverlayClickListener", "ROUTE_AROUND_NE_CS_BUBBLE --> info = " + c4878bM36465c);
        }
        if (c4878bM36465c == null || TextUtils.isEmpty(c4878bM36465c.m22098l()) || c4878bM36465c.m22094h() == null) {
            return;
        }
        C5119a c5119a = new C5119a();
        c5119a.mName = c4878bM36465c.m22098l();
        c5119a.mGeoPoint = c4878bM36465c.m22094h();
        c5119a.mUID = c4878bM36465c.m22104r();
        if (EnumC5120b.INSTANCE.m23678d(c5119a)) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("RGDynamicOverlayClickListener", "handleBkgClick return isViaPoint");
                return;
            }
            return;
        }
        if (c6817mM37251g != null) {
            c6817mM37251g.m34698a(c4878bM36465c);
        }
        C7411b.m39083r().m39087a("3.g.3.1", SpeechSynthesizer.REQUEST_HTTP_DNS_ON, null, null);
        try {
            C5474o.b value = ((C5474o) this.f32540a.m28779e().m25950a(C5474o.class)).m26559c().getValue();
            if (value != null) {
                iOrdinal = value.m26572c().ordinal();
            }
            strValueOf = String.valueOf(iOrdinal);
        } catch (Exception unused) {
            strValueOf = String.valueOf(0);
        }
        C7411b.m39083r().m39087a("3.17.1.1", null, null, strValueOf);
    }
}
