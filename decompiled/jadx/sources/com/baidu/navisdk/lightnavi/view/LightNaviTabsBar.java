package com.baidu.navisdk.lightnavi.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class LightNaviTabsBar extends LightNaviTabBar {

    /* JADX INFO: renamed from: a */
    private C4854a[] f22872a;

    /* JADX INFO: renamed from: com.baidu.navisdk.lightnavi.view.LightNaviTabsBar$a */
    public class C4854a {

        /* JADX INFO: renamed from: a */
        RelativeLayout f22873a;

        /* JADX INFO: renamed from: b */
        TextView f22874b;

        /* JADX INFO: renamed from: c */
        ImageView f22875c;

        /* JADX INFO: renamed from: d */
        TextView f22876d;

        /* JADX INFO: renamed from: e */
        TextView f22877e;

        /* JADX INFO: renamed from: f */
        TextView f22878f;

        /* JADX INFO: renamed from: g */
        TextView f22879g;

        /* JADX INFO: renamed from: h */
        ImageView f22880h;
    }

    public LightNaviTabsBar(Context context) {
        super(context);
        this.f22872a = new C4854a[3];
        m21932a();
    }

    /* JADX INFO: renamed from: a */
    private void m21933a(int i10, int i11, boolean z10) {
        C4854a c4854a = this.f22872a[i10];
        TextView textView = c4854a.f22876d;
        TextView textView2 = c4854a.f22877e;
        TextView textView3 = c4854a.f22874b;
        ImageView imageView = c4854a.f22880h;
        TextView textView4 = c4854a.f22878f;
        TextView textView5 = c4854a.f22879g;
        ImageView imageView2 = c4854a.f22875c;
        RelativeLayout relativeLayout = c4854a.f22873a;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteCarTabBarLand", "updateColorOnItemSelected i = " + i10 + ",left2Right=" + i11 + ",sel=" + z10);
        }
        textView3.setSelected(z10);
        m21934a(imageView2, i11, z10);
        m21937a(z10, textView, textView2, textView3, textView4, textView5);
        m21935a(z10, relativeLayout);
        m21936a(z10, imageView);
        textView4.setSelected(z10);
        textView5.setSelected(z10);
        if (z10) {
            textView.setTypeface(null, 1);
        } else {
            textView.setTypeface(null, 0);
        }
    }

    /* JADX INFO: renamed from: b */
    private Drawable m21938b(int i10) {
        if (i10 == 0) {
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_light_navi_label_1_selector);
        }
        if (i10 == 1) {
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_light_navi_label_2_selector);
        }
        if (i10 == 2) {
            return JarUtils.getResources().getDrawable(C4662R.drawable.nsdk_light_navi_label_3_selector);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private void m21939c(int i10) {
        LogUtil.m37974e("RouteCarTabBarLand", "updateColorOnItemSelected currentIndex = " + i10);
        for (int i11 = 0; i11 < 3; i11++) {
            int iM21940a = m21940a(i11);
            m21933a(i11, iM21940a, iM21940a == i10);
        }
        invalidate();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
    }

    public void setCurrentIndex(int i10) {
        LogUtil.m37974e("RouteCarTabBarLand", "setCurrentIndex index = " + i10);
        m21939c(i10);
    }

    public void setTabClickListener(View.OnClickListener onClickListener) {
        this.f22872a[0].f22873a.setOnClickListener(onClickListener);
        this.f22872a[0].f22873a.setTag(0);
        this.f22872a[1].f22873a.setOnClickListener(onClickListener);
        this.f22872a[1].f22873a.setTag(1);
        this.f22872a[2].f22873a.setOnClickListener(onClickListener);
        this.f22872a[2].f22873a.setTag(2);
    }

    public LightNaviTabsBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f22872a = new C4854a[3];
        m21932a();
    }

    public LightNaviTabsBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f22872a = new C4854a[3];
        m21932a();
    }

    /* JADX INFO: renamed from: a */
    private void m21932a() {
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_10dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_11dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_4dp);
        JarUtils.getResources().getDimensionPixelOffset(C4662R.dimen.navi_dimens_2dp);
    }

    /* JADX INFO: renamed from: a */
    private void m21936a(boolean z10, ImageView imageView) {
        if (z10) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m21931a(boolean z10) {
        if (z10) {
            return getResources().getColor(C4662R.color.nsdk_light_navi_tab_text_selected);
        }
        return getResources().getColor(C4662R.color.nsdk_light_navi_tab_text_unselected);
    }

    /* JADX INFO: renamed from: a */
    private void m21935a(boolean z10, View view) {
        int color;
        if (z10) {
            color = getResources().getColor(C4662R.color.nsdk_light_navi_tab_bg_selected);
        } else {
            color = getResources().getColor(C4662R.color.nsdk_light_navi_tab_bg_unselected);
        }
        view.setBackgroundColor(color);
    }

    /* JADX INFO: renamed from: a */
    private void m21937a(boolean z10, TextView... textViewArr) {
        int iM21931a = m21931a(z10);
        for (TextView textView : textViewArr) {
            textView.setTextColor(iM21931a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21934a(ImageView imageView, int i10, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("RouteCarTabBarLand", "setLabelIcon,left2Right = " + i10 + ",sel=" + z10);
        }
        if (i10 < 0 || i10 >= 3) {
            return;
        }
        imageView.setImageDrawable(m21938b(i10));
        imageView.setSelected(z10);
    }

    /* JADX INFO: renamed from: a */
    public int m21940a(int i10) {
        C4854a[] c4854aArr = this.f22872a;
        C4854a c4854a = c4854aArr[0];
        C4854a c4854a2 = c4854aArr[1];
        C4854a c4854a3 = c4854aArr[2];
        boolean z10 = c4854a.f22873a.getVisibility() == 0;
        boolean z11 = c4854a2.f22873a.getVisibility() == 0;
        boolean z12 = c4854a3.f22873a.getVisibility() == 0;
        if (i10 == 0) {
            if (z10) {
                return 0;
            }
        } else if (i10 == 1) {
            if (!z10) {
                i10--;
            }
            if (z11) {
                return i10;
            }
        } else {
            if (i10 != 2) {
                return i10;
            }
            if (!z10) {
                i10--;
            }
            if (!z11) {
                i10--;
            }
            if (z12) {
                return i10;
            }
        }
        return -1;
    }
}
