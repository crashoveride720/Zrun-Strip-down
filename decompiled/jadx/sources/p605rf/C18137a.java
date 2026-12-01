package p605rf;

import android.content.Context;
import android.graphics.Color;
import com.google.android.material.R$attr;
import com.zijun.voicelib.llm.LlmConfig;
import p447l1.C15608c;
import p517of.C16836a;
import p731xf.C20155b;

/* JADX INFO: renamed from: rf.a */
/* JADX INFO: loaded from: classes4.dex */
public class C18137a {

    /* JADX INFO: renamed from: f */
    public static final int f93212f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a */
    public final boolean f93213a;

    /* JADX INFO: renamed from: b */
    public final int f93214b;

    /* JADX INFO: renamed from: c */
    public final int f93215c;

    /* JADX INFO: renamed from: d */
    public final int f93216d;

    /* JADX INFO: renamed from: e */
    public final float f93217e;

    public C18137a(Context context) {
        this(C20155b.m95356b(context, R$attr.elevationOverlayEnabled, false), C16836a.m84139b(context, R$attr.elevationOverlayColor, 0), C16836a.m84139b(context, R$attr.elevationOverlayAccentColor, 0), C16836a.m84139b(context, R$attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    /* JADX INFO: renamed from: a */
    public float m88409a(float f10) {
        float f11 = this.f93217e;
        return (f11 <= LlmConfig.TEMPERATURE_MIN || f10 <= LlmConfig.TEMPERATURE_MIN) ? LlmConfig.TEMPERATURE_MIN : Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    /* JADX INFO: renamed from: b */
    public int m88410b(int i10, float f10) {
        int i11;
        float fM88409a = m88409a(f10);
        int iAlpha = Color.alpha(i10);
        int iM84147j = C16836a.m84147j(C15608c.m80130k(i10, 255), this.f93214b, fM88409a);
        if (fM88409a > LlmConfig.TEMPERATURE_MIN && (i11 = this.f93215c) != 0) {
            iM84147j = C16836a.m84146i(iM84147j, C15608c.m80130k(i11, f93212f));
        }
        return C15608c.m80130k(iM84147j, iAlpha);
    }

    /* JADX INFO: renamed from: c */
    public int m88411c(int i10, float f10) {
        return (this.f93213a && m88413e(i10)) ? m88410b(i10, f10) : i10;
    }

    /* JADX INFO: renamed from: d */
    public boolean m88412d() {
        return this.f93213a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m88413e(int i10) {
        return C15608c.m80130k(i10, 255) == this.f93216d;
    }

    public C18137a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f93213a = z10;
        this.f93214b = i10;
        this.f93215c = i11;
        this.f93216d = i12;
        this.f93217e = f10;
    }
}
