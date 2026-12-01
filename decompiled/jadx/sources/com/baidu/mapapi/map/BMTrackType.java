package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes2.dex */
public enum BMTrackType {
    Surface(3),
    Default3D(4),
    Track(5),
    TrackGradient(6);


    /* JADX INFO: renamed from: b */
    private int f18154b;

    BMTrackType(int i10) {
        this.f18154b = i10;
    }

    public int getType() {
        return this.f18154b;
    }
}
