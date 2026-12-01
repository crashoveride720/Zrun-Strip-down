package com.baidu.mapapi.bikenavi.params;

/* JADX INFO: loaded from: classes2.dex */
public enum BikeRouteNodeType {
    LOCATION(1),
    KEYWORD(2);

    private int nativeType;

    BikeRouteNodeType(int i10) {
        this.nativeType = i10;
    }

    public int getNativeType() {
        return this.nativeType;
    }
}
