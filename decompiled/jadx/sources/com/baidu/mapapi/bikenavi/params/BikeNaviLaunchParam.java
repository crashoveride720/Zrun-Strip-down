package com.baidu.mapapi.bikenavi.params;

import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.walknavi.p196h.C7751b;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7750a;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BikeNaviLaunchParam {

    /* JADX INFO: renamed from: a */
    private LatLng f18018a;

    /* JADX INFO: renamed from: b */
    private LatLng f18019b;

    /* JADX INFO: renamed from: c */
    private BikeRouteNodeInfo f18020c;

    /* JADX INFO: renamed from: d */
    private BikeRouteNodeInfo f18021d;

    /* JADX INFO: renamed from: f */
    private int f18023f;

    /* JADX INFO: renamed from: e */
    private int f18022e = 0;
    public String mRoadPrefer = "0";

    /* JADX INFO: renamed from: g */
    private List<BikeRouteNodeInfo> f18024g = new LinkedList();

    public static InterfaceC7750a create() {
        return new C7751b();
    }

    public BikeNaviLaunchParam copy() {
        BikeNaviLaunchParam bikeNaviLaunchParam = new BikeNaviLaunchParam();
        bikeNaviLaunchParam.f18020c = this.f18020c;
        bikeNaviLaunchParam.f18021d = this.f18021d;
        bikeNaviLaunchParam.f18022e = this.f18022e;
        bikeNaviLaunchParam.f18018a = this.f18018a;
        bikeNaviLaunchParam.f18019b = this.f18019b;
        bikeNaviLaunchParam.f18023f = this.f18023f;
        bikeNaviLaunchParam.mRoadPrefer = this.mRoadPrefer;
        bikeNaviLaunchParam.f18024g = this.f18024g;
        return bikeNaviLaunchParam;
    }

    public BikeNaviLaunchParam endNodeInfo(BikeRouteNodeInfo bikeRouteNodeInfo) {
        this.f18021d = bikeRouteNodeInfo;
        return this;
    }

    public BikeNaviLaunchParam endPt(LatLng latLng) {
        this.f18019b = latLng;
        return this;
    }

    public BikeNaviLaunchParam extraNaviMode(int i10) {
        this.f18023f = i10;
        return this;
    }

    public BikeRouteNodeInfo getEndNodeInfo() {
        return this.f18021d;
    }

    public LatLng getEndPt() {
        return this.f18019b;
    }

    public int getExtraNaviMode() {
        return this.f18023f;
    }

    public BikeRouteNodeInfo getStartNodeInfo() {
        return this.f18020c;
    }

    public LatLng getStartPt() {
        return this.f18018a;
    }

    public int getVehicle() {
        return this.f18022e;
    }

    public List<BikeRouteNodeInfo> getViaNodes() {
        return this.f18024g;
    }

    public BikeNaviLaunchParam roadPrefer(String str) {
        this.mRoadPrefer = str;
        return this;
    }

    public void setViaNodes(List<BikeRouteNodeInfo> list) {
        this.f18024g.addAll(list);
    }

    public BikeNaviLaunchParam stPt(LatLng latLng) {
        this.f18018a = latLng;
        return this;
    }

    public BikeNaviLaunchParam startNodeInfo(BikeRouteNodeInfo bikeRouteNodeInfo) {
        this.f18020c = bikeRouteNodeInfo;
        return this;
    }

    public BikeNaviLaunchParam vehicle(int i10) {
        this.f18022e = i10;
        return this;
    }
}
