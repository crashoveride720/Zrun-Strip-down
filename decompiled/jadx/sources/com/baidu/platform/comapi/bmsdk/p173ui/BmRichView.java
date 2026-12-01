package com.baidu.platform.comapi.bmsdk.p173ui;

import com.baidu.platform.comapi.bmsdk.BmObject;
import com.baidu.platform.comapi.bmsdk.animation.BmAnimation;

/* JADX INFO: loaded from: classes3.dex */
public class BmRichView extends BmObject {

    /* JADX INFO: renamed from: a */
    private int f36676a;

    /* JADX INFO: renamed from: b */
    private int f36677b;

    /* JADX INFO: renamed from: c */
    private BmAnimation f36678c;

    /* JADX INFO: renamed from: d */
    private float f36679d;

    /* JADX INFO: renamed from: e */
    private float f36680e;

    /* JADX INFO: renamed from: f */
    private float f36681f;

    /* JADX INFO: renamed from: g */
    private String f36682g;

    /* JADX INFO: renamed from: h */
    private BmBaseUI f36683h;

    public BmRichView() {
        super(30, nativeCreate());
        this.f36676a = 1;
        this.f36677b = 2;
        this.f36678c = null;
        this.f36679d = 1.0f;
        this.f36680e = 1.0f;
        this.f36681f = 1.0f;
        this.f36682g = "";
        this.f36683h = null;
    }

    private static native boolean nativeAddRichUIOption(long j10, long j11);

    private static native boolean nativeBuildRichViewByString(String str);

    private static native boolean nativeBuildRichViewByTemplete(String str);

    private static native long nativeCreate();

    private static native boolean nativeDelRichUIOption(long j10, long j11);

    private static native boolean nativeSetAnimation(long j10, long j11);

    private static native boolean nativeSetCollisionBehavior(long j10, int i10);

    private static native boolean nativeSetCollisionBorder(long j10, int i10, int i11, int i12, int i13);

    private static native boolean nativeSetCollisionLineTagId(long j10, int i10);

    private static native boolean nativeSetCollisionPriority(long j10, int i10);

    private static native boolean nativeSetCollisionPriority(long j10, short s10);

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j10, boolean z10);

    private static native boolean nativeSetLocated(long j10, int i10);

    private static native boolean nativeSetOffsetX(long j10, int i10, int i11);

    private static native boolean nativeSetOffsetY(long j10, int i10, int i11);

    private static native boolean nativeSetOpacity(long j10, float f10);

    private static native boolean nativeSetScale(long j10, float f10);

    private static native boolean nativeSetScaleX(long j10, float f10);

    private static native boolean nativeSetScaleY(long j10, float f10);

    private static native boolean nativeSetShowLevel(long j10, int i10, int i11);

    private static native boolean nativeSetView(long j10, long j11);

    private static native boolean nativeSetVisibility(long j10, int i10);

    /* JADX INFO: renamed from: a */
    public boolean m40606a(BmBaseUI bmBaseUI) {
        this.f36683h = bmBaseUI;
        return nativeSetView(this.nativeInstance, (bmBaseUI != null ? Long.valueOf(bmBaseUI.getNativeInstance()) : null).longValue());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40609b(int i10) {
        this.f36677b = i10;
        return nativeSetLocated(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40611c(int i10) {
        this.f36676a = i10;
        return nativeSetVisibility(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40608b(float f10) {
        this.f36680e = f10;
        return nativeSetScaleX(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40610c(float f10) {
        this.f36681f = f10;
        return nativeSetScaleY(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: a */
    public BmBaseUI m40601a(long j10) {
        BmBaseUI bmBaseUI = this.f36683h;
        if (bmBaseUI != null) {
            return bmBaseUI.mo40576a(j10);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40604a(int i10, int i11) {
        return nativeSetShowLevel(this.nativeInstance, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40603a(int i10) {
        return nativeSetCollisionBehavior(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40607a(short s10) {
        return nativeSetCollisionPriority(this.nativeInstance, (int) s10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40605a(BmAnimation bmAnimation) {
        this.f36678c = bmAnimation;
        return nativeSetAnimation(this.nativeInstance, bmAnimation == null ? 0L : bmAnimation.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40602a(float f10) {
        this.f36680e = f10;
        this.f36681f = f10;
        return nativeSetScale(this.nativeInstance, f10);
    }
}
