package com.baidu.navisdk.p159ui.routeguide.fsm;

import android.os.Bundle;
import com.baidu.navisdk.p159ui.routeguide.C6784b;
import com.baidu.navisdk.pronavi.logic.base.C5758a;
import com.baidu.navisdk.pronavi.p154ui.base.C5978b;

/* JADX INFO: loaded from: classes3.dex */
public abstract class RGState {
    public static final String METHOD_NAME_ENTER = "enter";
    public static final String METHOD_NAME_EXCUTE = "excute";
    public static final String METHOD_NAME_EXIT = "exit";
    public static final String METHOD_NAME_INTERCEPT = "intercept";
    protected Bundle enterParams = null;
    protected Bundle exitParams = null;
    public static final String PACKAGE_NAME = RGState.class.getPackage().getName();
    public static final String CLASS_PREFIX = RGState.class.getSimpleName();

    public void enter() {
        enter(null);
    }

    public void excute(Bundle bundle) {
        this.enterParams = bundle;
        onActionUI();
        onActionNaviEngine();
        onActionLayers();
        onActionMapStatus();
    }

    public void exit(Bundle bundle) {
        this.exitParams = bundle;
        exit();
    }

    public C5758a getLogicContext() {
        return C6784b.m34169g0().m34233j();
    }

    public C5978b getUiContext() {
        return C6784b.m34169g0().m34245v();
    }

    public boolean intercept(Bundle bundle) {
        this.enterParams = bundle;
        return false;
    }

    public boolean isICar() {
        C5978b c5978bM34245v = C6784b.m34169g0().m34245v();
        return c5978bM34245v != null && c5978bM34245v.m26182G();
    }

    public abstract void onActionLayers();

    public abstract void onActionMapStatus();

    public abstract void onActionNaviEngine();

    public abstract void onActionUI();

    public void enter(Bundle bundle) {
        this.enterParams = bundle;
    }

    public void exit() {
    }

    public void excute() {
        excute(null);
    }
}
