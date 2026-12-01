package com.baidu.mapapi.map;

import android.graphics.Color;
import android.os.Bundle;
import com.zijun.voicelib.llm.LlmConfig;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: loaded from: classes2.dex */
public class TitleOptions extends OverlayOptions {

    /* JADX INFO: renamed from: a */
    private int f19078a;

    /* JADX INFO: renamed from: d */
    private float f19081d;

    /* JADX INFO: renamed from: e */
    private String f19082e;

    /* JADX INFO: renamed from: f */
    private int f19083f;

    /* JADX INFO: renamed from: g */
    private int f19084g;

    /* JADX INFO: renamed from: b */
    private int f19079b = -16777216;

    /* JADX INFO: renamed from: c */
    private int f19080c = 48;

    /* JADX INFO: renamed from: h */
    private float f19085h = 0.5f;

    /* JADX INFO: renamed from: i */
    private float f19086i = 1.0f;

    /* JADX INFO: renamed from: a */
    public Bundle m16915a() {
        Bundle bundle = new Bundle();
        int i10 = this.f19079b;
        int i11 = (i10 >> 8) & 255;
        bundle.putInt("font_color", Color.argb(i10 >>> 24, i10 & 255, i11, (i10 >> 16) & 255));
        int i12 = this.f19078a;
        int i13 = (i12 >> 8) & 255;
        bundle.putInt("bg_color", Color.argb(i12 >>> 24, i12 & 255, i13, (i12 >> 16) & 255));
        bundle.putInt("font_size", this.f19080c);
        bundle.putFloat("align_x", this.f19085h);
        bundle.putFloat("align_y", this.f19086i);
        bundle.putFloat("title_rotate", this.f19081d);
        bundle.putInt("title_x_offset", this.f19084g);
        bundle.putInt("title_y_offset", this.f19083f);
        bundle.putString(TextBundle.TEXT_ENTRY, this.f19082e);
        return bundle;
    }

    public String getText() {
        return this.f19082e;
    }

    public float getTitleAnchorX() {
        return this.f19085h;
    }

    public float getTitleAnchorY() {
        return this.f19086i;
    }

    public int getTitleBgColor() {
        return this.f19078a;
    }

    public int getTitleFontColor() {
        return this.f19079b;
    }

    public int getTitleFontSize() {
        return this.f19080c;
    }

    public float getTitleRotate() {
        return this.f19081d;
    }

    public int getTitleXOffset() {
        return this.f19084g;
    }

    public int getTitleYOffset() {
        return this.f19083f;
    }

    public TitleOptions text(String str) {
        this.f19082e = str;
        return this;
    }

    public TitleOptions titleAnchor(float f10, float f11) {
        this.f19085h = f10;
        this.f19086i = f11;
        return this;
    }

    public TitleOptions titleBgColor(int i10) {
        this.f19078a = i10;
        return this;
    }

    public TitleOptions titleFontColor(int i10) {
        this.f19079b = i10;
        return this;
    }

    public TitleOptions titleFontSize(int i10) {
        this.f19080c = i10;
        return this;
    }

    public TitleOptions titleOffset(int i10, int i11) {
        this.f19084g = i10;
        this.f19083f = i11;
        return this;
    }

    public TitleOptions titleRotate(float f10) {
        while (f10 < LlmConfig.TEMPERATURE_MIN) {
            f10 += 360.0f;
        }
        this.f19081d = f10 % 360.0f;
        return this;
    }
}
