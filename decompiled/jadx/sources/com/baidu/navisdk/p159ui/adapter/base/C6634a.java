package com.baidu.navisdk.p159ui.adapter.base;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.baidu.navisdk.util.common.EnumC7268i;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p739xn.C20232n;
import to.C18912h;

/* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.base.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C6634a {

    /* JADX INFO: renamed from: a */
    private int f31355a;

    /* JADX INFO: renamed from: b */
    private boolean f31356b;

    /* JADX INFO: renamed from: c */
    private C20232n<Float, Float> f31357c;

    /* JADX INFO: renamed from: d */
    private float f31358d;

    /* JADX INFO: renamed from: e */
    private Resources f31359e;

    /* JADX INFO: renamed from: f */
    private float f31360f;

    static {
        new a(null);
    }

    public C6634a(Context context, int i10, boolean z10, C20232n<Float, Float> c20232n) {
        context.getClass();
        this.f31355a = i10;
        this.f31356b = z10;
        this.f31357c = c20232n;
        this.f31358d = 1.0f;
        this.f31360f = 1.0f;
        m33334a(context);
    }

    /* JADX INFO: renamed from: a */
    private final float m33333a(DisplayMetrics displayMetrics) {
        int iM91896h = (int) ((C18912h.m91896h(displayMetrics.widthPixels, displayMetrics.heightPixels) / displayMetrics.density) + 0.5f);
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        float fM33335b = m33335b(displayMetrics);
        int i12 = displayMetrics.densityDpi;
        float f10 = displayMetrics.density;
        float f11 = i10 / f10;
        float f12 = i11 / f10;
        float fMin = Math.min(f11, f12);
        float fFloatValue = fMin / 360.0f;
        float f13 = fM33335b / 5.0f;
        float fM91895g = C18912h.m91895g(C18912h.m91892d(i11, i10) / 1920.0f, C18912h.m91896h(i11, i10) / 1080.0f);
        float f14 = i12 / 160.0f;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNScreenUISize", "calculateScaleFactor: widthDp:" + f11 + ", heightDp:" + f12 + ", sw:" + fMin + ", swFactor:" + fFloatValue + ", inchFactor:" + f13 + ", pxFactor:" + fM91895g + ", densityDpiFactor:" + f14 + ", smallestWidthDp:" + iM91896h + " orientation:" + this.f31355a + ", customFactor:" + this.f31357c);
        }
        if (enumC7268i.m38120d()) {
            StringBuilder sb2 = new StringBuilder("calculateScaleFactor: configuration: ");
            Resources resources = this.f31359e;
            if (resources == null) {
                C15526s.m79949m("res");
                resources = null;
            }
            sb2.append(resources.getConfiguration());
            enumC7268i.m38122e("BNScreenUISize", sb2.toString());
        }
        C20232n<Float, Float> c20232n = this.f31357c;
        if (c20232n != null) {
            fFloatValue *= this.f31355a == 2 ? c20232n.m95609d().floatValue() : c20232n.m95608c().floatValue();
        }
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNScreenUISize", "calculateScaleFactor: final swFactor: " + fFloatValue);
        }
        return fFloatValue;
    }

    /* JADX INFO: renamed from: b */
    private final float m33335b(DisplayMetrics displayMetrics) {
        float f10 = displayMetrics.widthPixels / displayMetrics.xdpi;
        float f11 = displayMetrics.heightPixels / displayMetrics.ydpi;
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    /* JADX INFO: renamed from: c */
    public final int m33340c(int i10) {
        return (int) (this.f31358d * i10);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.adapter.base.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m33339b(int i10) {
        Resources resources = this.f31359e;
        if (resources == null) {
            C15526s.m79949m("res");
            resources = null;
        }
        return (int) (resources.getDimensionPixelSize(i10) * this.f31358d);
    }

    /* JADX INFO: renamed from: a */
    private final void m33334a(Context context) {
        Resources resources = context.getResources();
        resources.getClass();
        this.f31359e = resources;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        displayMetrics.getClass();
        this.f31360f = displayMetrics.density;
        float fM33333a = m33333a(displayMetrics);
        this.f31358d = this.f31356b ? 0.96f * fM33333a : 1.0f;
        EnumC7268i enumC7268i = EnumC7268i.PRO_NAV;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNScreenUISize", "initParams: " + displayMetrics + ", " + this.f31358d + ", " + fM33333a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m33338a(Context context, int i10) {
        context.getClass();
        this.f31355a = i10;
        m33334a(context);
    }

    /* JADX INFO: renamed from: a */
    public final int m33337a(int i10) {
        return (int) (this.f31358d * i10 * this.f31360f);
    }

    /* JADX INFO: renamed from: a */
    public final float m33336a(float f10) {
        return f10 * this.f31358d * this.f31360f;
    }
}
