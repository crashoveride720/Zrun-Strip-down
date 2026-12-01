package com.baidu.platform.comapi.walknavi.fsm;

import android.graphics.Point;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.WinRound;
import com.baidu.p055ar.auth.FeatureCodes;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.walknavi.p197i.C7756c;
import com.baidu.platform.comapi.walknavi.p197i.EnumC7755b;
import com.baidu.platform.comapi.wnplatform.p209d.C7799a;
import com.baidu.platform.comapi.wnplatform.p223p.C7855f;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateNorth2D extends RGState {
    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void enter() {
        super.enter();
        WGuideFSM.restoreZoomLevel();
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void excute() {
        super.excute();
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void exit() {
        WGuideFSM.saveZoomLevel();
        super.exit();
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionLayers() {
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionMapStatus() {
        C7699b.m41013m().m41020G().mo40265c();
        C7699b.m41013m().m41117s().m42432a(true);
        GeoPoint geoPointM41968n = C7699b.m41013m().m41116r().m41968n();
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        C7799a.m42018b("st", mapStatusM42439d.toString());
        MapStatus.Builder builder = new MapStatus.Builder(mapStatusM42439d);
        builder.rotate(LlmConfig.TEMPERATURE_MIN);
        builder.overlook(LlmConfig.TEMPERATURE_MIN);
        WinRound winRound = mapStatusM42439d.winRound;
        builder.targetScreen(new Point((winRound.right + winRound.left) / 2, ((winRound.top + winRound.bottom) / 2) - ((int) 0)));
        if (mapStatusM42439d.zoom < 19.0f) {
            builder.zoom(19.0f);
        }
        if (geoPointM41968n.getLongitudeE6() == 0.0d || geoPointM41968n.getLatitudeE6() == 0.0d) {
            return;
        }
        builder.target(C7855f.m42315a(geoPointM41968n));
        C7699b.m41013m().m41117s().m42429a(builder.build(), FeatureCodes.f14127VO);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionNaviEngine() {
        if (C7699b.m41013m().m41118t() == 4 || C7756c.m41524r() == EnumC7755b.REFRESH_SEGMENTBROWSE || C7756c.m41524r() == EnumC7755b.GUIDING_TO_SEGMENTBROWSE) {
            return;
        }
        C7699b.m41013m().m41116r().m41938c(false);
        C7699b.m41013m().m41116r().m41962k(1);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionUI() {
        C7699b.m41013m().m41020G().mo40262b();
        C7699b.m41013m().m41020G().mo40268d(C3594R.drawable.wsdk_drawable_rg_ic_north_walk_bike2d);
        C7699b.m41013m().m41118t();
    }
}
