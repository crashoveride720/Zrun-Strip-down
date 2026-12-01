package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingSwitchWidget extends RelativeLayout {
    private static final String TAG = "SettingSwitchWidget";
    private boolean isChecked;
    private boolean isDay;
    private boolean isShowJump;
    private boolean isShowSelect;
    private boolean isShowSubTitle;
    private boolean isShowSwitch;
    private boolean isShowTips;
    private boolean isShowTitle;
    private SwitchItemOnCheckedListener mCheckedListener;
    private Context mContext;
    private String subTitle;
    private TextView subTitleView;
    private ImageView switchView;
    private String tips;
    private TextView tipsView;
    private String title;
    private TextView titleView;

    public interface SwitchItemOnCheckedListener {
        boolean onChecked(int i10, boolean z10);
    }

    public SettingSwitchWidget(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.isDay = true;
        this.isChecked = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.SettingSwitchWidget);
        this.isShowTitle = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_show_title, true);
        this.isShowSubTitle = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_show_subtitle, false);
        this.isShowSwitch = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_show, false);
        this.isShowSelect = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_show_select, false);
        this.isShowJump = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_show_jump, false);
        this.isShowTips = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_show_tips, false);
        this.title = typedArrayObtainStyledAttributes.getString(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_title);
        this.subTitle = typedArrayObtainStyledAttributes.getString(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_subtitle);
        this.tips = typedArrayObtainStyledAttributes.getString(C4662R.styleable.SettingSwitchWidget_nsdk_setting_switch_tips);
        typedArrayObtainStyledAttributes.recycle();
        this.mContext = context;
        initAndLoadView(context);
    }

    private void updateSwitchState() {
        setChecked(false);
    }

    private void updateWindow() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C4662R.id.switch_container);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        boolean z10 = this.isShowSubTitle;
        Context context = this.mContext;
        if (z10) {
            layoutParams.height = dip2px(context, 70.0f);
        } else {
            layoutParams.height = dip2px(context, 40.0f);
        }
        relativeLayout.setLayoutParams(layoutParams);
    }

    public int dip2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void initAndLoadView(Context context) {
        if (context == null) {
            return;
        }
        LayoutInflater.from(context).inflate(C4662R.layout.bnav_layout_switch_item, (ViewGroup) this, true);
        this.titleView = (TextView) findViewById(C4662R.id.setting_switch_item_title);
        this.subTitleView = (TextView) findViewById(C4662R.id.setting_switch_item_subtitle);
        this.tipsView = (TextView) findViewById(C4662R.id.setting_switch_item_tips);
        this.switchView = (ImageView) findViewById(C4662R.id.setting_switch_item_image);
        if (!this.isShowSubTitle || TextUtils.isEmpty(this.subTitle)) {
            this.subTitleView.setVisibility(8);
        } else {
            this.subTitleView.setVisibility(0);
            this.subTitleView.setText(this.subTitle);
        }
        if (!this.isShowTitle || TextUtils.isEmpty(this.title)) {
            this.titleView.setVisibility(8);
        } else {
            this.titleView.setVisibility(0);
            this.titleView.setText(this.title);
        }
        if (!this.isShowTips || TextUtils.isEmpty(this.tips)) {
            this.tipsView.setVisibility(8);
        } else {
            this.tipsView.setVisibility(0);
            this.tipsView.setText(this.tips);
        }
        updateSwitchState();
        updateWindow();
    }

    public void setChecked(boolean z10) {
        this.isChecked = z10;
        ImageView imageView = this.switchView;
        if (imageView != null) {
            imageView.setSelected(z10);
            boolean z11 = this.isShowSwitch;
            if (z10) {
                if (z11) {
                    this.switchView.setImageResource(C4662R.drawable.nsdk_set_checkin_icon);
                    return;
                } else if (this.isShowSelect) {
                    this.switchView.setImageResource(C4662R.drawable.nsdk_rg_bluetooth_panel_checkbox_checked);
                    return;
                } else {
                    if (this.isShowJump) {
                        this.switchView.setImageResource(C4662R.drawable.nsdk_drawable_plate_list_right_arrow);
                        return;
                    }
                    return;
                }
            }
            if (z11) {
                this.switchView.setImageResource(C4662R.drawable.nsdk_set_checkout_icon);
            } else if (this.isShowSelect) {
                this.switchView.setImageResource(C4662R.drawable.nsdk_rg_bluetooth_panel_checkbox_unchecked);
            } else if (this.isShowJump) {
                this.switchView.setImageResource(C4662R.drawable.nsdk_drawable_plate_list_right_arrow);
            }
        }
    }

    public void setOnCheckedListener(SwitchItemOnCheckedListener switchItemOnCheckedListener) {
        this.mCheckedListener = switchItemOnCheckedListener;
        if (switchItemOnCheckedListener != null) {
            setOnClickListener(new View.OnClickListener() { // from class: com.baidu.navisdk.ui.widget.SettingSwitchWidget.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    boolean z10 = !SettingSwitchWidget.this.isChecked;
                    boolean zOnChecked = SettingSwitchWidget.this.mCheckedListener != null ? SettingSwitchWidget.this.mCheckedListener.onChecked(SettingSwitchWidget.this.getId(), z10) : false;
                    Log.d(SettingSwitchWidget.TAG, "onClick: checkedSuccess " + zOnChecked);
                    if (zOnChecked) {
                        SettingSwitchWidget.this.setChecked(z10);
                    }
                }
            });
        } else {
            setOnClickListener(null);
        }
    }

    public void setSubTitleViewVisible(int i10) {
        TextView textView = this.subTitleView;
        if (textView != null) {
            textView.setVisibility(i10);
        }
    }

    public void updateStyle(boolean z10) {
        if (this.isDay == z10) {
            return;
        }
        this.isDay = z10;
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_a, z10));
        }
        TextView textView2 = this.subTitleView;
        if (textView2 != null) {
            textView2.setTextColor(C7080b.m37778a(C4662R.color.nsdk_cl_text_f, z10));
        }
    }

    public SettingSwitchWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SettingSwitchWidget(Context context) {
        this(context, null);
    }
}
