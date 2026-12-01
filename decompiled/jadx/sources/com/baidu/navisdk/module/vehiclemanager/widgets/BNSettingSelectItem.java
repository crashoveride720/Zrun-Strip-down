package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSettingSelectItem extends ASettingAddView {

    /* JADX INFO: renamed from: g */
    private TextView f26288g;

    public BNSettingSelectItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    /* JADX INFO: renamed from: a */
    public void mo25772a(Context context, AttributeSet attributeSet, boolean z10) {
        int color;
        if (context == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutExplainSelect", "init: context == null");
                return;
            }
            return;
        }
        m25769a(context, C4662R.layout.motor_layout_setting_select_item, this, true, z10);
        this.f26256e = (TextView) findViewById(C4662R.id.motor_setting_select_item_title);
        this.f26288g = (TextView) findViewById(C4662R.id.motor_setting_select_item_selected_tip);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingSelectItem);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingSelectItem_nsdk_explain_item_title)) {
            this.f26256e.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingSelectItem_nsdk_explain_item_title));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingSelectItem_nsdk_explain_item_tip)) {
            this.f26288g.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingSelectItem_nsdk_explain_item_tip));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingSelectItem_nsdk_explain_selected_tip_color) && (color = typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNSettingSelectItem_nsdk_explain_selected_tip_color, -1)) > 0) {
            this.f26288g.setTextColor(color);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    public int getTitleId() {
        return C4662R.id.motor_setting_select_item_title;
    }

    public BNSettingSelectItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
