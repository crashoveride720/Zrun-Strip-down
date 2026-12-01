package com.baidu.mapapi.walknavi.model;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public class IWRouteIconInfo {

    /* JADX INFO: renamed from: a */
    private Drawable f19833a;

    /* JADX INFO: renamed from: b */
    private String f19834b;

    public IWRouteIconInfo(Drawable drawable, String str) {
        this.f19833a = drawable;
        this.f19834b = str;
    }

    public Drawable getIconDrawable() {
        return this.f19833a;
    }

    public String getIconName() {
        return this.f19834b;
    }

    public void setIconDrawable(Drawable drawable) {
        this.f19833a = drawable;
    }

    public void setIconName(String str) {
        this.f19834b = str;
    }
}
