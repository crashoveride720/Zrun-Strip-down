package com.kongzue.dialogx.dialogs;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1035j;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.BaseOnDialogClickCallback;
import com.kongzue.dialogx.interfaces.BlurViewType;
import com.kongzue.dialogx.interfaces.BottomDialogSlideEventLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogConvertViewInterface;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXBaseBottomDialog;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnBottomMenuButtonClickListener;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.interfaces.ScrollController;
import com.kongzue.dialogx.util.BottomDialogTouchEventInterceptor;
import com.kongzue.dialogx.util.TextInfo;
import com.kongzue.dialogx.util.views.BottomDialogScrollView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BottomDialog extends BaseDialog implements DialogXBaseBottomDialog {
    public static BaseDialog.BOOLEAN overrideCancelable = null;
    public static int overrideEnterDuration = -1;
    public static int overrideExitDuration = -1;
    protected BaseOnDialogClickCallback cancelButtonClickListener;
    protected CharSequence cancelText;
    protected DialogImpl dialogImpl;
    protected DialogLifecycleCallback<BottomDialog> dialogLifecycleCallback;
    protected DialogXAnimInterface<BottomDialog> dialogXAnimImpl;
    protected boolean hideWithExitAnim;
    protected boolean isHide;
    protected TextInfo menuTextInfo;
    protected CharSequence message;
    protected TextInfo messageTextInfo;
    protected BaseOnDialogClickCallback okButtonClickListener;
    protected CharSequence okText;
    protected OnBackPressedListener<BottomDialog> onBackPressedListener;
    protected OnBackgroundMaskClickListener<BottomDialog> onBackgroundMaskClickListener;
    protected OnBindView<BottomDialog> onBindView;
    protected BaseOnDialogClickCallback otherButtonClickListener;
    protected CharSequence otherText;
    protected BaseDialog.BOOLEAN privateCancelable;
    protected CharSequence title;
    protected Drawable titleIcon;
    protected TextInfo titleTextInfo;
    protected boolean allowInterceptTouch = true;
    protected boolean bottomNonSafetyAreaBySelf = false;
    protected Integer maskColor = null;
    protected boolean bkgInterceptTouch = true;
    protected float backgroundRadius = -1.0f;
    protected BaseDialog.BUTTON_SELECT_RESULT buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.NONE;
    protected boolean scrollableWhenContentLargeThanVisibleRange = true;
    protected TextInfo cancelTextInfo = new TextInfo().setBold(true);
    protected TextInfo okTextInfo = new TextInfo().setBold(true);
    protected TextInfo otherTextInfo = new TextInfo().setBold(true);
    protected float bottomDialogMaxHeight = LlmConfig.TEMPERATURE_MIN;

    /* JADX INFO: renamed from: me */
    protected BottomDialog f65884me = this;

    public class DialogImpl implements DialogConvertViewInterface {
        public MaxRelativeLayout bkg;
        public float bkgEnterAimY = -1.0f;
        private List<View> blurViews;
        private BottomDialogTouchEventInterceptor bottomDialogTouchEventInterceptor;
        public RelativeLayout boxBkg;
        public LinearLayout boxButton;
        public ViewGroup boxCancel;
        public LinearLayout boxContent;
        public RelativeLayout boxCustom;
        public ViewGroup boxList;
        public DialogXBaseRelativeLayout boxRoot;
        public TextView btnSelectNegative;
        public TextView btnSelectOther;
        public TextView btnSelectPositive;
        public View imgSplit;
        public ImageView imgTab;
        public ScrollController scrollView;
        public ImageView splitSelectOther;
        public ImageView splitSelectPositive;
        public TextView txtDialogTip;
        public TextView txtDialogTitle;

        public DialogImpl(View view) {
            if (view == null) {
                return;
            }
            BottomDialog.this.setDialogView(view);
            this.boxRoot = (DialogXBaseRelativeLayout) view.findViewById(C11401R.id.box_root);
            this.boxBkg = (RelativeLayout) view.findViewById(C11401R.id.box_bkg);
            this.bkg = (MaxRelativeLayout) view.findViewById(C11401R.id.bkg);
            this.imgTab = (ImageView) view.findViewById(C11401R.id.img_tab);
            this.txtDialogTitle = (TextView) view.findViewById(C11401R.id.txt_dialog_title);
            this.scrollView = (ScrollController) view.findViewById(C11401R.id.scrollView);
            this.boxContent = (LinearLayout) view.findViewById(C11401R.id.box_content);
            this.txtDialogTip = (TextView) view.findViewById(C11401R.id.txt_dialog_tip);
            this.imgSplit = view.findViewWithTag("split");
            this.boxList = (ViewGroup) view.findViewById(C11401R.id.box_list);
            this.boxCustom = (RelativeLayout) view.findViewById(C11401R.id.box_custom);
            if (!BottomDialog.this.scrollableWhenContentLargeThanVisibleRange) {
                ViewGroup viewGroup = (ViewGroup) this.txtDialogTitle.getParent();
                ((ViewGroup) this.boxContent.getParent()).removeView(this.boxContent);
                viewGroup.addView(this.boxContent, 1, new ViewGroup.LayoutParams(-1, -2));
            }
            this.boxCancel = (ViewGroup) view.findViewWithTag("cancelBox");
            this.boxButton = (LinearLayout) view.findViewById(C11401R.id.box_button);
            this.btnSelectNegative = (TextView) view.findViewById(C11401R.id.btn_selectNegative);
            this.btnSelectOther = (TextView) view.findViewById(C11401R.id.btn_selectOther);
            this.btnSelectPositive = (TextView) view.findViewById(C11401R.id.btn_selectPositive);
            this.splitSelectPositive = (ImageView) view.findViewWithTag("imgPositiveButtonSplit");
            this.splitSelectOther = (ImageView) view.findViewWithTag("imgOtherButtonSplit");
            this.blurViews = BottomDialog.this.findAllBlurView(view);
            init();
            BottomDialog.this.dialogImpl = this;
            refreshView();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void doDismiss(View view) {
            if (view != null) {
                view.setEnabled(false);
            }
            if (BottomDialog.this.getOwnActivity() == null || ((BaseDialog) BottomDialog.this).dismissAnimFlag || getDialogXAnimImpl() == null) {
                return;
            }
            ((BaseDialog) BottomDialog.this).dismissAnimFlag = true;
            getDialogXAnimImpl().doExitAnim(BottomDialog.this, this.bkg);
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.11
                @Override // java.lang.Runnable
                public void run() {
                    DialogXBaseRelativeLayout dialogXBaseRelativeLayout = DialogImpl.this.boxRoot;
                    if (dialogXBaseRelativeLayout != null) {
                        dialogXBaseRelativeLayout.setVisibility(8);
                    }
                    BaseDialog.dismiss(BottomDialog.this.getDialogView());
                }
            }, getExitAnimationDuration());
        }

        public BottomDialogTouchEventInterceptor getBottomDialogTouchEventInterceptor() {
            return this.bottomDialogTouchEventInterceptor;
        }

        public DialogXAnimInterface<BottomDialog> getDialogXAnimImpl() {
            BottomDialog bottomDialog = BottomDialog.this;
            if (bottomDialog.dialogXAnimImpl == null) {
                bottomDialog.dialogXAnimImpl = new DialogXAnimInterface<BottomDialog>() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.12
                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doExitAnim(BottomDialog bottomDialog2, ViewGroup viewGroup) {
                        long exitAnimationDuration = DialogImpl.this.getExitAnimationDuration();
                        RelativeLayout relativeLayout = DialogImpl.this.boxBkg;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), DialogImpl.this.boxBkg.getHeight());
                        objectAnimatorOfFloat.setDuration(exitAnimationDuration);
                        objectAnimatorOfFloat.start();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, LlmConfig.TEMPERATURE_MIN);
                        valueAnimatorOfFloat.setDuration(exitAnimationDuration);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.12.2
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            }
                        });
                        valueAnimatorOfFloat.start();
                    }

                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doShowAnim(BottomDialog bottomDialog2, ViewGroup viewGroup) {
                        long enterAnimationDuration = DialogImpl.this.getEnterAnimationDuration();
                        boolean zIsAllowInterceptTouch = bottomDialog2.isAllowInterceptTouch();
                        DialogImpl dialogImpl = DialogImpl.this;
                        float height = LlmConfig.TEMPERATURE_MIN;
                        if (zIsAllowInterceptTouch) {
                            float f10 = BottomDialog.this.bottomDialogMaxHeight;
                            if (f10 > LlmConfig.TEMPERATURE_MIN && f10 <= 1.0f) {
                                float height2 = dialogImpl.boxBkg.getHeight();
                                DialogImpl dialogImpl2 = DialogImpl.this;
                                height = height2 - (BottomDialog.this.bottomDialogMaxHeight * dialogImpl2.boxBkg.getHeight());
                            } else if (f10 > 1.0f) {
                                height = dialogImpl.boxBkg.getHeight() - BottomDialog.this.bottomDialogMaxHeight;
                            }
                        } else {
                            float f11 = BottomDialog.this.bottomDialogMaxHeight;
                            if (f11 > LlmConfig.TEMPERATURE_MIN && f11 <= 1.0f) {
                                float height3 = dialogImpl.boxBkg.getHeight();
                                DialogImpl dialogImpl3 = DialogImpl.this;
                                height = height3 - (BottomDialog.this.bottomDialogMaxHeight * dialogImpl3.boxBkg.getHeight());
                            } else if (f11 > 1.0f) {
                                height = dialogImpl.boxBkg.getHeight() - BottomDialog.this.bottomDialogMaxHeight;
                            }
                            DialogImpl.this.boxBkg.setPadding(0, 0, 0, (int) height);
                        }
                        DialogImpl dialogImpl4 = DialogImpl.this;
                        RelativeLayout relativeLayout = dialogImpl4.boxBkg;
                        float measuredHeight = BottomDialog.this.getRootFrameLayout().getMeasuredHeight();
                        DialogImpl dialogImpl5 = DialogImpl.this;
                        float f12 = dialogImpl5.boxRoot.getUnsafePlace().top + height;
                        dialogImpl5.bkgEnterAimY = f12;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", measuredHeight, f12);
                        objectAnimatorOfFloat.setDuration(enterAnimationDuration);
                        objectAnimatorOfFloat.setAutoCancel(true);
                        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(2.0f));
                        objectAnimatorOfFloat.start();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
                        valueAnimatorOfFloat.setDuration(enterAnimationDuration);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.12.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            }
                        });
                        valueAnimatorOfFloat.start();
                    }
                };
            }
            return BottomDialog.this.dialogXAnimImpl;
        }

        public long getEnterAnimationDuration() {
            int i10 = BottomDialog.overrideEnterDuration;
            return ((BaseDialog) BottomDialog.this).enterAnimDuration >= 0 ? ((BaseDialog) BottomDialog.this).enterAnimDuration : i10 >= 0 ? i10 : 300L;
        }

        public long getExitAnimationDuration() {
            int i10 = BottomDialog.overrideExitDuration;
            return ((BaseDialog) BottomDialog.this).exitAnimDuration != -1 ? ((BaseDialog) BottomDialog.this).exitAnimDuration : i10 >= 0 ? i10 : 300L;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void init() {
            BottomDialog bottomDialog = BottomDialog.this;
            bottomDialog.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.NONE;
            if (bottomDialog.titleTextInfo == null) {
                bottomDialog.titleTextInfo = DialogX.titleTextInfo;
            }
            if (bottomDialog.messageTextInfo == null) {
                bottomDialog.messageTextInfo = DialogX.messageTextInfo;
            }
            if (bottomDialog.okTextInfo == null) {
                bottomDialog.okTextInfo = DialogX.okButtonTextInfo;
            }
            if (bottomDialog.okTextInfo == null) {
                bottomDialog.okTextInfo = DialogX.buttonTextInfo;
            }
            if (bottomDialog.cancelTextInfo == null) {
                bottomDialog.cancelTextInfo = DialogX.buttonTextInfo;
            }
            if (bottomDialog.otherTextInfo == null) {
                bottomDialog.otherTextInfo = DialogX.buttonTextInfo;
            }
            if (((BaseDialog) bottomDialog).backgroundColor == null) {
                ((BaseDialog) BottomDialog.this).backgroundColor = DialogX.backgroundColor;
            }
            BottomDialog bottomDialog2 = BottomDialog.this;
            if (bottomDialog2.cancelText == null) {
                bottomDialog2.cancelText = DialogX.cancelButtonText;
            }
            this.txtDialogTitle.getPaint().setFakeBoldText(true);
            TextView textView = this.btnSelectNegative;
            if (textView != null) {
                textView.getPaint().setFakeBoldText(true);
            }
            TextView textView2 = this.btnSelectPositive;
            if (textView2 != null) {
                textView2.getPaint().setFakeBoldText(true);
            }
            TextView textView3 = this.btnSelectOther;
            if (textView3 != null) {
                textView3.getPaint().setFakeBoldText(true);
            }
            this.boxBkg.setY(BottomDialog.this.getRootFrameLayout().getMeasuredHeight());
            this.bkg.setMaxWidth(BottomDialog.this.getMaxWidth());
            this.bkg.setMaxHeight(BottomDialog.this.getMaxHeight());
            this.bkg.setMinimumWidth(BottomDialog.this.getMinWidth());
            this.bkg.setMinimumHeight(BottomDialog.this.getMinHeight());
            this.boxRoot.setParentDialog(BottomDialog.this.f65884me);
            this.boxRoot.setOnLifecycleCallBack(new DialogXBaseRelativeLayout.OnLifecycleCallBack() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.1
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onDismiss() {
                    ((BaseDialog) BottomDialog.this).isShow = false;
                    BottomDialog.this.getDialogLifecycleCallback().onDismiss(BottomDialog.this.f65884me);
                    BottomDialog bottomDialog3 = BottomDialog.this;
                    bottomDialog3.onDismiss(bottomDialog3.f65884me);
                    DialogImpl dialogImpl = DialogImpl.this;
                    BottomDialog.this.dialogImpl = null;
                    dialogImpl.bottomDialogTouchEventInterceptor = null;
                    BottomDialog bottomDialog4 = BottomDialog.this;
                    bottomDialog4.dialogLifecycleCallback = null;
                    bottomDialog4.setLifecycleState(AbstractC1035j.b.DESTROYED);
                    System.gc();
                }

                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onShow() {
                    ((BaseDialog) BottomDialog.this).isShow = true;
                    ((BaseDialog) BottomDialog.this).preShow = false;
                    BottomDialog.this.setLifecycleState(AbstractC1035j.b.CREATED);
                    BottomDialog.this.getDialogLifecycleCallback().onShow(BottomDialog.this.f65884me);
                    BottomDialog bottomDialog3 = BottomDialog.this;
                    bottomDialog3.onShow(bottomDialog3.f65884me);
                    BottomDialog.this.onDialogShow();
                    BottomDialog.this.refreshUI();
                }
            });
            TextView textView4 = this.btnSelectNegative;
            if (textView4 != null) {
                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        BottomDialog bottomDialog3 = BottomDialog.this;
                        bottomDialog3.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.BUTTON_CANCEL;
                        BaseOnDialogClickCallback baseOnDialogClickCallback = bottomDialog3.cancelButtonClickListener;
                        if (baseOnDialogClickCallback == null) {
                            bottomDialog3.dismiss();
                            return;
                        }
                        if (baseOnDialogClickCallback instanceof OnDialogButtonClickListener) {
                            if (((OnDialogButtonClickListener) baseOnDialogClickCallback).onClick(bottomDialog3.f65884me, view)) {
                                return;
                            }
                            BottomDialog.this.dismiss();
                        } else {
                            if (!(baseOnDialogClickCallback instanceof OnBottomMenuButtonClickListener) || ((OnBottomMenuButtonClickListener) baseOnDialogClickCallback).onClick(bottomDialog3.f65884me, view)) {
                                return;
                            }
                            BottomDialog.this.dismiss();
                        }
                    }
                });
            }
            TextView textView5 = this.btnSelectOther;
            if (textView5 != null) {
                textView5.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        BottomDialog bottomDialog3 = BottomDialog.this;
                        bottomDialog3.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.BUTTON_OTHER;
                        BaseOnDialogClickCallback baseOnDialogClickCallback = bottomDialog3.otherButtonClickListener;
                        if (baseOnDialogClickCallback == null) {
                            bottomDialog3.dismiss();
                            return;
                        }
                        if (baseOnDialogClickCallback instanceof OnDialogButtonClickListener) {
                            if (((OnDialogButtonClickListener) baseOnDialogClickCallback).onClick(bottomDialog3.f65884me, view)) {
                                return;
                            }
                            BottomDialog.this.dismiss();
                        } else {
                            if (!(baseOnDialogClickCallback instanceof OnBottomMenuButtonClickListener) || ((OnBottomMenuButtonClickListener) baseOnDialogClickCallback).onClick(bottomDialog3.f65884me, view)) {
                                return;
                            }
                            BottomDialog.this.dismiss();
                        }
                    }
                });
            }
            TextView textView6 = this.btnSelectPositive;
            if (textView6 != null) {
                textView6.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        BottomDialog bottomDialog3 = BottomDialog.this;
                        bottomDialog3.buttonSelectResult = BaseDialog.BUTTON_SELECT_RESULT.BUTTON_OK;
                        BaseOnDialogClickCallback baseOnDialogClickCallback = bottomDialog3.okButtonClickListener;
                        if (baseOnDialogClickCallback == null) {
                            bottomDialog3.dismiss();
                            return;
                        }
                        if (baseOnDialogClickCallback instanceof OnDialogButtonClickListener) {
                            if (((OnDialogButtonClickListener) baseOnDialogClickCallback).onClick(bottomDialog3.f65884me, view)) {
                                return;
                            }
                            BottomDialog.this.dismiss();
                        } else {
                            if (!(baseOnDialogClickCallback instanceof OnBottomMenuButtonClickListener) || ((OnBottomMenuButtonClickListener) baseOnDialogClickCallback).onClick(bottomDialog3.f65884me, view)) {
                                return;
                            }
                            BottomDialog.this.dismiss();
                        }
                    }
                });
            }
            if (this.imgSplit != null) {
                int iOverrideMenuDividerDrawableRes = ((BaseDialog) BottomDialog.this).style.overrideBottomDialogRes().overrideMenuDividerDrawableRes(BottomDialog.this.isLightTheme());
                int iOverrideMenuDividerHeight = ((BaseDialog) BottomDialog.this).style.overrideBottomDialogRes().overrideMenuDividerHeight(BottomDialog.this.isLightTheme());
                if (iOverrideMenuDividerDrawableRes != 0) {
                    this.imgSplit.setBackgroundResource(iOverrideMenuDividerDrawableRes);
                }
                if (iOverrideMenuDividerHeight != 0) {
                    ViewGroup.LayoutParams layoutParams = this.imgSplit.getLayoutParams();
                    layoutParams.height = iOverrideMenuDividerHeight;
                    this.imgSplit.setLayoutParams(layoutParams);
                }
            }
            this.boxRoot.setOnBackPressedListener(new DialogXBaseRelativeLayout.PrivateBackPressedListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.5
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.PrivateBackPressedListener
                public boolean onBackPressed() {
                    BottomDialog bottomDialog3 = BottomDialog.this;
                    OnBackPressedListener<BottomDialog> onBackPressedListener = bottomDialog3.onBackPressedListener;
                    if (onBackPressedListener != null) {
                        if (!onBackPressedListener.onBackPressed(bottomDialog3.f65884me)) {
                            return true;
                        }
                        BottomDialog.this.dismiss();
                        return true;
                    }
                    if (!bottomDialog3.isCancelable()) {
                        return true;
                    }
                    BottomDialog.this.dismiss();
                    return true;
                }
            });
            this.boxBkg.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.6
                @Override // java.lang.Runnable
                public void run() {
                    Integer colorNullable;
                    Float floatStyleAttr;
                    DialogXAnimInterface<BottomDialog> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doShowAnim(BottomDialog.this, dialogImpl.bkg);
                    if (((BaseDialog) BottomDialog.this).style.messageDialogBlurSettings() != null) {
                        BottomDialog bottomDialog3 = BottomDialog.this;
                        colorNullable = bottomDialog3.getColorNullable(bottomDialog3.getIntStyleAttr(Integer.valueOf(((BaseDialog) bottomDialog3).style.messageDialogBlurSettings().blurForwardColorRes(BottomDialog.this.isLightTheme()))));
                        BottomDialog bottomDialog4 = BottomDialog.this;
                        floatStyleAttr = bottomDialog4.getFloatStyleAttr(Float.valueOf(((BaseDialog) bottomDialog4).style.messageDialogBlurSettings().blurBackgroundRoundRadiusPx()));
                    } else {
                        colorNullable = null;
                        floatStyleAttr = null;
                    }
                    if (DialogImpl.this.blurViews != null) {
                        Iterator it = DialogImpl.this.blurViews.iterator();
                        while (it.hasNext()) {
                            BlurViewType blurViewType = (BlurViewType) ((View) it.next());
                            blurViewType.setOverlayColor(((BaseDialog) BottomDialog.this).backgroundColor == null ? colorNullable : ((BaseDialog) BottomDialog.this).backgroundColor);
                            blurViewType.setRadiusPx(floatStyleAttr);
                        }
                    }
                }
            });
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    DialogImpl dialogImpl = DialogImpl.this;
                    BottomDialog bottomDialog3 = BottomDialog.this;
                    dialogImpl.bottomDialogTouchEventInterceptor = new BottomDialogTouchEventInterceptor(bottomDialog3.f65884me, bottomDialog3.dialogImpl);
                }
            }, getEnterAnimationDuration());
            BottomDialog.this.onDialogInit();
        }

        public void preDismiss() {
            if (BottomDialog.this.isCancelable()) {
                if (!(BottomDialog.this.getDialogLifecycleCallback() instanceof BottomDialogSlideEventLifecycleCallback)) {
                    doDismiss(this.boxRoot);
                    return;
                } else {
                    if (((BottomDialogSlideEventLifecycleCallback) BottomDialog.this.getDialogLifecycleCallback()).onSlideClose(BottomDialog.this.f65884me)) {
                        return;
                    }
                    doDismiss(this.boxRoot);
                    return;
                }
            }
            int i10 = BottomDialog.overrideExitDuration;
            long j10 = i10 >= 0 ? i10 : 300L;
            if (((BaseDialog) BottomDialog.this).exitAnimDuration >= 0) {
                j10 = ((BaseDialog) BottomDialog.this).exitAnimDuration;
            }
            RelativeLayout relativeLayout = this.boxBkg;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(relativeLayout, "y", relativeLayout.getY(), this.boxRoot.getUnsafePlace().top);
            objectAnimatorOfFloat.setDuration(j10);
            objectAnimatorOfFloat.start();
        }

        public void reBuild() {
            init();
            BottomDialog.this.dialogImpl = this;
            refreshView();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void refreshView() {
            if (this.boxRoot == null || BottomDialog.this.getOwnActivity() == null) {
                return;
            }
            this.boxRoot.setRootPadding(((BaseDialog) BottomDialog.this).screenPaddings[0], ((BaseDialog) BottomDialog.this).screenPaddings[1], ((BaseDialog) BottomDialog.this).screenPaddings[2], ((BaseDialog) BottomDialog.this).screenPaddings[3]);
            if (((BaseDialog) BottomDialog.this).backgroundColor != null) {
                BottomDialog bottomDialog = BottomDialog.this;
                bottomDialog.tintColor(this.bkg, ((BaseDialog) bottomDialog).backgroundColor.intValue());
                BottomDialog bottomDialog2 = BottomDialog.this;
                bottomDialog2.tintColor(this.btnSelectOther, ((BaseDialog) bottomDialog2).backgroundColor.intValue());
                BottomDialog bottomDialog3 = BottomDialog.this;
                bottomDialog3.tintColor(this.btnSelectNegative, ((BaseDialog) bottomDialog3).backgroundColor.intValue());
                BottomDialog bottomDialog4 = BottomDialog.this;
                bottomDialog4.tintColor(this.btnSelectPositive, ((BaseDialog) bottomDialog4).backgroundColor.intValue());
                List<View> list = this.blurViews;
                if (list != null) {
                    Iterator<View> it = list.iterator();
                    while (it.hasNext()) {
                        ((BlurViewType) ((View) it.next())).setOverlayColor(((BaseDialog) BottomDialog.this).backgroundColor);
                    }
                }
            }
            BottomDialog bottomDialog5 = BottomDialog.this;
            bottomDialog5.showText(this.txtDialogTitle, bottomDialog5.title);
            BottomDialog bottomDialog6 = BottomDialog.this;
            bottomDialog6.showText(this.txtDialogTip, bottomDialog6.message);
            BaseDialog.useTextInfo(this.txtDialogTitle, BottomDialog.this.titleTextInfo);
            BaseDialog.useTextInfo(this.txtDialogTip, BottomDialog.this.messageTextInfo);
            BaseDialog.useTextInfo(this.btnSelectNegative, BottomDialog.this.cancelTextInfo);
            BaseDialog.useTextInfo(this.btnSelectOther, BottomDialog.this.otherTextInfo);
            BaseDialog.useTextInfo(this.btnSelectPositive, BottomDialog.this.okTextInfo);
            if (BottomDialog.this.titleIcon != null) {
                int textSize = (int) this.txtDialogTitle.getTextSize();
                BottomDialog.this.titleIcon.setBounds(0, 0, textSize, textSize);
                this.txtDialogTitle.setCompoundDrawablePadding(BottomDialog.this.dip2px(10.0f));
                this.txtDialogTitle.setCompoundDrawables(BottomDialog.this.titleIcon, null, null, null);
            }
            BottomDialog bottomDialog7 = BottomDialog.this;
            if (bottomDialog7.bkgInterceptTouch) {
                boolean zIsCancelable = bottomDialog7.isCancelable();
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.boxRoot;
                if (zIsCancelable) {
                    dialogXBaseRelativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.8
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            BottomDialog bottomDialog8 = BottomDialog.this;
                            OnBackgroundMaskClickListener<BottomDialog> onBackgroundMaskClickListener = bottomDialog8.onBackgroundMaskClickListener;
                            if (onBackgroundMaskClickListener == null || !onBackgroundMaskClickListener.onClick(bottomDialog8.f65884me, view)) {
                                DialogImpl.this.doDismiss(view);
                            }
                        }
                    });
                } else {
                    dialogXBaseRelativeLayout.setOnClickListener(null);
                }
            } else {
                this.boxRoot.setClickable(false);
            }
            this.boxBkg.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.9
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogImpl.this.boxRoot.callOnClick();
                }
            });
            if (BottomDialog.this.backgroundRadius > -1.0f) {
                GradientDrawable gradientDrawable = (GradientDrawable) this.bkg.getBackground();
                if (gradientDrawable != null) {
                    float f10 = BottomDialog.this.backgroundRadius;
                    gradientDrawable.setCornerRadii(new float[]{f10, f10, f10, f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN});
                }
                this.bkg.setOutlineProvider(new ViewOutlineProvider() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.DialogImpl.10
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = view.getWidth();
                        float height = view.getHeight();
                        float f11 = BottomDialog.this.backgroundRadius;
                        outline.setRoundRect(0, 0, width, (int) (height + f11), f11);
                    }
                });
                this.bkg.setClipToOutline(true);
                List<View> list2 = this.blurViews;
                if (list2 != null) {
                    Iterator<View> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((BlurViewType) ((View) it2.next())).setRadiusPx(Float.valueOf(BottomDialog.this.backgroundRadius));
                    }
                }
            }
            if (BottomDialog.this.maskColor != null) {
                this.boxRoot.setBackground(new ColorDrawable(BottomDialog.this.maskColor.intValue()));
            }
            OnBindView<BottomDialog> onBindView = BottomDialog.this.onBindView;
            if (onBindView != null && onBindView.getCustomView() != null) {
                BottomDialog bottomDialog8 = BottomDialog.this;
                bottomDialog8.onBindView.bindParent(this.boxCustom, bottomDialog8.f65884me);
                if (BottomDialog.this.onBindView.getCustomView() instanceof ScrollController) {
                    ScrollController scrollController = this.scrollView;
                    if (scrollController instanceof BottomDialogScrollView) {
                        ((BottomDialogScrollView) scrollController).setVerticalScrollBarEnabled(false);
                    }
                    this.scrollView = (ScrollController) BottomDialog.this.onBindView.getCustomView();
                } else {
                    KeyEvent.Callback callbackFindViewWithTag = BottomDialog.this.onBindView.getCustomView().findViewWithTag("ScrollController");
                    if (callbackFindViewWithTag instanceof ScrollController) {
                        ScrollController scrollController2 = this.scrollView;
                        if (scrollController2 instanceof BottomDialogScrollView) {
                            ((BottomDialogScrollView) scrollController2).setVerticalScrollBarEnabled(false);
                        }
                        this.scrollView = (ScrollController) callbackFindViewWithTag;
                    }
                }
            }
            if (BottomDialog.this.isAllowInterceptTouch() && BottomDialog.this.isCancelable()) {
                ImageView imageView = this.imgTab;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            } else {
                ImageView imageView2 = this.imgTab;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
            BottomDialogTouchEventInterceptor bottomDialogTouchEventInterceptor = this.bottomDialogTouchEventInterceptor;
            if (bottomDialogTouchEventInterceptor != null) {
                bottomDialogTouchEventInterceptor.refresh(BottomDialog.this.f65884me, this);
            }
            if (this.imgSplit != null) {
                if (this.txtDialogTitle.getVisibility() == 0 || this.txtDialogTip.getVisibility() == 0) {
                    this.imgSplit.setVisibility(0);
                } else {
                    this.imgSplit.setVisibility(8);
                }
            }
            if (this.boxCancel != null) {
                boolean zIsNull = BaseDialog.isNull(BottomDialog.this.cancelText);
                ViewGroup viewGroup = this.boxCancel;
                if (zIsNull) {
                    viewGroup.setVisibility(8);
                } else {
                    viewGroup.setVisibility(0);
                }
            }
            BottomDialog bottomDialog9 = BottomDialog.this;
            bottomDialog9.showText(this.btnSelectPositive, bottomDialog9.okText);
            BottomDialog bottomDialog10 = BottomDialog.this;
            bottomDialog10.showText(this.btnSelectNegative, bottomDialog10.cancelText);
            BottomDialog bottomDialog11 = BottomDialog.this;
            bottomDialog11.showText(this.btnSelectOther, bottomDialog11.otherText);
            ImageView imageView3 = this.splitSelectPositive;
            if (imageView3 != null) {
                imageView3.setVisibility(this.btnSelectPositive.getVisibility());
            }
            ImageView imageView4 = this.splitSelectOther;
            if (imageView4 != null) {
                imageView4.setVisibility(this.btnSelectOther.getVisibility());
            }
            BottomDialog.this.onDialogRefreshUI();
        }
    }

    public BottomDialog(int i10, int i11, OnBindView<BottomDialog> onBindView) {
        this.title = getString(i10);
        this.message = getString(i11);
        this.onBindView = onBindView;
    }

    public static BottomDialog build(DialogXStyle dialogXStyle) {
        return new BottomDialog().setStyle(dialogXStyle);
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public void dismiss() {
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.2
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = BottomDialog.this.dialogImpl;
                if (dialogImpl == null) {
                    return;
                }
                dialogImpl.doDismiss(null);
            }
        });
    }

    public int getBackgroundColor() {
        return this.backgroundColor.intValue();
    }

    public float getBottomDialogMaxHeight() {
        return this.bottomDialogMaxHeight;
    }

    public BaseDialog.BUTTON_SELECT_RESULT getButtonSelectResult() {
        return this.buttonSelectResult;
    }

    public CharSequence getCancelButton() {
        return this.cancelText;
    }

    public OnDialogButtonClickListener<BottomDialog> getCancelButtonClickListener() {
        return (OnDialogButtonClickListener) this.cancelButtonClickListener;
    }

    public TextInfo getCancelTextInfo() {
        return this.cancelTextInfo;
    }

    public View getCustomView() {
        OnBindView<BottomDialog> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    public DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    public DialogLifecycleCallback<BottomDialog> getDialogLifecycleCallback() {
        DialogLifecycleCallback<BottomDialog> dialogLifecycleCallback = this.dialogLifecycleCallback;
        return dialogLifecycleCallback == null ? new DialogLifecycleCallback<BottomDialog>() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.3
        } : dialogLifecycleCallback;
    }

    public DialogXAnimInterface<BottomDialog> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    public long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    public long getExitAnimDuration() {
        return this.exitAnimDuration;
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

    public TextInfo getOkTextInfo() {
        return this.okTextInfo;
    }

    public OnBackPressedListener<BottomDialog> getOnBackPressedListener() {
        return this.onBackPressedListener;
    }

    public OnBackgroundMaskClickListener<BottomDialog> getOnBackgroundMaskClickListener() {
        return this.onBackgroundMaskClickListener;
    }

    public CharSequence getOtherButton() {
        return this.otherText;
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
            getDialogImpl().getDialogXAnimImpl().doExitAnim(this.f65884me, getDialogImpl().bkg);
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.4
                @Override // java.lang.Runnable
                public void run() {
                    if (BottomDialog.this.getDialogView() != null) {
                        BottomDialog.this.getDialogView().setVisibility(8);
                    }
                }
            }, getDialogImpl().getExitAnimationDuration());
        }
    }

    public boolean isAllowInterceptTouch() {
        return this.style.overrideBottomDialogRes() != null && this.allowInterceptTouch && this.style.overrideBottomDialogRes().touchSlide();
    }

    public boolean isBkgInterceptTouch() {
        return this.bkgInterceptTouch;
    }

    @Override // com.kongzue.dialogx.interfaces.DialogXBaseBottomDialog
    public boolean isBottomNonSafetyAreaBySelf() {
        return this.bottomNonSafetyAreaBySelf;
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

    public boolean isScrollableWhenContentLargeThanVisibleRange() {
        return this.scrollableWhenContentLargeThanVisibleRange;
    }

    public void onDismiss(BottomDialog bottomDialog) {
    }

    public void onShow(BottomDialog bottomDialog) {
    }

    public void refreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.BottomDialog.1
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = BottomDialog.this.dialogImpl;
                if (dialogImpl != null) {
                    dialogImpl.refreshView();
                }
            }
        });
    }

    public BottomDialog removeCustomView() {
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
        if (getDialogImpl().boxList != null) {
            getDialogImpl().boxList.removeAllViews();
        }
        int iOverrideDialogLayout = isLightTheme() ? C11401R.layout.layout_dialogx_bottom_material : C11401R.layout.layout_dialogx_bottom_material_dark;
        if (this.style.overrideBottomDialogRes() != null) {
            iOverrideDialogLayout = this.style.overrideBottomDialogRes().overrideDialogLayout(isLightTheme());
        }
        this.enterAnimDuration = 0L;
        View viewCreateView = createView(iOverrideDialogLayout);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65884me);
        }
        BaseDialog.show(viewCreateView);
    }

    public BottomDialog setAllowInterceptTouch(boolean z10) {
        this.allowInterceptTouch = z10;
        return this;
    }

    public BottomDialog setBackgroundColor(int i10) {
        this.backgroundColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setBackgroundColorRes(int i10) {
        this.backgroundColor = Integer.valueOf(getColor(i10));
        refreshUI();
        return this;
    }

    public BottomDialog setBkgInterceptTouch(boolean z10) {
        this.bkgInterceptTouch = z10;
        return this;
    }

    public BottomDialog setBottomDialogMaxHeight(float f10) {
        this.bottomDialogMaxHeight = f10;
        return this;
    }

    public BottomDialog setBottomNonSafetyAreaBySelf(boolean z10) {
        this.bottomNonSafetyAreaBySelf = z10;
        return this;
    }

    public BottomDialog setCancelButton(int i10, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.cancelText = getString(i10);
        this.cancelButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public BottomDialog setCancelButtonClickListener(OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.cancelButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public BottomDialog setCancelTextInfo(TextInfo textInfo) {
        this.cancelTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public BottomDialog setCancelable(boolean z10) {
        this.privateCancelable = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        refreshUI();
        return this;
    }

    public BottomDialog setCustomView(OnBindView<BottomDialog> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    public BottomDialog setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    public BottomDialog setDialogLifecycleCallback(DialogLifecycleCallback<BottomDialog> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65884me);
        }
        return this;
    }

    public BottomDialog setDialogXAnimImpl(DialogXAnimInterface<BottomDialog> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    public BottomDialog setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    public BottomDialog setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    public BottomDialog setMaskColor(int i10) {
        this.maskColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setMaxHeight(int i10) {
        this.maxHeight = i10;
        refreshUI();
        return this;
    }

    public BottomDialog setMaxWidth(int i10) {
        this.maxWidth = i10;
        refreshUI();
        return this;
    }

    public BottomDialog setMessage(int i10) {
        this.message = getString(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setMessageTextInfo(TextInfo textInfo) {
        this.messageTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public BottomDialog setMinHeight(int i10) {
        this.minHeight = i10;
        refreshUI();
        return this;
    }

    public BottomDialog setMinWidth(int i10) {
        this.minWidth = i10;
        refreshUI();
        return this;
    }

    public BottomDialog setOkButton(int i10, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.okText = getString(i10);
        this.okButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public BottomDialog setOkTextInfo(TextInfo textInfo) {
        this.okTextInfo = textInfo;
        return this;
    }

    public BottomDialog setOnBackPressedListener(OnBackPressedListener<BottomDialog> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        refreshUI();
        return this;
    }

    public BottomDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<BottomDialog> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        return this;
    }

    public BottomDialog setOtherButton(int i10, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.otherText = getString(i10);
        this.otherButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public BottomDialog setOtherTextInfo(TextInfo textInfo) {
        this.otherTextInfo = textInfo;
        return this;
    }

    public BottomDialog setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    public BottomDialog setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public BottomDialog setScrollableWhenContentLargeThanVisibleRange(boolean z10) {
        this.scrollableWhenContentLargeThanVisibleRange = z10;
        return this;
    }

    public BottomDialog setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    public BottomDialog setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    public BottomDialog setTitle(int i10) {
        this.title = getString(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setTitleIcon(Bitmap bitmap) {
        this.titleIcon = new BitmapDrawable(getResources(), bitmap);
        refreshUI();
        return this;
    }

    public BottomDialog setTitleTextInfo(TextInfo textInfo) {
        this.titleTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public BottomDialog show() {
        if (this.isHide && getDialogView() != null && this.isShow) {
            if (!this.hideWithExitAnim || getDialogImpl() == null) {
                getDialogView().setVisibility(0);
                return this;
            }
            getDialogView().setVisibility(0);
            getDialogImpl().getDialogXAnimImpl().doShowAnim(this.f65884me, getDialogImpl().bkg);
            return this;
        }
        super.beforeShow();
        if (getDialogView() != null) {
            BaseDialog.show(getDialogView());
            return this;
        }
        int iOverrideDialogLayout = isLightTheme() ? C11401R.layout.layout_dialogx_bottom_material : C11401R.layout.layout_dialogx_bottom_material_dark;
        if (this.style.overrideBottomDialogRes() != null) {
            iOverrideDialogLayout = this.style.overrideBottomDialogRes().overrideDialogLayout(isLightTheme());
        }
        View viewCreateView = createView(iOverrideDialogLayout);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65884me);
        }
        BaseDialog.show(viewCreateView);
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void shutdown() {
        dismiss();
    }

    public static BottomDialog build() {
        return new BottomDialog();
    }

    public BottomDialog setMessage(CharSequence charSequence) {
        this.message = charSequence;
        refreshUI();
        return this;
    }

    public BottomDialog setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public BottomDialog setTitle(CharSequence charSequence) {
        this.title = charSequence;
        refreshUI();
        return this;
    }

    public static BottomDialog build(OnBindView<BottomDialog> onBindView) {
        return new BottomDialog().setCustomView(onBindView);
    }

    public BottomDialog setCancelButton(int i10) {
        this.cancelText = getString(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setOkButton(int i10) {
        this.okText = getString(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setOtherButton(int i10) {
        this.otherText = getString(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setCancelButton(OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.cancelButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public BottomDialog setOkButton(OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.okButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public BottomDialog setOtherButton(OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.otherButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public BottomDialog setCancelButton(CharSequence charSequence, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.cancelText = charSequence;
        this.cancelButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public BottomDialog setOkButton(CharSequence charSequence, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.okText = charSequence;
        this.okButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public BottomDialog setOtherButton(CharSequence charSequence, OnDialogButtonClickListener<BottomDialog> onDialogButtonClickListener) {
        this.otherText = charSequence;
        this.otherButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public BottomDialog setTitleIcon(int i10) {
        this.titleIcon = getResources().getDrawable(i10);
        refreshUI();
        return this;
    }

    public BottomDialog setTitleIcon(Drawable drawable) {
        this.titleIcon = drawable;
        refreshUI();
        return this;
    }

    public BottomDialog setCancelButton(CharSequence charSequence) {
        this.cancelText = charSequence;
        refreshUI();
        return this;
    }

    public BottomDialog setOkButton(CharSequence charSequence) {
        this.okText = charSequence;
        refreshUI();
        return this;
    }

    public BottomDialog setOtherButton(CharSequence charSequence) {
        this.otherText = charSequence;
        refreshUI();
        return this;
    }

    public BottomDialog(CharSequence charSequence, CharSequence charSequence2) {
        this.title = charSequence;
        this.message = charSequence2;
    }

    public BottomDialog(int i10, int i11) {
        this.title = getString(i10);
        this.message = getString(i11);
    }

    public BottomDialog(CharSequence charSequence, CharSequence charSequence2, OnBindView<BottomDialog> onBindView) {
        this.title = charSequence;
        this.message = charSequence2;
        this.onBindView = onBindView;
    }

    public BottomDialog() {
    }

    public static BottomDialog show(CharSequence charSequence, CharSequence charSequence2) {
        BottomDialog bottomDialog = new BottomDialog(charSequence, charSequence2);
        bottomDialog.show();
        return bottomDialog;
    }

    public static BottomDialog show(int i10, int i11) {
        BottomDialog bottomDialog = new BottomDialog(i10, i11);
        bottomDialog.show();
        return bottomDialog;
    }

    public BottomDialog(CharSequence charSequence, OnBindView<BottomDialog> onBindView) {
        this.title = charSequence;
        this.onBindView = onBindView;
    }

    public static BottomDialog show(CharSequence charSequence, CharSequence charSequence2, OnBindView<BottomDialog> onBindView) {
        BottomDialog bottomDialog = new BottomDialog(charSequence, charSequence2, onBindView);
        bottomDialog.show();
        return bottomDialog;
    }

    public static BottomDialog show(int i10, int i11, OnBindView<BottomDialog> onBindView) {
        BottomDialog bottomDialog = new BottomDialog(i10, i11, onBindView);
        bottomDialog.show();
        return bottomDialog;
    }

    public static BottomDialog show(CharSequence charSequence, OnBindView<BottomDialog> onBindView) {
        BottomDialog bottomDialog = new BottomDialog(charSequence, onBindView);
        bottomDialog.show();
        return bottomDialog;
    }

    public static BottomDialog show(int i10, OnBindView<BottomDialog> onBindView) {
        BottomDialog bottomDialog = new BottomDialog(i10, onBindView);
        bottomDialog.show();
        return bottomDialog;
    }

    public static BottomDialog show(OnBindView<BottomDialog> onBindView) {
        BottomDialog bottomDialog = new BottomDialog(onBindView);
        bottomDialog.show();
        return bottomDialog;
    }

    public void show(Activity activity) {
        super.beforeShow();
        if (getDialogView() == null) {
            int iOverrideDialogLayout = isLightTheme() ? C11401R.layout.layout_dialogx_bottom_material : C11401R.layout.layout_dialogx_bottom_material_dark;
            if (this.style.overrideBottomDialogRes() != null) {
                iOverrideDialogLayout = this.style.overrideBottomDialogRes().overrideDialogLayout(isLightTheme());
            }
            View viewCreateView = createView(iOverrideDialogLayout);
            this.dialogImpl = new DialogImpl(viewCreateView);
            if (viewCreateView != null) {
                viewCreateView.setTag(this.f65884me);
            }
            BaseDialog.show(activity, viewCreateView);
            return;
        }
        BaseDialog.show(activity, getDialogView());
    }

    public BottomDialog(int i10, OnBindView<BottomDialog> onBindView) {
        this.title = getString(i10);
        this.onBindView = onBindView;
    }

    public BottomDialog(OnBindView<BottomDialog> onBindView) {
        this.onBindView = onBindView;
    }
}
