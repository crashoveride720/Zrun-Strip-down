package com.kongzue.dialogx.dialogs;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.RoundedCorner;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.widget.RelativeLayout;
import androidx.lifecycle.AbstractC1035j;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.DialogConvertViewInterface;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXBaseBottomDialog;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnSafeInsetsChangeListener;
import com.kongzue.dialogx.interfaces.ScrollController;
import com.kongzue.dialogx.util.FullScreenDialogTouchEventInterceptor;
import com.kongzue.dialogx.util.views.ActivityScreenShotImageView;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes2.dex */
public class FullScreenDialog extends BaseDialog implements DialogXBaseBottomDialog {
    public static final int ACTIVITY_CONTENT_RADIUS_DEFAULT = -1;
    public static final int ACTIVITY_CONTENT_RADIUS_KEEP = -2;
    public static BaseDialog.BOOLEAN overrideCancelable = null;
    public static int overrideEnterDuration = -1;
    public static int overrideExitDuration = -1;
    private Integer deviceRadiusCache;
    protected DialogImpl dialogImpl;
    protected DialogLifecycleCallback<FullScreenDialog> dialogLifecycleCallback;
    protected DialogXAnimInterface<FullScreenDialog> dialogXAnimImpl;
    protected boolean hideActivityContentView;
    protected boolean hideWithExitAnim;
    protected boolean hideZoomBackground;
    private boolean isHide;
    protected OnBackPressedListener<FullScreenDialog> onBackPressedListener;
    protected OnBackgroundMaskClickListener<FullScreenDialog> onBackgroundMaskClickListener;
    protected OnBindView<FullScreenDialog> onBindView;
    protected BaseDialog.BOOLEAN privateCancelable;
    protected float backgroundRadius = -1.0f;
    protected float activityContentRadius = -1.0f;
    protected boolean allowInterceptTouch = true;
    protected boolean bottomNonSafetyAreaBySelf = false;
    protected Integer maskColor = null;

    /* JADX INFO: renamed from: me */
    protected FullScreenDialog f65887me = this;

    public class DialogImpl implements DialogConvertViewInterface {
        public MaxRelativeLayout bkg;
        public RelativeLayout boxBkg;
        public RelativeLayout boxCustom;
        public DialogXBaseRelativeLayout boxRoot;
        protected int enterY;
        private FullScreenDialogTouchEventInterceptor fullScreenDialogTouchEventInterceptor;
        public ActivityScreenShotImageView imgZoomActivity;
        public ScrollController scrollView;
        public float bkgEnterAimY = -1.0f;
        private Rect mUnsafeRect = new Rect(0, 0, 0, 0);
        private boolean enterAnimRunning = true;

