package com.baidu.navisdk.adapter.map;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.baidu.baidunavis.baseline.BNOuterMapViewManager;
import com.baidu.navisdk.util.common.C7286r;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.ItemizedOverlay;
import com.baidu.platform.comapi.map.OverlayItem;

/* JADX INFO: loaded from: classes2.dex */
public class BNItemOverlay extends ItemizedOverlay {
    private final OverlayItem mOverlayItem;

    public enum CoordinateType {
        BD09MC,
        BD09LL,
        GCJ02
    }

    public BNItemOverlay(double d10, double d11, CoordinateType coordinateType, Drawable drawable) {
        super(drawable, BNOuterMapViewManager.getInstance().getGLSurfaceView());
        OverlayItem overlayItem = new OverlayItem(null, "", "");
        this.mOverlayItem = overlayItem;
        overlayItem.setGeoPoint(toGeoPoint(d10, d11, coordinateType));
        addItem(overlayItem);
    }

    private GeoPoint toGeoPoint(double d10, double d11, CoordinateType coordinateType) {
        if (coordinateType == CoordinateType.GCJ02) {
            Bundle bundleM38260b = C7286r.m38260b(d11, d10);
            double d12 = bundleM38260b.getInt("MCx");
            double d13 = bundleM38260b.getInt("MCy");
            this.mOverlayItem.setCoordType(OverlayItem.CoordType.CoordType_BD09);
            return new GeoPoint(d13, d12);
        }
        CoordinateType coordinateType2 = CoordinateType.BD09LL;
        OverlayItem overlayItem = this.mOverlayItem;
        if (coordinateType == coordinateType2) {
            overlayItem.setCoordType(OverlayItem.CoordType.CoordType_BD09LL);
            return new GeoPoint(d10, d11);
        }
        overlayItem.setCoordType(OverlayItem.CoordType.CoordType_BD09);
        return new GeoPoint(d10, d11);
    }
}
