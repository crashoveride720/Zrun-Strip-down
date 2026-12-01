package com.baidu.platform.comapi.walknavi.fsm;

import android.graphics.Point;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.WinRound;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p223p.C7855f;
import com.baidu.platform.comapi.wnplatform.walkmap.InterfaceC7880e;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateEntry extends RGStateCar3D {

    /* JADX INFO: renamed from: b */
    private int f37393b = 0;

    /* JADX INFO: renamed from: a */
    private InterfaceC7880e f37392a = new C7708a();

    /* JADX INFO: renamed from: com.baidu.platform.comapi.walknavi.fsm.RGStateEntry$a */
    public class C7708a implements InterfaceC7880e {
        public C7708a() {
        }

        @Override // com.baidu.platform.comapi.wnplatform.walkmap.InterfaceC7880e
        /* JADX INFO: renamed from: a */
        public void mo41178a() {
            if (RGStateEntry.this.f37393b == 1) {
                C7799a.m42018b("Animate", "onMapViewAnimationFinish --- move2center");
                MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
                if (mapStatusM42439d != null) {
                    int iMo40277j = C7699b.m41013m().m41020G().mo40277j();
                    MapStatus.Builder builder = new MapStatus.Builder(mapStatusM42439d);
                    WinRound winRound = mapStatusM42439d.winRound;
                    int[] iArr = {(winRound.left + winRound.right) / 2, (Math.abs((winRound.bottom - iMo40277j) - winRound.top) * 7) / 10};
                    int[] iArr2 = {0, 0};
                    C7699b.m41013m().m41117s().m42434a(iArr, iArr2);
                    LatLng latLngMc2ll = CoordUtil.mc2ll(new GeoPoint(iArr2[1], iArr2[0]));
                    LatLng latLng = mapStatusM42439d.target;
                    double d10 = (latLng.latitude * 2.0d) - latLngMc2ll.latitude;
                    double d11 = (latLng.longitude * 2.0d) - latLngMc2ll.longitude;
                    C7799a.m42014a("x is " + d10);
                    C7799a.m42014a("y is " + d11);
                    builder.target(new LatLng(d10, d11));
                    C7699b.m41013m().m41117s().m42429a(builder.build(), 500);
                }
                RGStateEntry.this.f37393b = 2;
                return;
            }
            if (RGStateEntry.this.f37393b != 2) {
                RGStateEntry.this.f37393b = 0;
                C7699b.m41013m().m41117s().m42431a((InterfaceC7880e) null);
                C7699b.m41013m().m41110k().run(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D);
                return;
            }
            GeoPoint geoPointM41968n = C7699b.m41013m().m41116r().m41968n();
            MapStatus mapStatusM42439d2 = C7699b.m41013m().m41117s().m42439d();
            if (mapStatusM42439d2 != null && geoPointM41968n != null) {
                MapStatus.Builder builder2 = new MapStatus.Builder(mapStatusM42439d2);
                WinRound winRound2 = mapStatusM42439d2.winRound;
                long jAbs = 0 - ((Math.abs(winRound2.bottom - winRound2.top) * 2) / 10);
                WinRound winRound3 = mapStatusM42439d2.winRound;
                builder2.targetScreen(new Point((winRound3.right + winRound3.left) / 2, ((winRound3.top + winRound3.bottom) / 2) - ((int) jAbs)));
                if (geoPointM41968n.getLongitudeE6() != 0.0d && geoPointM41968n.getLatitudeE6() != 0.0d) {
                    builder2.target(C7855f.m42315a(geoPointM41968n));
                    C7699b.m41013m().m41117s().m42428a(builder2.build());
                }
            }
            RGStateEntry.this.f37393b = 0;
            C7699b.m41013m().m41116r().m41938c(false);
            C7699b.m41013m().m41117s().m42431a((InterfaceC7880e) null);
            C7699b.m41013m().m41044a(1000, RGFSMTable.FsmState.Car3D);
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGStateCar3D, com.baidu.platform.comapi.walknavi.fsm.RGState
    public void exit() {
        this.f37393b = 0;
        C7699b.m41013m().m41117s().m42431a((InterfaceC7880e) null);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGStateCar3D, com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionMapStatus() {
        C7699b.m41013m().m41020G().mo40265c();
        C7699b.m41013m().m41117s().m42432a(true);
        C7699b.m41013m().m41117s().m42431a(this.f37392a);
        GeoPoint geoPointM41968n = C7699b.m41013m().m41116r().m41968n();
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        if (mapStatusM42439d != null) {
            MapStatus.Builder builder = new MapStatus.Builder(mapStatusM42439d);
            if (mapStatusM42439d.zoom < 19.0f) {
                builder.zoom(19.0f);
            }
            if (geoPointM41968n.getLongitudeE6() != 0.0d && geoPointM41968n.getLatitudeE6() != 0.0d) {
                builder.target(C7855f.m42315a(geoPointM41968n));
                C7699b.m41013m().m41117s().m42429a(builder.build(), 500);
            }
            this.f37393b = 1;
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGStateCar3D, com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionNaviEngine() {
        C7699b.m41013m().m41116r().m41938c(true);
        C7699b.m41013m().m41116r().m41962k(0);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGStateCar3D, com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionUI() {
        C7699b.m41013m().m41020G().mo40262b();
        C7699b.m41013m().m41020G().mo40268d(C3594R.drawable.wsdk_drawable_rg_ic_walk_bike3d_new);
    }
}
