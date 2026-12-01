package com.baidu.navisdk.module.plate.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.ScreenUtil;

/* JADX INFO: loaded from: classes2.dex */
public class PlateAttributionView extends LinearLayout {

    /* JADX INFO: renamed from: b */
    private static final String[] f25460b = {"京", "沪", "浙", "苏", "粤", "鲁", "晋", "冀", "豫", "川", "渝", "辽", "吉", "黑", "皖", "鄂", "湘", "赣", "闽", "陕", "甘", "宁", "蒙", "津", "贵", "云", "桂", "琼", "青", "新", "藏"};

    /* JADX INFO: renamed from: a */
    public InterfaceC5219b f25461a;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.PlateAttributionView$a */
    public class ViewOnClickListenerC5218a implements View.OnClickListener {
        public ViewOnClickListenerC5218a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CharSequence text = ((TextView) view).getText();
            InterfaceC5219b interfaceC5219b = PlateAttributionView.this.f25461a;
            if (interfaceC5219b != null) {
                interfaceC5219b.m24719a(text);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.plate.view.PlateAttributionView$b */
    public interface InterfaceC5219b {
        /* JADX INFO: renamed from: a */
        void m24719a(CharSequence charSequence);
    }

    public PlateAttributionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m24718a();
    }

    /* JADX INFO: renamed from: a */
    private TextView m24717a(Context context, int i10, int i11) {
        TextView textView = new TextView(context);
        textView.setTextSize(2, 18.0f);
        textView.setBackground(getContext().getResources().getDrawable(C4662R.drawable.bnav_bg_attribution_item));
        textView.setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2, 1.0f);
        layoutParams.setMargins(0, 0, m24715a(5), 0);
        textView.setLayoutParams(layoutParams);
        int i12 = (i10 * 9) + i11;
        String[] strArr = f25460b;
        if (i12 < strArr.length) {
            textView.setText(strArr[i12]);
            textView.setOnClickListener(new ViewOnClickListenerC5218a());
            return textView;
        }
        textView.setText("");
        textView.setVisibility(4);
        return textView;
    }

    public void setOnAttributionSelectListener(InterfaceC5219b interfaceC5219b) {
        this.f25461a = interfaceC5219b;
    }

    public PlateAttributionView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        m24718a();
    }

    /* JADX INFO: renamed from: a */
    private LinearLayout m24716a(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.setLayoutParams(layoutParams);
        layoutParams.setMargins(0, 0, 0, m24715a(7));
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private void m24718a() {
        setBackgroundColor(-1973275);
        setPadding(m24715a(7), m24715a(7), 0, 0);
        setOrientation(1);
        setClickable(true);
        int length = f25460b.length / 9;
        for (int i10 = 0; i10 < length + 1; i10++) {
            LinearLayout linearLayoutM24716a = m24716a(getContext());
            for (int i11 = 0; i11 < 9; i11++) {
                linearLayoutM24716a.addView(m24717a(getContext(), i10, i11));
            }
            addView(linearLayoutM24716a);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m24715a(int i10) {
        return ScreenUtil.getInstance().dip2px(i10);
    }
}
