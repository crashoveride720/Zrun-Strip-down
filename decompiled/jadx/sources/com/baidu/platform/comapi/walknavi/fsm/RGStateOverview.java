package com.baidu.platform.comapi.walknavi.fsm;

import android.graphics.Point;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.WinRound;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.inner.MapBound;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p223p.p225q.C7867b;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateOverview extends RGState {
    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void enter() {
        super.enter();
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void excute() {
        super.excute();
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void exit() {
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionMapStatus() {
        C7699b.m41013m().m41020G().mo40265c();
        C7699b.m41013m().m41117s().m42432a(true);
        MapBound mapBoundM41119u = C7699b.m41013m().m41119u();
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        if (mapStatusM42439d != null) {
            MapStatus.Builder builder = new MapStatus.Builder(mapStatusM42439d);
            builder.overlook(LlmConfig.TEMPERATURE_MIN);
            WinRound winRound = mapStatusM42439d.winRound;
            builder.targetScreen(new Point((winRound.right + winRound.left) / 2, ((winRound.top + winRound.bottom) / 2) - ((int) 0)));
            if (mapBoundM41119u != null) {
                int iM42395d = C7867b.m42392b().m42395d();
                int iM42394c = C7867b.m42392b().m42394c();
                int iMo40280m = C7699b.m41013m().m41020G().mo40280m();
                float fM42424a = C7699b.m41013m().m41117s().m42424a(mapBoundM41119u, iM42395d, (iM42394c - iMo40280m) - C7699b.m41013m().m41020G().mo40277j());
                builder.target(CoordUtil.mc2ll(new GeoPoint((mapBoundM41119u.getPtLB().getIntY() + mapBoundM41119u.getPtRT().getIntY()) / 2, (mapBoundM41119u.getPtLB().getIntX() + mapBoundM41119u.getPtRT().getIntX()) / 2)));
                if (fM42424a > 3.0f) {
                    fM42424a = (float) (((double) fM42424a) - 0.8d);
                }
                builder.zoom(fM42424a);
            }
            C7699b.m41013m().m41117s().m42429a(builder.build(), 500);
        }
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionNaviEngine() {
        C7699b.m41013m().m41116r().m41938c(true);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionUI() {
        C7699b.m41013m().m41020G().mo40268d(C3594R.drawable.wsdk_drawable_rg_ic_locate_walk_bike_point);
    }
}
