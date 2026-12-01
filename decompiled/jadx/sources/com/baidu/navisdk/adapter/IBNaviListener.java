package com.baidu.navisdk.adapter;

import android.graphics.Bitmap;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.baidu.navisdk.adapter.struct.BNHighwayInfo;
import com.baidu.navisdk.adapter.struct.BNHighwayPanelModel;
import com.baidu.navisdk.adapter.struct.BNRoadCondition;
import com.baidu.navisdk.adapter.struct.BNavLineItem;
import com.baidu.navisdk.adapter.struct.BNaviInfo;
import com.baidu.navisdk.adapter.struct.BNaviLocation;
import com.baidu.navisdk.adapter.struct.GuidePanelMessage;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class IBNaviListener {

    public enum Action {
        SHOW,
        UPDATE,
        HIDE
    }

    public enum DayNightMode {
        DAY,
        NIGHT
    }

    public enum MapStateMode {
        BROWSE,
        NAVING
    }

    public void onArriveDestination() {
    }

    public void onArrivedWayPoint(int i10) {
    }

    public void onAutoScaleChanged(boolean z10) {
    }

    public void onCarLogoToEndRedLineChanged(boolean z10) {
    }

    public void onDayNightChanged(DayNightMode dayNightMode) {
    }

    public void onDiyVoiceModeChanged(int i10) {
    }

    public void onEnlargeMapUpdate(Action action, View view, String str, int i10, String str2, Bitmap bitmap, SpannableStringBuilder spannableStringBuilder) {
    }

    public void onFastExitWayInfoUpdate(Action action, String str, int i10, String str2) {
    }

    public void onFullViewModeChanged(int i10) {
    }

    public void onGuideInfoUpdate(BNaviInfo bNaviInfo, GuidePanelMessage guidePanelMessage) {
    }

    public void onGuideModeChanged(int i10) {
    }

    public void onGuideViewModeChanged(int i10) {
    }

    public void onHeavyTraffic() {
    }

    public void onHighWayInfoUpdate(Action action, BNHighwayInfo bNHighwayInfo) {
    }

    public void onHighWayPanelUpdate(Action action, BNHighwayPanelModel bNHighwayPanelModel) {
    }

    public void onLaneInfoUpdate(Action action, List<BNavLineItem> list) {
    }

    public void onLocationChange(BNaviLocation bNaviLocation) {
    }

    public void onMainRouteChange(int i10) {
    }

    public void onMainSideBridgeUpdate(int i10) {
    }

    public void onMapStateChange(MapStateMode mapStateMode) {
    }

    public void onNaviGuideEnd() {
    }

    public void onNotificationShow(String str) {
    }

    public void onOverSpeed(int i10, int i11) {
    }

    public void onPreferChanged(int i10) {
    }

    public void onRemainInfoUpdate(int i10, int i11) {
    }

    public void onRemainLightsUpdate(int i10, int i11) {
    }

    public void onRoadConditionInfoUpdate(double d10, List<BNRoadCondition> list) {
    }

    public void onRoadEnlargeViewChanged(boolean z10) {
    }

    public void onRoadNameUpdate(String str) {
    }

    public void onRouteForceSwitch(String str, long j10, int i10, BNaviLocation bNaviLocation) {
    }

    public void onSpeedUpdate(int i10, int i11) {
    }

    public void onStartYawing(String str) {
    }

    public void onViaListRemainInfoUpdate(int[] iArr, int[] iArr2) {
    }

    public void onVoiceModeChanged(int i10) {
    }

    public void onYawingArriveViaPoint(int i10) {
    }

    public void onYawingSuccess() {
    }
}
