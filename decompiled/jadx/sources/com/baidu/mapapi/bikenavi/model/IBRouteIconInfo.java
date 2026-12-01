package com.baidu.mapapi.bikenavi.model;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public class IBRouteIconInfo {

    /* JADX INFO: renamed from: a */
    private Drawable f18006a;

    /* JADX INFO: renamed from: b */
    private String f18007b;

    public IBRouteIconInfo(Drawable drawable, String str) {
        this.f18006a = drawable;
        this.f18007b = str;
    }

    public Drawable getIconDrawable() {
        return this.f18006a;
    }

    public String getIconName() {
        return this.f18007b;
    }

    public void setIconDrawable(Drawable drawable) {
        this.f18006a = drawable;
    }

    public void setIconName(String str) {
        this.f18007b = str;
    }
}
