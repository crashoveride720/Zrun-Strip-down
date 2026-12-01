package com.baidu.platform.comapi.map;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public class OverlayLocationData {

    /* JADX INFO: renamed from: a */
    private String f36991a;

    /* JADX INFO: renamed from: b */
    private String f36992b;

    /* JADX INFO: renamed from: c */
    private Bitmap f36993c;

    /* JADX INFO: renamed from: d */
    private int f36994d;

    /* JADX INFO: renamed from: e */
    private int f36995e;

    /* JADX INFO: renamed from: f */
    private String f36996f;

    /* JADX INFO: renamed from: g */
    private float f36997g;

    /* JADX INFO: renamed from: h */
    private float f36998h;

    /* JADX INFO: renamed from: i */
    private int f36999i;

    /* JADX INFO: renamed from: j */
    private int f37000j;

    public float getArrowSize() {
        return this.f36998h;
    }

    public String getGIFImgPath() {
        return this.f36996f;
    }

    public Bitmap getImage() {
        return this.f36993c;
    }

    public int getImgHeight() {
        return this.f36995e;
    }

    public String getImgName() {
        return this.f36991a;
    }

    public String getImgType() {
        return this.f36992b;
    }

    public int getImgWidth() {
        return this.f36994d;
    }

    public float getMarkerSize() {
        return this.f36997g;
    }

    public int isAnimation() {
        return this.f37000j;
    }

    public int isRotation() {
        return this.f36999i;
    }

    public void setAnimation(int i10) {
        this.f37000j = i10;
    }

    public void setArrowSize(float f10) {
        this.f36998h = f10;
    }

    public void setGIFImgPath(String str) {
        this.f36996f = str;
    }

    public void setImage(Bitmap bitmap) {
        this.f36993c = bitmap;
    }

    public void setImgHeight(int i10) {
        this.f36995e = i10;
    }

    public void setImgName(String str) {
        this.f36991a = str;
    }

    public void setImgType(String str) {
        this.f36992b = str;
    }

    public void setImgWidth(int i10) {
        this.f36994d = i10;
    }

    public void setMarkerSize(float f10) {
        this.f36997g = f10;
    }

    public void setRotation(int i10) {
        this.f36999i = i10;
    }
}