        public DialogImpl(View view) {
            if (view == null) {
                return;
            }
            FullScreenDialog.this.setDialogView(view);
            this.imgZoomActivity = (ActivityScreenShotImageView) view.findViewById(C11401R.id.img_zoom_activity);
            this.boxRoot = (DialogXBaseRelativeLayout) view.findViewById(C11401R.id.box_root);
            this.boxBkg = (RelativeLayout) view.findViewById(C11401R.id.box_bkg);
            this.bkg = (MaxRelativeLayout) view.findViewById(C11401R.id.bkg);
            this.boxCustom = (RelativeLayout) view.findViewById(C11401R.id.box_custom);
            ActivityScreenShotImageView activityScreenShotImageView = this.imgZoomActivity;
            activityScreenShotImageView.hideActivityContentView = FullScreenDialog.this.hideActivityContentView;
            activityScreenShotImageView.bindDialog(FullScreenDialog.this);
            if (FullScreenDialog.this.hideZoomBackground) {
                view.setBackgroundResource(C11401R.color.black20);
                this.imgZoomActivity.setVisibility(8);
            } else {
                view.setBackgroundResource(C11401R.color.black);
                this.imgZoomActivity.setVisibility(0);
            }
            init();
            FullScreenDialog.this.dialogImpl = this;
            refreshView();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m63270a(DialogImpl dialogImpl, int i10, ValueAnimator valueAnimator) {
            dialogImpl.getClass();
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            dialogImpl.bkg.setY(iIntValue);
            dialogImpl.makeEnterY();
            float safeHeight = dialogImpl.boxRoot.getSafeHeight() - dialogImpl.enterY;
            if (safeHeight < LlmConfig.TEMPERATURE_MIN) {
                safeHeight = 0.0f;
            }
            if (safeHeight != dialogImpl.bkgEnterAimY) {
                dialogImpl.bkgEnterAimY = safeHeight;
                valueAnimator.cancel();
                dialogImpl.doShowAnimRepeat(iIntValue, (int) safeHeight, true);
            } else if (iIntValue >= i10) {
                dialogImpl.enterAnimRunning = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void doShowAnimRepeat(int i10, final int i11, boolean z10) {
            this.enterAnimRunning = true;
            long enterAnimationDuration = getEnterAnimationDuration();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i10, i11);
            valueAnimatorOfInt.setDuration(enterAnimationDuration);
            valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.a
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    FullScreenDialog.DialogImpl.m63270a(this.f65896a, i11, valueAnimator);
                }
            });
            valueAnimatorOfInt.start();
            this.bkg.setVisibility(0);
            if (z10) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
            valueAnimatorOfFloat.setDuration(enterAnimationDuration);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.10
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            });
            valueAnimatorOfFloat.start();
        }

        private boolean isMatchParentHeightCustomView() {
            ViewGroup.LayoutParams layoutParams;
            OnBindView<FullScreenDialog> onBindView = FullScreenDialog.this.onBindView;
            return (onBindView == null || onBindView.getCustomView() == null || (layoutParams = FullScreenDialog.this.onBindView.getCustomView().getLayoutParams()) == null || layoutParams.height != -1) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void makeEnterY() {
            int height = this.boxCustom.getHeight();
            if (height == 0 || isMatchParentHeightCustomView()) {
                height = (int) this.boxRoot.getSafeHeight();
            }
            this.enterY = height;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void doDismiss(View view) {
            if (view != null) {
                view.setEnabled(false);
            }
            if (FullScreenDialog.this.getOwnActivity() == null || ((BaseDialog) FullScreenDialog.this).dismissAnimFlag || getDialogXAnimImpl() == null) {
                return;
            }
            ((BaseDialog) FullScreenDialog.this).dismissAnimFlag = true;
            getDialogXAnimImpl().doExitAnim(FullScreenDialog.this.f65887me, this.bkg);
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.9
                @Override // java.lang.Runnable
                public void run() {
                    DialogXBaseRelativeLayout dialogXBaseRelativeLayout = DialogImpl.this.boxRoot;
                    if (dialogXBaseRelativeLayout != null) {
                        dialogXBaseRelativeLayout.setVisibility(8);
                    }
                    BaseDialog.dismiss(FullScreenDialog.this.getDialogView());
                }
            }, getExitAnimationDuration());
        }

        public DialogXAnimInterface<FullScreenDialog> getDialogXAnimImpl() {
            FullScreenDialog fullScreenDialog = FullScreenDialog.this;
            if (fullScreenDialog.dialogXAnimImpl == null) {
                fullScreenDialog.dialogXAnimImpl = new DialogXAnimInterface<FullScreenDialog>() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.11
                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doExitAnim(FullScreenDialog fullScreenDialog2, ViewGroup viewGroup) {
                        long exitAnimationDuration = DialogImpl.this.getExitAnimationDuration();
                        MaxRelativeLayout maxRelativeLayout = DialogImpl.this.bkg;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maxRelativeLayout, "y", maxRelativeLayout.getY(), DialogImpl.this.boxBkg.getHeight());
                        objectAnimatorOfFloat.setDuration(exitAnimationDuration);
                        objectAnimatorOfFloat.start();
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, LlmConfig.TEMPERATURE_MIN);
                        valueAnimatorOfFloat.setDuration(exitAnimationDuration);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.11.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                DialogImpl.this.boxRoot.setBkgAlpha(fFloatValue);
                                DialogImpl.this.enterAnimRunning = fFloatValue != 1.0f;
                            }
                        });
                        valueAnimatorOfFloat.start();
                    }

                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doShowAnim(FullScreenDialog fullScreenDialog2, ViewGroup viewGroup) {
                        DialogImpl.this.makeEnterY();
                        DialogImpl dialogImpl = DialogImpl.this;
                        float safeHeight = dialogImpl.boxRoot.getSafeHeight();
                        DialogImpl dialogImpl2 = DialogImpl.this;
                        dialogImpl.bkgEnterAimY = safeHeight - dialogImpl2.enterY;
                        if (dialogImpl2.bkgEnterAimY < LlmConfig.TEMPERATURE_MIN) {
                            dialogImpl2.bkgEnterAimY = LlmConfig.TEMPERATURE_MIN;
                        }
                        dialogImpl2.doShowAnimRepeat(dialogImpl2.boxRoot.getHeight(), (int) DialogImpl.this.bkgEnterAimY, false);
                    }
                };
            }
            return FullScreenDialog.this.dialogXAnimImpl;
        }

        public long getEnterAnimationDuration() {
            int i10 = FullScreenDialog.overrideEnterDuration;
            return ((BaseDialog) FullScreenDialog.this).enterAnimDuration >= 0 ? ((BaseDialog) FullScreenDialog.this).enterAnimDuration : i10 >= 0 ? i10 : 300L;
        }

        public float getEnterY() {
            return Math.max(LlmConfig.TEMPERATURE_MIN, this.boxRoot.getSafeHeight() - this.enterY);
        }

        public long getExitAnimationDuration() {
            int i10 = FullScreenDialog.overrideExitDuration;
            return ((BaseDialog) FullScreenDialog.this).exitAnimDuration != -1 ? ((BaseDialog) FullScreenDialog.this).exitAnimDuration : i10 >= 0 ? i10 : 300L;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void init() {
            this.boxRoot.setParentDialog(FullScreenDialog.this.f65887me);
            this.boxRoot.setOnLifecycleCallBack(new DialogXBaseRelativeLayout.OnLifecycleCallBack() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.1
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onDismiss() {
                    ((BaseDialog) FullScreenDialog.this).isShow = false;
                    FullScreenDialog.this.getDialogLifecycleCallback().onDismiss(FullScreenDialog.this.f65887me);
                    FullScreenDialog fullScreenDialog = FullScreenDialog.this;
                    fullScreenDialog.onDismiss(fullScreenDialog.f65887me);
                    DialogImpl.this.fullScreenDialogTouchEventInterceptor = null;
                    FullScreenDialog fullScreenDialog2 = FullScreenDialog.this;
                    fullScreenDialog2.dialogImpl = null;
                    fullScreenDialog2.dialogLifecycleCallback = null;
                    fullScreenDialog2.setLifecycleState(AbstractC1035j.b.DESTROYED);
                    System.gc();
                }

                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onShow() {
                    ((BaseDialog) FullScreenDialog.this).isShow = true;
                    ((BaseDialog) FullScreenDialog.this).preShow = false;
                    FullScreenDialog.this.setLifecycleState(AbstractC1035j.b.CREATED);
                    FullScreenDialog.this.onDialogShow();
                    FullScreenDialog.this.getDialogLifecycleCallback().onShow(FullScreenDialog.this.f65887me);
                    FullScreenDialog fullScreenDialog = FullScreenDialog.this;
                    fullScreenDialog.onShow(fullScreenDialog.f65887me);
                }
            });
            this.boxRoot.setOnBackPressedListener(new DialogXBaseRelativeLayout.PrivateBackPressedListener() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.2
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.PrivateBackPressedListener
                public boolean onBackPressed() {
                    FullScreenDialog fullScreenDialog = FullScreenDialog.this;
                    OnBackPressedListener<FullScreenDialog> onBackPressedListener = fullScreenDialog.onBackPressedListener;
                    if (onBackPressedListener != null) {
                        if (!onBackPressedListener.onBackPressed(fullScreenDialog.f65887me)) {
                            return true;
                        }
                        FullScreenDialog.this.dismiss();
                        return true;
                    }
                    if (!fullScreenDialog.isCancelable()) {
                        return true;
                    }
                    FullScreenDialog.this.dismiss();
                    return true;
                }
            });
            FullScreenDialog fullScreenDialog = FullScreenDialog.this;
            this.fullScreenDialogTouchEventInterceptor = new FullScreenDialogTouchEventInterceptor(fullScreenDialog.f65887me, fullScreenDialog.dialogImpl);
            this.boxRoot.setBkgAlpha(LlmConfig.TEMPERATURE_MIN);
            this.bkg.setY(this.boxRoot.getHeight());
            this.boxRoot.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    DialogXAnimInterface<FullScreenDialog> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doShowAnim(FullScreenDialog.this.f65887me, dialogImpl.bkg);
                    FullScreenDialog.this.setLifecycleState(AbstractC1035j.b.RESUMED);
                }
            });
            this.boxRoot.setOnSafeInsetsChangeListener(new OnSafeInsetsChangeListener() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.4
                @Override // com.kongzue.dialogx.interfaces.OnSafeInsetsChangeListener
                public void onChange(Rect rect) {
                    DialogImpl.this.mUnsafeRect.set(rect);
                    DialogImpl.this.makeEnterY();
                    if (DialogImpl.this.enterAnimRunning) {
                        return;
                    }
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogImpl.bkg.setY(dialogImpl.getEnterY());
                }
            });
            this.bkg.setOnYChanged(new MaxRelativeLayout.OnYChanged() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.5
                @Override // com.kongzue.dialogx.util.views.MaxRelativeLayout.OnYChanged
                /* JADX INFO: renamed from: y */
                public void mo63271y(float f10) {
                    float top = f10 + DialogImpl.this.bkg.getTop();
                    float height = 1.0f - ((DialogImpl.this.boxRoot.getHeight() - top) * 2.0E-5f);
                    float f11 = height <= 1.0f ? height : 1.0f;
                    DialogImpl dialogImpl = DialogImpl.this;
                    if (FullScreenDialog.this.hideZoomBackground) {
                        return;
                    }
                    dialogImpl.imgZoomActivity.setScale(f11);
                    DialogImpl dialogImpl2 = DialogImpl.this;
                    ActivityScreenShotImageView activityScreenShotImageView = dialogImpl2.imgZoomActivity;
                    FullScreenDialog fullScreenDialog2 = FullScreenDialog.this;
                    activityScreenShotImageView.setRadius(fullScreenDialog2.getActivityZoomRadius(fullScreenDialog2.getDeviceRadius(), FullScreenDialog.this.getActivityContentRadius(), (DialogImpl.this.boxRoot.getHeight() - top) / DialogImpl.this.boxRoot.getHeight()));
                }
            });
            this.boxCustom.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.6
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    if (i17 - i15 == i13 - i11 || DialogImpl.this.enterAnimRunning || DialogImpl.this.boxRoot.getFitSystemBarUtils().isInSmoothingPadding()) {
                        return;
                    }
                    DialogImpl.this.makeEnterY();
                    float safeHeight = DialogImpl.this.boxRoot.getSafeHeight() - DialogImpl.this.mUnsafeRect.bottom;
                    DialogImpl dialogImpl = DialogImpl.this;
                    float f10 = (safeHeight - dialogImpl.enterY) - dialogImpl.boxRoot.getUnsafePlace().top;
                    if (f10 < LlmConfig.TEMPERATURE_MIN) {
                        f10 = 0.0f;
                    }
                    DialogImpl dialogImpl2 = DialogImpl.this;
                    if (f10 == dialogImpl2.bkgEnterAimY || dialogImpl2.bkg.getY() == f10) {
                        if (DialogImpl.this.bkg.getY() != f10) {
                            DialogImpl.this.bkg.setY(f10);
                        }
                    } else {
                        DialogImpl dialogImpl3 = DialogImpl.this;
                        float f11 = dialogImpl3.bkgEnterAimY;
                        dialogImpl3.bkgEnterAimY = f10;
                        dialogImpl3.doShowAnimRepeat((int) f11, (int) f10, true);
                    }
                }
            });
            FullScreenDialog.this.onDialogInit();
        }

        public void preDismiss() {
            if (FullScreenDialog.this.isCancelable()) {
                doDismiss(this.boxRoot);
                return;
            }
            int i10 = FullScreenDialog.overrideExitDuration;
            long j10 = i10 >= 0 ? i10 : 300L;
            if (((BaseDialog) FullScreenDialog.this).exitAnimDuration >= 0) {
                j10 = ((BaseDialog) FullScreenDialog.this).exitAnimDuration;
            }
            MaxRelativeLayout maxRelativeLayout = this.bkg;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(maxRelativeLayout, "y", maxRelativeLayout.getY(), this.bkgEnterAimY);
            objectAnimatorOfFloat.setDuration(j10);
            objectAnimatorOfFloat.start();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void refreshView() {
            if (this.boxRoot == null || FullScreenDialog.this.getOwnActivity() == null) {
                return;
            }
            this.boxRoot.setRootPadding(((BaseDialog) FullScreenDialog.this).screenPaddings[0], ((BaseDialog) FullScreenDialog.this).screenPaddings[1], ((BaseDialog) FullScreenDialog.this).screenPaddings[2], ((BaseDialog) FullScreenDialog.this).screenPaddings[3]);
            if (((BaseDialog) FullScreenDialog.this).backgroundColor != null) {
                FullScreenDialog fullScreenDialog = FullScreenDialog.this;
                fullScreenDialog.tintColor(this.bkg, ((BaseDialog) fullScreenDialog).backgroundColor.intValue());
            }
            this.bkg.setMaxWidth(FullScreenDialog.this.getMaxWidth());
            this.bkg.setMaxHeight(FullScreenDialog.this.getMaxHeight());
            this.bkg.setMinimumWidth(FullScreenDialog.this.getMinWidth());
            this.bkg.setMinimumHeight(FullScreenDialog.this.getMinHeight());
            boolean zIsCancelable = FullScreenDialog.this.isCancelable();
            DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.boxRoot;
            if (zIsCancelable) {
                dialogXBaseRelativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        FullScreenDialog fullScreenDialog2 = FullScreenDialog.this;
                        OnBackgroundMaskClickListener<FullScreenDialog> onBackgroundMaskClickListener = fullScreenDialog2.onBackgroundMaskClickListener;
                        if (onBackgroundMaskClickListener == null || !onBackgroundMaskClickListener.onClick(fullScreenDialog2.f65887me, view)) {
                            DialogImpl.this.doDismiss(view);
                        }
                    }
                });
            } else {
                dialogXBaseRelativeLayout.setOnClickListener(null);
            }
            if (FullScreenDialog.this.backgroundRadius > -1.0f) {
                GradientDrawable gradientDrawable = (GradientDrawable) this.bkg.getBackground();
                if (gradientDrawable != null) {
                    float f10 = FullScreenDialog.this.backgroundRadius;
                    gradientDrawable.setCornerRadii(new float[]{f10, f10, f10, f10, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN});
                }
                this.bkg.setOutlineProvider(new ViewOutlineProvider() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.DialogImpl.8
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        int width = view.getWidth();
                        float height = view.getHeight();
                        float f11 = FullScreenDialog.this.backgroundRadius;
                        outline.setRoundRect(0, 0, width, (int) (height + f11), f11);
                    }
                });
                this.bkg.setClipToOutline(true);
            }
            Integer num = FullScreenDialog.this.maskColor;
            if (num != null) {
                this.boxRoot.setBackgroundColor(num.intValue());
            }
            FullScreenDialog fullScreenDialog2 = FullScreenDialog.this;
            OnBindView<FullScreenDialog> onBindView = fullScreenDialog2.onBindView;
            if (onBindView != null) {
                onBindView.bindParent(this.boxCustom, fullScreenDialog2.f65887me);
                boolean z10 = FullScreenDialog.this.onBindView.getCustomView() instanceof ScrollController;
                FullScreenDialog fullScreenDialog3 = FullScreenDialog.this;
                if (z10) {
                    this.scrollView = (ScrollController) fullScreenDialog3.onBindView.getCustomView();
                } else {
                    KeyEvent.Callback callbackFindViewWithTag = fullScreenDialog3.onBindView.getCustomView().findViewWithTag("ScrollController");
                    if (callbackFindViewWithTag instanceof ScrollController) {
                        this.scrollView = (ScrollController) callbackFindViewWithTag;
                    }
                }
            }
            FullScreenDialog fullScreenDialog4 = FullScreenDialog.this;
            if (fullScreenDialog4.hideZoomBackground) {
                fullScreenDialog4.getDialogView().setBackgroundResource(C11401R.color.black20);
                this.imgZoomActivity.setVisibility(8);
            } else {
                fullScreenDialog4.getDialogView().setBackgroundResource(C11401R.color.black);
                this.imgZoomActivity.setVisibility(0);
            }
            this.fullScreenDialogTouchEventInterceptor.refresh(FullScreenDialog.this.f65887me, this);
            FullScreenDialog.this.onDialogRefreshUI();
        }

        public DialogImpl setScrollView(ScrollController scrollController) {
            this.scrollView = scrollController;
            return this;
        }
    }

    public FullScreenDialog(OnBindView<FullScreenDialog> onBindView) {
        this.onBindView = onBindView;
    }

    public static FullScreenDialog build() {
        return new FullScreenDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getActivityZoomRadius(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public void dismiss() {
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.2
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = FullScreenDialog.this.dialogImpl;
                if (dialogImpl == null) {
                    return;
                }
                dialogImpl.doDismiss(null);
            }
        });
    }

    public float getActivityContentRadius() {
        int iDip2px;
        float f10 = this.activityContentRadius;
        if (f10 >= LlmConfig.TEMPERATURE_MIN) {
            return f10;
        }
        if (f10 == -2.0f) {
            iDip2px = getDeviceRadius();
        } else {
            if (getRadius() >= LlmConfig.TEMPERATURE_MIN) {
                return getRadius();
            }
            iDip2px = dip2px(15.0f);
        }
        return iDip2px;
    }

    public int getBackgroundColor() {
        return this.backgroundColor.intValue();
    }

    public View getCustomView() {
        OnBindView<FullScreenDialog> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    public int getDeviceRadius() {
        if (this.deviceRadiusCache == null) {
            this.deviceRadiusCache = 0;
            if (Build.VERSION.SDK_INT >= 31) {
                WindowInsets rootWindowInsets = getRootFrameLayout().getRootWindowInsets();
                RoundedCorner roundedCorner = rootWindowInsets.getRoundedCorner(0);
                RoundedCorner roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner != null && roundedCorner2 != null) {
                    this.deviceRadiusCache = Integer.valueOf(Math.max(roundedCorner.getRadius(), roundedCorner2.getRadius()));
                }
            }
        }
        return this.deviceRadiusCache.intValue();
    }

    public DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    public DialogLifecycleCallback<FullScreenDialog> getDialogLifecycleCallback() {
        DialogLifecycleCallback<FullScreenDialog> dialogLifecycleCallback = this.dialogLifecycleCallback;
        return dialogLifecycleCallback == null ? new DialogLifecycleCallback<FullScreenDialog>() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.3
        } : dialogLifecycleCallback;
    }

    public DialogXAnimInterface<FullScreenDialog> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    public long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    public long getExitAnimDuration() {
        return this.exitAnimDuration;
    }

    public OnBackPressedListener<FullScreenDialog> getOnBackPressedListener() {
        return this.onBackPressedListener;
    }

    public OnBackgroundMaskClickListener<FullScreenDialog> getOnBackgroundMaskClickListener() {
        return this.onBackgroundMaskClickListener;
    }

    public float getRadius() {
        return this.backgroundRadius;
    }

    public void hide() {
        this.isHide = true;
        this.hideWithExitAnim = false;
        if (getDialogView() != null) {
            getDialogView().setVisibility(8);
        }
    }

    public FullScreenDialog hideActivityContentView(boolean z10) {
        this.hideActivityContentView = z10;
        return this;
    }

    public void hideWithExitAnim() {
        this.hideWithExitAnim = true;
        this.isHide = true;
        if (getDialogImpl() != null) {
            getDialogImpl().getDialogXAnimImpl().doExitAnim(this.f65887me, getDialogImpl().bkg);
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.4
                @Override // java.lang.Runnable
                public void run() {
                    if (FullScreenDialog.this.getDialogView() != null) {
                        FullScreenDialog.this.getDialogView().setVisibility(8);
                    }
                }
            }, getDialogImpl().getExitAnimationDuration());
        }
    }

    public boolean isAllowInterceptTouch() {
        return this.allowInterceptTouch;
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

    public boolean isHideZoomBackground() {
        return this.hideZoomBackground;
    }

    public void onDismiss(FullScreenDialog fullScreenDialog) {
    }

    public void onShow(FullScreenDialog fullScreenDialog) {
    }

    public void refreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.FullScreenDialog.1
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = FullScreenDialog.this.dialogImpl;
                if (dialogImpl != null) {
                    dialogImpl.refreshView();
                }
            }
        });
    }

    public FullScreenDialog removeCustomView() {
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
        this.enterAnimDuration = 0L;
        View viewCreateView = createView(isLightTheme() ? C11401R.layout.layout_dialogx_fullscreen : C11401R.layout.layout_dialogx_fullscreen_dark);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65887me);
        }
        BaseDialog.show(viewCreateView);
    }

    public FullScreenDialog setActivityContentRadius(float f10) {
        this.activityContentRadius = f10;
        return this;
    }

    public FullScreenDialog setAllowInterceptTouch(boolean z10) {
        this.allowInterceptTouch = z10;
        refreshUI();
        return this;
    }

    public FullScreenDialog setBackgroundColor(int i10) {
        this.backgroundColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public FullScreenDialog setBackgroundColorRes(int i10) {
        this.backgroundColor = Integer.valueOf(getColor(i10));
        refreshUI();
        return this;
    }

    public FullScreenDialog setBottomNonSafetyAreaBySelf(boolean z10) {
        this.bottomNonSafetyAreaBySelf = z10;
        return this;
    }

    public FullScreenDialog setCancelable(boolean z10) {
        this.privateCancelable = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        refreshUI();
        return this;
    }

    public FullScreenDialog setCustomView(OnBindView<FullScreenDialog> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    public FullScreenDialog setDeviceRadius(int i10) {
        this.deviceRadiusCache = Integer.valueOf(i10);
        return this;
    }

    public FullScreenDialog setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    public FullScreenDialog setDialogLifecycleCallback(DialogLifecycleCallback<FullScreenDialog> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65887me);
        }
        return this;
    }

    public FullScreenDialog setDialogXAnimImpl(DialogXAnimInterface<FullScreenDialog> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    public FullScreenDialog setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    public FullScreenDialog setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    public FullScreenDialog setHideZoomBackground(boolean z10) {
        this.hideZoomBackground = z10;
        refreshUI();
        return this;
    }

    public FullScreenDialog setMaskColor(int i10) {
        this.maskColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public FullScreenDialog setMaxHeight(int i10) {
        this.maxHeight = i10;
        refreshUI();
        return this;
    }

    public FullScreenDialog setMaxWidth(int i10) {
        this.maxWidth = i10;
        refreshUI();
        return this;
    }

    public FullScreenDialog setMinHeight(int i10) {
        this.minHeight = i10;
        refreshUI();
        return this;
    }

    public FullScreenDialog setMinWidth(int i10) {
        this.minWidth = i10;
        refreshUI();
        return this;
    }

    public FullScreenDialog setOnBackPressedListener(OnBackPressedListener<FullScreenDialog> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        refreshUI();
        return this;
    }

    public FullScreenDialog setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<FullScreenDialog> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        return this;
    }

    public FullScreenDialog setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    public FullScreenDialog setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public FullScreenDialog setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    public FullScreenDialog setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public FullScreenDialog show() {
        if (this.isHide && getDialogView() != null && this.isShow) {
            if (!this.hideWithExitAnim || getDialogImpl() == null) {
                getDialogView().setVisibility(0);
                return this;
            }
            getDialogView().setVisibility(0);
            getDialogImpl().getDialogXAnimImpl().doShowAnim(this.f65887me, getDialogImpl().bkg);
            return this;
        }
        super.beforeShow();
        if (getDialogView() != null) {
            BaseDialog.show(getDialogView());
            return this;
        }
        View viewCreateView = createView(isLightTheme() ? C11401R.layout.layout_dialogx_fullscreen : C11401R.layout.layout_dialogx_fullscreen_dark);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65887me);
        }
        BaseDialog.show(viewCreateView);
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void shutdown() {
        dismiss();
    }

    public static FullScreenDialog build(OnBindView<FullScreenDialog> onBindView) {
        return new FullScreenDialog(onBindView);
    }

    public FullScreenDialog setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public FullScreenDialog() {
    }

    public static FullScreenDialog show(OnBindView<FullScreenDialog> onBindView) {
        FullScreenDialog fullScreenDialog = new FullScreenDialog(onBindView);
        fullScreenDialog.show();
        return fullScreenDialog;
    }

    public void show(Activity activity) {
        super.beforeShow();
        if (getDialogView() == null) {
            View viewCreateView = createView(isLightTheme() ? C11401R.layout.layout_dialogx_fullscreen : C11401R.layout.layout_dialogx_fullscreen_dark);
            this.dialogImpl = new DialogImpl(viewCreateView);
            if (viewCreateView != null) {
                viewCreateView.setTag(this.f65887me);
            }
            BaseDialog.show(activity, viewCreateView);
            return;
        }
        BaseDialog.show(activity, getDialogView());
    }
}
