package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BNPowerPlateTextView extends FrameLayout {
    private TextView mPlateNumberText;
    private TextView mProvinceText;

    public BNPowerPlateTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View viewInflate = LayoutInflater.from(context).inflate(C4662R.layout.nsdk_layout_plate_text_view, this);
        this.mProvinceText = (TextView) viewInflate.findViewById(C4662R.id.tv_plate_province);
        this.mPlateNumberText = (TextView) viewInflate.findViewById(C4662R.id.tv_plate_number);
    }

    public String getText() {
        return this.mProvinceText.getText().toString() + this.mPlateNumberText.getText().toString();
    }

    public void setText(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        TextView textView = this.mProvinceText;
        if (zIsEmpty) {
            textView.setVisibility(8);
            this.mPlateNumberText.setText("车牌号待补充");
            this.mPlateNumberText.setPadding(0, 0, 0, 0);
            this.mPlateNumberText.setBackground(null);
            return;
        }
        textView.setVisibility(0);
        this.mProvinceText.setText(str.substring(0, 1));
        this.mPlateNumberText.setText(str.substring(1));
        this.mPlateNumberText.setPadding(JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp), 0, JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_5dp), 0);
        this.mPlateNumberText.setBackground(JarUtils.getResources().getDrawable(C4662R.drawable.bnav_drawable_plate_number_bg));
    }

    public BNPowerPlateTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public BNPowerPlateTextView(Context context) {
        this(context, null);
    }
}
