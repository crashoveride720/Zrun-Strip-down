package cg;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.C10482a;
import com.google.android.material.tabs.TabLayout;
import com.zijun.voicelib.llm.LlmConfig;
import p333ff.C13670a;

/* JADX INFO: renamed from: cg.b */
/* JADX INFO: loaded from: classes4.dex */
public class C2195b extends C10482a {
    @Override // com.google.android.material.tabs.C10482a
    /* JADX INFO: renamed from: d */
    public void mo9297d(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        if (f10 >= 0.5f) {
            view = view2;
        }
        RectF rectFM61168a = C10482a.m61168a(tabLayout, view);
        float fM72987b = f10 < 0.5f ? C13670a.m72987b(1.0f, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0.5f, f10) : C13670a.m72987b(LlmConfig.TEMPERATURE_MIN, 1.0f, 0.5f, 1.0f, f10);
        drawable.setBounds((int) rectFM61168a.left, drawable.getBounds().top, (int) rectFM61168a.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fM72987b * 255.0f));
    }
}
