package com.baidu.platform.comapi.bmsdk;

import com.baidu.platform.comapi.bmsdk.p173ui.BmBaseUI;
import com.baidu.platform.comapi.bmsdk.p173ui.BmRichView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BmBaseMarker extends BmDrawItem {

    /* JADX INFO: renamed from: i */
    private double f36556i;

    /* JADX INFO: renamed from: j */
    private double f36557j;

    /* JADX INFO: renamed from: k */
    private double f36558k;

    /* JADX INFO: renamed from: l */
    private int f36559l;

    /* JADX INFO: renamed from: m */
    private int f36560m;

    /* JADX INFO: renamed from: n */
    private int f36561n;

    /* JADX INFO: renamed from: o */
    private float f36562o;

    /* JADX INFO: renamed from: p */
    private float f36563p;

    /* JADX INFO: renamed from: q */
    private float f36564q;

    /* JADX INFO: renamed from: r */
    private float f36565r;

    /* JADX INFO: renamed from: s */
    private String f36566s;

    /* JADX INFO: renamed from: t */
    private String f36567t;

    /* JADX INFO: renamed from: u */
    private String f36568u;

    /* JADX INFO: renamed from: v */
    private ArrayList<BmRichView> f36569v;

    private BmBaseMarker() {
        super(3, 0L);
        this.f36556i = 0.0d;
        this.f36557j = 0.0d;
        this.f36558k = 0.0d;
        this.f36559l = 0;
        this.f36560m = 0;
        this.f36561n = 0;
        this.f36562o = LlmConfig.TEMPERATURE_MIN;
        this.f36563p = 1.0f;
        this.f36564q = 1.0f;
        this.f36565r = 1.0f;
        this.f36566s = "";
        this.f36567t = "";
        this.f36568u = "";
        this.f36569v = new ArrayList<>();
    }

    private static native boolean nativeAddRichView(long j10, long j11);

    private static native boolean nativeClearRichViews(long j10);

    private static native boolean nativeRemoveRichView(long j10, long j11);

    private static native boolean nativeSetAnchorX(long j10, float f10);

    private static native boolean nativeSetAnchorY(long j10, float f10);

    private static native boolean nativeSetBuildingId(long j10, String str);

    private static native boolean nativeSetCollisionBehavior(long j10, int i10);

    private static native boolean nativeSetCollisionPriority(long j10, int i10);

    private static native boolean nativeSetDrawFullscreenMaskFlag(long j10, boolean z10);

    private static native boolean nativeSetFixX(long j10, int i10);

    private static native boolean nativeSetFixY(long j10, int i10);

    private static native boolean nativeSetFloorId(long j10, String str);

    private static native boolean nativeSetFollowMapRotateAxis(long j10, int i10);

    private static native boolean nativeSetHeight(long j10, int i10);

    private static native boolean nativeSetId(long j10, String str);

    private static native boolean nativeSetIsFix(long j10, int i10);

    private static native boolean nativeSetLocated(long j10, int i10);

    private static native boolean nativeSetOffsetX(long j10, int i10, int i11);

    private static native boolean nativeSetOffsetY(long j10, int i10, int i11);

    private static native boolean nativeSetPerspective(long j10, int i10);

    private static native boolean nativeSetRotate(long j10, float f10);

    private static native boolean nativeSetRotateFeature(long j10, int i10);

    private static native boolean nativeSetScale(long j10, float f10);

    private static native boolean nativeSetScaleX(long j10, float f10);

    private static native boolean nativeSetScaleY(long j10, float f10);

    private static native boolean nativeSetTrackBy(long j10, int i10);

    private static native boolean nativeSetWidth(long j10, int i10);

    private static native boolean nativeSetX(long j10, double d10);

    private static native boolean nativeSetXYZ(long j10, double d10, double d11, double d12);

    private static native boolean nativeSetY(long j10, double d10);

    private static native boolean nativeSetZ(long j10, double d10);

    /* JADX INFO: renamed from: a */
    public boolean m40399a(C7591b c7591b) {
        double d10 = c7591b.f36627a;
        this.f36556i = d10;
        double d11 = c7591b.f36628b;
        this.f36557j = d11;
        double d12 = c7591b.f36629c;
        this.f36558k = d12;
        return nativeSetXYZ(this.nativeInstance, d10, d11, d12);
    }

    /* JADX INFO: renamed from: b */
    public BmBaseUI m40402b(long j10) {
        if (j10 == 0) {
            return null;
        }
        Iterator<BmRichView> it = this.f36569v.iterator();
        while (it.hasNext()) {
            BmBaseUI bmBaseUIM40601a = it.next().m40601a(j10);
            if (bmBaseUIM40601a != null) {
                return bmBaseUIM40601a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public boolean m40406c() {
        this.f36569v.clear();
        return nativeClearRichViews(this.nativeInstance);
    }

    /* JADX INFO: renamed from: d */
    public boolean m40408d(float f10) {
        this.f36562o = f10;
        return nativeSetRotate(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40409e(float f10) {
        this.f36563p = f10;
        this.f36564q = f10;
        return nativeSetScale(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40412f(int i10) {
        long j10 = this.nativeInstance;
        if (i10 < 0) {
            i10 = 0;
        }
        return nativeSetCollisionPriority(j10, i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40413g(float f10) {
        this.f36564q = f10;
        return nativeSetScaleY(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: h */
    public boolean m40415h(int i10) {
        return nativeSetFixY(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: i */
    public boolean m40416i(int i10) {
        return nativeSetFollowMapRotateAxis(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: j */
    public boolean m40417j(int i10) {
        return nativeSetIsFix(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: k */
    public boolean m40418k(int i10) {
        this.f36559l = i10;
        return nativeSetLocated(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: l */
    public boolean m40419l(int i10) {
        return m40398a(i10, EnumC7594d.NO_SCALE_DPI);
    }

    /* JADX INFO: renamed from: m */
    public boolean m40420m(int i10) {
        return m40404b(i10, EnumC7594d.NO_SCALE_DPI);
    }

    /* JADX INFO: renamed from: n */
    public boolean m40421n(int i10) {
        return nativeSetPerspective(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: g */
    public boolean m40414g(int i10) {
        return nativeSetFixX(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: f */
    public boolean m40411f(float f10) {
        this.f36563p = f10;
        return nativeSetScaleX(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m40410e(int i10) {
        return nativeSetCollisionBehavior(this.nativeInstance, i10);
    }

    /* JADX INFO: renamed from: c */
    public boolean m40407c(float f10) {
        return nativeSetAnchorY(this.nativeInstance, f10);
    }

    /* JADX INFO: renamed from: a */
    public boolean m40398a(int i10, EnumC7594d enumC7594d) {
        this.f36560m = i10;
        return nativeSetOffsetX(this.nativeInstance, i10, enumC7594d.m40545a());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40400a(BmRichView bmRichView) {
        this.f36569v.add(bmRichView);
        return nativeAddRichView(this.nativeInstance, bmRichView.getNativeInstance());
    }

    /* JADX INFO: renamed from: a */
    public boolean m40401a(String str) {
        return nativeSetId(this.nativeInstance, str);
    }

    /* JADX INFO: renamed from: b */
    public boolean m40404b(int i10, EnumC7594d enumC7594d) {
        this.f36561n = i10;
        return nativeSetOffsetY(this.nativeInstance, i10, enumC7594d.m40545a());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40405b(BmRichView bmRichView) {
        this.f36569v.remove(bmRichView);
        return nativeRemoveRichView(this.nativeInstance, bmRichView.getNativeInstance());
    }

    /* JADX INFO: renamed from: b */
    public boolean m40403b(float f10) {
        return nativeSetAnchorX(this.nativeInstance, f10);
    }

    public BmBaseMarker(int i10, long j10) {
        super(i10, j10);
        this.f36556i = 0.0d;
        this.f36557j = 0.0d;
        this.f36558k = 0.0d;
        this.f36559l = 0;
        this.f36560m = 0;
        this.f36561n = 0;
        this.f36562o = LlmConfig.TEMPERATURE_MIN;
        this.f36563p = 1.0f;
        this.f36564q = 1.0f;
        this.f36565r = 1.0f;
        this.f36566s = "";
        this.f36567t = "";
        this.f36568u = "";
        this.f36569v = new ArrayList<>();
    }
}
