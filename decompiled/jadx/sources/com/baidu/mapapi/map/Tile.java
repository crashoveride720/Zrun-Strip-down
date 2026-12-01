package com.baidu.mapapi.map;

import android.os.Bundle;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;

/* JADX INFO: loaded from: classes2.dex */
public class Tile {
    public final byte[] data;
    public final int height;
    public final int width;

    public Tile(int i10, int i11, byte[] bArr) {
        this.width = i10;
        this.height = i11;
        this.data = bArr;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageWidth, this.width);
        bundle.putInt(RouteGuideParams.RGKey.ExpandMap.ImageHeight, this.height);
        bundle.putByteArray("image_data", this.data);
        return bundle;
    }
}
