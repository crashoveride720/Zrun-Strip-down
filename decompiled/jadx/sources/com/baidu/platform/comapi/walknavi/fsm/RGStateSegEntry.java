package com.baidu.platform.comapi.walknavi.fsm;

import android.graphics.Point;
import com.baidu.bikenavi.C3594R;
import com.baidu.mapapi.map.MapStatus;
import com.baidu.mapapi.map.WinRound;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.walknavi.C7699b;
import com.baidu.platform.comapi.wnplatform.p223p.C7855f;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class RGStateSegEntry extends RGStateCar3D {
    @Override // com.baidu.platform.comapi.walknavi.fsm.RGStateCar3D, com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionMapStatus() {
        C7699b.m41013m().m41020G().mo40265c();
        C7699b.m41013m().m41117s().m42432a(true);
        MapStatus mapStatusM42439d = C7699b.m41013m().m41117s().m42439d();
        if (mapStatusM42439d != null) {
            MapStatus.Builder builder = new MapStatus.Builder(mapStatusM42439d);
            WinRound winRound = mapStatusM42439d.winRound;
            long jAbs = (long) (LlmConfig.TEMPERATURE_MIN - (Math.abs(winRound.bottom - winRound.top) * 0.2f));
            builder.overlook(LlmConfig.TEMPERATURE_MIN);
            WinRound winRound2 = mapStatusM42439d.winRound;
            builder.targetScreen(new Point((winRound2.right + winRound2.left) / 2, ((winRound2.top + winRound2.bottom) / 2) - ((int) jAbs)));
            if (mapStatusM42439d.zoom < 19.0f) {
                builder.zoom(19.0f);
            }
            com.baidu.platform.comapi.basestruct.Point pointM41017D = C7699b.m41013m().m41017D();
            if (pointM41017D != null) {
                builder.target(C7855f.m42315a(new GeoPoint(pointM41017D.getDoubleY(), pointM41017D.getDoubleX())));
            }
            C7699b.m41013m().m41117s().m42429a(builder.build(), 500);
        }
        C7699b.m41013m().m41116r().m41938c(true);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGStateCar3D, com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionNaviEngine() {
        C7699b.m41013m().m41116r().m41938c(true);
    }

    @Override // com.baidu.platform.comapi.walknavi.fsm.RGStateCar3D, com.baidu.platform.comapi.walknavi.fsm.RGState
    public void onActionUI() {
        C7699b.m41013m().m41020G().mo40268d(C3594R.drawable.wsdk_drawable_rg_ic_locate_walk_bike_point);
    }
}
