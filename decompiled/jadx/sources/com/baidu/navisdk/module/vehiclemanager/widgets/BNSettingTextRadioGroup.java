package com.baidu.navisdk.module.vehiclemanager.widgets;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: loaded from: classes2.dex */
public class BNSettingTextRadioGroup extends RadioGroup implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a */
    private RadioButton[] f26294a;

    /* JADX INFO: renamed from: b */
    private CharSequence[] f26295b;

    /* JADX INFO: renamed from: c */
    private int[] f26296c;

    /* JADX INFO: renamed from: d */
    private InterfaceC5377a f26297d;

    /* JADX INFO: renamed from: e */
    private int f26298e;

    /* JADX INFO: renamed from: f */
    private boolean f26299f;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.vehiclemanager.widgets.BNSettingTextRadioGroup$a */
    public interface InterfaceC5377a {
        /* JADX INFO: renamed from: a */
        void m25796a(CharSequence charSequence, int i10);
    }

    public BNSettingTextRadioGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f26298e = 0;
        this.f26299f = true;
        m25794a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m25795a(CharSequence[] charSequenceArr) {
        int i10;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        this.f26294a = new RadioButton[charSequenceArr.length];
        this.f26296c = new int[charSequenceArr.length];
        Resources resources = getResources();
        ColorStateList colorStateListM37801c = this.f26299f ? C7080b.m37801c(C4662R.color.nsdk_color_more_setting_voice_selector) : JarUtils.getResources().getColorStateList(C4662R.color.nsdk_color_more_setting_voice_selector);
        int dimensionPixelSize = JarUtils.getResources().getDimensionPixelSize(C4662R.dimen.navi_dimens_13dp);
        for (int i11 = 0; i11 < charSequenceArr.length; i11++) {
            RadioButton radioButton = (RadioButton) layoutInflaterFrom.inflate(C4662R.layout.motor_layout_setting_radio_button_item, (ViewGroup) this, false);
            RadioGroup.LayoutParams layoutParams = (RadioGroup.LayoutParams) radioButton.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new RadioGroup.LayoutParams(0, resources.getDimensionPixelSize(C4662R.dimen.navi_dimens_30dp), 1.0f);
                layoutParams.gravity = 17;
            }
            int i12 = this.f26298e;
            if (i12 > 0) {
                layoutParams.leftMargin = i12;
                i10 = C4662R.drawable.nsdk_drawable_rg_more_setting_toogle_button_bg;
            } else if (i11 == 0) {
                i10 = C4662R.drawable.nsdk_drawable_rg_more_setting_toogle_button_left_bg;
            } else if (i11 == charSequenceArr.length - 1) {
                i10 = C4662R.drawable.nsdk_drawable_rg_more_setting_toogle_button_right_bg;
            } else {
                int i13 = C4662R.drawable.nsdk_drawable_rg_more_setting_toogle_button_middle_bg;
                layoutParams.rightMargin = i12;
                layoutParams.leftMargin = i12;
                i10 = i13;
            }
            if (this.f26299f) {
                radioButton.setBackgroundDrawable(C7080b.m37806f(i10));
            } else {
                radioButton.setBackgroundDrawable(JarUtils.getResources().getDrawable(i10));
            }
            radioButton.setTextSize(0, dimensionPixelSize);
            radioButton.setTextColor(colorStateListM37801c);
            this.f26296c[i11] = m25793a(getContext(), resources, i11);
            radioButton.setId(this.f26296c[i11]);
            radioButton.setText(charSequenceArr[i11]);
            addView(radioButton, i11, layoutParams);
            this.f26294a[i11] = radioButton;
        }
        setOnCheckedChangeListener(this);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i10) {
        int[] iArr;
        InterfaceC5377a interfaceC5377a;
        int[] iArr2 = this.f26296c;
        if (iArr2 == null || iArr2.length <= 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            iArr = this.f26296c;
            if (i11 >= iArr.length || iArr[i11] == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= iArr.length || (interfaceC5377a = this.f26297d) == null) {
            return;
        }
        interfaceC5377a.m25796a(this.f26295b[i11], i11);
    }

    public void setOnCheckedChangeListener(InterfaceC5377a interfaceC5377a) {
        this.f26297d = interfaceC5377a;
    }

    public BNSettingTextRadioGroup(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    private void m25794a(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return;
        }
        this.f26298e = context.getResources().getDimensionPixelSize(C4662R.dimen.motor_setting_middle_radio_margin_left_right);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.BNSettingTextRadioGroup);
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingTextRadioGroup_nsdk_radio_init_daynight)) {
            this.f26299f = typedArrayObtainStyledAttributes.getBoolean(C4662R.styleable.BNSettingTextRadioGroup_nsdk_radio_init_daynight, true);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingTextRadioGroup_nsdk_radio_content_array)) {
            CharSequence[] textArray = typedArrayObtainStyledAttributes.getTextArray(C4662R.styleable.BNSettingTextRadioGroup_nsdk_radio_content_array);
            this.f26295b = textArray;
            if (textArray != null && textArray.length > 0) {
                m25795a(textArray);
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(C4662R.styleable.BNSettingTextRadioGroup_nsdk_radio_button_margin)) {
            this.f26298e = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4662R.styleable.BNSettingTextRadioGroup_nsdk_radio_button_margin, this.f26298e);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: a */
    private int m25793a(Context context, Resources resources, int i10) {
        return resources.getIdentifier("motor_text_radio_button_" + i10, "id", context.getPackageName());
    }
}
