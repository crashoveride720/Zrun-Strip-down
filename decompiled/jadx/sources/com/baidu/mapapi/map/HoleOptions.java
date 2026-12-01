package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public class HoleOptions extends OverlayOptions {
    protected String mHoleType;
    protected boolean mIsHoleClickable = false;

    public String getHoleType() {
        return this.mHoleType;
    }

    public boolean isHoleClickable() {
        return this.mIsHoleClickable;
    }

    public HoleOptions setHoleClickable(boolean z10) {
        this.mIsHoleClickable = z10;
        return this;
    }
}
