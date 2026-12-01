package com.baidu.mapapi.walknavi.params;

import com.baidu.mapapi.model.LatLng;

/* JADX INFO: loaded from: classes2.dex */
public class WalkRouteNodeInfo extends AbstractC3927a {
    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public String getBuildingID() {
        return this.f19904f;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public String getFloorID() {
        return this.f19903e;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public String getKeyword() {
        return this.f19900b;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public LatLng getLocation() {
        return this.f19901c;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public RouteNodeType getType() {
        return this.f19899a;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public void setBuildingID(String str) {
        this.f19904f = str;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public void setFloorID(String str) {
        this.f19903e = str;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public void setKeyword(String str) {
        this.f19900b = str;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public void setLocation(LatLng latLng) {
        this.f19901c = latLng;
    }

    @Override // com.baidu.mapapi.walknavi.params.AbstractC3927a
    public void setType(RouteNodeType routeNodeType) {
        this.f19899a = routeNodeType;
    }
}
