package com.baidu.mapapi.utils.route;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class RouteParaOption {

    /* JADX INFO: renamed from: a */
    LatLng f19764a;

    /* JADX INFO: renamed from: b */
    LatLng f19765b;

    /* JADX INFO: renamed from: c */
    String f19766c;

    /* JADX INFO: renamed from: d */
    String f19767d;

    /* JADX INFO: renamed from: e */
    String f19768e;

    /* JADX INFO: renamed from: f */
    String f19769f;

    /* JADX INFO: renamed from: g */
    String f19770g;

    /* JADX INFO: renamed from: h */
    EBusStrategyType f19771h = EBusStrategyType.bus_recommend_way;

    public enum EBusStrategyType {
        bus_time_first,
        bus_transfer_little,
        bus_walk_little,
        bus_no_subway,
        bus_recommend_way
    }

    public RouteParaOption busStrategyType(EBusStrategyType eBusStrategyType) {
        this.f19771h = eBusStrategyType;
        return this;
    }

    public RouteParaOption cityName(String str) {
        this.f19768e = str;
        return this;
    }

    public RouteParaOption endName(String str) {
        this.f19767d = str;
        return this;
    }

    public RouteParaOption endPoiId(String str) {
        this.f19770g = str;
        return this;
    }

    public RouteParaOption endPoint(LatLng latLng) {
        this.f19765b = latLng;
        return this;
    }

    public EBusStrategyType getBusStrategyType() {
        return this.f19771h;
    }

    public String getCityName() {
        return this.f19768e;
    }

    public String getEndName() {
        return this.f19767d;
    }

    public String getEndPoiId() {
        return this.f19770g;
    }

    public LatLng getEndPoint() {
        return this.f19765b;
    }

    public String getStartName() {
        return this.f19766c;
    }

    public String getStartPoiId() {
        return this.f19769f;
    }

    public LatLng getStartPoint() {
        return this.f19764a;
    }

    public RouteParaOption startName(String str) {
        this.f19766c = str;
        return this;
    }

    public RouteParaOption startPoiId(String str) {
        this.f19769f = str;
        return this;
    }

    public RouteParaOption startPoint(LatLng latLng) {
        this.f19764a = latLng;
        return this;
    }
}
