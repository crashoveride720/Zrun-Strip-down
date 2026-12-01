package cg;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.C10482a;
import com.google.android.material.tabs.TabLayout;
import p333ff.C13670a;

/* JADX INFO: renamed from: cg.a */
/* JADX INFO: loaded from: classes4.dex */
public class C2194a extends C10482a {
    /* JADX INFO: renamed from: e */
    public static float m9295e(float f10) {
        return (float) (1.0d - Math.cos((((double) f10) * 3.141592653589793d) / 2.0d));
    }

    /* JADX INFO: renamed from: f */
    public static float m9296f(float f10) {
        return (float) Math.sin((((double) f10) * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.C10482a
    /* JADX INFO: renamed from: d */
    public void mo9297d(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        float fM9296f;
        float fM9295e;
        RectF rectFM61168a = C10482a.m61168a(tabLayout, view);
        RectF rectFM61168a2 = C10482a.m61168a(tabLayout, view2);
        if (rectFM61168a.left < rectFM61168a2.left) {
            fM9296f = m9295e(f10);
            fM9295e = m9296f(f10);
        } else {
            fM9296f = m9296f(f10);
            fM9295e = m9295e(f10);
        }
        drawable.setBounds(C13670a.m72988c((int) rectFM61168a.left, (int) rectFM61168a2.left, fM9296f), drawable.getBounds().top, C13670a.m72988c((int) rectFM61168a.right, (int) rectFM61168a2.right, fM9295e), drawable.getBounds().bottom);
    }
}
