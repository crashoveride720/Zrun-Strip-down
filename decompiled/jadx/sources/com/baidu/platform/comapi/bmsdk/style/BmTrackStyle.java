package com.baidu.platform.comapi.bmsdk.style;

import com.baidu.platform.comapi.bmsdk.BmObject;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class BmTrackStyle extends BmObject {

    /* JADX INFO: renamed from: a */
    private int f36656a;

    /* JADX INFO: renamed from: b */
    private int f36657b;

    /* JADX INFO: renamed from: c */
    private BmBitmapResource f36658c;

    /* JADX INFO: renamed from: d */
    private float f36659d;

    /* JADX INFO: renamed from: e */
    private BmBitmapResource f36660e;

    /* JADX INFO: renamed from: f */
    private float f36661f;

    /* JADX INFO: renamed from: g */
    private int f36662g;

    public BmTrackStyle() {
        super(61, nativeCreate());
        this.f36656a = 0;
        this.f36657b = 0;
        this.f36658c = null;
        this.f36659d = LlmConfig.TEMPERATURE_MIN;
        this.f36660e = null;
        this.f36661f = LlmConfig.TEMPERATURE_MIN;
        this.f36662g = 0;
    }

    private static native long nativeCreate();

    private static native boolean nativeSetBitmapResource(long j10, long j11);

    private static native boolean nativeSetColor(long j10, int i10);

    private static native boolean nativeSetOpacity(long j10, float f10);

    private static native boolean nativeSetPaletteBitmapResource(long j10, long j11);

    private static native boolean nativeSetPaletteOpacity(long j10, float f10);

    private static native boolean nativeSetTrackType(long j10, int i10);

    private static native boolean nativeSetWidth(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40565a(int i10) {
        this.f36662g = i10;
        return nativeSetColor(this.nativeInstance, C7596a.m40571a(i10));
    }

    /* JADX INFO: renamed from: b */
    public boolean m40569b(BmBitmapResource bmBitmapResource) {
        this.f36660e = bmBitmapResource;
        return nativeSetPaletteBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }

    /* JADX INFO: renamed from: c */
    public boolean m40570c(int i10) {
        this.f36656a = i10;
        return nativeSetWidth(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40566a(BmBitmapResource bmBitmapResource) {
        this.f36658c = bmBitmapResource;
        return nativeSetBitmapResource(this.nativeInstance, bmBitmapResource.getNativeInstance());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40568b(int i10) {
        this.f36657b = i10;
        return nativeSetTrackType(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40564a(float f10) {
        this.f36659d = f10;
        return nativeSetOpacity(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40567b(float f10) {
        this.f36661f = f10;
        return nativeSetPaletteOpacity(this.nativeInstance, f10);
    }
}
