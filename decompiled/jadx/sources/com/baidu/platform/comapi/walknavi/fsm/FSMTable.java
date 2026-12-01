package com.baidu.platform.comapi.walknavi.fsm;

import android.util.Log;
import com.baidu.navisdk.p159ui.routeguide.fsm.RGFSMTable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class FSMTable {

    /* JADX INFO: renamed from: a */
    private static final byte[] f37391a = new byte[0];
    public static HashMap<String, HashMap<String, String>> dictFSM;
    public static HashMap<String, String> dictStateBrowseMap;
    public static HashMap<String, String> dictStateCar3D;
    public static HashMap<String, String> dictStateEntry;
    public static HashMap<String, String> dictStateNorth2D;
    public static HashMap<String, String> dictStateOverview;
    public static HashMap<String, String> dictStateSeg;
    public static HashMap<String, String> dictStateSegEntry;

    /* JADX INFO: renamed from: a */
    private static void m41168a() {
        HashMap<String, HashMap<String, String>> map = new HashMap<>();
        dictFSM = map;
        map.clear();
        dictFSM.put("Entry", dictStateEntry);
        dictFSM.put("SegEntry", dictStateSegEntry);
        dictFSM.put(RGFSMTable.FsmState.North2D, dictStateNorth2D);
        dictFSM.put(RGFSMTable.FsmState.Car3D, dictStateCar3D);
        dictFSM.put(RGFSMTable.FsmState.BrowseMap, dictStateBrowseMap);
        dictFSM.put("Overview", dictStateOverview);
        dictFSM.put("Seg", dictStateSeg);
    }

    /* JADX INFO: renamed from: b */
    private static void m41169b() {
        HashMap<String, String> map = new HashMap<>();
        dictStateBrowseMap = map;
        map.clear();
        dictStateBrowseMap.put("强诱导转到分段", "Seg");
        dictStateBrowseMap.put(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D, RGFSMTable.FsmState.Car3D);
        dictStateBrowseMap.put("[查看全览]按钮点击", "Overview");
        dictStateBrowseMap.put(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR, RGFSMTable.FsmState.Car3D);
        dictStateBrowseMap.put(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK, RGFSMTable.FsmState.BACK);
        dictStateBrowseMap.put(RGFSMTable.FsmEvent.MAP_MOVE, RGFSMTable.FsmState.BrowseMap);
        dictStateBrowseMap.put(RGFSMTable.FsmEvent.TOUCH_MAP, RGFSMTable.FsmState.BrowseMap);
        dictStateBrowseMap.put(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED, RGFSMTable.FsmState.BACK);
        dictStateBrowseMap.put(RGFSMTable.FsmEvent.MSG_AUTO_LOC_CAR_WHEN_TIMEOUT, RGFSMTable.FsmState.BACK);
    }

    /* JADX INFO: renamed from: c */
    private static void m41170c() {
        HashMap<String, String> map = new HashMap<>();
        dictStateCar3D = map;
        map.clear();
        dictStateCar3D.put("强诱导转到分段", "Seg");
        dictStateCar3D.put("[查看全览]按钮点击", "Overview");
        dictStateCar3D.put(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D, RGFSMTable.FsmState.North2D);
        dictStateCar3D.put(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK, RGFSMTable.FsmState.North2D);
        dictStateCar3D.put(RGFSMTable.FsmEvent.MAP_MOVE, RGFSMTable.FsmState.BrowseMap);
        dictStateCar3D.put(RGFSMTable.FsmEvent.TOUCH_MAP, RGFSMTable.FsmState.Car3D);
        dictStateCar3D.put(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED, RGFSMTable.FsmState.Car3D);
        dictStateCar3D.put(RGFSMTable.FsmEvent.BTN_CLICK_NORTH_2D, RGFSMTable.FsmState.North2D);
    }

    /* JADX INFO: renamed from: d */
    private static void m41171d() {
        HashMap<String, String> map = new HashMap<>();
        dictStateEntry = map;
        map.clear();
        dictStateEntry.put("[查看全览]按钮点击", "Overview");
        dictStateEntry.put(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D, RGFSMTable.FsmState.Car3D);
        dictStateEntry.put(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK, RGFSMTable.FsmState.North2D);
        dictStateEntry.put(RGFSMTable.FsmEvent.MAP_MOVE, RGFSMTable.FsmState.BrowseMap);
        dictStateEntry.put(RGFSMTable.FsmEvent.TOUCH_MAP, RGFSMTable.FsmState.Car3D);
        dictStateEntry.put(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED, RGFSMTable.FsmState.Car3D);
        dictStateEntry.put(RGFSMTable.FsmEvent.BTN_CLICK_NORTH_2D, RGFSMTable.FsmState.North2D);
    }

    /* JADX INFO: renamed from: e */
    private static void m41172e() {
        HashMap<String, String> map = new HashMap<>();
        dictStateNorth2D = map;
        map.clear();
        dictStateNorth2D.put("强诱导转到分段", "Seg");
        dictStateNorth2D.put("[查看全览]按钮点击", "Overview");
        dictStateNorth2D.put(RGFSMTable.FsmEvent.BTN_CLICK_NORTH_2D, RGFSMTable.FsmState.Car3D);
        dictStateNorth2D.put(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D, RGFSMTable.FsmState.Car3D);
        dictStateNorth2D.put(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK, RGFSMTable.FsmState.Car3D);
        dictStateNorth2D.put(RGFSMTable.FsmEvent.MAP_MOVE, RGFSMTable.FsmState.BrowseMap);
        dictStateNorth2D.put(RGFSMTable.FsmEvent.TOUCH_MAP, RGFSMTable.FsmState.North2D);
        dictStateNorth2D.put(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED, RGFSMTable.FsmState.North2D);
    }

    /* JADX INFO: renamed from: f */
    private static void m41173f() {
        HashMap<String, String> map = new HashMap<>();
        dictStateOverview = map;
        map.clear();
        dictStateOverview.put("强诱导转到分段", "Seg");
        dictStateOverview.put("[查看全览]按钮点击", "Overview");
        dictStateOverview.put(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D, RGFSMTable.FsmState.Car3D);
        dictStateOverview.put(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR, RGFSMTable.FsmState.Car3D);
        dictStateOverview.put(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK, RGFSMTable.FsmState.North2D);
        dictStateOverview.put(RGFSMTable.FsmEvent.MAP_MOVE, RGFSMTable.FsmState.BrowseMap);
        dictStateOverview.put(RGFSMTable.FsmEvent.TOUCH_MAP, RGFSMTable.FsmState.BrowseMap);
        dictStateOverview.put(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED, RGFSMTable.FsmState.Car3D);
        dictStateOverview.put(RGFSMTable.FsmEvent.MSG_AUTO_LOC_CAR_WHEN_TIMEOUT, RGFSMTable.FsmState.Car3D);
    }

    /* JADX INFO: renamed from: g */
    private static void m41174g() {
        HashMap<String, String> map = new HashMap<>();
        dictStateSeg = map;
        map.clear();
        dictStateSeg.put("强诱导转到分段", "Seg");
        dictStateSeg.put("[查看全览]按钮点击", "Overview");
        dictStateSeg.put(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D, RGFSMTable.FsmState.Car3D);
        dictStateSeg.put(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR, RGFSMTable.FsmState.Car3D);
        dictStateSeg.put(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK, RGFSMTable.FsmState.North2D);
        dictStateSeg.put(RGFSMTable.FsmEvent.MAP_MOVE, RGFSMTable.FsmState.BrowseMap);
        dictStateSeg.put(RGFSMTable.FsmEvent.TOUCH_MAP, RGFSMTable.FsmState.BrowseMap);
        dictStateSeg.put(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED, RGFSMTable.FsmState.Car3D);
        dictStateSeg.put(RGFSMTable.FsmEvent.MSG_AUTO_LOC_CAR_WHEN_TIMEOUT, RGFSMTable.FsmState.Car3D);
    }

    /* JADX INFO: renamed from: h */
    private static void m41175h() {
        HashMap<String, String> map = new HashMap<>();
        dictStateSegEntry = map;
        map.clear();
        dictStateSegEntry.put("[查看全览]按钮点击", "Overview");
        dictStateSegEntry.put(RGFSMTable.FsmEvent.BTN_CLICK_CAR_3D, RGFSMTable.FsmState.Car3D);
        dictStateSegEntry.put(RGFSMTable.FsmEvent.BTN_CLICK_LOC_CAR, RGFSMTable.FsmState.Car3D);
        dictStateSegEntry.put(RGFSMTable.FsmEvent.MAP_COMPASS_CLICK, RGFSMTable.FsmState.North2D);
        dictStateSegEntry.put(RGFSMTable.FsmEvent.MAP_MOVE, RGFSMTable.FsmState.BrowseMap);
        dictStateSegEntry.put(RGFSMTable.FsmEvent.TOUCH_MAP, RGFSMTable.FsmState.Car3D);
        dictStateSegEntry.put(RGFSMTable.FsmEvent.MSG_YAWING_REROUTED, RGFSMTable.FsmState.Car3D);
    }

    public static void initTransition() {
        m41171d();
        m41175h();
        m41172e();
        m41170c();
        m41169b();
        m41173f();
        m41174g();
        m41168a();
    }

    public static String queryDestState(String str, String str2) {
        synchronized (f37391a) {
            try {
                new HashMap();
                HashMap<String, String> map = dictFSM.get(str);
                if (map == null) {
                    Log.e(FSMTable.class.getSimpleName(), "不存在该状态对应的状态机，请完善逻辑!");
                    return null;
                }
                String str3 = map.get(str2);
                if (str3 != null) {
                    return str3;
                }
                Log.e(FSMTable.class.getSimpleName(), "处于状态 (" + str + ")时， 不存在执行event = " + str2 + " 的跳转，请考虑是否完善逻辑!");
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void release() {
        HashMap<String, HashMap<String, String>> map = dictFSM;
        if (map != null) {
            map.clear();
        }
        HashMap<String, String> map2 = dictStateEntry;
        if (map2 != null) {
            map2.clear();
            dictStateEntry = null;
        }
        HashMap<String, String> map3 = dictStateSegEntry;
        if (map3 != null) {
            map3.clear();
            dictStateSegEntry = null;
        }
        HashMap<String, String> map4 = dictStateNorth2D;
        if (map4 != null) {
            map4.clear();
            dictStateNorth2D = null;
        }
        HashMap<String, String> map5 = dictStateCar3D;
        if (map5 != null) {
            map5.clear();
            dictStateCar3D = null;
        }
        HashMap<String, String> map6 = dictStateBrowseMap;
        if (map6 != null) {
            map6.clear();
            dictStateBrowseMap = null;
        }
        HashMap<String, String> map7 = dictStateOverview;
        if (map7 != null) {
            map7.clear();
            dictStateOverview = null;
        }
        HashMap<String, String> map8 = dictStateSeg;
        if (map8 != null) {
            map8.clear();
            dictStateSeg = null;
        }
    }
}
