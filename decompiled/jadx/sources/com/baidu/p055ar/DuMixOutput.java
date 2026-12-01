package com.baidu.p055ar;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.baidu.p055ar.arrender.Texture;
import com.baidu.p055ar.bean.MirriorType;
import com.baidu.p055ar.bean.RotationType;
import com.baidu.p055ar.bean.ScaleType;
import com.baidu.p055ar.bean.Watermark;

/* JADX INFO: loaded from: classes.dex */
public class DuMixOutput {

    /* JADX INFO: renamed from: bP */
    private MirriorType f13766bP;

    /* JADX INFO: renamed from: bS */
    private Object f13767bS;

    /* JADX INFO: renamed from: bT */
    private boolean f13768bT;

    /* JADX INFO: renamed from: bU */
    private ScaleType f13769bU;

    /* JADX INFO: renamed from: bV */
    private boolean f13770bV;

    /* JADX INFO: renamed from: bW */
    private int f13771bW;

    /* JADX INFO: renamed from: bX */
    private int f13772bX;

    /* JADX INFO: renamed from: bY */
    private Watermark f13773bY;
    private int mOutputHeight;
    private int mOutputWidth;
    private RotationType mRotationType;

    public DuMixOutput(SurfaceTexture surfaceTexture, int i10, int i11) {
        this.f13767bS = null;
        this.f13768bT = false;
        this.f13769bU = ScaleType.CENTER_CROP;
        this.f13770bV = true;
        this.f13771bW = 1;
        this.mRotationType = RotationType.ROTATE_0;
        this.f13766bP = MirriorType.NO_MIRRIOR;
        this.f13772bX = 0;
        this.f13767bS = surfaceTexture;
        this.mOutputWidth = i10;
        this.mOutputHeight = i11;
    }

    public MirriorType getMirriorType() {
        return this.f13766bP;
    }

    public int getOutputFPS() {
        return this.f13772bX;
    }

    public int getOutputHeight() {
        return this.mOutputHeight;
    }

    public Object getOutputSurface() {
        return this.f13767bS;
    }

    public Texture getOutputTexture() {
        Object obj = this.f13767bS;
        if (obj == null || !(obj instanceof Texture)) {
            return null;
        }
        return (Texture) obj;
    }

    public int getOutputWidth() {
        return this.mOutputWidth;
    }

    public RotationType getRotationType() {
        return this.mRotationType;
    }

    public ScaleType getScaleType() {
        return this.f13769bU;
    }

    public int getScreenOrientation() {
        return this.f13771bW;
    }

    public Watermark getWatermark() {
        return this.f13773bY;
    }

    public boolean isFitScreenAuto() {
        return this.f13770bV;
    }

    public boolean isNeedDetach() {
        return this.f13768bT;
    }

    public void setFitScreenAuto(boolean z10) {
        this.f13770bV = z10;
    }

    public void setMirriorType(MirriorType mirriorType) {
        this.f13766bP = mirriorType;
    }

    public void setNeedDetach(boolean z10) {
        this.f13768bT = z10;
    }

    public void setOutputFPS(int i10) {
        this.f13772bX = i10;
    }

    public void setOutputHeight(int i10) {
        this.mOutputHeight = i10;
    }

    public void setOutputSurface(SurfaceTexture surfaceTexture) {
        this.f13767bS = surfaceTexture;
    }

    public void setOutputTexture(Texture texture) {
        this.f13767bS = texture;
    }

    public void setOutputWidth(int i10) {
        this.mOutputWidth = i10;
    }

    public void setRotationType(RotationType rotationType) {
        this.mRotationType = rotationType;
    }

    public void setScaleType(ScaleType scaleType) {
        this.f13769bU = scaleType;
    }

    public void setScreenOrientation(int i10) {
        this.f13771bW = i10;
    }

    public void setWatermark(Watermark watermark) {
        this.f13773bY = watermark;
    }

    public void setOutputSurface(Surface surface) {
        this.f13767bS = surface;
    }

    public void setOutputSurface(SurfaceHolder surfaceHolder) {
        this.f13767bS = surfaceHolder;
    }

    public DuMixOutput(int i10, int i11) {
        this.f13767bS = null;
        this.f13768bT = false;
        this.f13769bU = ScaleType.CENTER_CROP;
        this.f13770bV = true;
        this.f13771bW = 1;
        this.mRotationType = RotationType.ROTATE_0;
        this.f13766bP = MirriorType.NO_MIRRIOR;
        this.f13772bX = 0;
        this.mOutputWidth = i10;
        this.mOutputHeight = i11;
    }

    public DuMixOutput() {
        this.f13767bS = null;
        this.f13768bT = false;
        this.f13769bU = ScaleType.CENTER_CROP;
        this.f13770bV = true;
        this.f13771bW = 1;
        this.mRotationType = RotationType.ROTATE_0;
        this.f13766bP = MirriorType.NO_MIRRIOR;
        this.f13772bX = 0;
    }

    public DuMixOutput(Surface surface, int i10, int i11) {
        this.f13767bS = null;
        this.f13768bT = false;
        this.f13769bU = ScaleType.CENTER_CROP;
        this.f13770bV = true;
        this.f13771bW = 1;
        this.mRotationType = RotationType.ROTATE_0;
        this.f13766bP = MirriorType.NO_MIRRIOR;
        this.f13772bX = 0;
        this.f13767bS = surface;
        this.mOutputWidth = i10;
        this.mOutputHeight = i11;
    }

    public DuMixOutput(SurfaceHolder surfaceHolder, int i10, int i11) {
        this.f13767bS = null;
        this.f13768bT = false;
        this.f13769bU = ScaleType.CENTER_CROP;
        this.f13770bV = true;
        this.f13771bW = 1;
        this.mRotationType = RotationType.ROTATE_0;
        this.f13766bP = MirriorType.NO_MIRRIOR;
        this.f13772bX = 0;
        this.f13767bS = surfaceHolder;
        this.mOutputWidth = i10;
        this.mOutputHeight = i11;
    }

    public DuMixOutput(Texture texture, int i10, int i11) {
        this.f13767bS = null;
        this.f13768bT = false;
        this.f13769bU = ScaleType.CENTER_CROP;
        this.f13770bV = true;
        this.f13771bW = 1;
        this.mRotationType = RotationType.ROTATE_0;
        this.f13766bP = MirriorType.NO_MIRRIOR;
        this.f13772bX = 0;
        this.f13767bS = texture;
        this.mOutputWidth = i10;
        this.mOutputHeight = i11;
    }
}
