package com.baidu.mapapi.map;

import android.graphics.drawable.Drawable;
import com.baidu.mapsdkplatform.comapi.map.EnumC4085d;

/* JADX INFO: loaded from: classes2.dex */
public class ItemizedOverlay extends Overlay {

    /* JADX INFO: renamed from: g */
    MapView f18527g;

    public ItemizedOverlay(Drawable drawable, MapView mapView) {
        this.type = EnumC4085d.marker;
        this.f18527g = mapView;
    }

    public void addItem(OverlayOptions overlayOptions) {
        if (overlayOptions != null) {
            this.f18527g.getMap().addOverlay(overlayOptions);
        }
    }

    public void reAddAll() {
    }

    public void removeAll() {
        this.f18527g.getMap().clear();
    }
}
