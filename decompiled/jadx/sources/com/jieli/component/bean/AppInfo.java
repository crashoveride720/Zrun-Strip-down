package com.jieli.component.bean;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public class AppInfo {
    private boolean isSystem;
    private Drawable logo;
    private String name;
    private String packageName;
    private int versionCode;
    private String versionName;

    public Drawable getLogo() {
        return this.logo;
    }

    public String getName() {
        return this.name;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public int getVersionCode() {
        return this.versionCode;
    }

    public String getVersionName() {
        return this.versionName;
    }

    public boolean isSystem() {
        return this.isSystem;
    }

    public AppInfo setLogo(Drawable drawable) {
        this.logo = drawable;
        return this;
    }

    public AppInfo setName(String str) {
        this.name = str;
        return this;
    }

    public AppInfo setPackageName(String str) {
        this.packageName = str;
        return this;
    }

    public AppInfo setSystem(boolean z10) {
        this.isSystem = z10;
        return this;
    }

    public AppInfo setVersionCode(int i10) {
        this.versionCode = i10;
        return this;
    }

    public AppInfo setVersionName(String str) {
        this.versionName = str;
        return this;
    }

    public String toString() {
        return "AppInfo{name='" + this.name + "', packageName='" + this.packageName + "', isSystem=" + this.isSystem + ", logo=" + this.logo + ", versionName='" + this.versionName + "', versionCode=" + this.versionCode + '}';
    }
}
