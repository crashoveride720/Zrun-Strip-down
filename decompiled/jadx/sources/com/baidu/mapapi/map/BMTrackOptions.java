package com.baidu.mapapi.map;

import com.baidu.mapapi.map.track.TraceAnimationListener;
import com.baidu.mapapi.model.LatLng;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BMTrackOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private List<LatLng> f18136a;

    /* JADX INFO: renamed from: b */
    private List<Integer> f18137b;

    /* JADX INFO: renamed from: c */
    private int f18138c;

    /* JADX INFO: renamed from: d */
    private int[] f18139d;

    /* JADX INFO: renamed from: e */
    private int[] f18140e;

    /* JADX INFO: renamed from: f */
    private BMTrackType f18141f = BMTrackType.Surface;

    /* JADX INFO: renamed from: g */
    private int f18142g = 3000;

    /* JADX INFO: renamed from: h */
    private boolean f18143h = true;

    /* JADX INFO: renamed from: i */
    private BMTrackAnimateType f18144i = BMTrackAnimateType.TraceOverlayAnimationEasingCurveLinear;

    /* JADX INFO: renamed from: j */
    private BitmapDescriptor f18145j = BitmapDescriptorFactory.fromAsset("track_palette.png");

    /* JADX INFO: renamed from: k */
    private BitmapDescriptor f18146k = BitmapDescriptorFactory.fromAsset("track_projection_palette.png");

    /* JADX INFO: renamed from: l */
    private int f18147l = 5;

    /* JADX INFO: renamed from: m */
    float f18148m = 1.0f;

    /* JADX INFO: renamed from: n */
    float f18149n = 0.3f;

    /* JADX INFO: renamed from: o */
    private boolean f18150o = false;

    /* JADX INFO: renamed from: p */
    private TraceAnimationListener f18151p;

    public enum BMTrackAnimateType {
        TraceOverlayAnimationEasingCurveLinear,
        TraceOverlayAnimationEasingCurveEaseIn,
        TraceOverlayAnimationEasingCurveEaseOut,
        TraceOverlayAnimationEasingCurveEaseInOut
    }

    public BMTrackAnimateType getAnimateType() {
        return this.f18144i;
    }

    public int getAnimationTime() {
        return this.f18142g;
    }

    public int[] getColors() {
        return this.f18139d;
    }

    public int[] getHeights() {
        return this.f18140e;
    }

    public float getOpacity() {
        return this.f18148m;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        BMTrackType bMTrackType;
        int[] iArr;
        List<LatLng> list = this.f18136a;
        if (list == null || list.size() <= 1 || (((bMTrackType = this.f18141f) == BMTrackType.Default3D || bMTrackType == BMTrackType.Surface) && ((iArr = this.f18140e) == null || iArr.length != this.f18136a.size()))) {
            return null;
        }
        Track track = new Track();
        int[] iArr2 = this.f18140e;
        if (iArr2 == null || iArr2.length != this.f18136a.size()) {
            int[] iArr3 = new int[this.f18136a.size()];
            track.f19099o = iArr3;
            Arrays.fill(iArr3, 1);
        } else {
            track.f19099o = this.f18140e;
        }
        track.f19106v = this.f18138c;
        track.f19100p = this.f18139d;
        track.f19107w = this.f18148m;
        track.f19108x = this.f18149n;
        track.setTrackMove(this.f18150o);
        track.f19098n = this.f18136a;
        track.f19097m = this.f18137b;
        track.f19105u = this.f18147l;
        track.f19087A = this.f18145j;
        track.f19088B = this.f18146k;
        track.f19102r = this.f18142g;
        track.f19103s = this.f18144i.ordinal();
        track.f19101q = this.f18141f.getType();
        track.f18758d = this.f18143h;
        track.f19089C = this.f18151p;
        return track;
    }

    public BitmapDescriptor getPalette() {
        return this.f18145j;
    }

    public float getPaletteOpacity() {
        return this.f18149n;
    }

    public List<LatLng> getPoints() {
        return this.f18136a;
    }

    public BitmapDescriptor getProjectionPaletteDescriptor() {
        return this.f18146k;
    }

    public BMTrackType getTrackType() {
        return this.f18141f;
    }

    public int getWidth() {
        return this.f18147l;
    }

    public boolean isVisible() {
        return this.f18143h;
    }

    public OverlayOptions setAnimateType(BMTrackAnimateType bMTrackAnimateType) {
        this.f18144i = bMTrackAnimateType;
        return this;
    }

    public OverlayOptions setAnimationTime(int i10) {
        this.f18142g = i10;
        return this;
    }

    public OverlayOptions setColor(int i10) {
        this.f18138c = i10;
        return this;
    }

    public OverlayOptions setColors(int[] iArr) {
        this.f18139d = iArr;
        return this;
    }

    public OverlayOptions setColorsArray(List<Integer> list) {
        this.f18137b = list;
        return this;
    }

    public OverlayOptions setHeights(int[] iArr) {
        this.f18140e = iArr;
        return this;
    }

    public void setOpacity(float f10) {
        this.f18148m = f10;
    }

    public OverlayOptions setPalette(BitmapDescriptor bitmapDescriptor) {
        this.f18145j = bitmapDescriptor;
        return this;
    }

    public void setPaletteOpacity(float f10) {
        this.f18149n = f10;
    }

    public OverlayOptions setPoints(List<LatLng> list) {
        this.f18136a = list;
        return this;
    }

    public OverlayOptions setProjectionPalette(BitmapDescriptor bitmapDescriptor) {
        this.f18146k = bitmapDescriptor;
        return this;
    }

    public OverlayOptions setTraceAnimationListener(TraceAnimationListener traceAnimationListener) {
        this.f18151p = traceAnimationListener;
        return this;
    }

    public void setTrackMove(boolean z10) {
        this.f18150o = z10;
    }

    public OverlayOptions setTrackType(BMTrackType bMTrackType) {
        this.f18141f = bMTrackType;
        return this;
    }

    public OverlayOptions setVisible(boolean z10) {
        this.f18143h = z10;
        return this;
    }

    public OverlayOptions setWidth(int i10) {
        this.f18147l = i10;
        return this;
    }
}
