package com.baidu.mapapi.map;

import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.bmsdk.style.BmBitmapResource;
import com.baidu.platform.comapi.bmsdk.style.BmLineStyle;

/* JADX INFO: loaded from: classes2.dex */
public class LineStyle {

    /* JADX INFO: renamed from: a */
    BmLineStyle f18530a;

    /* JADX INFO: renamed from: b */
    int f18531b;

    /* JADX INFO: renamed from: c */
    int f18532c;

    /* JADX INFO: renamed from: d */
    TextureOption f18533d;

    public LineStyle() {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18530a = new BmLineStyle();
        } else {
            C3582i.m15514a("BDMapSDKException: LineStyle must be used in Overlay2.0");
            throw null;
        }
    }

    public void setBitmapResource(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor != null && OverlayUtil.isOverlayUpgrade()) {
            this.f18530a.m40552a(new BmBitmapResource(bitmapDescriptor.getBitmap()));
        }
    }

    public void setColor(int i10) {
        this.f18531b = i10;
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18530a.m40551a(i10);
        }
    }

    public void setTextureOption(TextureOption textureOption) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18533d = textureOption;
            this.f18530a.m40554c(textureOption.ordinal());
        }
    }

    public void setWidth(int i10) {
        if (OverlayUtil.isOverlayUpgrade()) {
            this.f18532c = i10 / 2;
            this.f18530a.m40555d(i10);
        }
    }
}
