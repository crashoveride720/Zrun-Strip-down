package com.baidu.navisdk.adapter;

/* JADX INFO: loaded from: classes2.dex */
public abstract class IBNaviViewListener {

    public enum Action {
        ContinueNavi,
        OpenSetting
    }

    public void onBottomBarClick(Action action) {
    }

    public void onFloatViewClicked() {
    }

    public void onFullViewButtonClick(boolean z10) {
    }

    public void onFullViewWindowClick(boolean z10) {
    }

    public void onMainInfoPanCLick() {
    }

    public void onMapClicked(double d10, double d11) {
    }

    public void onMapMoved() {
    }

    public void onNaviBackClick() {
    }

    public void onNaviSettingClick() {
    }

    public void onNaviTurnClick() {
    }

    public void onRefreshBtnClick() {
    }

    public void onViaDeleteClicked(BNRoutePlanNode bNRoutePlanNode) {
    }

    public void onZoomLevelChange(int i10) {
    }
}
