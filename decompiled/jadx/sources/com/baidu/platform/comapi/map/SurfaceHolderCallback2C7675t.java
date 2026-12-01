package com.baidu.platform.comapi.map;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: renamed from: com.baidu.platform.comapi.map.t */
/* JADX INFO: loaded from: classes3.dex */
class SurfaceHolderCallback2C7675t extends SurfaceView implements SurfaceHolder.Callback2 {

    /* JADX INFO: renamed from: a */
    protected InterfaceSurfaceHolderCallback2C7673r f37207a;

    public SurfaceHolderCallback2C7675t(Context context) {
        super(context);
        mo40768a(context, C7674s.a.OPENGL_ES, true);
    }

    /* JADX INFO: renamed from: a */
    public void mo40768a(Context context, C7674s.a aVar, boolean z10) {
        if (this.f37207a != null) {
            return;
        }
        this.f37207a = mo40766a(aVar, z10, context);
        getHolder().addCallback(this);
    }

    public Bitmap captureImageFromSurface(int i10, int i11, int i12, int i13, Object obj, Bitmap.Config config) {
        return this.f37207a.captureImageFromSurface(i10, i11, i12, i13, obj, config);
    }

    public int getDebugFlags() {
        return this.f37207a.getDebugFlags();
    }

    public InterfaceSurfaceHolderCallback2C7673r getRenderControl() {
        return this.f37207a;
    }

    public int getRenderMode() {
        return this.f37207a.getRenderMode();
    }

    public C7674s.a getViewType() {
        InterfaceSurfaceHolderCallback2C7673r interfaceSurfaceHolderCallback2C7673r = this.f37207a;
        return interfaceSurfaceHolderCallback2C7673r != null ? interfaceSurfaceHolderCallback2C7673r.getViewType() : C7674s.a.AUTO;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f37207a.onAttachedToWindow();
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        this.f37207a.onDetachedFromWindow();
        super.onDetachedFromWindow();
    }

    public void onPause() {
        this.f37207a.onPause();
    }

    public void onResume() {
        this.f37207a.onResume();
    }

    public void queueEvent(Runnable runnable) {
        this.f37207a.queueEvent(runnable);
    }

    public void requestRender() {
        this.f37207a.requestRender();
    }

    public void setDebugFlags(int i10) {
        this.f37207a.setDebugFlags(i10);
    }

    public void setRenderMode(int i10) {
        this.f37207a.setRenderMode(i10);
    }

    public void setRenderer(SurfaceRenderer surfaceRenderer) {
        this.f37207a.setRenderer(surfaceRenderer);
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        this.f37207a.surfaceChanged(surfaceHolder, i10, i11, i12);
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        this.f37207a.surfaceCreated(surfaceHolder);
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.f37207a.surfaceDestroyed(surfaceHolder);
    }

    @Deprecated
    public void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }

    @TargetApi(26)
    public void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        this.f37207a.surfaceRedrawNeededAsync(surfaceHolder, runnable);
    }

    public SurfaceHolderCallback2C7675t(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        mo40768a(context, C7674s.a.OPENGL_ES, true);
    }

    public SurfaceHolderCallback2C7675t(Context context, C7674s.a aVar) {
        super(context);
        mo40768a(context, aVar, true);
    }

    public SurfaceHolderCallback2C7675t(Context context, C7674s.a aVar, boolean z10) {
        super(context);
        mo40768a(context, aVar, z10);
    }

    public SurfaceHolderCallback2C7675t(Context context, boolean z10) {
        super(context);
        mo40768a(context, C7674s.a.OPENGL_ES, z10);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceSurfaceHolderCallback2C7673r mo40766a(C7674s.a aVar, boolean z10, Context context) {
        return C7674s.m40924a(this, aVar, z10, context);
    }
}
