package com.kongzue.dialogx.dialogs;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnInputDialogButtonClickListener;
import com.kongzue.dialogx.util.InputInfo;
import com.kongzue.dialogx.util.TextInfo;

/* JADX INFO: loaded from: classes2.dex */
public class InputDialog extends MessageDialog {
    public InputDialog(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.cancelable = DialogX.cancelable;
        this.title = getString(i10);
        this.message = getString(i11);
        this.okText = getString(i12);
        this.cancelText = getString(i13);
        this.otherText = getString(i14);
        this.inputText = getString(i15);
    }

    public static InputDialog build(OnBindView<MessageDialog> onBindView) {
        return new InputDialog().setCustomView(onBindView);
    }

    public static InputDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, String str) {
        InputDialog inputDialog = new InputDialog(charSequence, charSequence2, charSequence3, charSequence4, charSequence5, str);
        inputDialog.show();
        return inputDialog;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public int getBackgroundColor() {
        return this.backgroundColor.intValue();
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public int getButtonOrientation() {
        return this.buttonOrientation;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public CharSequence getCancelButton() {
        return this.cancelText;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public TextInfo getCancelTextInfo() {
        return this.cancelTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public View getCustomView() {
        OnBindView<MessageDialog> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public DialogXAnimInterface<MessageDialog> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public long getExitAnimDuration() {
        return this.exitAnimDuration;
    }

    public OnInputDialogButtonClickListener getInputCancelButtonClickListener() {
        return (OnInputDialogButtonClickListener) this.cancelButtonClickListener;
    }

    public String getInputHintText() {
        return this.inputHintText;
    }

    public InputInfo getInputInfo() {
        return this.inputInfo;
    }

    public OnInputDialogButtonClickListener<InputDialog> getInputOkButtonClickListener() {
        return (OnInputDialogButtonClickListener) this.okButtonClickListener;
    }

    public OnInputDialogButtonClickListener getInputOtherButtonClickListener() {
        return (OnInputDialogButtonClickListener) this.otherButtonClickListener;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public String getInputText() {
        return (getDialogImpl() == null || getDialogImpl().txtInput == null) ? this.inputText : getDialogImpl().txtInput.getText().toString();
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public CharSequence getMessage() {
        return this.message;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public TextInfo getMessageTextInfo() {
        return this.messageTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public CharSequence getOkButton() {
        return this.okText;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public TextInfo getOkTextInfo() {
        return this.okTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public OnBackPressedListener<MessageDialog> getOnBackPressedListener() {
        return this.onBackPressedListener;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public OnBackgroundMaskClickListener<MessageDialog> getOnBackgroundMaskClickListener() {
        return this.onBackgroundMaskClickListener;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public CharSequence getOtherButton() {
        return this.otherText;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public TextInfo getOtherTextInfo() {
        return this.otherTextInfo;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public CharSequence getTitle() {
        return this.title;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public TextInfo getTitleTextInfo() {
        return this.titleTextInfo;
    }

    public boolean isAutoShowInputKeyboard() {
        return this.autoShowInputKeyboard;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public boolean isBkgInterceptTouch() {
        return this.bkgInterceptTouch;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public boolean isCancelable() {
        BaseDialog.BOOLEAN r10 = this.privateCancelable;
        if (r10 != null) {
            return r10 == BaseDialog.BOOLEAN.TRUE;
        }
        BaseDialog.BOOLEAN r11 = MessageDialog.overrideCancelable;
        if (r11 != null) {
            return r11 == BaseDialog.BOOLEAN.TRUE;
        }
        return this.cancelable;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog removeCustomView() {
        this.onBindView.clean();
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog, com.kongzue.dialogx.interfaces.BaseDialog
    public void restartDialog() {
        if (getDialogView() != null) {
            BaseDialog.dismiss(getDialogView());
            this.isShow = false;
        }
        if (getDialogImpl().boxCustom != null) {
            getDialogImpl().boxCustom.removeAllViews();
        }
        int iLayout = this.style.layout(isLightTheme());
        if (iLayout == 0) {
            iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_material : C11401R.layout.layout_dialogx_material_dark;
        }
        String inputText = getInputText();
        this.enterAnimDuration = 0L;
        View viewCreateView = createView(iLayout);
        this.dialogImpl = new MessageDialog.DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65889me);
        }
        BaseDialog.show(viewCreateView);
        setInputText(inputText);
    }

    public InputDialog setAutoShowInputKeyboard(boolean z10) {
        this.autoShowInputKeyboard = z10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setBackgroundColor(int i10) {
        this.backgroundColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setBackgroundColorRes(int i10) {
        this.backgroundColor = Integer.valueOf(getColor(i10));
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setButtonOrientation(int i10) {
        this.buttonOrientation = i10;
        refreshUI();
        return this;
    }

    public InputDialog setCancelButton(int i10, OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.cancelText = getString(i10);
        this.cancelButtonClickListener = onInputDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public InputDialog setCancelButtonClickListener(OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.cancelButtonClickListener = onInputDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setCancelTextInfo(TextInfo textInfo) {
        this.cancelTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setCancelable(boolean z10) {
        this.privateCancelable = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setCustomView(OnBindView<MessageDialog> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setDialogLifecycleCallback(DialogLifecycleCallback<MessageDialog> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65889me);
        }
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public /* bridge */ /* synthetic */ MessageDialog setDialogXAnimImpl(DialogXAnimInterface dialogXAnimInterface) {
        return setDialogXAnimImpl((DialogXAnimInterface<MessageDialog>) dialogXAnimInterface);
    }

    public InputDialog setInputHintText(int i10) {
        this.inputHintText = getString(i10);
        refreshUI();
        return this;
    }

    public InputDialog setInputInfo(InputInfo inputInfo) {
        this.inputInfo = inputInfo;
        refreshUI();
        return this;
    }

    public InputDialog setInputText(int i10) {
        this.inputText = getString(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMaskColor(int i10) {
        this.maskColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMaxHeight(int i10) {
        this.maxHeight = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMaxWidth(int i10) {
        this.maxWidth = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMessage(int i10) {
        this.message = getString(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMessageTextInfo(TextInfo textInfo) {
        this.messageTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMinHeight(int i10) {
        this.minHeight = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMinWidth(int i10) {
        this.minWidth = i10;
        refreshUI();
        return this;
    }

    public InputDialog setOkButton(int i10, OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.okText = getString(i10);
        this.okButtonClickListener = onInputDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public InputDialog setOkButtonClickListener(OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.okButtonClickListener = onInputDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOkTextInfo(TextInfo textInfo) {
        this.okTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public /* bridge */ /* synthetic */ MessageDialog setOnBackPressedListener(OnBackPressedListener onBackPressedListener) {
        return setOnBackPressedListener((OnBackPressedListener<MessageDialog>) onBackPressedListener);
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public /* bridge */ /* synthetic */ MessageDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener onBackgroundMaskClickListener) {
        return setOnBackgroundMaskClickListener((OnBackgroundMaskClickListener<MessageDialog>) onBackgroundMaskClickListener);
    }

    public InputDialog setOtherButton(int i10, OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.otherText = getString(i10);
        this.otherButtonClickListener = onInputDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public InputDialog setOtherButtonClickListener(OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.otherButtonClickListener = onInputDialogButtonClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOtherTextInfo(TextInfo textInfo) {
        this.otherTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setTitle(int i10) {
        this.title = getString(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setTitleIcon(Bitmap bitmap) {
        this.titleIcon = new BitmapDrawable(getResources(), bitmap);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setTitleTextInfo(TextInfo textInfo) {
        this.titleTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setAnimResId(int i10, int i11) {
        this.customEnterAnimResId = i10;
        this.customExitAnimResId = i11;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setBkgInterceptTouch(boolean z10) {
        this.bkgInterceptTouch = z10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setDialogXAnimImpl(DialogXAnimInterface<MessageDialog> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setEnterAnimResId(int i10) {
        this.customEnterAnimResId = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setExitAnimResId(int i10) {
        this.customExitAnimResId = i10;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOnBackPressedListener(OnBackPressedListener<MessageDialog> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<MessageDialog> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public /* bridge */ /* synthetic */ MessageDialog setCustomView(OnBindView onBindView) {
        return setCustomView((OnBindView<MessageDialog>) onBindView);
    }

    public static InputDialog build(DialogXStyle dialogXStyle) {
        InputDialog inputDialog = new InputDialog();
        inputDialog.setStyle(dialogXStyle);
        return inputDialog;
    }

    public InputDialog setInputHintText(String str) {
        this.inputHintText = str;
        refreshUI();
        return this;
    }

    public InputDialog setInputText(String str) {
        this.inputText = str;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setMessage(CharSequence charSequence) {
        this.message = charSequence;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setTitle(CharSequence charSequence) {
        this.title = charSequence;
        refreshUI();
        return this;
    }

    public static InputDialog build() {
        return new InputDialog();
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public /* bridge */ /* synthetic */ MessageDialog setDialogLifecycleCallback(DialogLifecycleCallback dialogLifecycleCallback) {
        return setDialogLifecycleCallback((DialogLifecycleCallback<MessageDialog>) dialogLifecycleCallback);
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setCancelButton(CharSequence charSequence) {
        this.cancelText = charSequence;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOkButton(CharSequence charSequence) {
        this.okText = charSequence;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOtherButton(CharSequence charSequence) {
        this.otherText = charSequence;
        refreshUI();
        return this;
    }

    public static InputDialog show(int i10, int i11, int i12) {
        InputDialog inputDialog = new InputDialog(i10, i11, i12);
        inputDialog.show();
        return inputDialog;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setCancelButton(int i10) {
        this.cancelText = getString(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOkButton(int i10) {
        this.okText = getString(i10);
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setOtherButton(int i10) {
        this.otherText = getString(i10);
        refreshUI();
        return this;
    }

    public static InputDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        InputDialog inputDialog = new InputDialog(charSequence, charSequence2, charSequence3, charSequence4);
        inputDialog.show();
        return inputDialog;
    }

    public InputDialog setCancelButton(OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.cancelButtonClickListener = onInputDialogButtonClickListener;
        return this;
    }

    public InputDialog setOkButton(OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.okButtonClickListener = onInputDialogButtonClickListener;
        return this;
    }

    public InputDialog setOtherButton(OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.otherButtonClickListener = onInputDialogButtonClickListener;
        return this;
    }

    public InputDialog setCancelButton(CharSequence charSequence, OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.cancelText = charSequence;
        this.cancelButtonClickListener = onInputDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public InputDialog setOkButton(CharSequence charSequence, OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.okText = charSequence;
        this.okButtonClickListener = onInputDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public InputDialog setOtherButton(CharSequence charSequence, OnInputDialogButtonClickListener<InputDialog> onInputDialogButtonClickListener) {
        this.otherText = charSequence;
        this.otherButtonClickListener = onInputDialogButtonClickListener;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setTitleIcon(int i10) {
        this.titleIcon = getResources().getDrawable(i10);
        refreshUI();
        return this;
    }

    public static InputDialog show(int i10, int i11, int i12, int i13) {
        InputDialog inputDialog = new InputDialog(i10, i11, i12, i13);
        inputDialog.show();
        return inputDialog;
    }

    @Override // com.kongzue.dialogx.dialogs.MessageDialog
    public InputDialog setTitleIcon(Drawable drawable) {
        this.titleIcon = drawable;
        refreshUI();
        return this;
    }

    public static InputDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, String str) {
        InputDialog inputDialog = new InputDialog(charSequence, charSequence2, charSequence3, charSequence4, str);
        inputDialog.show();
        return inputDialog;
    }

    public static InputDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
        InputDialog inputDialog = new InputDialog(charSequence, charSequence2, charSequence3, charSequence4, charSequence5);
        inputDialog.show();
        return inputDialog;
    }

    public static InputDialog show(int i10, int i11, int i12, int i13, int i14) {
        InputDialog inputDialog = new InputDialog(i10, i11, i12, i13, i14);
        inputDialog.show();
        return inputDialog;
    }

    public static InputDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        InputDialog inputDialog = new InputDialog(charSequence, charSequence2, charSequence3);
        inputDialog.show();
        return inputDialog;
    }

    public static InputDialog show(int i10, int i11, int i12, int i13, int i14, int i15) {
        InputDialog inputDialog = new InputDialog(i10, i11, i12, i13, i14, i15);
        inputDialog.show();
        return inputDialog;
    }

    public InputDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.cancelable = DialogX.cancelable;
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
    }

    public InputDialog(int i10, int i11, int i12) {
        this.cancelable = DialogX.cancelable;
        this.title = getString(i10);
        this.message = getString(i11);
        this.okText = getString(i12);
    }

    public InputDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        this.cancelable = DialogX.cancelable;
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
        this.cancelText = charSequence4;
    }

    public InputDialog(int i10, int i11, int i12, int i13) {
        this.cancelable = DialogX.cancelable;
        this.title = getString(i10);
        this.message = getString(i11);
        this.okText = getString(i12);
        this.cancelText = getString(i13);
    }

    public InputDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, String str) {
        this.cancelable = DialogX.cancelable;
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
        this.cancelText = charSequence4;
        this.inputText = str;
    }

    public InputDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
        this.cancelable = DialogX.cancelable;
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
        this.cancelText = charSequence4;
        this.otherText = charSequence5;
    }

    public InputDialog(int i10, int i11, int i12, int i13, int i14) {
        this.cancelable = DialogX.cancelable;
        this.title = getString(i10);
        this.message = getString(i11);
        this.okText = getString(i12);
        this.cancelText = getString(i13);
        this.otherText = getString(i14);
    }

    public InputDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5, String str) {
        this.cancelable = DialogX.cancelable;
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
        this.cancelText = charSequence4;
        this.otherText = charSequence5;
        this.inputText = str;
    }

    public InputDialog() {
    }
}
