package androidx.core.widget;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.core.widget.d */
/* JADX INFO: loaded from: classes.dex */
public final class C0867d {

    /* JADX INFO: renamed from: androidx.core.widget.d$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static void m4395a(EdgeEffect edgeEffect, float f10, float f11) {
            edgeEffect.onPull(f10, f11);
        }
    }

    /* JADX INFO: renamed from: androidx.core.widget.d$b */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static EdgeEffect m4396a(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }

        /* JADX INFO: renamed from: b */
        public static float m4397b(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return LlmConfig.TEMPERATURE_MIN;
            }
        }

        /* JADX INFO: renamed from: c */
        public static float m4398c(EdgeEffect edgeEffect, float f10, float f11) {
            try {
                return edgeEffect.onPullDistance(f10, f11);
            } catch (Throwable unused) {
                edgeEffect.onPull(f10, f11);
                return LlmConfig.TEMPERATURE_MIN;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static EdgeEffect m4391a(Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? b.m4396a(context, attributeSet) : new EdgeEffect(context);
    }

    /* JADX INFO: renamed from: b */
    public static float m4392b(EdgeEffect edgeEffect) {
        return Build.VERSION.SDK_INT >= 31 ? b.m4397b(edgeEffect) : LlmConfig.TEMPERATURE_MIN;
    }

    /* JADX INFO: renamed from: c */
    public static void m4393c(EdgeEffect edgeEffect, float f10, float f11) {
        a.m4395a(edgeEffect, f10, f11);
    }

    /* JADX INFO: renamed from: d */
    public static float m4394d(EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return b.m4398c(edgeEffect, f10, f11);
        }
        m4393c(edgeEffect, f10, f11);
        return f10;
    }
}
