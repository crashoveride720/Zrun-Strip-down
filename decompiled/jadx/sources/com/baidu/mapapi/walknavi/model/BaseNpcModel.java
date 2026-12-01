package com.baidu.mapapi.walknavi.model;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public class BaseNpcModel {

    /* JADX INFO: renamed from: a */
    private String f19827a = "";

    /* JADX INFO: renamed from: b */
    private String f19828b = "";

    /* JADX INFO: renamed from: c */
    private String f19829c = "";

    /* JADX INFO: renamed from: d */
    private Bitmap f19830d = null;

    /* JADX INFO: renamed from: e */
    private String f19831e = "";

    /* JADX INFO: renamed from: f */
    private boolean f19832f = false;

    public String getDownLoadKey() {
        return this.f19827a;
    }

    public Bitmap getIcon() {
        return this.f19830d;
    }

    public String getLocalPath() {
        return this.f19831e;
    }

    public String getModelSize() {
        return this.f19829c;
    }

    public String getOriginTitle() {
        return this.f19828b;
    }

    public boolean isLoadFromLocal() {
        return this.f19832f;
    }

    public void setDownLoadKey(String str) {
        this.f19827a = str;
    }

    public void setIcon(Bitmap bitmap) {
        this.f19830d = bitmap;
    }

    public void setLoadFromLocal(boolean z10) {
        this.f19832f = z10;
    }

    public void setLocalPath(String str) {
        this.f19831e = str;
    }

    public void setModelSize(String str) {
        this.f19829c = str;
    }

    public void setOriginTitle(String str) {
        this.f19828b = str;
    }
}
