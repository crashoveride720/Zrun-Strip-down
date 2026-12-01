package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSettingExplainCheckItem extends ASettingAddView {

    /* JADX INFO: renamed from: g */
    private CheckBox f26264g;

    public BNSettingExplainCheckItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    /* JADX INFO: renamed from: a */
    public void mo25772a(Context context, AttributeSet attributeSet, boolean z10) {
        if (context == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutExplainCheck", "init: context == null");
                return;
            }
            return;
        }
        m25769a(context, C4662R.layout.motor_layout_setting_explain_check_item, this, true, z10);
        this.f26256e = (TextView) findViewById(C4662R.id.motor_setting_check_item_title);
        this.f26257f = (TextView) findViewById(C4662R.id.motor_setting_check_item_explain);
        this.f26264g = (CheckBox) findViewById(C4662R.id.motor_setting_check_item_checkbox);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingExplainCheckItem);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainCheckItem_nsdk_explain_item_title)) {
            this.f26256e.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainCheckItem_nsdk_explain_item_title));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainCheckItem_nsdk_explain_item_tip)) {
            this.f26257f.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainCheckItem_nsdk_explain_item_tip));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    public int getTitleId() {
        return C4662R.id.motor_setting_check_item_title;
    }

    public void setCheckBox(boolean z10) {
        CheckBox checkBox = this.f26264g;
        if (checkBox != null) {
            checkBox.setChecked(z10);
        }
    }

    public BNSettingExplainCheckItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
