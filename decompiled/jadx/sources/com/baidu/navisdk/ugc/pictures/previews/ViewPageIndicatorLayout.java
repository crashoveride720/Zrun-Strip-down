package com.baidu.navisdk.ugc.pictures.previews;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.EnumC7268i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPageIndicatorLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    private int f30652a;

    /* JADX INFO: renamed from: b */
    private int f30653b;

    /* JADX INFO: renamed from: c */
    private int f30654c;

    /* JADX INFO: renamed from: d */
    private ArrayList<View> f30655d;

    /* JADX INFO: renamed from: e */
    private int f30656e;

    public ViewPageIndicatorLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30656e = -1;
        m32518a(context);
    }

    /* JADX INFO: renamed from: c */
    private View m32519c(int i10) {
        View view = new View(getContext());
        view.setBackgroundResource(C4662R.drawable.bnav_ugc_preview_pic_indicator_unselected);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.f30653b, this.f30654c);
        if (i10 != 0) {
            marginLayoutParams.leftMargin = this.f30652a;
        }
        addView(view, marginLayoutParams);
        return view;
    }

    /* JADX INFO: renamed from: d */
    private View m32520d(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ViewPageIndicatorLayout", "getIndicatorView(), index = " + i10);
        }
        ArrayList<View> arrayList = this.f30655d;
        if (arrayList != null && !arrayList.isEmpty()) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("ViewPageIndicatorLayout", "getIndicatorView size: " + this.f30655d.size());
            }
            if (i10 >= 0 && i10 < this.f30655d.size()) {
                return this.f30655d.get(i10);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m32523a(int i10, int i11) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38123e()) {
            enumC7268i.m38128g("ViewPageIndicatorLayout", "showIndicator(), indicatorSize = " + i10 + " currentIndex = " + i11);
        }
        ArrayList<View> arrayList = this.f30655d;
        if (arrayList == null) {
            this.f30655d = new ArrayList<>(i10);
        } else {
            arrayList.clear();
        }
        for (int i12 = 0; i12 < i10; i12++) {
            this.f30655d.add(m32519c(i12));
        }
        m32522a(i11);
    }

    /* JADX INFO: renamed from: b */
    public void m32524b(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ViewPageIndicatorLayout", "deleteIndicator index: " + i10);
        }
        View viewM32520d = m32520d(i10);
        if (viewM32520d != null) {
            removeView(viewM32520d);
            this.f30655d.remove(i10);
        }
        this.f30656e = -1;
    }

    public ViewPageIndicatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewPageIndicatorLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m32518a(Context context) {
        Resources resources = context.getResources();
        this.f30652a = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
        int dimensionPixelSize = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_8dp);
        this.f30653b = dimensionPixelSize;
        this.f30654c = dimensionPixelSize;
    }

    /* JADX INFO: renamed from: a */
    public void m32522a(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("ViewPageIndicatorLayout", "changeIndicatorState(), selectedIndex = " + i10 + ", mCurrentIndex:" + this.f30656e);
        }
        if (i10 == this.f30656e) {
            return;
        }
        View viewM32520d = m32520d(i10);
        if (viewM32520d != null) {
            viewM32520d.setBackgroundResource(C4662R.drawable.bnav_ugc_preview_pic_indicator_selected);
        }
        View viewM32520d2 = m32520d(this.f30656e);
        if (viewM32520d2 != null) {
            viewM32520d2.setBackgroundResource(C4662R.drawable.bnav_ugc_preview_pic_indicator_unselected);
        }
        this.f30656e = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m32521a() {
        ArrayList<View> arrayList = this.f30655d;
        if (arrayList != null) {
            arrayList.clear();
            this.f30655d = null;
        }
        removeAllViews();
    }
}
