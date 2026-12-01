package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class CircleOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private LatLng f18351a;

    /* JADX INFO: renamed from: c */
    private int f18353c;

    /* JADX INFO: renamed from: d */
    private Stroke f18354d;

    /* JADX INFO: renamed from: g */
    private List<HoleOptions> f18357g;

    /* JADX INFO: renamed from: h */
    private HoleOptions f18358h;

    /* JADX INFO: renamed from: k */
    private int f18361k;

    /* JADX INFO: renamed from: l */
    private int f18362l;

    /* JADX INFO: renamed from: r */
    private int f18368r;

    /* JADX INFO: renamed from: s */
    private int f18369s;

    /* JADX INFO: renamed from: u */
    int f18371u;

    /* JADX INFO: renamed from: w */
    Bundle f18373w;

    /* JADX INFO: renamed from: b */
    private int f18352b = -16777216;

    /* JADX INFO: renamed from: e */
    private boolean f18355e = false;

    /* JADX INFO: renamed from: f */
    private int f18356f = 0;

    /* JADX INFO: renamed from: i */
    private boolean f18359i = false;

    /* JADX INFO: renamed from: j */
    private boolean f18360j = false;

    /* JADX INFO: renamed from: m */
    private float f18363m = 0.5f;

    /* JADX INFO: renamed from: n */
    private float f18364n = 0.2f;

    /* JADX INFO: renamed from: o */
    private LineBloomType f18365o = LineBloomType.NONE;

    /* JADX INFO: renamed from: p */
    private float f18366p = 5.0f;

    /* JADX INFO: renamed from: q */
    private int f18367q = 1;

    /* JADX INFO: renamed from: t */
    private LineBloomDirection f18370t = LineBloomDirection.BloomAround;

    /* JADX INFO: renamed from: v */
    boolean f18372v = true;

    public CircleOptions addHoleOption(HoleOptions holeOptions) {
        this.f18358h = holeOptions;
        return this;
    }

    public CircleOptions addHoleOptions(List<HoleOptions> list) {
        this.f18357g = list;
        return this;
    }

    public CircleOptions bloomAlpha(int i10) {
        if (i10 > 255 || i10 < 0) {
            i10 = 255;
        }
        this.f18369s = i10;
        return this;
    }

    public CircleOptions bloomType(LineBloomType lineBloomType) {
        this.f18365o = lineBloomType;
        return this;
    }

    public CircleOptions bloomWidth(int i10) {
        if (i10 < 0) {
            i10 = 0;
        }
        this.f18368r = i10;
        return this;
    }

    public CircleOptions center(LatLng latLng) {
        if (latLng != null) {
            this.f18351a = latLng;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: circle center can not be null");
        return null;
    }

    public CircleOptions dottedStroke(boolean z10) {
        this.f18355e = z10;
        return this;
    }

    public CircleOptions dottedStrokeType(CircleDottedStrokeType circleDottedStrokeType) {
        this.f18356f = circleDottedStrokeType.ordinal();
        return this;
    }

    public CircleOptions extraInfo(Bundle bundle) {
        this.f18373w = bundle;
        return this;
    }

    public CircleOptions fillColor(int i10) {
        this.f18352b = i10;
        return this;
    }

    public LatLng getCenter() {
        return this.f18351a;
    }

    public int getCenterColor() {
        return this.f18361k;
    }

    public float getColorWeight() {
        return this.f18364n;
    }

    public Bundle getExtraInfo() {
        return this.f18373w;
    }

    public int getFillColor() {
        return this.f18352b;
    }

    public LineBloomDirection getLineBloomDirection() {
        return this.f18370t;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Circle circle = new Circle();
        circle.f18758d = this.f18372v;
        circle.f18757c = this.f18371u;
        circle.f18759e = this.f18373w;
        circle.f18329h = this.f18352b;
        circle.f18328g = this.f18351a;
        circle.f18330i = this.f18353c;
        circle.f18331j = this.f18354d;
        circle.f18332k = this.f18355e;
        circle.f18340s = this.f18356f;
        circle.f18333l = this.f18357g;
        circle.f18334m = this.f18358h;
        circle.f18335n = this.f18359i;
        circle.f18342u = this.f18361k;
        circle.f18343v = this.f18362l;
        circle.f18344w = this.f18363m;
        circle.f18345x = this.f18364n;
        circle.f18336o = this.f18360j;
        circle.f18347z = this.f18365o;
        circle.f18323A = this.f18370t;
        circle.f18325C = this.f18368r;
        circle.f18324B = this.f18369s;
        circle.f18327E = this.f18366p;
        circle.f18326D = this.f18367q;
        return circle;
    }

    public int getRadius() {
        return this.f18353c;
    }

    public float getRadiusWeight() {
        return this.f18363m;
    }

    public int getSideColor() {
        return this.f18362l;
    }

    public Stroke getStroke() {
        return this.f18354d;
    }

    public int getZIndex() {
        return this.f18371u;
    }

    public boolean isIsGradientCircle() {
        return this.f18359i;
    }

    public boolean isVisible() {
        return this.f18372v;
    }

    public CircleOptions lineBloomDirection(LineBloomDirection lineBloomDirection) {
        this.f18370t = lineBloomDirection;
        return this;
    }

    public CircleOptions radius(int i10) {
        this.f18353c = i10;
        return this;
    }

    public CircleOptions setBloomBlurTimes(int i10) {
        if (i10 < 1) {
            i10 = 1;
        }
        if (i10 > 10) {
            i10 = 10;
        }
        this.f18367q = i10;
        return this;
    }

    public CircleOptions setBloomGradientASpeed(float f10) {
        if (f10 < 1.0f) {
            f10 = 1.0f;
        }
        if (f10 > 10.0f) {
            f10 = 10.0f;
        }
        this.f18366p = f10;
        return this;
    }

    public CircleOptions setCenterColor(int i10) {
        this.f18361k = i10;
        return this;
    }

    public CircleOptions setClickable(boolean z10) {
        this.f18360j = z10;
        return this;
    }

    public CircleOptions setColorWeight(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN && f10 < 1.0f) {
            this.f18364n = f10;
        }
        return this;
    }

    public CircleOptions setIsGradientCircle(boolean z10) {
        this.f18359i = z10;
        return this;
    }

    public CircleOptions setRadiusWeight(float f10) {
        if (f10 > LlmConfig.TEMPERATURE_MIN && f10 < 1.0f) {
            this.f18363m = f10;
        }
        return this;
    }

    public CircleOptions setSideColor(int i10) {
        this.f18362l = i10;
        return this;
    }

    public CircleOptions stroke(Stroke stroke) {
        this.f18354d = stroke;
        return this;
    }

    public CircleOptions visible(boolean z10) {
        this.f18372v = z10;
        return this;
    }

    public CircleOptions zIndex(int i10) {
        this.f18371u = i10;
        return this;
    }
}
