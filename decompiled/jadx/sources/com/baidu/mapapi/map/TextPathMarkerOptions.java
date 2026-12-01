package com.baidu.mapapi.map;

import android.graphics.Typeface;
import com.baidu.mapapi.model.LatLng;
import java.util.List;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes2.dex */
public class TextPathMarkerOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private String f19001a;

    /* JADX INFO: renamed from: b */
    private int f19002b;

    /* JADX INFO: renamed from: c */
    private int f19003c;

    /* JADX INFO: renamed from: d */
    private int f19004d;

    /* JADX INFO: renamed from: e */
    private int f19005e;

    /* JADX INFO: renamed from: f */
    private Typeface f19006f;

    /* JADX INFO: renamed from: g */
    private List<LatLng> f19007g;

    /* JADX INFO: renamed from: h */
    int f19008h;

    @Override // com.baidu.mapapi.map.OverlayOptions
    public Overlay getOverlay() {
        TextPathMarker textPathMarker = new TextPathMarker();
        List<LatLng> list = this.f19007g;
        if (list == null || list.size() < 2) {
            C18248r0.m88772a("BDMapSDKException: when you add polyline, you must at least supply 2 points");
            return null;
        }
        textPathMarker.f18991g = this.f19001a;
        textPathMarker.f18996l = this.f19003c;
        textPathMarker.f18995k = this.f19002b;
        textPathMarker.f18997m = this.f19004d;
        textPathMarker.f18998n = this.f19005e;
        textPathMarker.f18999o = this.f19006f;
        textPathMarker.f19000p = this.f19007g;
        textPathMarker.f18757c = this.f19008h;
        return textPathMarker;
    }

    public List<LatLng> getPoints() {
        return this.f19007g;
    }

    public String getText() {
        return this.f19001a;
    }

    public int getTextBorderColor() {
        return this.f19004d;
    }

    public int getTextBorderWidth() {
        return this.f19005e;
    }

    public int getTextColor() {
        return this.f19002b;
    }

    public Typeface getTextFontOption() {
        return this.f19006f;
    }

    public int getTextSize() {
        return this.f19003c;
    }

    public int getZIndex() {
        return this.f19008h;
    }

    public TextPathMarkerOptions points(List<LatLng> list) {
        this.f19007g = list;
        return this;
    }

    public TextPathMarkerOptions text(String str) {
        this.f19001a = str;
        return this;
    }

    public TextPathMarkerOptions textBorderColor(int i10) {
        this.f19004d = i10;
        return this;
    }

    public TextPathMarkerOptions textBorderWidth(int i10) {
        this.f19005e = i10;
        return this;
    }

    public TextPathMarkerOptions textColor(int i10) {
        this.f19002b = i10;
        return this;
    }

    public TextPathMarkerOptions textFontOption(Typeface typeface) {
        this.f19006f = typeface;
        return this;
    }

    public TextPathMarkerOptions textSize(int i10) {
        this.f19003c = i10;
        return this;
    }

    public TextPathMarkerOptions zIndex(int i10) {
        this.f19008h = i10;
        return this;
    }
}
