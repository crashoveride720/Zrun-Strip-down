package com.baidu.mapapi.map;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class Stroke {
    public final int color;
    public final int strokeWidth;

    public Stroke(int i10, int i11) {
        this.strokeWidth = i10 <= 0 ? 5 : i10;
        this.color = i11;
    }

    /* JADX INFO: renamed from: a */
    public Bundle m16873a(Bundle bundle) {
        bundle.putInt("width", this.strokeWidth);
        Overlay.m16854d(this.color, bundle);
        return bundle;
    }
}
