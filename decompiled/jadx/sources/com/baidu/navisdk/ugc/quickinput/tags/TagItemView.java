package com.baidu.navisdk.ugc.quickinput.tags;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TagItemView extends TextView {

    /* JADX INFO: renamed from: a */
    private int f30746a;

    /* JADX INFO: renamed from: b */
    private int f30747b;

    /* JADX INFO: renamed from: c */
    private int f30748c;

    /* JADX INFO: renamed from: d */
    private int f30749d;

    /* JADX INFO: renamed from: e */
    private int f30750e;

    /* JADX INFO: renamed from: f */
    private int f30751f;

    public TagItemView(Context context) {
        super(context);
        this.f30746a = -1;
        this.f30747b = ScreenUtil.getInstance().dip2px(0.5f);
        this.f30748c = ScreenUtil.getInstance().dip2px(3);
        this.f30749d = C7080b.m37778a(C4662R.color.nsdk_ugc_quick_input_tag_unselected, true);
        this.f30750e = C7080b.m37778a(C4662R.color.nsdk_cl_link_ugc_a, true);
        this.f30751f = C7080b.m37778a(C4662R.color.ugc_rg_transparent, true);
        m32603a();
    }

    /* JADX INFO: renamed from: a */
    public void m32605a(boolean z10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(this.f30748c);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setColor(this.f30751f);
        int i10 = this.f30747b;
        if (z10) {
            gradientDrawable.setStroke(i10, this.f30750e);
            setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_link_ugc_a));
        } else {
            gradientDrawable.setStroke(i10, this.f30749d);
            setTextColor(JarUtils.getResources().getColor(C4662R.color.nsdk_cl_text_ugc_a));
        }
        setBackgroundDrawable(gradientDrawable);
    }

    public int getType() {
        return this.f30746a;
    }

    public TagItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30746a = -1;
        this.f30747b = ScreenUtil.getInstance().dip2px(0.5f);
        this.f30748c = ScreenUtil.getInstance().dip2px(3);
        this.f30749d = C7080b.m37778a(C4662R.color.nsdk_ugc_quick_input_tag_unselected, true);
        this.f30750e = C7080b.m37778a(C4662R.color.nsdk_cl_link_ugc_a, true);
        this.f30751f = C7080b.m37778a(C4662R.color.ugc_rg_transparent, true);
        m32603a();
    }

    /* JADX INFO: renamed from: a */
    public void m32604a(String str, int i10, boolean z10) {
        setText(str);
        this.f30746a = i10;
        m32605a(z10);
    }

    public TagItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30746a = -1;
        this.f30747b = ScreenUtil.getInstance().dip2px(0.5f);
        this.f30748c = ScreenUtil.getInstance().dip2px(3);
        this.f30749d = C7080b.m37778a(C4662R.color.nsdk_ugc_quick_input_tag_unselected, true);
        this.f30750e = C7080b.m37778a(C4662R.color.nsdk_cl_link_ugc_a, true);
        this.f30751f = C7080b.m37778a(C4662R.color.ugc_rg_transparent, true);
        m32603a();
    }

    /* JADX INFO: renamed from: a */
    private void m32603a() {
        setTextSize(0, ScreenUtil.getInstance().dip2px(14));
        setGravity(17);
    }
}
