package p681vf;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.google.android.material.R$attr;
import com.zijun.voicelib.llm.LlmConfig;
import p269d.C12910b;
import p670v1.C19174a;

/* JADX INFO: renamed from: vf.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC19493a<V extends View> {

    /* JADX INFO: renamed from: a */
    public final TimeInterpolator f97920a;

    /* JADX INFO: renamed from: b */
    public final V f97921b;

    /* JADX INFO: renamed from: c */
    public final int f97922c;

    /* JADX INFO: renamed from: d */
    public final int f97923d;

    /* JADX INFO: renamed from: e */
    public final int f97924e;

    /* JADX INFO: renamed from: f */
    public C12910b f97925f;

    public AbstractC19493a(V v10) {
        this.f97921b = v10;
        Context context = v10.getContext();
        this.f97920a = C19501i.m93684g(context, R$attr.motionEasingStandardDecelerateInterpolator, C19174a.m92670a(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 1.0f));
        this.f97922c = C19501i.m93683f(context, R$attr.motionDurationMedium2, 300);
        this.f97923d = C19501i.m93683f(context, R$attr.motionDurationShort3, BNExpandConstraintLayout.MIN_DISTANCE);
        this.f97924e = C19501i.m93683f(context, R$attr.motionDurationShort2, 100);
    }

    /* JADX INFO: renamed from: a */
    public float m93648a(float f10) {
        return this.f97920a.getInterpolation(f10);
    }

    /* JADX INFO: renamed from: b */
    public C12910b m93649b() {
        if (this.f97925f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        C12910b c12910b = this.f97925f;
        this.f97925f = null;
        return c12910b;
    }

    /* JADX INFO: renamed from: c */
    public C12910b m93650c() {
        C12910b c12910b = this.f97925f;
        this.f97925f = null;
        return c12910b;
    }

    /* JADX INFO: renamed from: d */
    public void m93651d(C12910b c12910b) {
        this.f97925f = c12910b;
    }

    /* JADX INFO: renamed from: e */
    public C12910b m93652e(C12910b c12910b) {
        if (this.f97925f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        C12910b c12910b2 = this.f97925f;
        this.f97925f = c12910b;
        return c12910b2;
    }
}
