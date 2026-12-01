package com.baidu.navisdk.p159ui.widget;

import android.app.Activity;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.p159ui.util.C7080b;
import com.baidu.navisdk.util.jar.JarUtils;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class BNMessageDialog extends BNBaseDialog {
    private EditText mEditText;
    private View.OnFocusChangeListener mOnFocusChangeListener;
    private TextView mTextView;

    public BNMessageDialog(Activity activity) {
        super(activity);
        this.mOnFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.baidu.navisdk.ui.widget.BNMessageDialog.1
            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view, boolean z10) {
                if (z10) {
                    return;
                }
                ((InputMethodManager) C4665a.m20958c().m20959a().getSystemService("input_method")).hideSoftInputFromWindow(((EditText) view).getWindowToken(), 0);
            }
        };
        View viewInflate = JarUtils.inflate(activity, C4662R.layout.nsdk_layout_message_dialog, null);
        if (viewInflate != null) {
            this.mTextView = (TextView) viewInflate.findViewById(C4662R.id.text_view);
            EditText editText = (EditText) viewInflate.findViewById(C4662R.id.edit_text);
            this.mEditText = editText;
            editText.setOnFocusChangeListener(this.mOnFocusChangeListener);
            setContent(viewInflate);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String strFilter(String str, String str2) {
        return Pattern.compile(str2).matcher(str).replaceAll("").trim();
    }

    public String getEditTextMessage() {
        return this.mEditText.getText().toString();
    }

    public TextView getMessageView() {
        return this.mTextView;
    }

    public void setEditTextFocus(boolean z10) {
        this.mEditText.setFocusable(z10);
    }

    public BNMessageDialog setEditTextMessage(String str) {
        this.mTextView.setVisibility(8);
        this.mEditText.setVisibility(0);
        this.mEditText.setText(str, TextView.BufferType.SPANNABLE);
        return this;
    }

    public BNMessageDialog setEditTextMessageHeight(int i10) {
        ViewGroup.LayoutParams layoutParams = this.mEditText.getLayoutParams();
        layoutParams.height = i10;
        this.mEditText.setLayoutParams(layoutParams);
        return this;
    }

    public BNMessageDialog setEditTextMessageWidth(int i10) {
        ViewGroup.LayoutParams layoutParams = this.mEditText.getLayoutParams();
        layoutParams.width = i10;
        this.mEditText.setLayoutParams(layoutParams);
        return this;
    }

    public BNMessageDialog setFilter(InputFilter[] inputFilterArr) {
        this.mEditText.setFilters(inputFilterArr);
        return this;
    }

    public BNMessageDialog setLastSelection() {
        this.mEditText.setSelection(getEditTextMessage().length());
        return this;
    }

    public BNMessageDialog setMessage(String str) {
        TextView textView = this.mTextView;
        if (textView != null) {
            textView.setVisibility(0);
            this.mTextView.setText(str, TextView.BufferType.SPANNABLE);
        }
        EditText editText = this.mEditText;
        if (editText != null) {
            editText.setVisibility(8);
        }
        return this;
    }

    public BNMessageDialog setMessageGravity(int i10) {
        this.mTextView.setGravity(i10);
        return this;
    }

    public BNMessageDialog setMessageHeight(int i10) {
        ViewGroup.LayoutParams layoutParams = this.mTextView.getLayoutParams();
        layoutParams.height = i10;
        this.mTextView.setLayoutParams(layoutParams);
        return this;
    }

    public BNMessageDialog setMessageWidth(int i10) {
        ViewGroup.LayoutParams layoutParams = this.mTextView.getLayoutParams();
        layoutParams.width = i10;
        this.mTextView.setLayoutParams(layoutParams);
        return this;
    }

    public BNMessageDialog setStringFilter(final String str) {
        this.mEditText.addTextChangedListener(new TextWatcher() { // from class: com.baidu.navisdk.ui.widget.BNMessageDialog.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
                String string = BNMessageDialog.this.mEditText.getText().toString();
                String strStrFilter = BNMessageDialog.this.strFilter(string, str);
                if (string.equals(strStrFilter)) {
                    return;
                }
                BNMessageDialog.this.mEditText.setText(strStrFilter);
                BNMessageDialog.this.mEditText.setSelection(strStrFilter.length());
            }
        });
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog, com.baidu.navisdk.carlife.common.DialogC4521a, android.app.Dialog
    public void show() {
        if (this.isSupportDayNight) {
            this.mTextView.setTextColor(C7080b.m37796b(C4662R.color.nsdk_common_color_dialog_content_text));
            this.mEditText.setTextColor(C7080b.m37796b(C4662R.color.nsdk_common_color_dialog_content_text));
        }
        super.show();
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog enableBackKey(boolean z10) {
        super.enableBackKey(z10);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setContent(View view) {
        super.setContent(view);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setContentHeight(int i10) {
        super.setContentHeight(i10);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setContentWidth(int i10) {
        super.setContentWidth(i10);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setFirstBtnEnabled(boolean z10) {
        super.setFirstBtnEnabled(z10);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setFirstBtnText(String str) {
        super.setFirstBtnText(str);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setOnFirstBtnClickListener(BNBaseDialog.OnNaviClickListener onNaviClickListener) {
        super.setOnFirstBtnClickListener(onNaviClickListener);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setOnSecondBtnClickListener(BNBaseDialog.OnNaviClickListener onNaviClickListener) {
        super.setOnSecondBtnClickListener(onNaviClickListener);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setSecondBtnEnabled(boolean z10) {
        super.setSecondBtnEnabled(z10);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setSecondBtnText(String str) {
        super.setSecondBtnText(str);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setSecondBtnTextColor(int i10) {
        super.setSecondBtnTextColor(i10);
        return this;
    }

    @Override // com.baidu.navisdk.p159ui.widget.BNBaseDialog
    public BNMessageDialog setTitleText(String str) {
        super.setTitleText(str);
        return this;
    }
}
