package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSettingExplainSelectItem extends ASettingAddView {

    /* JADX INFO: renamed from: g */
    private TextView f26268g;

    /* JADX INFO: renamed from: h */
    private ImageView f26269h;

    public BNSettingExplainSelectItem(Context context) {
        this(context, null);
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    /* JADX INFO: renamed from: a */
    public void mo25772a(Context context, AttributeSet attributeSet, boolean z10) {
        if (context == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutExplainSelect", "init: context == null");
                return;
            }
            return;
        }
        m25769a(context, C4662R.layout.motor_layout_setting_explain_select_item, this, true, z10);
        this.f26256e = (TextView) findViewById(C4662R.id.motor_setting_select_item_title);
        this.f26257f = (TextView) findViewById(C4662R.id.motor_setting_select_item_explain);
        this.f26268g = (TextView) findViewById(C4662R.id.motor_setting_select_item_select_tip);
        this.f26269h = (ImageView) findViewById(C4662R.id.motor_setting_select_item_image);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingExplainSelectItem);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainSelectItem_nsdk_explain_item_title)) {
            this.f26256e.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainSelectItem_nsdk_explain_item_title));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainSelectItem_nsdk_explain_item_tip)) {
            this.f26257f.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainSelectItem_nsdk_explain_item_tip));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainSelectItem_nsdk_explain_selected_tip_color)) {
            this.f26268g.setTextColor(typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNSettingExplainSelectItem_nsdk_explain_selected_tip_color, -1));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    public int getTitleId() {
        return C4662R.id.motor_setting_select_item_title;
    }

    public BNSettingExplainSelectItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNSettingExplainSelectItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* JADX INFO: renamed from: a */
    public void m25780a(CharSequence charSequence) {
        if (this.f26268g == null) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f26268g;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            this.f26268g.setText(charSequence);
        }
    }
}
