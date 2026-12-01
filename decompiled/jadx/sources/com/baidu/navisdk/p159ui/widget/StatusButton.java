package com.baidu.navisdk.p159ui.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes3.dex */
public class StatusButton extends LinearLayout {
    private onStatusButtonClickListener allListener;
    private RadioButton btn1;
    private RadioButton btn2;
    private RadioButton btn3;
    private RadioGroup btnGroup;
    private View.OnClickListener cl1;
    private View.OnClickListener cl2;
    private View.OnClickListener cl3;
    private boolean isMapMode;
    private Context mContext;
    private int setBtnFlag;

    public enum StatusButtonChild {
        LEFT,
        MID,
        RIGHT
    }

    public interface onStatusButtonClickListener {
        void onClick(StatusButton statusButton, StatusButtonChild statusButtonChild);
    }

    public StatusButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isMapMode = true;
        this.mContext = context;
        initView();
    }

    private ColorStateList createColorStateList(int i10, int i11, int i12) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[]{R.attr.state_checked}, new int[0]}, new int[]{i11, i12, i10});
    }

    private void initView() {
        boolean zIsUsingMapMode = BNSettingManager.isUsingMapMode();
        this.isMapMode = zIsUsingMapMode;
        Context context = this.mContext;
        if (zIsUsingMapMode) {
            JarUtils.inflate(context, C4662R.layout.nsdk_layout_statusbutton, this);
        } else {
            JarUtils.inflate(context, C4662R.layout.nsdk_layout_statusbutton_carmode, this);
        }
        RadioGroup radioGroup = (RadioGroup) findViewById(C4662R.id.rbtngroup);
        this.btnGroup = radioGroup;
        this.btn1 = (RadioButton) radioGroup.getChildAt(0);
        this.btn2 = (RadioButton) this.btnGroup.getChildAt(1);
        this.btn3 = (RadioButton) this.btnGroup.getChildAt(2);
        if (!C7080b.m37800b()) {
            updateDayStyle();
        }
        this.btnGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.baidu.navisdk.ui.widget.StatusButton.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup2, int i10) {
                if (i10 == StatusButton.this.btn1.getId() && StatusButton.this.setBtnFlag != 1) {
                    StatusButton.this.setBtnFlag = 1;
                } else if (i10 == StatusButton.this.btn2.getId() && StatusButton.this.setBtnFlag != 2) {
                    StatusButton.this.setBtnFlag = 2;
                } else if (i10 != StatusButton.this.btn3.getId() || StatusButton.this.setBtnFlag == 3) {
                    return;
                } else {
                    StatusButton.this.setBtnFlag = 3;
                }
                onStatusButtonClickListener onstatusbuttonclicklistener = StatusButton.this.allListener;
                StatusButton statusButton = StatusButton.this;
                if (onstatusbuttonclicklistener != null) {
                    int i11 = statusButton.setBtnFlag;
                    if (i11 == 1) {
                        StatusButton.this.allListener.onClick(StatusButton.this, StatusButtonChild.LEFT);
                        return;
                    } else if (i11 == 2) {
                        StatusButton.this.allListener.onClick(StatusButton.this, StatusButtonChild.MID);
                        return;
                    } else {
                        if (i11 != 3) {
                            return;
                        }
                        StatusButton.this.allListener.onClick(StatusButton.this, StatusButtonChild.RIGHT);
                        return;
                    }
                }
                int i12 = statusButton.setBtnFlag;
                if (i12 == 1) {
                    if (StatusButton.this.cl1 != null) {
                        StatusButton.this.cl1.onClick(StatusButton.this.btn1);
                    }
                } else if (i12 == 2) {
                    if (StatusButton.this.cl2 != null) {
                        StatusButton.this.cl2.onClick(StatusButton.this.btn2);
                    }
                } else if (i12 == 3 && StatusButton.this.cl3 != null) {
                    StatusButton.this.cl3.onClick(StatusButton.this.btn3);
                }
            }
        });
    }

    public StatusButton setAllBtnClickListener(onStatusButtonClickListener onstatusbuttonclicklistener) {
        this.allListener = onstatusbuttonclicklistener;
        return this;
    }

    public StatusButton setAllButtonText(String str, String str2) {
        this.btn1.setText(str);
        this.btn2.setVisibility(8);
        this.btn3.setText(str2);
        return this;
    }

    public StatusButton setLeftBtnChecked() {
        this.btn1.setChecked(true);
        this.setBtnFlag = 1;
        return this;
    }

    public StatusButton setLeftBtnClickListener(View.OnClickListener onClickListener) {
        this.cl1 = onClickListener;
        return this;
    }

    public StatusButton setLeftButtonText(String str) {
        this.btn1.setText(str);
        return this;
    }

    public StatusButton setMidBtnChecked() {
        this.btn2.setChecked(true);
        this.setBtnFlag = 2;
        return this;
    }

    public StatusButton setMidBtnClickListener(View.OnClickListener onClickListener) {
        this.cl2 = onClickListener;
        return this;
    }

    public StatusButton setMidBtnGone(boolean z10) {
        this.btn2.setVisibility(8);
        return this;
    }

    public StatusButton setMidButtonText(String str) {
        this.btn2.setText(str);
        return this;
    }

    public StatusButton setRightBtnChecked() {
        this.btn3.setChecked(true);
        this.setBtnFlag = 3;
        return this;
    }

    public StatusButton setRightBtnClickListener(View.OnClickListener onClickListener) {
        this.cl3 = onClickListener;
        return this;
    }

    public StatusButton setRightButtonText(String str) {
        this.btn3.setText(str);
        return this;
    }

    public void updateDayStyle() {
        if (this.isMapMode) {
            this.btn1.setTextColor(createColorStateList(C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_default), C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_pressed), C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_pressed)));
            this.btn2.setTextColor(createColorStateList(C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_default), C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_pressed), C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_pressed)));
            this.btn3.setTextColor(createColorStateList(C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_default), C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_pressed), C7080b.m37796b(C4662R.color.nsdk_statusbutton_tc_pressed)));
            this.btn1.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_drawable_statusbutton_left_button));
            this.btn2.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_drawable_statusbutton_mid_button));
            this.btn3.setBackground(C7080b.m37806f(C4662R.drawable.nsdk_drawable_statusbutton_right_button));
        }
    }

    public StatusButton setLeftButtonText(int i10) {
        this.btn1.setText(i10);
        return this;
    }

    public StatusButton setMidButtonText(int i10) {
        this.btn2.setText(i10);
        return this;
    }

    public StatusButton setRightButtonText(int i10) {
        this.btn3.setText(i10);
        return this;
    }

    public StatusButton(Context context) {
        super(context);
        this.isMapMode = true;
        this.mContext = context;
        initView();
    }

    public StatusButton setAllButtonText(int i10, int i11, int i12) {
        this.btn1.setText(i10);
        this.btn2.setText(i11);
        this.btn3.setText(i12);
        return this;
    }

    public StatusButton setAllButtonText(String str, String str2, String str3) {
        this.btn1.setText(str);
        this.btn2.setText(str2);
        this.btn3.setText(str3);
        return this;
    }

    public StatusButton setAllButtonText(int i10, int i11) {
        this.btn1.setText(i10);
        this.btn2.setVisibility(8);
        this.btn3.setText(i11);
        return this;
    }
}
