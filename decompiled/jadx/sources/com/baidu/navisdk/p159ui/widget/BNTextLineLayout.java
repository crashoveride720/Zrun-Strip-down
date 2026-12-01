package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BNTextLineLayout extends LinearLayout {
    private final LinearLayout mLinearLayout;

    public BNTextLineLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_vertical_line_layout, (ViewGroup) this, true);
        this.mLinearLayout = (LinearLayout) findViewById(C4662R.id.text_vertical_container);
    }

    public void updateLayout(Context context, List<String> list, int i10, int i11) {
        LinearLayout linearLayout = this.mLinearLayout;
        if (linearLayout == null) {
            return;
        }
        linearLayout.setOrientation(0);
        this.mLinearLayout.removeAllViews();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams.addRule(15);
        layoutParams.setMarginStart(20);
        for (int i12 = 0; i12 < list.size(); i12++) {
            TextView textView = new TextView(context);
            textView.setTextSize(13.0f);
            textView.setText(list.get(i12));
            textView.setGravity(16);
            textView.setIncludeFontPadding(false);
            if (i10 != 0) {
                textView.setTextColor(i10);
            }
            if (i12 != 0) {
                textView.setLayoutParams(layoutParams);
            }
            this.mLinearLayout.addView(textView);
            if (i12 != list.size() - 1) {
                BNTextVerticalLine bNTextVerticalLine = new BNTextVerticalLine(context);
                if (i11 != 0) {
                    bNTextVerticalLine.updateViewBackground(i11);
                }
                bNTextVerticalLine.setGravity(16);
                bNTextVerticalLine.setLayoutParams(layoutParams);
                this.mLinearLayout.addView(bNTextVerticalLine);
            }
        }
    }

    public BNTextLineLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BNTextLineLayout(Context context) {
        this(context, null);
    }

    public void updateLayout(Context context, List<String> list) {
        updateLayout(context, list, 0, 0);
    }
}
