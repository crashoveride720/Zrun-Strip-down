package com.baidu.navisdk.p159ui.routeguide.fsm;

import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.util.common.C7283p0;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class RGFSMFactory {
    private final HashMap<String, RGState> mFsmTable = new HashMap<>();

    private RGState newInstance(String str) {
        if (str.equals(RGFSMTable.FsmState.SimpleGuide)) {
            return new RGStateSimpleGuide();
        }
        if (str.equals(RGFSMTable.FsmState.ArriveDest)) {
            return new RGStateArriveDest();
        }
        if (str.equals(RGFSMTable.FsmState.Voice)) {
            return new RGStateVoice();
        }
        if (str.equals(RGFSMTable.FsmState.EnlargeRoadmap)) {
            return new RGStateEnlargeRoadmap();
        }
        if (str.equals(RGFSMTable.FsmState.Fullview)) {
            return new RGStateFullview();
        }
        if (str.equals(RGFSMTable.FsmState.HUDMirror)) {
            if (!C4820j.m21708c()) {
                return new RGStateHUDMirror();
            }
        } else if (str.equals(RGFSMTable.FsmState.HUD)) {
            if (!C4820j.m21708c()) {
                return new RGStateHUD();
            }
        } else {
            if (str.equals(RGFSMTable.FsmState.BrowseMap)) {
                return new RGStateBrowseMap();
            }
            if (str.equals(RGFSMTable.FsmState.Car3D)) {
                return new RGStateCar3D();
            }
            if (str.equals(RGFSMTable.FsmState.Colladamap)) {
                return new RGStateColladamap();
            }
            if (str.equals(RGFSMTable.FsmState.Highway)) {
                return new RGStateHighway();
            }
            if (str.equals(RGFSMTable.FsmState.North2D)) {
                return new RGStateNorth2D();
            }
            if (str.equals(RGFSMTable.FsmState.NaviReady)) {
                return new RGStateNaviReady();
            }
            if (str.equals(RGFSMTable.FsmState.NearbySearch)) {
                return new RGStateNearbySearch();
            }
            if (str.equals(RGFSMTable.FsmState.IndoorPark)) {
                return new RGStateIndoorPark();
            }
            if (str.equals(RGFSMTable.FsmState.IndoorParkBrowse)) {
                return new RGStateIndoorParkBrowseMap();
            }
            if (str.equals(RGFSMTable.FsmState.IndoorParkChoose)) {
                return new RGStateIndoorParkChoose();
            }
            if (str.equals(RGFSMTable.FsmState.Pip)) {
                return new RGStatePIP();
            }
            if (str.equals(RGFSMTable.FsmState.DynamicLayer)) {
                return new RGStateDynamicLayer();
            }
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38108a("can not newInstance ".concat(str), new RuntimeException("state is null! stateName = ".concat(str)));
            }
        }
        return null;
    }

    public RGState obtainFsm(String str) {
        if (C7283p0.m38228d(str)) {
            EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38108a("obtainFsm stateName can't empty!", new RuntimeException("stateName can't empty!"));
            }
        }
        RGState rGStateNewInstance = this.mFsmTable.get(str);
        if (rGStateNewInstance == null && (rGStateNewInstance = newInstance(str)) != null) {
            this.mFsmTable.put(str, rGStateNewInstance);
        }
        return rGStateNewInstance;
    }
}
