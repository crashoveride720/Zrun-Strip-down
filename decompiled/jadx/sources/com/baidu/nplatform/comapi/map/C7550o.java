package com.baidu.nplatform.comapi.map;

import android.graphics.Canvas;
import android.opengl.GLSurfaceView;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.nplatform.comapi.basestruct.C7504b;
import com.baidu.nplatform.comapi.basestruct.GeoPoint;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.nplatform.comapi.map.o */
/* JADX INFO: loaded from: classes3.dex */
public class C7550o extends GLSurfaceView implements InterfaceC7557v {

    /* JADX INFO: renamed from: a */
    private ViewOnKeyListenerC7547l f36338a;

    /* JADX INFO: renamed from: b */
    InterfaceC7560w f36339b;

    public ViewOnKeyListenerC7547l getController() {
        if (this.f36338a == null) {
            this.f36338a = new ViewOnKeyListenerC7547l(getContext(), this);
        }
        return this.f36338a;
    }

    public C7504b.a getGeoRound() {
        return null;
    }

    public int getLatitudeSpan() {
        return 0;
    }

    public int getLongitudeSpan() {
        return 0;
    }

    public GeoPoint getMapCenter() {
        return null;
    }

    public int getMapRotation() {
        return 0;
    }

    public C7504b getMapStatus() {
        return null;
    }

    public InterfaceC7560w getMapViewListener() {
        return this.f36339b;
    }

    public int getOverlooking() {
        return 0;
    }

    public C7504b.b getWinRound() {
        return null;
    }

    public float getZoomLevel() {
        return LlmConfig.TEMPERATURE_MIN;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        LogUtil.m37974e("Map", "surface onPause");
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.f36338a;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40015A();
        }
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        LogUtil.m37974e("Map", "surface onResume");
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.f36338a;
        if (viewOnKeyListenerC7547l != null) {
            viewOnKeyListenerC7547l.m40017B();
        }
        setRenderMode(1);
        try {
            super.onResume();
        } catch (Exception unused) {
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        ViewOnKeyListenerC7547l viewOnKeyListenerC7547l = this.f36338a;
        if (viewOnKeyListenerC7547l != null) {
            return viewOnKeyListenerC7547l.m40097c(motionEvent);
        }
        return false;
    }

    public void setGeoRound(C7504b.a aVar) {
    }

    public void setMapCenter(GeoPoint geoPoint) {
    }

    public void setMapStatus(C7504b c7504b) {
    }

    public void setMapTo2D(boolean z10) {
    }

    public void setMapViewListener(InterfaceC7560w interfaceC7560w) {
        this.f36339b = interfaceC7560w;
    }

    public void setOverlooking(int i10) {
    }

    public void setRotation(int i10) {
    }

    public void setSatellite(boolean z10) {
    }

    public void setStreetRoad(boolean z10) {
    }

    public void setTraffic(boolean z10) {
    }

    public void setWinRound(C7504b.b bVar) {
    }

    public void setZoomLevel(int i10) {
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        LogUtil.m37974e("Map", "surfaceChanged w:" + i11 + " h:" + i12);
        C7552q.f36340a = i11;
        C7552q.f36341b = i12;
        C7552q.f36342c = 0;
        this.f36338a.m40090c(i11, i12);
        super.surfaceChanged(surfaceHolder, i10, i11, i12);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        LogUtil.m37974e("Map", "surfaceCreated ");
        super.surfaceCreated(surfaceHolder);
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        super.surfaceDestroyed(surfaceHolder);
        LogUtil.m37974e("Map", "surfaceDestroyed");
    }
}
