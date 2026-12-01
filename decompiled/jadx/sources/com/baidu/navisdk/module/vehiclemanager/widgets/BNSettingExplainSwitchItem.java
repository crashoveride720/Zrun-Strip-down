package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSettingExplainSwitchItem extends ASettingAddView {

    /* JADX INFO: renamed from: g */
    private ImageView f26270g;

    /* JADX INFO: renamed from: h */
    private boolean f26271h;

    /* JADX INFO: renamed from: i */
    private InterfaceC5373c f26272i;

    /* JADX INFO: renamed from: j */
    private ImageView f26273j;

    /* JADX INFO: renamed from: k */
    private ImageView f26274k;

    /* JADX INFO: renamed from: l */
    private TextView f26275l;

    /* JADX INFO: renamed from: m */
    private View.OnClickListener f26276m;

    /* JADX INFO: renamed from: n */
    private int f26277n;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem$a */
    public class ViewOnClickListenerC5371a implements View.OnClickListener {
        public ViewOnClickListenerC5371a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (BNSettingExplainSwitchItem.this.f26276m != null) {
                BNSettingExplainSwitchItem.this.f26276m.onClick(view);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem$b */
    public class ViewOnClickListenerC5372b implements View.OnClickListener {
        public ViewOnClickListenerC5372b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10 = !BNSettingExplainSwitchItem.this.f26271h;
            if (BNSettingExplainSwitchItem.this.f26272i != null ? BNSettingExplainSwitchItem.this.f26272i.onChecked(BNSettingExplainSwitchItem.this.getId(), z10) : false) {
                BNSettingExplainSwitchItem.this.setChecked(z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingExplainSwitchItem$c */
    public interface InterfaceC5373c {
        boolean onChecked(int i10, boolean z10);
    }

    public BNSettingExplainSwitchItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f26271h = false;
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    /* JADX INFO: renamed from: a */
    public void mo25772a(Context context, AttributeSet attributeSet, boolean z10) {
        if (context == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutExplainSwitch", "init: context == null");
                return;
            }
            return;
        }
        m25769a(context, C4662R.layout.motor_layout_setting_explain_switch_item, this, true, z10);
        this.f26256e = (TextView) findViewById(C4662R.id.motor_setting_switch_item_title);
        this.f26257f = (TextView) findViewById(C4662R.id.motor_setting_switch_item_explain);
        this.f26270g = (ImageView) findViewById(C4662R.id.motor_setting_switch_item_image);
        this.f26273j = (ImageView) findViewById(C4662R.id.bn_setting_switch_item_expplain_img);
        this.f26275l = (TextView) findViewById(C4662R.id.bn_setting_switch_item_func_explain);
        this.f26274k = (ImageView) findViewById(C4662R.id.bn_setting_switch_red_point);
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingExplainSwitchItem);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_title)) {
            this.f26256e.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_title));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_tip)) {
            this.f26257f.setText(typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_tip));
        }
        if (this.f26273j != null && typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_img)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_img, 0);
            this.f26277n = resourceId;
            if (resourceId != 0) {
                this.f26273j.setVisibility(0);
                C7080b.m37789a(this.f26273j, this.f26277n);
            }
        }
        if (this.f26275l != null && typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_func_text)) {
            String string = typedArrayObtainStyledAttributes.getString(C4662R.styleable.BNSettingExplainSwitchItem_nsdk_explain_item_func_text);
            if (!TextUtils.isEmpty(string)) {
                this.f26275l.setVisibility(0);
                this.f26275l.setText(string);
                this.f26275l.setOnClickListener(new ViewOnClickListenerC5371a());
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    public int getTitleId() {
        return C4662R.id.motor_setting_switch_item_title;
    }

    public void setChecked(boolean z10) {
        if (this.f26271h == z10) {
            return;
        }
        this.f26271h = z10;
        this.f26270g.setSelected(z10);
    }

    public void setFuncExplainClickListener(View.OnClickListener onClickListener) {
        this.f26276m = onClickListener;
    }

    public void setFuncExplainViewVisibility(int i10) {
        TextView textView = this.f26275l;
        if (textView != null) {
            textView.setVisibility(i10);
        }
        ImageView imageView = this.f26274k;
        if (imageView != null) {
            imageView.setVisibility(i10);
        }
    }

    public void setFuncExplainVisibleState(boolean z10) {
        TextView textView = this.f26275l;
        if (textView != null) {
            textView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setOnCheckedListener(InterfaceC5373c interfaceC5373c) {
        this.f26272i = interfaceC5373c;
        if (interfaceC5373c != null) {
            setOnClickListener(new ViewOnClickListenerC5372b());
        } else {
            setOnClickListener(null);
        }
    }

    public void setRedPointVisibleState(boolean z10) {
        ImageView imageView = this.f26274k;
        if (imageView != null) {
            imageView.setVisibility(z10 ? 0 : 8);
        }
    }

    public void setSubText(String str) {
        TextView textView = this.f26257f;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public BNSettingExplainSwitchItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNSettingExplainSwitchItem(Context context) {
        this(context, null);
    }
}
