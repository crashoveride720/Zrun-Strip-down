package com.baidu.navisdk.ugc.eventdetails.view;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class BNRCEventDetailLabelsView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    private int f30208a;

    /* JADX INFO: renamed from: b */
    private int f30209b;

    /* JADX INFO: renamed from: c */
    private int f30210c;

    /* JADX INFO: renamed from: d */
    private int f30211d;

    /* JADX INFO: renamed from: e */
    private int f30212e;

    public BNRCEventDetailLabelsView(Context context) {
        super(context);
        m32013a();
    }

    /* JADX INFO: renamed from: a */
    private boolean m32014a(String str, int i10, boolean z10) {
        TextView textView = (TextView) JarUtils.inflate(getContext(), C4662R.layout.nsdk_layout_ugc_detail_outline_label, null);
        if (z10) {
            this.f30211d = 0;
        }
        if (textView == null) {
            return false;
        }
        textView.setText(str);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) textView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-2, this.f30208a);
        }
        layoutParams.topMargin = i10 * (this.f30210c + this.f30208a);
        layoutParams.leftMargin = this.f30211d + (z10 ? 0 : this.f30209b);
        addView(textView, layoutParams);
        this.f30211d = layoutParams.leftMargin + m32012a(textView, str);
        return true;
    }

    public BNRCEventDetailLabelsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m32013a();
    }

    public BNRCEventDetailLabelsView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m32013a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m32015a(String[] strArr) {
        if (strArr != null && strArr.length != 0) {
            removeAllViews();
            setVisibility(0);
            int i10 = 0;
            while (true) {
                if (i10 >= strArr.length) {
                    return true;
                }
                boolean z10 = i10 == 0;
                if (!TextUtils.isEmpty(strArr[i10])) {
                    m32014a(strArr[i10], 0, z10);
                }
                i10++;
            }
        } else {
            setVisibility(8);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32013a() {
        Resources resources = JarUtils.getResources();
        this.f30208a = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_20dp);
        this.f30209b = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp);
        this.f30210c = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
        this.f30212e = resources.getDimensionPixelSize(C4662R.dimen.nsdk_ugc_details_label_padding) * 2;
        this.f30211d = 0;
    }

    /* JADX INFO: renamed from: a */
    private int m32012a(TextView textView, String str) {
        int measuredWidth = textView.getMeasuredWidth();
        return measuredWidth <= 0 ? Math.round(textView.getPaint().measureText(str)) + this.f30212e : measuredWidth;
    }
}
