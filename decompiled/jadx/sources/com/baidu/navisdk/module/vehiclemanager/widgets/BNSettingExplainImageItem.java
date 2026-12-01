package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.imageloader.ImageLoader;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BNSettingExplainImageItem extends ASettingAddView {

    /* JADX INFO: renamed from: g */
    private ImageView f26265g;

    /* JADX INFO: renamed from: h */
    private ImageView f26266h;

    /* JADX INFO: renamed from: i */
    private TextView f26267i;

    public BNSettingExplainImageItem(Context context) {
        this(context, null);
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    /* JADX INFO: renamed from: a */
    public void mo25772a(Context context, AttributeSet attributeSet, boolean z10) {
        ConstraintLayout.C0718b c0718b;
        int resourceId;
        if (context == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutExplainImage", "init: context == null");
                return;
            }
            return;
        }
        m25769a(context, C4662R.layout.motor_layout_setting_explain_image_item, this, true, z10);
        this.f26256e = (TextView) findViewById(C4662R.id.motor_setting_select_item_title);
        this.f26267i = (TextView) findViewById(C4662R.id.motor_setting_select_item_title2);
        this.f26257f = (TextView) findViewById(C4662R.id.motor_setting_select_item_explain);
        this.f26265g = (ImageView) findViewById(C4662R.id.motor_setting_select_item_image);
        this.f26266h = (ImageView) findViewById(C4662R.id.motor_setting_select_item_tip_img);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingExplainImageItem);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_title)) {
            this.f26256e.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_title));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_tip)) {
            this.f26257f.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_tip));
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_img_width) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_img_width, -2) : -2;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_img_height) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_img_height, -2) : -2;
        if ((dimensionPixelSize != -2 || dimensionPixelSize2 != -2) && (c0718b = (ConstraintLayout.C0718b) this.f26266h.getLayoutParams()) != null) {
            ((ViewGroup.MarginLayoutParams) c0718b).width = dimensionPixelSize;
            ((ViewGroup.MarginLayoutParams) c0718b).height = dimensionPixelSize2;
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_src) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_item_src, 0)) > 0) {
            this.f26266h.setImageResource(resourceId);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_title2_color)) {
            this.f26267i.setTextColor(typedArrayObtainStyledAttributes.getColor(C4662R.styleable.BNSettingExplainImageItem_nsdk_explain_title2_color, -1));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    public int getTitleId() {
        return C4662R.id.motor_setting_select_item_title2;
    }

    public void setTipImage(String str) {
        if (this.f26266h == null || TextUtils.isEmpty(str)) {
            return;
        }
        ImageLoader.with(getContext()).load(str).into(this.f26266h);
    }

    public void setTipImageVisibility(int i10) {
        ImageView imageView = this.f26266h;
        if (imageView != null) {
            imageView.setVisibility(i10);
        }
    }

    public void setTitle2(CharSequence charSequence) {
        if (this.f26267i == null) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f26267i;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(charSequence);
            this.f26267i.setVisibility(0);
        }
    }

    public void setTitle2Color(int i10) {
        TextView textView = this.f26267i;
        if (textView == null) {
            return;
        }
        textView.setTextColor(i10);
    }

    public BNSettingExplainImageItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNSettingExplainImageItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    public void setTipImage(int i10) {
        ImageView imageView = this.f26266h;
        if (imageView != null) {
            imageView.setImageResource(i10);
        }
    }
}
