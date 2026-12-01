package com.baidu.p055ar;

import android.graphics.SurfaceTexture;
import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes.dex */
public class DuMixTarget {

    /* JADX INFO: renamed from: cg */
    private SurfaceTexture f13781cg;

    /* JADX INFO: renamed from: ch */
    private SurfaceTexture.OnFrameAvailableListener f13782ch;

    /* JADX INFO: renamed from: ci */
    private SurfaceHolder f13783ci;

    /* JADX INFO: renamed from: cj */
    private int f13784cj;

    /* JADX INFO: renamed from: ck */
    private int f13785ck;

    /* JADX INFO: renamed from: cl */
    private EnumC2909a f13786cl;

    /* JADX INFO: renamed from: cm */
    private boolean f13787cm;

    /* JADX INFO: renamed from: com.baidu.ar.DuMixTarget$a */
    public enum EnumC2909a {
        MATRIX,
        FIT_XY,
        FIT_START,
        FIT_CENTER,
        FIT_END,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    public DuMixTarget(SurfaceTexture surfaceTexture, SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener, int i10, int i11, boolean z10) {
        this.f13781cg = surfaceTexture;
        this.f13782ch = onFrameAvailableListener;
        this.f13784cj = i10;
        this.f13785ck = i11;
        this.f13787cm = z10;
    }

    public SurfaceTexture getDrawTarget() {
        return this.f13781cg;
    }

    public EnumC2909a getScaleType() {
        return this.f13786cl;
    }

    public SurfaceHolder getSurfaceHolder() {
        return this.f13783ci;
    }

    public SurfaceTexture.OnFrameAvailableListener getTargetFrameAvailableListener() {
        return this.f13782ch;
    }

    public int getTargetHeight() {
        return this.f13785ck;
    }

    public int getTargetWidth() {
        return this.f13784cj;
    }

    public boolean isDrawPreview() {
        return this.f13787cm;
    }

    public void setDrawPreview(boolean z10) {
        this.f13787cm = z10;
    }

    public void setDrawTarget(SurfaceTexture surfaceTexture) {
        this.f13781cg = surfaceTexture;
    }

    public void setScaleType(EnumC2909a enumC2909a) {
        this.f13786cl = enumC2909a;
    }

    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.f13783ci = surfaceHolder;
    }

    public void setTargetFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
        this.f13782ch = onFrameAvailableListener;
    }

    public void setTargetHeight(int i10) {
        this.f13785ck = i10;
    }

    public void setTargetWidth(int i10) {
        this.f13784cj = i10;
    }

    public DuMixTarget(SurfaceHolder surfaceHolder, int i10, int i11, boolean z10) {
        this.f13783ci = surfaceHolder;
        this.f13784cj = i10;
        this.f13785ck = i11;
        this.f13787cm = z10;
    }
}
