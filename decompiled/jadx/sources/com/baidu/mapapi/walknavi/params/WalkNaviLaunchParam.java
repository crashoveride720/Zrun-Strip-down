package com.baidu.mapapi.walknavi.params;

import com.baidu.mapapi.model.LatLng;
import com.baidu.platform.comapi.walknavi.p196h.C7753d;
import com.baidu.platform.comapi.walknavi.p196h.InterfaceC7752c;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WalkNaviLaunchParam {

    /* JADX INFO: renamed from: a */
    private LatLng f19893a;

    /* JADX INFO: renamed from: b */
    private LatLng f19894b;

    /* JADX INFO: renamed from: c */
    private AbstractC3927a f19895c;

    /* JADX INFO: renamed from: d */
    private AbstractC3927a f19896d;

    /* JADX INFO: renamed from: e */
    private List<AbstractC3927a> f19897e = new LinkedList();

    /* JADX INFO: renamed from: f */
    private int f19898f;

    public static InterfaceC7752c create() {
        return new C7753d();
    }

    public WalkNaviLaunchParam copy() {
        WalkNaviLaunchParam walkNaviLaunchParam = new WalkNaviLaunchParam();
        walkNaviLaunchParam.f19895c = this.f19895c;
        walkNaviLaunchParam.f19896d = this.f19896d;
        walkNaviLaunchParam.f19893a = this.f19893a;
        walkNaviLaunchParam.f19894b = this.f19894b;
        walkNaviLaunchParam.f19898f = this.f19898f;
        walkNaviLaunchParam.f19897e = this.f19897e;
        return walkNaviLaunchParam;
    }

    public WalkNaviLaunchParam endNodeInfo(WalkRouteNodeInfo walkRouteNodeInfo) {
        this.f19896d = walkRouteNodeInfo;
        return this;
    }

    public WalkNaviLaunchParam endPt(LatLng latLng) {
        this.f19894b = latLng;
        return this;
    }

    public WalkNaviLaunchParam extraNaviMode(int i10) {
        this.f19898f = i10;
        return this;
    }

    public AbstractC3927a getEndNodeInfo() {
        return this.f19896d;
    }

    public LatLng getEndPt() {
        return this.f19894b;
    }

    public int getExtraNaviMode() {
        return this.f19898f;
    }

    public AbstractC3927a getStartNodeInfo() {
        return this.f19895c;
    }

    public LatLng getStartPt() {
        return this.f19893a;
    }

    public List<AbstractC3927a> getViaNodes() {
        return this.f19897e;
    }

    public void setViaNodes(List<AbstractC3927a> list) {
        this.f19897e.addAll(list);
    }

    public WalkNaviLaunchParam stPt(LatLng latLng) {
        this.f19893a = latLng;
        return this;
    }

    public WalkNaviLaunchParam startNodeInfo(WalkRouteNodeInfo walkRouteNodeInfo) {
        this.f19895c = walkRouteNodeInfo;
        return this;
    }
}
