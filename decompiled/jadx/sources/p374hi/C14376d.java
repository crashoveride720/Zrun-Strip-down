package p374hi;

import android.view.View;
import androidx.core.view.C0762c1;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: hi.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C14376d {
    /* JADX INFO: renamed from: a */
    public static void m75154a(View view) {
        view.setAlpha(1.0f);
        view.setScaleY(1.0f);
        view.setScaleX(1.0f);
        view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
        view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
        view.setRotation(LlmConfig.TEMPERATURE_MIN);
        view.setRotationY(LlmConfig.TEMPERATURE_MIN);
        view.setRotationX(LlmConfig.TEMPERATURE_MIN);
        view.setPivotY(view.getMeasuredHeight() / 2);
        view.setPivotX(view.getMeasuredWidth() / 2);
        C0762c1.m3998e(view).m4204f(null).m4207i(0L);
    }
}
