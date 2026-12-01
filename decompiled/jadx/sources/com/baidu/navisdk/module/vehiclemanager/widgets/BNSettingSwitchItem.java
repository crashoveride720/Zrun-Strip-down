package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class BNSettingSwitchItem extends ASettingAddView {

    /* JADX INFO: renamed from: g */
    private ImageView f26289g;

    /* JADX INFO: renamed from: h */
    private TextView f26290h;

    /* JADX INFO: renamed from: i */
    private boolean f26291i;

    /* JADX INFO: renamed from: j */
    private InterfaceC5376b f26292j;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingSwitchItem$a */
    public class ViewOnClickListenerC5375a implements View.OnClickListener {
        public ViewOnClickListenerC5375a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z10 = !BNSettingSwitchItem.this.f26291i;
            if (BNSettingSwitchItem.this.f26292j != null ? BNSettingSwitchItem.this.f26292j.onChecked(BNSettingSwitchItem.this.getId(), z10) : false) {
                BNSettingSwitchItem.this.setChecked(z10);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingSwitchItem$b */
    public interface InterfaceC5376b {
        boolean onChecked(int i10, boolean z10);
    }

    public BNSettingSwitchItem(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f26291i = false;
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    /* JADX INFO: renamed from: a */
    public void mo25772a(Context context, AttributeSet attributeSet, boolean z10) {
        if (context == null) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("MotorSettingLayoutSettingSwitch", "init: context == null");
            }
        } else {
            m25769a(context, C4662R.layout.nsdk_layout_setting_switch_item, this, true, z10);
            this.f26256e = (TextView) findViewById(C4662R.id.setting_switch_item_title);
            this.f26289g = (ImageView) findViewById(C4662R.id.setting_switch_item_image);
            this.f26290h = (TextView) findViewById(C4662R.id.setting_switch_item_desc);
        }
    }

    public String getDescText() {
        return this.f26290h.getText().toString();
    }

    public int getDescTextColor() {
        return this.f26290h.getCurrentTextColor();
    }

    @Override // com.baidu.navisdk.module.vehiclemanager.widgets.ASettingAddView
    public int getTitleId() {
        return C4662R.id.motor_setting_switch_item_title;
    }

    public void setChecked(boolean z10) {
        if (this.f26291i == z10) {
            return;
        }
        this.f26291i = z10;
        this.f26289g.setSelected(z10);
    }

    public void setDescText(String str) {
        this.f26290h.setText(str);
    }

    public void setDescTextColor(int i10) {
        this.f26290h.setTextColor(i10);
    }

    public void setOnCheckedListener(InterfaceC5376b interfaceC5376b) {
        this.f26292j = interfaceC5376b;
        if (interfaceC5376b != null) {
            setOnClickListener(new ViewOnClickListenerC5375a());
        } else {
            setOnClickListener(null);
        }
    }

    public void setSwitchViewBackground(Drawable drawable) {
        ImageView imageView = this.f26289g;
        if (imageView == null || drawable == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
    }

    public BNSettingSwitchItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BNSettingSwitchItem(Context context) {
        this(context, null);
    }
}
