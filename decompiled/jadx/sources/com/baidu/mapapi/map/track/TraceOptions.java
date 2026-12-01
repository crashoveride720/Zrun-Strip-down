package com.baidu.mapapi.map.track;

import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.model.LatLng;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class TraceOptions {

    /* JADX INFO: renamed from: c */
    private List<LatLng> f19228c;

    /* JADX INFO: renamed from: d */
    private int[] f19229d;

    /* JADX INFO: renamed from: g */
    private boolean f19232g;

    /* JADX INFO: renamed from: h */
    private int f19233h;

    /* JADX INFO: renamed from: m */
    private BitmapDescriptor f19238m;

    /* JADX INFO: renamed from: p */
    private BM3DModelOptions f19241p;

    /* JADX INFO: renamed from: a */
    private int f19226a = -15794282;

    /* JADX INFO: renamed from: b */
    private int f19227b = 14;

    /* JADX INFO: renamed from: e */
    private int f19230e = 300;

    /* JADX INFO: renamed from: f */
    private boolean f19231f = false;

    /* JADX INFO: renamed from: i */
    private int f19234i = TraceAnimateType.TraceOverlayAnimationEasingCurveLinear.ordinal();

    /* JADX INFO: renamed from: j */
    private boolean f19235j = false;

    /* JADX INFO: renamed from: k */
    private boolean f19236k = true;

    /* JADX INFO: renamed from: l */
    private boolean f19237l = false;

    /* JADX INFO: renamed from: n */
    private boolean f19239n = true;

    /* JADX INFO: renamed from: o */
    private boolean f19240o = true;

    /* JADX INFO: renamed from: q */
    private boolean f19242q = false;

    /* JADX INFO: renamed from: r */
    private float f19243r = 5.0f;

    public enum TraceAnimateType {
        TraceOverlayAnimationEasingCurveLinear,
        TraceOverlayAnimationEasingCurveEaseIn,
        TraceOverlayAnimationEasingCurveEaseOut,
        TraceOverlayAnimationEasingCurveEaseInOut
    }

    public TraceOptions animate(boolean z10) {
        this.f19231f = z10;
        return this;
    }

    public TraceOptions animationDuration(int i10) {
        this.f19233h = i10;
        return this;
    }

    public TraceOptions animationTime(int i10) {
        if (i10 >= 300) {
            this.f19230e = i10;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: Not less than 300 milliseconds");
        return null;
    }

    public TraceOptions animationType(TraceAnimateType traceAnimateType) {
        if (traceAnimateType == null) {
            traceAnimateType = TraceAnimateType.TraceOverlayAnimationEasingCurveLinear;
        }
        this.f19234i = traceAnimateType.ordinal();
        return this;
    }

    public TraceOptions color(int i10) {
        this.f19226a = i10;
        return this;
    }

    public TraceOptions colors(int[] iArr) {
        this.f19229d = iArr;
        return this;
    }

    public TraceAnimateType getAnimateType() {
        int i10 = this.f19234i;
        if (i10 == 1) {
            return TraceAnimateType.TraceOverlayAnimationEasingCurveEaseIn;
        }
        if (i10 != 2) {
            return i10 != 3 ? TraceAnimateType.TraceOverlayAnimationEasingCurveLinear : TraceAnimateType.TraceOverlayAnimationEasingCurveEaseInOut;
        }
        return TraceAnimateType.TraceOverlayAnimationEasingCurveEaseOut;
    }

    public int getAnimationDuration() {
        return this.f19233h;
    }

    public int getAnimationTime() {
        return this.f19230e;
    }

    public float getBloomSpeed() {
        return this.f19243r;
    }

    public int getColor() {
        return this.f19226a;
    }

    public int[] getColors() {
        return this.f19229d;
    }

    public BitmapDescriptor getIcon() {
        return this.f19238m;
    }

    public TraceOverlay getOverlay() {
        TraceOverlay traceOverlay = new TraceOverlay();
        traceOverlay.f19245a = this.f19226a;
        traceOverlay.f19246b = this.f19227b;
        traceOverlay.f19247c = this.f19228c;
        traceOverlay.f19249e = this.f19230e;
        traceOverlay.f19252h = this.f19231f;
        boolean z10 = this.f19232g;
        traceOverlay.f19251g = z10;
        if (z10) {
            traceOverlay.f19248d = this.f19229d;
        }
        traceOverlay.f19250f = this.f19233h;
        traceOverlay.f19253i = this.f19234i;
        traceOverlay.f19254j = this.f19235j;
        traceOverlay.f19255k = this.f19236k;
        traceOverlay.f19256l = this.f19237l;
        traceOverlay.f19259o = this.f19238m;
        traceOverlay.f19257m = this.f19239n;
        traceOverlay.f19258n = this.f19240o;
        traceOverlay.f19260p = this.f19241p;
        boolean z11 = this.f19242q;
        traceOverlay.f19261q = z11;
        if (z11) {
            traceOverlay.f19262r = this.f19243r;
        }
        return traceOverlay;
    }

    public List<LatLng> getPoints() {
        return this.f19228c;
    }

    public int getWidth() {
        return this.f19227b;
    }

    public TraceOptions icon(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null) {
            this.f19238m = bitmapDescriptor;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: trace's icon can not be null");
        return null;
    }

    public TraceOptions icon3D(BM3DModelOptions bM3DModelOptions) {
        this.f19241p = bM3DModelOptions;
        return this;
    }

    public boolean isAnimation() {
        return this.f19231f;
    }

    public boolean isPointMove() {
        return this.f19237l;
    }

    public boolean isRotateWhenTrack() {
        return this.f19236k;
    }

    public boolean isTrackMove() {
        return this.f19235j;
    }

    public boolean isUseColorarray() {
        return this.f19232g;
    }

    public TraceOptions points(List<LatLng> list) {
        if (list == null) {
            C16412h0.m82600a("BDMapSDKException: points list can not be null");
            return null;
        }
        if (list.size() < 2) {
            C16412h0.m82600a("BDMapSDKException: points count can not less than 2");
            return null;
        }
        if (list.contains(null)) {
            C16412h0.m82600a("BDMapSDKException: points list can not contains null");
            return null;
        }
        this.f19228c = list;
        return this;
    }

    public TraceOptions setBloomSpeed(float f10) {
        this.f19243r = f10;
        return this;
    }

    public TraceOptions setDataReduction(boolean z10) {
        this.f19239n = z10;
        return this;
    }

    public TraceOptions setDataSmooth(boolean z10) {
        this.f19240o = z10;
        return this;
    }

    public TraceOptions setPointMove(boolean z10) {
        this.f19237l = z10;
        return this;
    }

    public TraceOptions setRotateWhenTrack(boolean z10) {
        this.f19236k = z10;
        return this;
    }

    public TraceOptions setTrackBloom(boolean z10) {
        this.f19242q = z10;
        return this;
    }

    public TraceOptions setTrackMove(boolean z10) {
        this.f19235j = z10;
        return this;
    }

    public TraceOptions useColorArray(boolean z10) {
        this.f19232g = z10;
        return this;
    }

    public TraceOptions width(int i10) {
        this.f19227b = i10;
        return this;
    }
}
