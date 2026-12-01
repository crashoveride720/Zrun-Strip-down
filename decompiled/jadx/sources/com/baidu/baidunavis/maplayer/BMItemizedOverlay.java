package com.baidu.baidunavis.maplayer;

import android.graphics.drawable.Drawable;
import com.baidu.nplatform.comapi.basestruct.C7505c;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import com.baidu.platform.comapi.map.ItemizedOverlay;
import com.baidu.platform.comapi.map.MapSurfaceView;

/* JADX INFO: loaded from: classes.dex */
public class BMItemizedOverlay extends ItemizedOverlay {
    private MapSurfaceView mMapGLSurfaceView;
    private InterfaceC3592i mOnTapListener;

    public BMItemizedOverlay() {
        super((Drawable) null, C3584a.m15515h().m15524b());
        this.mMapGLSurfaceView = C3584a.m15515h().m15524b();
    }

    public InterfaceC3592i getOnTapListener() {
        return this.mOnTapListener;
    }

    public void hide() {
        if (this.mMapGLSurfaceView.getOverlays().contains(this)) {
            this.mMapGLSurfaceView.removeOverlay(this);
        }
    }

    public boolean isShowing() {
        return this.mMapGLSurfaceView.getOverlays().contains(this) && getAllItem() != null;
    }

    @Override // com.baidu.platform.comapi.map.ItemizedOverlay
    public final boolean onTap(GeoPoint geoPoint, MapSurfaceView mapSurfaceView) {
        C7505c c7505c = new C7505c();
        if (geoPoint != null) {
            c7505c.m39795a(geoPoint.getLongitude(), geoPoint.getLatitude());
        }
        InterfaceC3592i interfaceC3592i = this.mOnTapListener;
        if (interfaceC3592i == null || !interfaceC3592i.mo15577a(c7505c)) {
            return super.onTap(geoPoint, mapSurfaceView);
        }
        return true;
    }

    public void setOnTapListener(InterfaceC3592i interfaceC3592i) {
        this.mOnTapListener = interfaceC3592i;
    }

    public void show() {
        if (this.mMapGLSurfaceView.getOverlays().contains(this)) {
            hide();
        }
        this.mMapGLSurfaceView.addOverlay(this);
    }

    public String toString() {
        return "BMItemizedOverlay{mLayerID=" + this.mLayerID + ", mType=" + this.mType + ", mOnTapListener" + this.mOnTapListener + '}';
    }

    public BMItemizedOverlay(Drawable drawable) {
        super(drawable, C3584a.m15515h().m15524b());
        this.mMapGLSurfaceView = C3584a.m15515h().m15524b();
    }

    @Override // com.baidu.platform.comapi.map.ItemizedOverlay
    public final boolean onTap(int i10) {
        InterfaceC3592i interfaceC3592i = this.mOnTapListener;
        if (interfaceC3592i == null || !interfaceC3592i.mo15575a(i10)) {
            return super.onTap(i10);
        }
        return true;
    }

    @Override // com.baidu.platform.comapi.map.ItemizedOverlay
    public final boolean onTap(int i10, int i11, GeoPoint geoPoint) {
        C7505c c7505c = new C7505c();
        if (geoPoint != null) {
            c7505c.m39795a(geoPoint.getLongitude(), geoPoint.getLatitude());
        }
        InterfaceC3592i interfaceC3592i = this.mOnTapListener;
        if (interfaceC3592i == null || !interfaceC3592i.mo15576a(i10, i11, c7505c)) {
            return super.onTap(i10, i11, geoPoint);
        }
        return true;
    }
}
