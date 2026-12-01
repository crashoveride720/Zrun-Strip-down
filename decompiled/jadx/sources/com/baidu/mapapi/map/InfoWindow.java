package com.baidu.mapapi.map;

import android.view.View;
import com.baidu.mapapi.common.SysOSUtil;
import com.baidu.mapapi.model.LatLng;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes2.dex */
public class InfoWindow {

    /* JADX INFO: renamed from: a */
    String f18512a;

    /* JADX INFO: renamed from: b */
    BitmapDescriptor f18513b;

    /* JADX INFO: renamed from: c */
    View f18514c;

    /* JADX INFO: renamed from: d */
    LatLng f18515d;

    /* JADX INFO: renamed from: e */
    boolean f18516e;

    /* JADX INFO: renamed from: f */
    int f18517f;

    /* JADX INFO: renamed from: g */
    int f18518g;

    /* JADX INFO: renamed from: h */
    OnInfoWindowClickListener f18519h;

    /* JADX INFO: renamed from: i */
    InterfaceC3804a f18520i;

    /* JADX INFO: renamed from: j */
    int f18521j;

    /* JADX INFO: renamed from: k */
    boolean f18522k;

    /* JADX INFO: renamed from: l */
    int f18523l;

    /* JADX INFO: renamed from: m */
    boolean f18524m;

    /* JADX INFO: renamed from: n */
    boolean f18525n;

    /* JADX INFO: renamed from: o */
    boolean f18526o;

    public interface OnInfoWindowClickListener {
        void onInfoWindowClick();
    }

    /* JADX INFO: renamed from: com.baidu.mapapi.map.InfoWindow$a */
    public interface InterfaceC3804a {
        /* JADX INFO: renamed from: a */
        void mo16701a(InfoWindow infoWindow);

        /* JADX INFO: renamed from: b */
        void mo16702b(InfoWindow infoWindow);
    }

    public InfoWindow(View view, LatLng latLng, int i10, boolean z10, int i11) {
        this.f18512a = "";
        this.f18516e = false;
        this.f18522k = false;
        this.f18523l = SysOSUtil.getDensityDpi();
        this.f18524m = false;
        this.f18525n = false;
        this.f18526o = false;
        if (view == null || latLng == null) {
            C16412h0.m82600a("BDMapSDKException: view and position can not be null");
            throw null;
        }
        this.f18514c = view;
        this.f18515d = latLng;
        this.f18521j = i10;
        this.f18522k = z10;
        this.f18523l = i11;
        this.f18525n = true;
    }

    public BitmapDescriptor getBitmapDescriptor() {
        return this.f18513b;
    }

    public LatLng getPosition() {
        return this.f18515d;
    }

    public String getTag() {
        return this.f18512a;
    }

    public View getView() {
        return this.f18514c;
    }

    public int getYOffset() {
        return this.f18521j;
    }

    public void setBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        InterfaceC3804a interfaceC3804a;
        if (bitmapDescriptor == null || (interfaceC3804a = this.f18520i) == null) {
            return;
        }
        this.f18513b = bitmapDescriptor;
        interfaceC3804a.mo16702b(this);
    }

    public void setPosition(LatLng latLng) {
        InterfaceC3804a interfaceC3804a;
        if (latLng == null || (interfaceC3804a = this.f18520i) == null) {
            return;
        }
        this.f18515d = latLng;
        interfaceC3804a.mo16702b(this);
    }

    public void setScreenPosition(int i10, int i11) {
        this.f18516e = true;
        this.f18517f = i10;
        this.f18518g = i11;
    }

    public void setTag(String str) {
        this.f18512a = str;
    }

    public void setView(View view) {
        InterfaceC3804a interfaceC3804a;
        if (view == null || (interfaceC3804a = this.f18520i) == null) {
            return;
        }
        this.f18514c = view;
        interfaceC3804a.mo16702b(this);
    }

    public void setYOffset(int i10) {
        InterfaceC3804a interfaceC3804a = this.f18520i;
        if (interfaceC3804a == null) {
            return;
        }
        this.f18521j = i10;
        interfaceC3804a.mo16702b(this);
    }

    public InfoWindow(BitmapDescriptor bitmapDescriptor, LatLng latLng, int i10, OnInfoWindowClickListener onInfoWindowClickListener) {
        this.f18512a = "";
        this.f18516e = false;
        this.f18522k = false;
        this.f18523l = SysOSUtil.getDensityDpi();
        this.f18524m = false;
        this.f18525n = false;
        this.f18526o = false;
        if (bitmapDescriptor != null && latLng != null) {
            this.f18513b = bitmapDescriptor;
            this.f18515d = latLng;
            this.f18519h = onInfoWindowClickListener;
            this.f18521j = i10;
            this.f18526o = true;
            return;
        }
        C16412h0.m82600a("BDMapSDKException: bitmapDescriptor and position can not be null");
        throw null;
    }

    public InfoWindow(View view, LatLng latLng, int i10) {
        this.f18512a = "";
        this.f18516e = false;
        this.f18522k = false;
        this.f18523l = SysOSUtil.getDensityDpi();
        this.f18524m = false;
        this.f18525n = false;
        this.f18526o = false;
        if (view != null && latLng != null) {
            this.f18514c = view;
            this.f18515d = latLng;
            this.f18521j = i10;
            this.f18525n = true;
            return;
        }
        C16412h0.m82600a("BDMapSDKException: view and position can not be null");
        throw null;
    }
}
