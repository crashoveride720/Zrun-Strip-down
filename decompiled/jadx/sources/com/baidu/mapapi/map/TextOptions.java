package com.baidu.mapapi.map;

import android.graphics.Point;
import android.graphics.Typeface;
import android.os.Bundle;
import com.baidu.mapapi.model.LatLng;
import com.zijun.voicelib.llm.LlmConfig;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public final class TextOptions extends OverlayOptions {
    public static final int ALIGN_BOTTOM = 16;
    public static final int ALIGN_CENTER_HORIZONTAL = 4;
    public static final int ALIGN_CENTER_VERTICAL = 32;
    public static final int ALIGN_LEFT = 1;
    public static final int ALIGN_RIGHT = 2;
    public static final int ALIGN_TOP = 8;

    /* JADX INFO: renamed from: a */
    private String f18968a;

    /* JADX INFO: renamed from: b */
    private LatLng f18969b;

    /* JADX INFO: renamed from: c */
    private int f18970c;

    /* JADX INFO: renamed from: k */
    private float f18978k;

    /* JADX INFO: renamed from: m */
    boolean f18980m;

    /* JADX INFO: renamed from: s */
    Point f18986s;

    /* JADX INFO: renamed from: u */
    int f18988u;

    /* JADX INFO: renamed from: w */
    Bundle f18990w;

    /* JADX INFO: renamed from: d */
    private int f18971d = -16777216;

    /* JADX INFO: renamed from: e */
    private int f18972e = 12;

    /* JADX INFO: renamed from: f */
    private Typeface f18973f = Typeface.DEFAULT;

    /* JADX INFO: renamed from: g */
    private float f18974g = 0.5f;

    /* JADX INFO: renamed from: h */
    private float f18975h = 0.5f;

    /* JADX INFO: renamed from: i */
    private int f18976i = 4;

    /* JADX INFO: renamed from: j */
    private int f18977j = 32;

    /* JADX INFO: renamed from: l */
    private boolean f18979l = true;

    /* JADX INFO: renamed from: n */
    int f18981n = 0;

    /* JADX INFO: renamed from: o */
    int f18982o = 0;

    /* JADX INFO: renamed from: p */
    float f18983p = 1.0f;

    /* JADX INFO: renamed from: q */
    float f18984q = 1.0f;

    /* JADX INFO: renamed from: r */
    int f18985r = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: t */
    boolean f18987t = false;

    /* JADX INFO: renamed from: v */
    boolean f18989v = true;

    public TextOptions align(int i10, int i11) {
        this.f18976i = i10;
        this.f18977j = i11;
        return this;
    }

    public TextOptions anchor(float f10, float f11) {
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 1.0f && f11 >= LlmConfig.TEMPERATURE_MIN && f11 <= 1.0f) {
            this.f18974g = f10;
            this.f18975h = f11;
        }
        return this;
    }

    public TextOptions bgColor(int i10) {
        this.f18970c = i10;
        return this;
    }

    public TextOptions extraInfo(Bundle bundle) {
        this.f18990w = bundle;
        return this;
    }

    public TextOptions fixedScreenPosition(Point point) {
        this.f18986s = point;
        this.f18987t = true;
        return this;
    }

    public TextOptions fontColor(int i10) {
        this.f18971d = i10;
        return this;
    }

    public TextOptions fontSize(int i10) {
        this.f18972e = i10;
        return this;
    }

    public float getAlignX() {
        return this.f18976i;
    }

    public float getAlignY() {
        return this.f18977j;
    }

    public int getBgColor() {
        return this.f18970c;
    }

    public Bundle getExtraInfo() {
        return this.f18990w;
    }

    public int getFontColor() {
        return this.f18971d;
    }

    public int getFontSize() {
        return this.f18972e;
    }

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        Text text = new Text();
        text.f18758d = this.f18989v;
        text.f18757c = this.f18988u;
        text.f18759e = this.f18990w;
        text.f18950i = this.f18968a;
        text.f18951j = this.f18969b;
        text.f18952k = this.f18970c;
        text.f18953l = this.f18971d;
        text.f18954m = this.f18972e;
        text.f18955n = this.f18973f;
        text.f18959r = this.f18976i;
        text.f18960s = this.f18977j;
        text.f18958q = this.f18975h;
        text.f18957p = this.f18974g;
        text.f18961t = this.f18978k;
        text.f18963v = this.f18979l;
        text.f18966y = this.f18980m;
        text.f18940A = this.f18982o;
        text.f18967z = this.f18981n;
        text.f18941B = this.f18983p;
        text.f18942C = this.f18984q;
        text.f18944E = this.f18985r;
        boolean z10 = this.f18987t;
        text.f18946G = z10;
        if (z10) {
            text.f18945F = this.f18986s;
        }
        return text;
    }

    public LatLng getPosition() {
        return this.f18969b;
    }

    public int getPriority() {
        return this.f18985r;
    }

    public float getRotate() {
        return this.f18978k;
    }

    public String getText() {
        return this.f18968a;
    }

    public Typeface getTypeface() {
        return this.f18973f;
    }

    public int getZIndex() {
        return this.f18988u;
    }

    public boolean isPerspective() {
        return this.f18980m;
    }

    public boolean isVisible() {
        return this.f18989v;
    }

    public TextOptions perspective(boolean z10) {
        this.f18980m = z10;
        return this;
    }

    public TextOptions position(LatLng latLng) {
        if (latLng != null) {
            this.f18969b = latLng;
            return this;
        }
        C16412h0.m82600a("BDMapSDKException: position can not be null");
        return null;
    }

    public TextOptions priority(int i10) {
        this.f18985r = i10;
        return this;
    }

    public TextOptions rotate(float f10) {
        this.f18978k = f10;
        return this;
    }

    public TextOptions scaleX(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            return this;
        }
        this.f18983p = f10;
        return this;
    }

    public TextOptions scaleY(float f10) {
        if (f10 < LlmConfig.TEMPERATURE_MIN) {
            return this;
        }
        this.f18984q = f10;
        return this;
    }

    public TextOptions setClickable(boolean z10) {
        this.f18979l = z10;
        return this;
    }

    public TextOptions text(String str) {
        if (str == null || str.equals("")) {
            C16412h0.m82600a("BDMapSDKException: text can not be null or empty");
            return null;
        }
        this.f18968a = str;
        return this;
    }

    public TextOptions typeface(Typeface typeface) {
        this.f18973f = typeface;
        return this;
    }

    public TextOptions visible(boolean z10) {
        this.f18989v = z10;
        return this;
    }

    public TextOptions xOffset(int i10) {
        this.f18982o = i10;
        return this;
    }

    public TextOptions yOffset(int i10) {
        this.f18981n = i10;
        return this;
    }

    public TextOptions zIndex(int i10) {
        this.f18988u = i10;
        return this;
    }
}
