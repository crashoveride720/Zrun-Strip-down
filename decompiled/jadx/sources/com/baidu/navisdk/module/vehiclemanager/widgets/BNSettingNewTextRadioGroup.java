package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class BNSettingNewTextRadioGroup extends RadioGroup implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    private RadioButton[] f26280a;

    /* JADX INFO: renamed from: b */
    private CharSequence[] f26281b;

    /* JADX INFO: renamed from: c */
    private int[] f26282c;

    /* JADX INFO: renamed from: d */
    private int f26283d;

    /* JADX INFO: renamed from: e */
    private boolean f26284e;

    /* JADX INFO: renamed from: f */
    private InterfaceC5374a f26285f;

    /* JADX INFO: renamed from: g */
    private int f26286g;

    /* JADX INFO: renamed from: h */
    private View[] f26287h;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingNewTextRadioGroup$a */
    public interface InterfaceC5374a {
        /* JADX INFO: renamed from: a */
        void mo23981a(RadioGroup radioGroup, int i10, CharSequence charSequence, int i11);
    }

    public BNSettingNewTextRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26283d = 0;
        this.f26284e = true;
        this.f26286g = -1;
        m25785a(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    private void m25786d(int i10) {
        if (this.f26287h == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            View[] viewArr = this.f26287h;
            if (i11 >= viewArr.length) {
                return;
            }
            if (i11 == i10 || i11 == i10 - 1) {
                viewArr[i11].setVisibility(4);
            } else {
                viewArr[i11].setVisibility(0);
            }
            i11++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25788a(CharSequence[] charSequenceArr) {
        removeAllViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.f26280a = new RadioButton[charSequenceArr.length];
        this.f26282c = new int[charSequenceArr.length];
        Resources resources = getResources();
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_15dp);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_10dp);
        Context context = getContext();
        if (charSequenceArr.length > 1) {
            this.f26287h = new View[charSequenceArr.length - 1];
        }
        for (int i10 = 0; i10 < charSequenceArr.length; i10++) {
            RadioButton radioButton = this.f26284e ? (RadioButton) C7080b.m37783a(context, C4662R.layout.bnav_layout_setting_radio_button_item, this, false) : (RadioButton) layoutInflaterFrom.inflate(C4662R.layout.bnav_layout_setting_radio_button_item, (ViewGroup) this, false);
            RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) radioButton.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new RadioGroup.LayoutParams(0, -1, 1.0f);
                layoutParams.gravity = 17;
            }
            radioButton.setTextSize(0, dimensionPixelSize);
            this.f26282c[i10] = m25784a(getContext(), resources, i10);
            radioButton.setId(this.f26282c[i10]);
            radioButton.setText(charSequenceArr[i10]);
            addView(radioButton, layoutParams);
            this.f26280a[i10] = radioButton;
            radioButton.setClickable(true);
            if (i10 != charSequenceArr.length - 1) {
                View view = new View(getContext());
                RadioGroup.LayoutParams layoutParams2 = new RadioGroup.LayoutParams(1, -1);
                layoutParams2.bottomMargin = dimensionPixelSize2;
                layoutParams2.topMargin = dimensionPixelSize2;
                if (this.f26284e) {
                    C7080b.m37787a(view, C4662R.color.nsdk_rg_radio_btn_line);
                } else {
                    view.setBackgroundColor(JarUtils.getResources().getColor(C4662R.color.nsdk_rg_radio_btn_line));
                }
                addView(view, layoutParams2);
                this.f26287h[i10] = view;
            }
        }
        setOnCheckedChangeListener(this);
    }

    /* JADX INFO: renamed from: b */
    public void m25789b(int i10) {
        RadioButton[] radioButtonArr = this.f26280a;
        if (radioButtonArr == null || i10 < 0 || i10 >= radioButtonArr.length) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNSettingNewTextRadioGr", "updateChecked failed, position:" + i10);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSettingNewTextRadioGr", "updateChecked position: " + i10 + ", mCheckedPosition:" + this.f26286g);
        }
        if (i10 != this.f26286g) {
            this.f26286g = i10;
            this.f26280a[i10].setChecked(true);
            m25786d(i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m25790c(int i10) {
        RadioButton[] radioButtonArr = this.f26280a;
        if (radioButtonArr == null || i10 < 0 || i10 >= radioButtonArr.length) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("BNSettingNewTextRadioGr", "updateCheckedToListener failed, position:" + i10);
                return;
            }
            return;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("BNSettingNewTextRadioGr", "updateCheckedToListener position: " + i10 + ", mCheckedPosition:" + this.f26286g);
        }
        if (i10 != this.f26286g) {
            this.f26280a[i10].setChecked(true);
            m25786d(i10);
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i10) {
        int[] iArr;
        int[] iArr2 = this.f26282c;
        if (iArr2 == null || iArr2.length <= 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            iArr = this.f26282c;
            if (i11 >= iArr.length || iArr[i11] == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (this.f26286g == i11) {
            EnumC7268i enumC7268i = EnumC7268i.COMMON;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("BNSettingNewTextRadioGr", "onCheckedChanged mCheckedPosition: " + this.f26286g + ", index:" + i11);
                return;
            }
            return;
        }
        if (i11 < iArr.length) {
            this.f26286g = i11;
            m25786d(i11);
            InterfaceC5374a interfaceC5374a = this.f26285f;
            if (interfaceC5374a != null) {
                interfaceC5374a.mo23981a(radioGroup, i10, this.f26281b[i11], i11);
            }
        }
    }

    public void setChildRadioContents(CharSequence[] charSequenceArr) {
        this.f26281b = charSequenceArr;
        removeAllViews();
        if (charSequenceArr != null && charSequenceArr.length > 0) {
            m25788a(charSequenceArr);
        }
        invalidate();
    }

    public void setContentArr(CharSequence[] charSequenceArr) {
        this.f26281b = charSequenceArr;
        if (charSequenceArr == null || charSequenceArr.length <= 0) {
            return;
        }
        removeAllViews();
        m25788a(this.f26281b);
    }

    public void setOnRadioCheckedChangeListener(InterfaceC5374a interfaceC5374a) {
        this.f26285f = interfaceC5374a;
    }

    public BNSettingNewTextRadioGroup(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m25785a(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return;
        }
        this.f26283d = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingNewTextRadioGroup);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingNewTextRadioGroup_nsdk_radio_init_daynight)) {
            this.f26284e = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNSettingNewTextRadioGroup_nsdk_radio_init_daynight, true);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingNewTextRadioGroup_nsdk_radio_button_margin)) {
            this.f26283d = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNSettingNewTextRadioGroup_nsdk_radio_button_margin, this.f26283d);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingNewTextRadioGroup_nsdk_radio_content_array)) {
            CharSequence[] charSequenceArr = this.f26281b;
            if (charSequenceArr == null || charSequenceArr.length == 0) {
                this.f26281b = typedArrayObtainStyledAttributes.getTextArray(C4662R.styleable.BNSettingNewTextRadioGroup_nsdk_radio_content_array);
            }
            CharSequence[] charSequenceArr2 = this.f26281b;
            if (charSequenceArr2 != null && charSequenceArr2.length > 0) {
                m25788a(charSequenceArr2);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    public RadioButton m25787a(int i10) {
        RadioButton[] radioButtonArr = this.f26280a;
        if (radioButtonArr == null || radioButtonArr.length <= i10) {
            return null;
        }
        return radioButtonArr[i10];
    }

    /* JADX INFO: renamed from: a */
    private int m25784a(Context context, Resources resources, int i10) {
        return resources.getIdentifier("motor_text_radio_button_" + i10, "id", context.getPackageName());
    }
}
