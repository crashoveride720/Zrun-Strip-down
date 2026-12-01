package com.google.android.material.appbar;

import android.R;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.view.View;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.google.android.material.appbar.e */
/* JADX INFO: loaded from: classes4.dex */
public class C10278e {

    /* JADX INFO: renamed from: a */
    public static final int[] f62316a = {R.attr.stateListAnimator};

    /* JADX INFO: renamed from: a */
    public static void m59618a(View view, float f10) {
        int integer = view.getResources().getInteger(R$integer.app_bar_elevation_anim_duration);
        StateListAnimator stateListAnimator = new StateListAnimator();
        long j10 = integer;
        stateListAnimator.addState(new int[]{R.attr.state_enabled, R$attr.state_liftable, -R$attr.state_lifted}, ObjectAnimator.ofFloat(view, "elevation", LlmConfig.TEMPERATURE_MIN).setDuration(j10));
        stateListAnimator.addState(new int[]{R.attr.state_enabled}, ObjectAnimator.ofFloat(view, "elevation", f10).setDuration(j10));
        stateListAnimator.addState(new int[0], ObjectAnimator.ofFloat(view, "elevation", LlmConfig.TEMPERATURE_MIN).setDuration(0L));
        view.setStateListAnimator(stateListAnimator);
    }
}
