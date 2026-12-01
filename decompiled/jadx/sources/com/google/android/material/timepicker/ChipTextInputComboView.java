package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.C0762c1;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.C10408s;
import com.google.android.material.internal.C10412w;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes4.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: a */
    public final Chip f63852a;

    /* JADX INFO: renamed from: b */
    public final TextInputLayout f63853b;

    /* JADX INFO: renamed from: c */
    public final EditText f63854c;

    /* JADX INFO: renamed from: d */
    public TextWatcher f63855d;

    /* JADX INFO: renamed from: e */
    public TextView f63856e;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ChipTextInputComboView$b */
    public class C10523b extends C10408s {
        public C10523b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean zIsEmpty = TextUtils.isEmpty(editable);
            ChipTextInputComboView chipTextInputComboView = ChipTextInputComboView.this;
            if (zIsEmpty) {
                chipTextInputComboView.f63852a.setText(ChipTextInputComboView.this.m61503c("00"));
                return;
            }
            String strM61503c = chipTextInputComboView.m61503c(editable);
            Chip chip = ChipTextInputComboView.this.f63852a;
            if (TextUtils.isEmpty(strM61503c)) {
                strM61503c = ChipTextInputComboView.this.m61503c("00");
            }
            chip.setText(strM61503c);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(R$layout.material_time_chip, (ViewGroup) this, false);
        this.f63852a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(R$layout.material_time_input, (ViewGroup) this, false);
        this.f63853b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f63854c = editText;
        editText.setVisibility(4);
        C10523b c10523b = new C10523b();
        this.f63855d = c10523b;
        editText.addTextChangedListener(c10523b);
        m61504d();
        addView(chip);
        addView(textInputLayout);
        this.f63856e = (TextView) findViewById(R$id.material_label);
        editText.setId(C0762c1.m4012l());
        C0762c1.m3953A0(this.f63856e, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    /* JADX INFO: renamed from: c */
    public final String m61503c(CharSequence charSequence) {
        return TimeModel.m61534a(getResources(), charSequence);
    }

    /* JADX INFO: renamed from: d */
    public final void m61504d() {
        this.f63854c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f63852a.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m61504d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        this.f63852a.setChecked(z10);
        this.f63854c.setVisibility(z10 ? 0 : 4);
        this.f63852a.setVisibility(z10 ? 8 : 0);
        if (isChecked()) {
            C10412w.m60792k(this.f63854c, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f63852a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f63852a.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f63852a.toggle();
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
