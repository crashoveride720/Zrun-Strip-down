package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.internal.C10412w;
import p333ff.C13670a;

/* JADX INFO: renamed from: com.google.android.material.tabs.a */
/* JADX INFO: loaded from: classes4.dex */
public class C10482a {
    /* JADX INFO: renamed from: a */
    public static RectF m61168a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        return (tabLayout.m61071C() || !(view instanceof TabLayout.C10480i)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : m61169b((TabLayout.C10480i) view, 24);
    }

    /* JADX INFO: renamed from: b */
    public static RectF m61169b(TabLayout.C10480i c10480i, int i10) {
        int contentWidth = c10480i.getContentWidth();
        int contentHeight = c10480i.getContentHeight();
        int iM60784c = (int) C10412w.m60784c(c10480i.getContext(), i10);
        if (contentWidth < iM60784c) {
            contentWidth = iM60784c;
        }
        int left = (c10480i.getLeft() + c10480i.getRight()) / 2;
        int top = (c10480i.getTop() + c10480i.getBottom()) / 2;
        int i11 = contentWidth / 2;
        return new RectF(left - i11, top - (contentHeight / 2), i11 + left, top + (left / 2));
    }

    /* JADX INFO: renamed from: c */
    public void m61170c(TabLayout tabLayout, View view, Drawable drawable) {
        RectF rectFM61168a = m61168a(tabLayout, view);
        drawable.setBounds((int) rectFM61168a.left, drawable.getBounds().top, (int) rectFM61168a.right, drawable.getBounds().bottom);
    }

    /* JADX INFO: renamed from: d */
    public void mo9297d(TabLayout tabLayout, View view, View view2, float f10, Drawable drawable) {
        RectF rectFM61168a = m61168a(tabLayout, view);
        RectF rectFM61168a2 = m61168a(tabLayout, view2);
        drawable.setBounds(C13670a.m72988c((int) rectFM61168a.left, (int) rectFM61168a2.left, f10), drawable.getBounds().top, C13670a.m72988c((int) rectFM61168a.right, (int) rectFM61168a2.right, f10), drawable.getBounds().bottom);
    }
}
