package com.kongzue.dialogx.dialogs;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1035j;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.BaseOnDialogClickCallback;
import com.kongzue.dialogx.interfaces.BlurViewType;
import com.kongzue.dialogx.interfaces.DialogConvertViewInterface;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.interfaces.OnInputDialogButtonClickListener;
import com.kongzue.dialogx.style.MaterialStyle;
import com.kongzue.dialogx.util.InputInfo;
import com.kongzue.dialogx.util.TextInfo;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MessageDialog extends BaseDialog {
    public static BaseDialog.BOOLEAN overrideCancelable = null;
    public static int overrideEnterAnimRes = 0;
    public static int overrideEnterDuration = -1;
    public static int overrideExitAnimRes = 0;
    public static int overrideExitDuration = -1;
    protected int buttonOrientation;
    protected BaseOnDialogClickCallback cancelButtonClickListener;
    protected CharSequence cancelText;
    protected TextInfo cancelTextInfo;
    protected int customEnterAnimResId;
    protected int customExitAnimResId;
    protected DialogImpl dialogImpl;
    protected DialogLifecycleCallback<MessageDialog> dialogLifecycleCallback;
    protected DialogXAnimInterface<MessageDialog> dialogXAnimImpl;
    protected boolean hideWithExitAnim;
    protected String inputHintText;
    protected InputInfo inputInfo;
    protected String inputText;
    private boolean isHide;
    protected CharSequence message;
    protected TextInfo messageTextInfo;
    protected BaseOnDialogClickCallback okButtonClickListener;
    protected CharSequence okText;
    protected TextInfo okTextInfo;
    protected OnBackPressedListener<MessageDialog> onBackPressedListener;
    protected OnBackgroundMaskClickListener<MessageDialog> onBackgroundMaskClickListener;
    protected OnBindView<MessageDialog> onBindView;
    protected BaseOnDialogClickCallback otherButtonClickListener;
    protected CharSequence otherText;
    protected TextInfo otherTextInfo;
    protected BaseDialog.BOOLEAN privateCancelable;
    protected CharSequence title;
    protected Drawable titleIcon;
    protected TextInfo titleTextInfo;
    protected boolean bkgInterceptTouch = true;

    /* JADX INFO: renamed from: me */
    protected MessageDialog f65889me = this;
    protected BaseDialog.BUTTON_SELECT_RESULT buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.NONE;
    protected Integer maskColor = null;
    protected float backgroundRadius = -1.0f;

    public class DialogImpl implements DialogConvertViewInterface {
        public MaxRelativeLayout bkg;
        private List<View> blurViews;
        public LinearLayout boxButton;
        public RelativeLayout boxCustom;
        public DialogXBaseRelativeLayout boxRoot;
        public TextView btnSelectNegative;
        public TextView btnSelectOther;
        public TextView btnSelectPositive;
        public View spaceOtherButton;
        public View splitHorizontal;
        public TextView txtDialogTip;
        public TextView txtDialogTitle;
        public EditText txtInput;

        public DialogImpl(View view) {
            if (view == null) {
                return;
            }
            MessageDialog.this.setDialogView(view);
            this.boxRoot = (DialogXBaseRelativeLayout) view.findViewById(C11401R.id.box_root);
            this.bkg = (MaxRelativeLayout) view.findViewById(C11401R.id.bkg);
            this.txtDialogTitle = (TextView) view.findViewById(C11401R.id.txt_dialog_title);
            this.txtDialogTip = (TextView) view.findViewById(C11401R.id.txt_dialog_tip);
            this.boxCustom = (RelativeLayout) view.findViewById(C11401R.id.box_custom);
            this.txtInput = (EditText) view.findViewById(C11401R.id.txt_input);
            this.boxButton = (LinearLayout) view.findViewById(C11401R.id.box_button);
            this.btnSelectOther = (TextView) view.findViewById(C11401R.id.btn_selectOther);
            this.spaceOtherButton = view.findViewById(C11401R.id.space_other_button);
            this.splitHorizontal = view.findViewWithTag("split");
            this.btnSelectNegative = (TextView) view.findViewById(C11401R.id.btn_selectNegative);
            this.btnSelectPositive = (TextView) view.findViewById(C11401R.id.btn_selectPositive);
            this.blurViews = MessageDialog.this.findAllBlurView(view);
            init();
            MessageDialog.this.dialogImpl = this;
            refreshView();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void doDismiss(View view) {
            if (view != null) {
                view.setEnabled(false);
            }
            if (MessageDialog.this.getOwnActivity() == null || ((BaseDialog) MessageDialog.this).dismissAnimFlag || getDialogXAnimImpl() == null) {
                return;
            }
            ((BaseDialog) MessageDialog.this).dismissAnimFlag = true;
            getDialogXAnimImpl().doExitAnim(MessageDialog.this, this.bkg);
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.8
                @Override // java.lang.Runnable
                public void run() {
                    DialogXBaseRelativeLayout dialogXBaseRelativeLayout = DialogImpl.this.boxRoot;
                    if (dialogXBaseRelativeLayout != null) {
                        dialogXBaseRelativeLayout.setVisibility(8);
                    }
                    BaseDialog.dismiss(MessageDialog.this.getDialogView());
                }
            }, getExitAnimationDuration(null));
        }

        public DialogXAnimInterface<MessageDialog> getDialogXAnimImpl() {
            MessageDialog messageDialog = MessageDialog.this;
            if (messageDialog.dialogXAnimImpl == null) {
                messageDialog.dialogXAnimImpl = new DialogXAnimInterface<MessageDialog>() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.9
                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doExitAnim(MessageDialog messageDialog2, ViewGroup viewGroup) {
                        int iExitAnimResId = ((BaseDialog) MessageDialog.this).style.exitAnimResId() == 0 ? C11401R.anim.anim_dialogx_default_exit : ((BaseDialog) MessageDialog.this).style.exitAnimResId();
                        int i10 = MessageDialog.overrideExitAnimRes;
                        if (i10 != 0) {
                            iExitAnimResId = i10;
                        }
                        MessageDialog messageDialog3 = MessageDialog.this;
                        int i11 = messageDialog3.customExitAnimResId;
                        if (i11 != 0) {
                            iExitAnimResId = i11;
                        }
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(messageDialog3.getOwnActivity(), iExitAnimResId);
                        long exitAnimationDuration = DialogImpl.this.getExitAnimationDuration(animationLoadAnimation);
                        animationLoadAnimation.setInterpolator(new AccelerateInterpolator());
                        animationLoadAnimation.setDuration(exitAnimationDuration);
                        DialogImpl.this.bkg.startAnimation(animationLoadAnimation);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, LlmConfig.TEMPERATURE_MIN);
                        valueAnimatorOfFloat.setDuration(exitAnimationDuration);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.9.2
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            }
                        });
                        valueAnimatorOfFloat.start();
                    }

                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doShowAnim(MessageDialog messageDialog2, ViewGroup viewGroup) {
                        int iEnterAnimResId = ((BaseDialog) MessageDialog.this).style.enterAnimResId() == 0 ? C11401R.anim.anim_dialogx_default_enter : ((BaseDialog) MessageDialog.this).style.enterAnimResId();
                        int i10 = MessageDialog.overrideEnterAnimRes;
                        if (i10 != 0) {
                            iEnterAnimResId = i10;
                        }
                        MessageDialog messageDialog3 = MessageDialog.this;
                        int i11 = messageDialog3.customEnterAnimResId;
                        if (i11 != 0) {
                            iEnterAnimResId = i11;
                        }
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(messageDialog3.getOwnActivity(), iEnterAnimResId);
                        long enterAnimationDuration = DialogImpl.this.getEnterAnimationDuration(animationLoadAnimation);
                        animationLoadAnimation.setDuration(enterAnimationDuration);
                        animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
                        DialogImpl.this.bkg.startAnimation(animationLoadAnimation);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
                        valueAnimatorOfFloat.setDuration(enterAnimationDuration);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.9.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            }
                        });
                        valueAnimatorOfFloat.start();
                    }
                };
            }
            return MessageDialog.this.dialogXAnimImpl;
        }

        public long getEnterAnimationDuration(Animation animation) {
            if (animation == null && this.bkg.getAnimation() != null) {
                animation = this.bkg.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
            int i10 = MessageDialog.overrideEnterDuration;
            if (i10 >= 0) {
                duration = i10;
            }
            return ((BaseDialog) MessageDialog.this).enterAnimDuration >= 0 ? ((BaseDialog) MessageDialog.this).enterAnimDuration : duration;
        }

        public long getExitAnimationDuration(Animation animation) {
            if (animation == null && this.bkg.getAnimation() != null) {
                animation = this.bkg.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
            int i10 = MessageDialog.overrideExitDuration;
            if (i10 >= 0) {
                duration = i10;
            }
            return ((BaseDialog) MessageDialog.this).exitAnimDuration != -1 ? ((BaseDialog) MessageDialog.this).exitAnimDuration : duration;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void init() {
            MessageDialog messageDialog = MessageDialog.this;
            messageDialog.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.NONE;
            if (messageDialog.titleTextInfo == null) {
                messageDialog.titleTextInfo = DialogX.titleTextInfo;
            }
            if (messageDialog.messageTextInfo == null) {
                messageDialog.messageTextInfo = DialogX.messageTextInfo;
            }
            if (messageDialog.okTextInfo == null) {
                messageDialog.okTextInfo = DialogX.okButtonTextInfo;
            }
            if (messageDialog.okTextInfo == null) {
                messageDialog.okTextInfo = DialogX.buttonTextInfo;
            }
            if (messageDialog.cancelTextInfo == null) {
                messageDialog.cancelTextInfo = DialogX.buttonTextInfo;
            }
            if (messageDialog.otherTextInfo == null) {
                messageDialog.otherTextInfo = DialogX.buttonTextInfo;
            }
            if (messageDialog.inputInfo == null) {
                messageDialog.inputInfo = DialogX.inputInfo;
            }
            if (((BaseDialog) messageDialog).backgroundColor == null) {
                ((BaseDialog) MessageDialog.this).backgroundColor = DialogX.backgroundColor;
            }
            this.txtDialogTitle.getPaint().setFakeBoldText(true);
            this.btnSelectNegative.getPaint().setFakeBoldText(true);
            this.btnSelectPositive.getPaint().setFakeBoldText(true);
            this.btnSelectOther.getPaint().setFakeBoldText(true);
            this.txtDialogTip.setMovementMethod(LinkMovementMethod.getInstance());
            this.boxRoot.setBkgAlpha(LlmConfig.TEMPERATURE_MIN);
            this.boxRoot.setParentDialog(MessageDialog.this.f65889me);
            this.boxRoot.setOnLifecycleCallBack(new DialogXBaseRelativeLayout.OnLifecycleCallBack() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.1
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onDismiss() {
                    ((BaseDialog) MessageDialog.this).isShow = false;
                    MessageDialog.this.getDialogLifecycleCallback().onDismiss(MessageDialog.this.f65889me);
                    MessageDialog messageDialog2 = MessageDialog.this;
                    messageDialog2.onDismiss(messageDialog2.f65889me);
                    MessageDialog messageDialog3 = MessageDialog.this;
                    messageDialog3.dialogLifecycleCallback = null;
                    messageDialog3.setLifecycleState(AbstractC1035j.b.DESTROYED);
                    System.gc();
                }

                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onShow() {
                    ((BaseDialog) MessageDialog.this).isShow = true;
                    ((BaseDialog) MessageDialog.this).preShow = false;
                    MessageDialog.this.setLifecycleState(AbstractC1035j.b.CREATED);
                    MessageDialog.this.onDialogShow();
                    MessageDialog.this.getDialogLifecycleCallback().onShow(MessageDialog.this.f65889me);
                    MessageDialog messageDialog2 = MessageDialog.this;
                    messageDialog2.onShow(messageDialog2.f65889me);
                    DialogXAnimInterface<MessageDialog> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doShowAnim(MessageDialog.this.f65889me, dialogImpl.bkg);
                    if (((BaseDialog) MessageDialog.this).style.messageDialogBlurSettings() != null && ((BaseDialog) MessageDialog.this).style.messageDialogBlurSettings().blurBackground()) {
                        DialogImpl.this.bkg.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Integer colorNullable;
                                Float floatStyleAttr;
                                if (((BaseDialog) MessageDialog.this).style.messageDialogBlurSettings() != null) {
                                    MessageDialog messageDialog3 = MessageDialog.this;
                                    colorNullable = messageDialog3.getColorNullable(messageDialog3.getIntStyleAttr(Integer.valueOf(((BaseDialog) messageDialog3).style.messageDialogBlurSettings().blurForwardColorRes(MessageDialog.this.isLightTheme()))));
                                    MessageDialog messageDialog4 = MessageDialog.this;
                                    floatStyleAttr = messageDialog4.getFloatStyleAttr(Float.valueOf(((BaseDialog) messageDialog4).style.messageDialogBlurSettings().blurBackgroundRoundRadiusPx()));
                                } else {
                                    colorNullable = null;
                                    floatStyleAttr = null;
                                }
                                if (DialogImpl.this.blurViews != null) {
                                    Iterator it = DialogImpl.this.blurViews.iterator();
                                    while (it.hasNext()) {
                                        BlurViewType blurViewType = (BlurViewType) ((View) it.next());
                                        blurViewType.setOverlayColor(((BaseDialog) MessageDialog.this).backgroundColor == null ? colorNullable : ((BaseDialog) MessageDialog.this).backgroundColor);
                                        blurViewType.setRadiusPx(floatStyleAttr);
                                    }
                                }
                                MessageDialog.this.setLifecycleState(AbstractC1035j.b.RESUMED);
                            }
                        });
                    }
                    boolean z10 = ((BaseDialog) MessageDialog.this).autoShowInputKeyboard;
                    DialogImpl dialogImpl2 = DialogImpl.this;
                    if (z10) {
                        dialogImpl2.txtInput.postDelayed(new Runnable() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                EditText editText = DialogImpl.this.txtInput;
                                if (editText == null) {
                                    return;
                                }
                                editText.requestFocus();
                                DialogImpl.this.txtInput.setFocusableInTouchMode(true);
                                DialogImpl dialogImpl3 = DialogImpl.this;
                                MessageDialog.this.imeShow(dialogImpl3.txtInput, true);
                                EditText editText2 = DialogImpl.this.txtInput;
                                editText2.setSelection(editText2.getText().length());
                                InputInfo inputInfo = MessageDialog.this.inputInfo;
                                if (inputInfo == null || !inputInfo.isSelectAllText()) {
                                    return;
                                }
                                DialogImpl.this.txtInput.selectAll();
                            }
                        }, 300L);
                        return;
                    }
                    InputInfo inputInfo = MessageDialog.this.inputInfo;
                    if (inputInfo == null || !inputInfo.isSelectAllText()) {
                        return;
                    }
                    DialogImpl.this.txtInput.clearFocus();
                    DialogImpl.this.txtInput.requestFocus();
                    DialogImpl.this.txtInput.selectAll();
                }
            });
            this.boxRoot.setOnBackPressedListener(new DialogXBaseRelativeLayout.PrivateBackPressedListener() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.2
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.PrivateBackPressedListener
                public boolean onBackPressed() {
                    MessageDialog messageDialog2 = MessageDialog.this;
                    OnBackPressedListener<MessageDialog> onBackPressedListener = messageDialog2.onBackPressedListener;
                    if (onBackPressedListener != null) {
                        if (!onBackPressedListener.onBackPressed(messageDialog2.f65889me)) {
                            return true;
                        }
                        MessageDialog.this.dismiss();
                        return true;
                    }
                    if (!messageDialog2.isCancelable()) {
                        return true;
                    }
                    MessageDialog.this.dismiss();
                    return true;
                }
            });
            this.btnSelectPositive.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogImpl dialogImpl = DialogImpl.this;
                    MessageDialog messageDialog2 = MessageDialog.this;
                    messageDialog2.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.BUTTON_OK;
                    EditText editText = dialogImpl.txtInput;
                    if (editText != null) {
                        messageDialog2.imeShow(editText, false);
                    }
                    DialogImpl dialogImpl2 = DialogImpl.this;
                    MessageDialog messageDialog3 = MessageDialog.this;
                    BaseOnDialogClickCallback baseOnDialogClickCallback = messageDialog3.okButtonClickListener;
                    if (baseOnDialogClickCallback == null) {
                        dialogImpl2.doDismiss(view);
                        return;
                    }
                    if (!(baseOnDialogClickCallback instanceof OnInputDialogButtonClickListener)) {
                        if (!(baseOnDialogClickCallback instanceof OnDialogButtonClickListener) || ((OnDialogButtonClickListener) baseOnDialogClickCallback).onClick(messageDialog3.f65889me, view)) {
                            return;
                        }
                        DialogImpl.this.doDismiss(view);
                        return;
                    }
                    EditText editText2 = dialogImpl2.txtInput;
                    String string = editText2 == null ? "" : editText2.getText().toString();
                    MessageDialog messageDialog4 = MessageDialog.this;
                    if (((OnInputDialogButtonClickListener) messageDialog4.okButtonClickListener).onClick(messageDialog4.f65889me, view, string)) {
                        return;
                    }
                    DialogImpl.this.doDismiss(view);
                }
            });
            this.btnSelectNegative.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogImpl dialogImpl = DialogImpl.this;
                    MessageDialog messageDialog2 = MessageDialog.this;
                    messageDialog2.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.BUTTON_CANCEL;
                    EditText editText = dialogImpl.txtInput;
                    if (editText != null) {
                        messageDialog2.imeShow(editText, false);
                    }
                    DialogImpl dialogImpl2 = DialogImpl.this;
                    MessageDialog messageDialog3 = MessageDialog.this;
                    BaseOnDialogClickCallback baseOnDialogClickCallback = messageDialog3.cancelButtonClickListener;
                    if (baseOnDialogClickCallback == null) {
                        dialogImpl2.doDismiss(view);
                        return;
                    }
                    if (!(baseOnDialogClickCallback instanceof OnInputDialogButtonClickListener)) {
                        if (((OnDialogButtonClickListener) baseOnDialogClickCallback).onClick(messageDialog3.f65889me, view)) {
                            return;
                        }
                        DialogImpl.this.doDismiss(view);
                    } else {
                        EditText editText2 = dialogImpl2.txtInput;
                        String string = editText2 == null ? "" : editText2.getText().toString();
                        MessageDialog messageDialog4 = MessageDialog.this;
                        if (((OnInputDialogButtonClickListener) messageDialog4.cancelButtonClickListener).onClick(messageDialog4.f65889me, view, string)) {
                            return;
                        }
                        DialogImpl.this.doDismiss(view);
                    }
                }
            });
            this.btnSelectOther.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogImpl dialogImpl = DialogImpl.this;
                    MessageDialog messageDialog2 = MessageDialog.this;
                    messageDialog2.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.BUTTON_OTHER;
                    EditText editText = dialogImpl.txtInput;
                    if (editText != null) {
                        messageDialog2.imeShow(editText, false);
                    }
                    DialogImpl dialogImpl2 = DialogImpl.this;
                    MessageDialog messageDialog3 = MessageDialog.this;
                    BaseOnDialogClickCallback baseOnDialogClickCallback = messageDialog3.otherButtonClickListener;
                    if (baseOnDialogClickCallback == null) {
                        dialogImpl2.doDismiss(view);
                        return;
                    }
                    if (!(baseOnDialogClickCallback instanceof OnInputDialogButtonClickListener)) {
                        if (((OnDialogButtonClickListener) baseOnDialogClickCallback).onClick(messageDialog3.f65889me, view)) {
                            return;
                        }
                        DialogImpl.this.doDismiss(view);
                    } else {
                        EditText editText2 = dialogImpl2.txtInput;
                        String string = editText2 == null ? "" : editText2.getText().toString();
                        MessageDialog messageDialog4 = MessageDialog.this;
                        if (((OnInputDialogButtonClickListener) messageDialog4.otherButtonClickListener).onClick(messageDialog4.f65889me, view, string)) {
                            return;
                        }
                        DialogImpl.this.doDismiss(view);
                    }
                }
            });
            MessageDialog.this.onDialogInit();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void refreshView() {
            if (this.boxRoot == null || MessageDialog.this.getOwnActivity() == null) {
                return;
            }
            InputInfo inputInfo = MessageDialog.this.inputInfo;
            if (inputInfo != null && inputInfo.getBottomLineColor() != null) {
                this.txtInput.getBackground().mutate().setColorFilter(MessageDialog.this.inputInfo.getBottomLineColor().intValue(), PorterDuff.Mode.SRC_ATOP);
            }
            InputInfo inputInfo2 = MessageDialog.this.inputInfo;
            if (inputInfo2 != null && inputInfo2.getCursorColor() != null) {
                int iIntValue = MessageDialog.this.inputInfo.getCursorColor().intValue();
                if (Build.VERSION.SDK_INT < 29) {
                    try {
                        Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
                        declaredField.setAccessible(true);
                        int i10 = declaredField.getInt(this.txtInput);
                        Field declaredField2 = TextView.class.getDeclaredField("mEditor");
                        declaredField2.setAccessible(true);
                        Object obj = declaredField2.get(this.txtInput);
                        Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
                        declaredField3.setAccessible(true);
                        Drawable[] drawableArr = {this.txtInput.getContext().getResources().getDrawable(i10), this.txtInput.getContext().getResources().getDrawable(i10)};
                        Drawable drawable = drawableArr[0];
                        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                        drawable.setColorFilter(iIntValue, mode);
                        drawableArr[1].setColorFilter(iIntValue, mode);
                        declaredField3.set(obj, drawableArr);
                    } catch (Throwable th2) {
                        BaseDialog.log("DialogX: 在对话框" + MessageDialog.this.dialogKey() + "中设置光标颜色时发生错误！");
                        if (DialogX.DEBUGMODE) {
                            th2.printStackTrace();
                        }
                    }
                } else if (this.txtInput.getTextCursorDrawable() != null) {
                    this.txtInput.getTextCursorDrawable().mutate().setColorFilter(new PorterDuffColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP));
                } else {
                    try {
                        Field declaredField4 = TextView.class.getDeclaredField("mCursorDrawableRes");
                        declaredField4.setAccessible(true);
                        declaredField4.set(this.txtInput, Integer.valueOf(C11401R.drawable.rect_dialogx_defalut_edittxt_cursor));
                        this.txtInput.getTextCursorDrawable().mutate().setColorFilter(new PorterDuffColorFilter(iIntValue, PorterDuff.Mode.SRC_ATOP));
                    } catch (Throwable th3) {
                        BaseDialog.log("DialogX: 在对话框" + MessageDialog.this.dialogKey() + "中设置光标颜色时发生错误！");
                        if (DialogX.DEBUGMODE) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
            this.boxRoot.setRootPadding(((BaseDialog) MessageDialog.this).screenPaddings[0], ((BaseDialog) MessageDialog.this).screenPaddings[1], ((BaseDialog) MessageDialog.this).screenPaddings[2], ((BaseDialog) MessageDialog.this).screenPaddings[3]);
            if (((BaseDialog) MessageDialog.this).backgroundColor != null) {
                MessageDialog messageDialog = MessageDialog.this;
                messageDialog.tintColor(this.bkg, ((BaseDialog) messageDialog).backgroundColor.intValue());
                if (((BaseDialog) MessageDialog.this).style instanceof MaterialStyle) {
                    MessageDialog messageDialog2 = MessageDialog.this;
                    messageDialog2.tintColor(this.btnSelectOther, ((BaseDialog) messageDialog2).backgroundColor.intValue());
                    MessageDialog messageDialog3 = MessageDialog.this;
                    messageDialog3.tintColor(this.btnSelectNegative, ((BaseDialog) messageDialog3).backgroundColor.intValue());
                    MessageDialog messageDialog4 = MessageDialog.this;
                    messageDialog4.tintColor(this.btnSelectPositive, ((BaseDialog) messageDialog4).backgroundColor.intValue());
                }
                if (this.blurViews != null) {
                    BaseDialog.log("#blurViews != null");
                    for (View view : this.blurViews) {
                        BaseDialog.log("#blurView: " + view);
                        ((BlurViewType) view).setOverlayColor(((BaseDialog) MessageDialog.this).backgroundColor);
                    }
                }
            }
            this.bkg.setMaxWidth(MessageDialog.this.getMaxWidth());
            this.bkg.setMaxHeight(MessageDialog.this.getMaxHeight());
            this.bkg.setMinimumWidth(MessageDialog.this.getMinWidth());
            this.bkg.setMinimumHeight(MessageDialog.this.getMinHeight());
            View viewFindViewWithTag = this.boxRoot.findViewWithTag("dialogx_editbox");
            if (MessageDialog.this.f65889me instanceof InputDialog) {
                if (viewFindViewWithTag != null) {
                    viewFindViewWithTag.setVisibility(0);
                }
                this.txtInput.setVisibility(0);
                this.boxRoot.bindFocusView(this.txtInput);
            } else {
                if (viewFindViewWithTag != null) {
                    viewFindViewWithTag.setVisibility(8);
                }
                this.txtInput.setVisibility(8);
            }
            this.boxRoot.setClickable(true);
            Integer num = MessageDialog.this.maskColor;
            if (num != null) {
                this.boxRoot.setBackgroundColor(num.intValue());
            }
            if (MessageDialog.this.backgroundRadius > -1.0f) {
                this.bkg.setOutlineProvider(new ViewOutlineProvider() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.6
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view2, Outline outline) {
                        outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), MessageDialog.this.backgroundRadius);
                    }
                });
                this.bkg.setClipToOutline(true);
                List<View> list = this.blurViews;
                if (list != null) {
                    Iterator<View> it = list.iterator();
                    while (it.hasNext()) {
                        ((BlurViewType) it.next()).setRadiusPx(Float.valueOf(MessageDialog.this.backgroundRadius));
                    }
                }
            }
            MessageDialog messageDialog5 = MessageDialog.this;
            messageDialog5.showText(this.txtDialogTitle, messageDialog5.title);
            MessageDialog messageDialog6 = MessageDialog.this;
            messageDialog6.showText(this.txtDialogTip, messageDialog6.message);
            MessageDialog messageDialog7 = MessageDialog.this;
            messageDialog7.showText(this.btnSelectPositive, messageDialog7.okText);
            MessageDialog messageDialog8 = MessageDialog.this;
            messageDialog8.showText(this.btnSelectNegative, messageDialog8.cancelText);
            MessageDialog messageDialog9 = MessageDialog.this;
            messageDialog9.showText(this.btnSelectOther, messageDialog9.otherText);
            this.txtInput.setText(MessageDialog.this.inputText);
            this.txtInput.setHint(MessageDialog.this.inputHintText);
            View view2 = this.spaceOtherButton;
            if (view2 != null) {
                if (MessageDialog.this.otherText == null) {
                    view2.setVisibility(8);
                } else {
                    view2.setVisibility(0);
                }
            }
            BaseDialog.useTextInfo(this.txtDialogTitle, MessageDialog.this.titleTextInfo);
            BaseDialog.useTextInfo(this.txtDialogTip, MessageDialog.this.messageTextInfo);
            BaseDialog.useTextInfo(this.btnSelectPositive, MessageDialog.this.okTextInfo);
            BaseDialog.useTextInfo(this.btnSelectNegative, MessageDialog.this.cancelTextInfo);
            BaseDialog.useTextInfo(this.btnSelectOther, MessageDialog.this.otherTextInfo);
            if (MessageDialog.this.titleIcon != null) {
                int textSize = (int) this.txtDialogTitle.getTextSize();
                MessageDialog.this.titleIcon.setBounds(0, 0, textSize, textSize);
                this.txtDialogTitle.setCompoundDrawablePadding(MessageDialog.this.dip2px(10.0f));
                this.txtDialogTitle.setCompoundDrawables(MessageDialog.this.titleIcon, null, null, null);
            }
            InputInfo inputInfo3 = MessageDialog.this.inputInfo;
            if (inputInfo3 != null) {
                if (inputInfo3.getMAX_LENGTH() != -1) {
                    this.txtInput.setFilters(new InputFilter[]{new InputFilter.LengthFilter(MessageDialog.this.inputInfo.getMAX_LENGTH())});
                }
                int inputType = MessageDialog.this.inputInfo.getInputType();
                int i11 = inputType | 1;
                if (MessageDialog.this.inputInfo.isMultipleLines()) {
                    i11 = 131073 | inputType;
                }
                this.txtInput.setInputType(i11);
                if (MessageDialog.this.inputInfo.getTextInfo() != null) {
                    BaseDialog.useTextInfo(this.txtInput, MessageDialog.this.inputInfo.getTextInfo());
                }
                if (MessageDialog.this.inputInfo.getInputFilters() != null && MessageDialog.this.inputInfo.getInputFilters().length > 0) {
                    this.txtInput.setFilters(MessageDialog.this.inputInfo.getInputFilters());
                }
            }
            int i12 = !BaseDialog.isNull(MessageDialog.this.okText) ? 1 : 0;
            if (!BaseDialog.isNull(MessageDialog.this.cancelText)) {
                i12++;
            }
            if (!BaseDialog.isNull(MessageDialog.this.otherText)) {
                i12++;
            }
            View view3 = this.splitHorizontal;
            if (view3 != null) {
                MessageDialog messageDialog10 = MessageDialog.this;
                view3.setBackgroundColor(messageDialog10.getColor(((BaseDialog) messageDialog10).style.splitColorRes(MessageDialog.this.isLightTheme())));
            }
            this.boxButton.setOrientation(MessageDialog.this.buttonOrientation);
            MessageDialog messageDialog11 = MessageDialog.this;
            if (messageDialog11.buttonOrientation == 1) {
                if (((BaseDialog) messageDialog11).style.verticalButtonOrder() != null && ((BaseDialog) MessageDialog.this).style.verticalButtonOrder().length != 0) {
                    this.boxButton.removeAllViews();
                    for (int i13 : ((BaseDialog) MessageDialog.this).style.verticalButtonOrder()) {
                        if (i13 == 1) {
                            this.boxButton.addView(this.btnSelectPositive);
                            if (((BaseDialog) MessageDialog.this).style.overrideVerticalButtonRes() != null) {
                                this.btnSelectPositive.setBackgroundResource(((BaseDialog) MessageDialog.this).style.overrideVerticalButtonRes().overrideVerticalOkButtonBackgroundRes(i12, MessageDialog.this.isLightTheme()));
                            }
                        } else if (i13 == 2) {
                            this.boxButton.addView(this.btnSelectNegative);
                            if (((BaseDialog) MessageDialog.this).style.overrideVerticalButtonRes() != null) {
                                this.btnSelectNegative.setBackgroundResource(((BaseDialog) MessageDialog.this).style.overrideVerticalButtonRes().overrideVerticalCancelButtonBackgroundRes(i12, MessageDialog.this.isLightTheme()));
                            }
                        } else if (i13 == 3) {
                            this.boxButton.addView(this.btnSelectOther);
                            if (((BaseDialog) MessageDialog.this).style.overrideVerticalButtonRes() != null) {
                                this.btnSelectOther.setBackgroundResource(((BaseDialog) MessageDialog.this).style.overrideVerticalButtonRes().overrideVerticalOtherButtonBackgroundRes(i12, MessageDialog.this.isLightTheme()));
                            }
                        } else if (i13 == 4) {
                            Space space = new Space(MessageDialog.this.getOwnActivity());
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                            layoutParams.weight = 1.0f;
                            this.boxButton.addView(space, layoutParams);
                        } else if (i13 == 5) {
                            View view4 = new View(MessageDialog.this.getOwnActivity());
                            view4.setBackgroundColor(MessageDialog.this.getResources().getColor(((BaseDialog) MessageDialog.this).style.splitColorRes(MessageDialog.this.isLightTheme())));
                            this.boxButton.addView(view4, new LinearLayout.LayoutParams(-1, ((BaseDialog) MessageDialog.this).style.splitWidthPx()));
                        }
                    }
                }
            } else if (((BaseDialog) messageDialog11).style.horizontalButtonOrder() != null && ((BaseDialog) MessageDialog.this).style.horizontalButtonOrder().length != 0) {
                this.boxButton.removeAllViews();
                for (int i14 : ((BaseDialog) MessageDialog.this).style.horizontalButtonOrder()) {
                    if (i14 == 1) {
                        this.boxButton.addView(this.btnSelectPositive);
                        if (((BaseDialog) MessageDialog.this).style.overrideHorizontalButtonRes() != null) {
                            this.btnSelectPositive.setBackgroundResource(((BaseDialog) MessageDialog.this).style.overrideHorizontalButtonRes().overrideHorizontalOkButtonBackgroundRes(i12, MessageDialog.this.isLightTheme()));
                        }
                    } else if (i14 == 2) {
                        this.boxButton.addView(this.btnSelectNegative);
                        if (((BaseDialog) MessageDialog.this).style.overrideHorizontalButtonRes() != null) {
                            this.btnSelectNegative.setBackgroundResource(((BaseDialog) MessageDialog.this).style.overrideHorizontalButtonRes().overrideHorizontalCancelButtonBackgroundRes(i12, MessageDialog.this.isLightTheme()));
                        }
                    } else if (i14 == 3) {
                        this.boxButton.addView(this.btnSelectOther);
                        if (((BaseDialog) MessageDialog.this).style.overrideHorizontalButtonRes() != null) {
                            this.btnSelectOther.setBackgroundResource(((BaseDialog) MessageDialog.this).style.overrideHorizontalButtonRes().overrideHorizontalOtherButtonBackgroundRes(i12, MessageDialog.this.isLightTheme()));
                        }
                    } else if (i14 != 4) {
                        if (i14 == 5 && this.boxButton.getChildCount() >= 1) {
                            LinearLayout linearLayout = this.boxButton;
                            if (linearLayout.getChildAt(linearLayout.getChildCount() - 1).getVisibility() != 8) {
                                View view5 = new View(MessageDialog.this.getOwnActivity());
                                view5.setBackgroundColor(MessageDialog.this.getResources().getColor(((BaseDialog) MessageDialog.this).style.splitColorRes(MessageDialog.this.isLightTheme())));
                                this.boxButton.addView(view5, new LinearLayout.LayoutParams(((BaseDialog) MessageDialog.this).style.splitWidthPx(), -1));
                            }
                        }
                    } else if (this.boxButton.getChildCount() >= 1) {
                        LinearLayout linearLayout2 = this.boxButton;
                        if (linearLayout2.getChildAt(linearLayout2.getChildCount() - 1).getVisibility() != 8) {
                            Space space2 = new Space(MessageDialog.this.getOwnActivity());
                            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams2.weight = 1.0f;
                            this.boxButton.addView(space2, layoutParams2);
                        }
                    }
                }
            }
            MessageDialog messageDialog12 = MessageDialog.this;
            if (messageDialog12.bkgInterceptTouch) {
                boolean zIsCancelable = messageDialog12.isCancelable();
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.boxRoot;
                if (zIsCancelable) {
                    dialogXBaseRelativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.DialogImpl.7
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view6) {
                            MessageDialog messageDialog13 = MessageDialog.this;
                            OnBackgroundMaskClickListener<MessageDialog> onBackgroundMaskClickListener = messageDialog13.onBackgroundMaskClickListener;
                            if (onBackgroundMaskClickListener == null || !onBackgroundMaskClickListener.onClick(messageDialog13.f65889me, view6)) {
                                DialogImpl.this.doDismiss(view6);
                            }
                        }
                    });
                } else {
                    dialogXBaseRelativeLayout.setOnClickListener(null);
                }
            } else {
                this.boxRoot.setClickable(false);
            }
            OnBindView<MessageDialog> onBindView = MessageDialog.this.onBindView;
            if (onBindView == null || onBindView.getCustomView() == null) {
                this.boxCustom.setVisibility(8);
            } else {
                MessageDialog messageDialog13 = MessageDialog.this;
                messageDialog13.onBindView.bindParent(this.boxCustom, messageDialog13.f65889me);
                this.boxCustom.setVisibility(0);
            }
            MessageDialog.this.onDialogRefreshUI();
        }
    }

    public MessageDialog(int i10, int i11, int i12, int i13, int i14) {
        this.title = getString(i10);
        this.message = getString(i11);
        this.okText = getString(i12);
        this.cancelText = getString(i13);
        this.otherText = getString(i14);
    }

    public static MessageDialog build(DialogXStyle dialogXStyle) {
        return new MessageDialog().setStyle(dialogXStyle);
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public void dismiss() {
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.2
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = MessageDialog.this.dialogImpl;
                if (dialogImpl == null) {
                    return;
                }
                dialogImpl.doDismiss(dialogImpl.bkg);
            }
        });
    }

    public int getBackgroundColor() {
        return this.backgroundColor.intValue();
    }

    public int getButtonOrientation() {
        return this.buttonOrientation;
    }

    public BaseDialog.BUTTON_SELECT_RESULT getButtonSelectResult() {
        return this.buttonSelectResult;
    }

    public CharSequence getCancelButton() {
        return this.cancelText;
    }

    public OnDialogButtonClickListener<MessageDialog> getCancelButtonClickListener() {
        return (OnDialogButtonClickListener) this.cancelButtonClickListener;
    }

    public TextInfo getCancelTextInfo() {
        return this.cancelTextInfo;
    }

    public View getCustomView() {
        OnBindView<MessageDialog> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    public DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    public DialogLifecycleCallback<MessageDialog> getDialogLifecycleCallback() {
        DialogLifecycleCallback<MessageDialog> dialogLifecycleCallback = this.dialogLifecycleCallback;
        return dialogLifecycleCallback == null ? new DialogLifecycleCallback<MessageDialog>() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.3
        } : dialogLifecycleCallback;
    }

    public DialogXAnimInterface<MessageDialog> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    public long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    public long getExitAnimDuration() {
        return this.exitAnimDuration;
    }

    public String getInputText() {
        EditText editText = this.dialogImpl.txtInput;
        return editText != null ? editText.getText().toString() : "";
    }

    public CharSequence getMessage() {
        return this.message;
    }

    public TextInfo getMessageTextInfo() {
        return this.messageTextInfo;
    }

    public CharSequence getOkButton() {
        return this.okText;
    }

    public OnDialogButtonClickListener<MessageDialog> getOkButtonClickListener() {
        return (OnDialogButtonClickListener) this.okButtonClickListener;
    }

    public TextInfo getOkTextInfo() {
        return this.okTextInfo;
    }

    public OnBackPressedListener<MessageDialog> getOnBackPressedListener() {
        return this.onBackPressedListener;
    }

    public OnBackgroundMaskClickListener<MessageDialog> getOnBackgroundMaskClickListener() {
        return this.onBackgroundMaskClickListener;
    }

    public CharSequence getOtherButton() {
        return this.otherText;
    }

    public OnDialogButtonClickListener<MessageDialog> getOtherButtonClickListener() {
        return (OnDialogButtonClickListener) this.otherButtonClickListener;
    }

    public TextInfo getOtherTextInfo() {
        return this.otherTextInfo;
    }

    public float getRadius() {
        return this.backgroundRadius;
    }

    public CharSequence getTitle() {
        return this.title;
    }

    public Drawable getTitleIcon() {
        return this.titleIcon;
    }

    public TextInfo getTitleTextInfo() {
        return this.titleTextInfo;
    }

    public void hide() {
        this.isHide = true;
        this.hideWithExitAnim = false;
        if (getDialogView() != null) {
            getDialogView().setVisibility(8);
        }
    }

    public void hideWithExitAnim() {
        this.hideWithExitAnim = true;
        this.isHide = true;
        if (getDialogImpl() != null) {
            getDialogImpl().getDialogXAnimImpl().doExitAnim(this.f65889me, getDialogImpl().bkg);
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.4
                @Override // java.lang.Runnable
                public void run() {
                    if (MessageDialog.this.getDialogView() != null) {
                        MessageDialog.this.getDialogView().setVisibility(8);
                    }
                }
            }, getDialogImpl().getExitAnimationDuration(null));
        }
    }

    public boolean isBkgInterceptTouch() {
        return this.bkgInterceptTouch;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public boolean isCancelable() {
        BaseDialog.BOOLEAN r10 = this.privateCancelable;
        if (r10 != null) {
            return r10 == BaseDialog.BOOLEAN.TRUE;
        }
        BaseDialog.BOOLEAN r11 = overrideCancelable;
        if (r11 != null) {
            return r11 == BaseDialog.BOOLEAN.TRUE;
        }
        return this.cancelable;
    }

    public void onDismiss(MessageDialog messageDialog) {
    }

    public void onShow(MessageDialog messageDialog) {
    }

    public void refreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.MessageDialog.1
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = MessageDialog.this.dialogImpl;
                if (dialogImpl != null) {
                    dialogImpl.refreshView();
                }
            }
        });
    }

    public MessageDialog removeCustomView() {
        this.onBindView.clean();
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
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
        this.enterAnimDuration = 0L;
        View viewCreateView = createView(iLayout);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65889me);
        }
        BaseDialog.show(viewCreateView);
    }

    public MessageDialog setAnimResId(int i10, int i11) {
        this.customEnterAnimResId = i10;
        this.customExitAnimResId = i11;
        return this;
    }

    public MessageDialog setBackgroundColor(int i10) {
        this.backgroundColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setBackgroundColorRes(int i10) {
        this.backgroundColor = Integer.valueOf(getColor(i10));
        refreshUI();
        return this;
    }

    public MessageDialog setBkgInterceptTouch(boolean z10) {
        this.bkgInterceptTouch = z10;
        return this;
    }

    public MessageDialog setButtonOrientation(int i10) {
        this.buttonOrientation = i10;
        refreshUI();
        return this;
    }

    public MessageDialog setCancelButton(int i10, OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.cancelText = getString(i10);
        this.cancelButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public MessageDialog setCancelButtonClickListener(OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.cancelButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public MessageDialog setCancelTextInfo(TextInfo textInfo) {
        this.cancelTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public MessageDialog setCancelable(boolean z10) {
        this.privateCancelable = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        refreshUI();
        return this;
    }

    public MessageDialog setCustomView(OnBindView<MessageDialog> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    public MessageDialog setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    public MessageDialog setDialogLifecycleCallback(DialogLifecycleCallback<MessageDialog> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65889me);
        }
        return this;
    }

    public MessageDialog setDialogXAnimImpl(DialogXAnimInterface<MessageDialog> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    public MessageDialog setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    public MessageDialog setEnterAnimResId(int i10) {
        this.customEnterAnimResId = i10;
        return this;
    }

    public MessageDialog setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    public MessageDialog setExitAnimResId(int i10) {
        this.customExitAnimResId = i10;
        return this;
    }

    public MessageDialog setMaskColor(int i10) {
        this.maskColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setMaxHeight(int i10) {
        this.maxHeight = i10;
        refreshUI();
        return this;
    }

    public MessageDialog setMaxWidth(int i10) {
        this.maxWidth = i10;
        refreshUI();
        return this;
    }

    public MessageDialog setMessage(int i10) {
        this.message = getString(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setMessageTextInfo(TextInfo textInfo) {
        this.messageTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public MessageDialog setMinHeight(int i10) {
        this.minHeight = i10;
        refreshUI();
        return this;
    }

    public MessageDialog setMinWidth(int i10) {
        this.minWidth = i10;
        refreshUI();
        return this;
    }

    public MessageDialog setOkButton(int i10, OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.okText = getString(i10);
        this.okButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public MessageDialog setOkButtonClickListener(OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.okButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public MessageDialog setOkTextInfo(TextInfo textInfo) {
        this.okTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public MessageDialog setOnBackPressedListener(OnBackPressedListener<MessageDialog> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        return this;
    }

    public MessageDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<MessageDialog> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        return this;
    }

    public MessageDialog setOtherButton(int i10, OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.otherText = getString(i10);
        this.otherButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public MessageDialog setOtherButtonClickListener(OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.otherButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public MessageDialog setOtherTextInfo(TextInfo textInfo) {
        this.otherTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public MessageDialog setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    public MessageDialog setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public MessageDialog setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    public MessageDialog setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    public MessageDialog setTitle(int i10) {
        this.title = getString(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setTitleIcon(Bitmap bitmap) {
        this.titleIcon = new BitmapDrawable(getResources(), bitmap);
        refreshUI();
        return this;
    }

    public MessageDialog setTitleTextInfo(TextInfo textInfo) {
        this.titleTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public MessageDialog show() {
        if (this.isHide && getDialogView() != null && this.isShow) {
            if (!this.hideWithExitAnim || getDialogImpl() == null) {
                getDialogView().setVisibility(0);
                return this;
            }
            getDialogView().setVisibility(0);
            getDialogImpl().getDialogXAnimImpl().doShowAnim(this.f65889me, getDialogImpl().bkg);
            return this;
        }
        super.beforeShow();
        if (getDialogView() != null) {
            BaseDialog.show(getDialogView());
            return this;
        }
        int iLayout = this.style.layout(isLightTheme());
        if (iLayout == 0) {
            iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_material : C11401R.layout.layout_dialogx_material_dark;
        }
        View viewCreateView = createView(iLayout);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65889me);
        }
        BaseDialog.show(viewCreateView);
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void shutdown() {
        dismiss();
    }

    public static MessageDialog build() {
        return new MessageDialog();
    }

    public MessageDialog setMessage(CharSequence charSequence) {
        this.message = charSequence;
        refreshUI();
        return this;
    }

    public MessageDialog setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public MessageDialog setTitle(CharSequence charSequence) {
        this.title = charSequence;
        refreshUI();
        return this;
    }

    public static MessageDialog build(OnBindView<MessageDialog> onBindView) {
        return new MessageDialog().setCustomView(onBindView);
    }

    public MessageDialog setCancelButton(int i10) {
        this.cancelText = getString(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setOkButton(int i10) {
        this.okText = getString(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setOtherButton(int i10) {
        this.otherText = getString(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setCancelButton(OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.cancelButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public MessageDialog setOkButton(OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.okButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public MessageDialog setOtherButton(OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.otherButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public MessageDialog setCancelButton(CharSequence charSequence, OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.cancelText = charSequence;
        this.cancelButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public MessageDialog setOkButton(CharSequence charSequence, OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.okText = charSequence;
        this.okButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public MessageDialog setOtherButton(CharSequence charSequence, OnDialogButtonClickListener<MessageDialog> onDialogButtonClickListener) {
        this.otherText = charSequence;
        this.otherButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public MessageDialog setTitleIcon(int i10) {
        this.titleIcon = getResources().getDrawable(i10);
        refreshUI();
        return this;
    }

    public MessageDialog setTitleIcon(Drawable drawable) {
        this.titleIcon = drawable;
        refreshUI();
        return this;
    }

    public MessageDialog setCancelButton(CharSequence charSequence) {
        this.cancelText = charSequence;
        refreshUI();
        return this;
    }

    public MessageDialog setOkButton(CharSequence charSequence) {
        this.okText = charSequence;
        refreshUI();
        return this;
    }

    public MessageDialog setOtherButton(CharSequence charSequence) {
        this.otherText = charSequence;
        refreshUI();
        return this;
    }

    public MessageDialog(CharSequence charSequence, CharSequence charSequence2) {
        this.title = charSequence;
        this.message = charSequence2;
    }

    public MessageDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
    }

    public MessageDialog(int i10, int i11, int i12) {
        this.title = getString(i10);
        this.message = getString(i11);
        this.okText = getString(i12);
    }

    public MessageDialog(int i10, int i11) {
        this.title = getString(i10);
        this.message = getString(i11);
    }

    public MessageDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
        this.cancelText = charSequence4;
    }

    public MessageDialog(int i10, int i11, int i12, int i13) {
        this.title = getString(i10);
        this.message = getString(i11);
        this.okText = getString(i12);
        this.cancelText = getString(i13);
    }

    public MessageDialog(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
        this.title = charSequence;
        this.message = charSequence2;
        this.okText = charSequence3;
        this.cancelText = charSequence4;
        this.otherText = charSequence5;
    }

    public MessageDialog() {
    }

    public static MessageDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        MessageDialog messageDialog = new MessageDialog(charSequence, charSequence2, charSequence3);
        messageDialog.show();
        return messageDialog;
    }

    public static MessageDialog show(int i10, int i11, int i12) {
        MessageDialog messageDialog = new MessageDialog(i10, i11, i12);
        messageDialog.show();
        return messageDialog;
    }

    public static MessageDialog show(CharSequence charSequence, CharSequence charSequence2) {
        MessageDialog messageDialog = new MessageDialog(charSequence, charSequence2);
        messageDialog.show();
        return messageDialog;
    }

    public static MessageDialog show(int i10, int i11) {
        MessageDialog messageDialog = new MessageDialog(i10, i11);
        messageDialog.show();
        return messageDialog;
    }

    public static MessageDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4) {
        MessageDialog messageDialog = new MessageDialog(charSequence, charSequence2, charSequence3, charSequence4);
        messageDialog.show();
        return messageDialog;
    }

    public static MessageDialog show(int i10, int i11, int i12, int i13) {
        MessageDialog messageDialog = new MessageDialog(i10, i11, i12, i13);
        messageDialog.show();
        return messageDialog;
    }

    public static MessageDialog show(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, CharSequence charSequence5) {
        MessageDialog messageDialog = new MessageDialog(charSequence, charSequence2, charSequence3, charSequence4, charSequence5);
        messageDialog.show();
        return messageDialog;
    }

    public static MessageDialog show(int i10, int i11, int i12, int i13, int i14) {
        MessageDialog messageDialog = new MessageDialog(i10, i11, i12, i13, i14);
        messageDialog.show();
        return messageDialog;
    }

    public void show(Activity activity) {
        super.beforeShow();
        if (getDialogView() == null) {
            int iLayout = this.style.layout(isLightTheme());
            if (iLayout == 0) {
                iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_material : C11401R.layout.layout_dialogx_material_dark;
            }
            View viewCreateView = createView(iLayout);
            this.dialogImpl = new DialogImpl(viewCreateView);
            if (viewCreateView != null) {
                viewCreateView.setTag(this.f65889me);
            }
            BaseDialog.show(activity, viewCreateView);
            return;
        }
        BaseDialog.show(activity, getDialogView());
    }
}
