package com.baidu.platform.comapi.walknavi;

/* JADX INFO: loaded from: classes3.dex */
public interface IWNavigatorListener {
    void onNaviExit();

    void onPageJump(int i10, Object obj);

    void onWalkNaviModeChange(int i10, WalkNaviModeSwitchListener walkNaviModeSwitchListener);
}
