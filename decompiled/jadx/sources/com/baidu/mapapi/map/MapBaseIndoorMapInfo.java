package com.baidu.mapapi.map;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class MapBaseIndoorMapInfo {

    /* JADX INFO: renamed from: a */
    String f18535a;

    /* JADX INFO: renamed from: b */
    String f18536b;

    /* JADX INFO: renamed from: c */
    ArrayList<String> f18537c;

    public enum SwitchFloorError {
        SWITCH_OK,
        FLOOR_INFO_ERROR,
        FLOOR_OVERLFLOW,
        FOCUSED_ID_ERROR,
        SWITCH_ERROR
    }

    public MapBaseIndoorMapInfo(MapBaseIndoorMapInfo mapBaseIndoorMapInfo) {
        this.f18535a = mapBaseIndoorMapInfo.f18535a;
        this.f18536b = mapBaseIndoorMapInfo.f18536b;
        this.f18537c = mapBaseIndoorMapInfo.f18537c;
    }

    public String getCurFloor() {
        return this.f18536b;
    }

    public ArrayList<String> getFloors() {
        return this.f18537c;
    }

    public String getID() {
        return this.f18535a;
    }

    public MapBaseIndoorMapInfo(String str, String str2, ArrayList<String> arrayList) {
        this.f18535a = str;
        this.f18536b = str2;
        this.f18537c = arrayList;
    }

    public MapBaseIndoorMapInfo() {
    }
}
