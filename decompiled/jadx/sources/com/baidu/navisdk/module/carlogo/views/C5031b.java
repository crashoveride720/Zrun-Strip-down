package com.baidu.navisdk.module.carlogo.views;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.views.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5031b implements ViewPager.InterfaceC1255k {

    /* JADX INFO: renamed from: a */
    private ViewPager f24047a;

    public C5031b(ViewPager viewPager) {
        this.f24047a = viewPager;
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC1255k
    public void transformPage(View view, float f10) {
        float fAbs = 1.0f - Math.abs(((((view.getLeft() - this.f24047a.getScrollX()) + (view.getMeasuredWidth() / 2)) - (this.f24047a.getMeasuredWidth() / 2)) * 0.7f) / this.f24047a.getMeasuredWidth());
        if (fAbs > LlmConfig.TEMPERATURE_MIN) {
            view.setScaleX(fAbs);
            view.setScaleY(fAbs);
        }
    }
}
