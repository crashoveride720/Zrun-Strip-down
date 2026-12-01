package com.baidu.platform.comapi.bmsdk;

import com.baidu.mapapi.map.BM3DModel;
import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmRichView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class Bm3DModel extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private C7587a f36550i;

    /* JADX INFO: renamed from: j */
    private ArrayList<BmRichView> f36551j;

    /* JADX INFO: renamed from: k */
    private String f36552k;

    /* JADX INFO: renamed from: l */
    private BM3DModel f36553l;

    public Bm3DModel() {
        super(20, nativeCreate());
        this.f36551j = new ArrayList<>();
        this.f36552k = "";
        this.f36550i = new C7587a();
    }

    private static native boolean nativeAddRichView(long j10, long j11);

    private static native boolean nativeClearRichViews(long j10);

    private static native long nativeCreate();

    private static native boolean nativeLoad(long j10, String str, int i10);

    private static native boolean nativeLoadByPath(long j10, String str, String str2, int i10);

    private static native boolean nativeRemoveRichView(long j10, long j11);

    private static native boolean nativeSetAlwaysShowFront(long j10, boolean z10);

    private static native boolean nativeSetAnimationIndex(long j10, int i10);

    private static native boolean nativeSetAnimationIsEnable(long j10, boolean z10);

    private static native boolean nativeSetAnimationRepeatCount(long j10, int i10);

    private static native boolean nativeSetAnimationSpeed(long j10, float f10);

    private static native boolean nativeSetBuildingId(long j10, String str);

    private static native boolean nativeSetCollisionBehavior(long j10, int i10);

    private static native boolean nativeSetCollisionPriority(long j10, int i10);

    private static native boolean nativeSetFloorId(long j10, String str);

    private static native boolean nativeSetOffset(long j10, double d10, double d11, double d12);

    private static native boolean nativeSetPosition(long j10, double d10, double d11, double d12);

    private static native boolean nativeSetRotation(long j10, float f10, float f11, float f12);

    private static native boolean nativeSetScale(long j10, float f10);

    private static native boolean nativeSetScaleByLevel(long j10, boolean z10);

    /* JADX INFO: renamed from: a */
    public boolean m40362a(C7591b c7591b) {
        this.f36550i.m40543a(c7591b);
        return nativeSetPosition(this.nativeInstance, c7591b.f36627a, c7591b.f36628b, c7591b.f36629c);
    }

    /* JADX INFO: renamed from: b */
    public BmBaseUI m40364b(long j10) {
        if (j10 == 0) {
            return null;
        }
        Iterator<BmRichView> it = this.f36551j.iterator();
        while (it.hasNext()) {
            BmBaseUI bmBaseUIM40601a = it.next().m40601a(j10);
            if (bmBaseUIM40601a != null) {
                return bmBaseUIM40601a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m40366c(float f10) {
        this.f36550i.m40541a(f10);
        return nativeSetScale(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40368d(boolean z10) {
        return nativeSetAnimationIsEnable(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40370e(boolean z10) {
        return nativeSetScaleByLevel(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40371f(int i10) {
        return nativeSetAnimationRepeatCount(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40369e(int i10) {
        return nativeSetAnimationIndex(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40367c(boolean z10) {
        return nativeSetAlwaysShowFront(this.nativeInstance, z10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40363a(String str, String str2, int i10) {
        return nativeLoadByPath(this.nativeInstance, str, str2, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m40359a(BM3DModel bM3DModel) {
        this.f36553l = bM3DModel;
    }

    /* JADX INFO: renamed from: a */
    public boolean m40360a(double d10, double d11, double d12) {
        return nativeSetOffset(this.nativeInstance, d10, d11, d12);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40361a(float f10, float f11, float f12) {
        this.f36550i.m40542a(f10, f11, f12);
        return nativeSetRotation(this.nativeInstance, f10, f11, f12);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40365b(float f10) {
        return nativeSetAnimationSpeed(this.nativeInstance, f10);
    }
}
