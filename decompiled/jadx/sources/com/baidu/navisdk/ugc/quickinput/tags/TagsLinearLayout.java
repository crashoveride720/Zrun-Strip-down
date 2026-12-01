package com.baidu.navisdk.ugc.quickinput.tags;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TagsLinearLayout extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private TagItemView[] f30752a;

    /* JADX INFO: renamed from: b */
    private int f30753b;

    /* JADX INFO: renamed from: c */
    private int f30754c;

    /* JADX INFO: renamed from: d */
    private int f30755d;

    /* JADX INFO: renamed from: e */
    private int f30756e;

    /* JADX INFO: renamed from: f */
    private int f30757f;

    /* JADX INFO: renamed from: g */
    private int f30758g;

    /* JADX INFO: renamed from: h */
    private InterfaceC6542a f30759h;

    public TagsLinearLayout(Context context) {
        super(context);
        this.f30758g = -1;
        m32607a();
    }

    /* JADX INFO: renamed from: a */
    private void m32608a(int i10, int i11) {
        this.f30755d = ScreenUtil.getInstance().dip2px(8);
        if (i11 == 1) {
            this.f30754c = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_26dp);
            this.f30756e = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_15dp);
            this.f30753b = ((ScreenUtil.getInstance().getWidthPixels() - (this.f30756e * 2)) - (this.f30755d * (i10 - 1))) / i10;
        } else {
            this.f30754c = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_26dp);
            this.f30756e = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_22dp);
            this.f30753b = ((ScreenUtil.getInstance().getHeightPixels() - (this.f30756e * 2)) - (this.f30755d * (i10 - 1))) / i10;
        }
        setPadding(this.f30756e, getPaddingTop(), this.f30756e, getPaddingBottom());
        setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof TagItemView) {
            int iIntValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
            if (iIntValue == -1) {
                return;
            }
            int i10 = this.f30758g;
            if (iIntValue == i10) {
                this.f30752a[iIntValue].m32605a(false);
                this.f30758g = -1;
                InterfaceC6542a interfaceC6542a = this.f30759h;
                if (interfaceC6542a != null) {
                    interfaceC6542a.mo32132a(-1, null, this.f30757f);
                    return;
                }
                return;
            }
            if (i10 != -1) {
                this.f30752a[i10].m32605a(false);
                InterfaceC6542a interfaceC6542a2 = this.f30759h;
                if (interfaceC6542a2 != null) {
                    interfaceC6542a2.mo32132a(-1, null, this.f30757f);
                }
            }
            this.f30752a[iIntValue].m32605a(true);
            this.f30758g = iIntValue;
            InterfaceC6542a interfaceC6542a3 = this.f30759h;
            if (interfaceC6542a3 != null) {
                interfaceC6542a3.mo32132a(this.f30752a[iIntValue].getType(), this.f30752a[iIntValue].getText().toString(), this.f30757f);
            }
        }
    }

    public void setOnTagItemClickListener(InterfaceC6542a interfaceC6542a) {
        this.f30759h = interfaceC6542a;
    }

    public TagsLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30758g = -1;
        m32607a();
    }

    public TagsLinearLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30758g = -1;
        m32607a();
    }

    /* JADX INFO: renamed from: a */
    public void m32609a(C6543b[] c6543bArr, int i10, int i11, int i12) {
        boolean z10;
        removeAllViews();
        if (c6543bArr != null && c6543bArr.length > 0) {
            this.f30758g = -1;
            this.f30757f = i11;
            int iMin = Math.min(4, c6543bArr.length);
            m32608a(iMin, i10);
            this.f30752a = new TagItemView[iMin];
            for (int i13 = 0; i13 < iMin; i13++) {
                C6543b c6543b = c6543bArr[i13];
                if (c6543b != null) {
                    int i14 = c6543b.f30761b;
                    if (i14 == i12) {
                        this.f30758g = i13;
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.f30752a[i13] = m32606a(c6543b.f30760a, i14, i13, z10);
                }
            }
            return;
        }
        setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    private void m32607a() {
        setOrientation(0);
        setGravity(16);
        setBackgroundResource(R.color.white);
    }

    /* JADX INFO: renamed from: a */
    private TagItemView m32606a(String str, int i10, int i11, boolean z10) {
        TagItemView tagItemView = new TagItemView(getContext());
        tagItemView.setTag(Integer.valueOf(i11));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f30753b, this.f30754c);
        if (i11 == 0) {
            layoutParams.leftMargin = 0;
        } else {
            layoutParams.leftMargin = this.f30755d;
        }
        addView(tagItemView, layoutParams);
        tagItemView.m32604a(str, i10, z10);
        tagItemView.setOnClickListener(this);
        return tagItemView;
    }
}
