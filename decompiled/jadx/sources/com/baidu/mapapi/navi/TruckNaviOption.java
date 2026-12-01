package com.baidu.mapapi.navi;

import com.baidu.mapapi.model.LatLng;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public class TruckNaviOption extends NaviParaOption {

    /* JADX INFO: renamed from: i */
    int f19286i;

    /* JADX INFO: renamed from: j */
    double f19287j;

    /* JADX INFO: renamed from: k */
    double f19288k;

    /* JADX INFO: renamed from: l */
    double f19289l;

    /* JADX INFO: renamed from: m */
    double f19290m;

    /* JADX INFO: renamed from: n */
    double f19291n;

    /* JADX INFO: renamed from: o */
    int f19292o;

    /* JADX INFO: renamed from: p */
    boolean f19293p;

    /* JADX INFO: renamed from: q */
    String f19294q;

    /* JADX INFO: renamed from: r */
    int f19295r;

    /* JADX INFO: renamed from: s */
    int f19296s;

    /* JADX INFO: renamed from: t */
    int f19297t;

    /* JADX INFO: renamed from: u */
    int f19298u;

    /* JADX INFO: renamed from: v */
    int f19299v;

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption endName(String str) {
        return (TruckNaviOption) super.endName(str);
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption endPoint(LatLng latLng) {
        return (TruckNaviOption) super.endPoint(latLng);
    }

    public int getAxleCount() {
        return this.f19292o;
    }

    public double getAxleWeight() {
        return this.f19291n;
    }

    public int getDisplacement() {
        return this.f19296s;
    }

    public int getEmissionLimit() {
        return this.f19298u;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public String getEndName() {
        return super.getEndName();
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public LatLng getEndPoint() {
        return super.getEndPoint();
    }

    public double getHeight() {
        return this.f19287j;
    }

    public boolean getIsTrailer() {
        return this.f19293p;
    }

    public double getLength() {
        return this.f19290m;
    }

    public int getLoadWeight() {
        return this.f19299v;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public String getNaviRoutePolicy() {
        return super.getNaviRoutePolicy();
    }

    public int getPlateColor() {
        return this.f19295r;
    }

    public String getPlateNumber() {
        return this.f19294q;
    }

    public int getPowerType() {
        return this.f19297t;
    }

    public int getTruckType() {
        return this.f19286i;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public JSONArray getWayPoint() {
        return super.getWayPoint();
    }

    public double getWeight() {
        return this.f19289l;
    }

    public double getWidth() {
        return this.f19288k;
    }

    public TruckNaviOption setAxleCount(int i10) {
        this.f19292o = i10;
        return this;
    }

    public TruckNaviOption setAxleWeight(double d10) {
        this.f19291n = d10;
        return this;
    }

    public TruckNaviOption setDisplacement(int i10) {
        this.f19296s = i10;
        return this;
    }

    public TruckNaviOption setEmissionLimit(int i10) {
        this.f19298u = i10;
        return this;
    }

    public TruckNaviOption setHeight(double d10) {
        this.f19287j = d10;
        return this;
    }

    public TruckNaviOption setIsTrailer(boolean z10) {
        this.f19293p = z10;
        return this;
    }

    public TruckNaviOption setLength(double d10) {
        this.f19290m = d10;
        return this;
    }

    public TruckNaviOption setLoadWeight(int i10) {
        this.f19299v = i10;
        return this;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption setNaviRoutePolicy(NaviParaOption.NaviRoutePolicy naviRoutePolicy) {
        return (TruckNaviOption) super.setNaviRoutePolicy(naviRoutePolicy);
    }

    public TruckNaviOption setPlateColor(int i10) {
        this.f19295r = i10;
        return this;
    }

    public TruckNaviOption setPlateNumber(String str) {
        this.f19294q = str;
        return this;
    }

    public TruckNaviOption setPowerType(int i10) {
        this.f19297t = i10;
        return this;
    }

    public TruckNaviOption setTruckType(int i10) {
        this.f19286i = i10;
        return this;
    }

    @Override // com.baidu.mapapi.navi.NaviParaOption
    public TruckNaviOption setWayPoint(WayPoint wayPoint) {
        return (TruckNaviOption) super.setWayPoint(wayPoint);
    }

    public TruckNaviOption setWeight(double d10) {
        this.f19289l = d10;
        return this;
    }

    public TruckNaviOption setWidth(double d10) {
        this.f19288k = d10;
        return this;
    }
}
