package com.baidu.mapapi.map.track;

import com.baidu.mapapi.map.BM3DModelOptions;
import com.baidu.mapapi.map.BitmapDescriptor;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.model.LatLngBounds;
import com.baidu.mapsdkplatform.comapi.map.p086z.InterfaceC4108b;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class TraceOverlay {

    /* JADX INFO: renamed from: c */
    List<LatLng> f19247c;

    /* JADX INFO: renamed from: d */
    int[] f19248d;

    /* JADX INFO: renamed from: g */
    boolean f19251g;

    /* JADX INFO: renamed from: h */
    boolean f19252h;

    /* JADX INFO: renamed from: i */
    int f19253i;

    /* JADX INFO: renamed from: j */
    boolean f19254j;
    public InterfaceC4108b mListener;

    /* JADX INFO: renamed from: o */
    BitmapDescriptor f19259o;

    /* JADX INFO: renamed from: p */
    BM3DModelOptions f19260p;

    /* JADX INFO: renamed from: a */
    int f19245a = -265058817;

    /* JADX INFO: renamed from: b */
    int f19246b = 14;

    /* JADX INFO: renamed from: e */
    int f19249e = 300;

    /* JADX INFO: renamed from: f */
    int f19250f = 0;

    /* JADX INFO: renamed from: k */
    boolean f19255k = true;

    /* JADX INFO: renamed from: l */
    boolean f19256l = false;

    /* JADX INFO: renamed from: m */
    boolean f19257m = true;

    /* JADX INFO: renamed from: n */
    boolean f19258n = true;

    /* JADX INFO: renamed from: q */
    boolean f19261q = false;

    /* JADX INFO: renamed from: r */
    float f19262r = 5.0f;

    /* JADX INFO: renamed from: s */
    boolean f19263s = false;

    /* JADX INFO: renamed from: t */
    boolean f19264t = false;

    public void clear() {
        this.mListener.mo17803b(this);
    }

    public int getAnimationDuration() {
        return this.f19250f;
    }

    public int getAnimationTime() {
        return this.f19249e;
    }

    public int getAnimationType() {
        return this.f19253i;
    }

    public float getBloomSpeed() {
        return this.f19262r;
    }

    public int getColor() {
        return this.f19245a;
    }

    public int[] getColors() {
        return this.f19248d;
    }

    public BitmapDescriptor getIcon() {
        return this.f19259o;
    }

    public BM3DModelOptions getIcon3D() {
        return this.f19260p;
    }

    public LatLngBounds getLatLngBounds() {
        List<LatLng> list = this.f19247c;
        if (list == null || list.size() == 0) {
            return null;
        }
        LatLngBounds.Builder builder = new LatLngBounds.Builder();
        builder.include(this.f19247c);
        return builder.build();
    }

    public List<LatLng> getPoints() {
        return this.f19247c;
    }

    public int getWidth() {
        return this.f19246b;
    }

    public void icon(BitmapDescriptor bitmapDescriptor) {
        this.f19259o = bitmapDescriptor;
    }

    public void icon3D(BM3DModelOptions bM3DModelOptions) {
        this.f19260p = bM3DModelOptions;
    }

    public boolean isAnimate() {
        return this.f19252h;
    }

    public boolean isDataReduction() {
        return this.f19257m;
    }

    public boolean isDataSmooth() {
        return this.f19258n;
    }

    public boolean isOnPause() {
        return this.f19264t;
    }

    public boolean isPointMove() {
        return this.f19256l;
    }

    public boolean isRotateWhenTrack() {
        return this.f19255k;
    }

    public boolean isStatusChanged() {
        return this.f19263s;
    }

    public boolean isTrackBloom() {
        return this.f19261q;
    }

    public boolean isTrackMove() {
        return this.f19254j;
    }

    public boolean isUseColorArray() {
        return this.f19251g;
    }

    public void pause() {
        this.f19263s = true;
        this.f19264t = true;
        this.mListener.mo17802a(this);
    }

    public void remove() {
        this.mListener.mo17804c(this);
    }

    public void resume() {
        this.f19264t = false;
        this.f19263s = true;
        this.mListener.mo17802a(this);
        this.f19263s = false;
    }

    public void setAnimate(boolean z10) {
        this.f19252h = z10;
    }

    public void setAnimationDuration(int i10) {
        this.f19250f = i10;
    }

    public void setAnimationTime(int i10) {
        if (i10 >= 300) {
            this.f19249e = i10;
        } else {
            C16412h0.m82600a("BDMapSDKException: Not less than 300 milliseconds");
        }
    }

    public void setBloomSpeed(float f10) {
        this.f19262r = f10;
    }

    public void setColor(int i10) {
        this.f19245a = i10;
    }

    public void setDataReduction(boolean z10) {
        this.f19257m = z10;
    }

    public void setDataSmooth(boolean z10) {
        this.f19258n = z10;
    }

    public void setPointMove(boolean z10) {
        this.f19256l = z10;
    }

    public void setRotateWhenTrack(boolean z10) {
        this.f19255k = z10;
    }

    public void setTraceAnimationType(TraceOptions.TraceAnimateType traceAnimateType) {
        if (traceAnimateType == null) {
            traceAnimateType = TraceOptions.TraceAnimateType.TraceOverlayAnimationEasingCurveLinear;
        }
        this.f19253i = traceAnimateType.ordinal();
    }

    public void setTraceColors(int[] iArr) {
        this.f19248d = iArr;
    }

    public void setTracePoints(List<LatLng> list) {
        this.f19247c = list;
    }

    public void setTrackBloom(boolean z10) {
        this.f19261q = z10;
    }

    public void setTrackMove(boolean z10) {
        this.f19254j = z10;
    }

    public void setWidth(int i10) {
        this.f19246b = i10;
    }

    public void update() {
        this.mListener.mo17802a(this);
    }

    public void useColorArray(boolean z10) {
        this.f19251g = z10;
    }
}
