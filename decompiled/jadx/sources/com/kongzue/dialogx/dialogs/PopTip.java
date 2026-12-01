package com.kongzue.dialogx.dialogs;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1035j;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.BlurViewType;
import com.kongzue.dialogx.interfaces.DialogConvertViewInterface;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.NoTouchInterface;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnDialogButtonClickListener;
import com.kongzue.dialogx.interfaces.OnSafeInsetsChangeListener;
import com.kongzue.dialogx.util.TextInfo;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class PopTip extends BaseDialog implements NoTouchInterface {
    public static final int TIME_NO_AUTO_DISMISS_DELAY = -1;
    public static int overrideEnterAnimRes = 0;
    public static long overrideEnterDuration = -1;
    public static int overrideExitAnimRes = 0;
    public static long overrideExitDuration = -1;
    protected static List<PopTip> popTipList;
    protected DialogXStyle.PopTipSettings.ALIGN align;
    protected long autoDismissDelay;
    protected Timer autoDismissTimer;
    protected CharSequence buttonText;
    protected DialogImpl dialogImpl;
    protected DialogLifecycleCallback<PopTip> dialogLifecycleCallback;
    protected DialogXAnimInterface<PopTip> dialogXAnimImpl;
    protected int iconResId;
    private boolean isHide;
    protected CharSequence message;
    protected TextInfo messageTextInfo;
    protected OnBindView<PopTip> onBindView;
    protected OnDialogButtonClickListener<PopTip> onButtonClickListener;
    protected OnDialogButtonClickListener<PopTip> onPopTipClickListener;
    protected BaseDialog.BOOLEAN tintIcon;

    /* JADX INFO: renamed from: me */
    protected PopTip f65893me = this;
    protected int enterAnimResId = 0;
    protected int exitAnimResId = 0;
    protected float backgroundRadius = -1.0f;
    protected TextInfo buttonTextInfo = new TextInfo().setBold(true);
    protected int[] bodyMargin = {-1, -1, -1, -1};
    protected boolean preRecycle = false;

    /* JADX INFO: renamed from: com.kongzue.dialogx.dialogs.PopTip$6 */
    public static /* synthetic */ class C115026 {

        /* JADX INFO: renamed from: $SwitchMap$com$kongzue$dialogx$interfaces$DialogXStyle$PopTipSettings$ALIGN */
        static final /* synthetic */ int[] f65894x462451d5;

        static {
            int[] iArr = new int[DialogXStyle.PopTipSettings.ALIGN.values().length];
            f65894x462451d5 = iArr;
            try {
                iArr[DialogXStyle.PopTipSettings.ALIGN.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65894x462451d5[DialogXStyle.PopTipSettings.ALIGN.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65894x462451d5[DialogXStyle.PopTipSettings.ALIGN.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65894x462451d5[DialogXStyle.PopTipSettings.ALIGN.TOP_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65894x462451d5[DialogXStyle.PopTipSettings.ALIGN.BOTTOM_INSIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class DialogImpl implements DialogConvertViewInterface {
        private List<View> blurViews;
        public LinearLayout boxBody;
        public RelativeLayout boxCustom;
        public DialogXBaseRelativeLayout boxRoot;
        public ImageView imgDialogxPopIcon;
        public TextView txtDialogxButton;
        public TextView txtDialogxPopText;

        public DialogImpl(View view) {
            if (view == null) {
                return;
            }
            PopTip.this.setDialogView(view);
            this.boxRoot = (DialogXBaseRelativeLayout) view.findViewById(C11401R.id.box_root);
            this.boxBody = (LinearLayout) view.findViewById(C11401R.id.box_body);
            this.imgDialogxPopIcon = (ImageView) view.findViewById(C11401R.id.img_dialogx_pop_icon);
            this.txtDialogxPopText = (TextView) view.findViewById(C11401R.id.txt_dialogx_pop_text);
            this.boxCustom = (RelativeLayout) view.findViewById(C11401R.id.box_custom);
            this.txtDialogxButton = (TextView) view.findViewById(C11401R.id.txt_dialogx_button);
            this.blurViews = PopTip.this.findAllBlurView(view);
            init();
            PopTip.this.dialogImpl = this;
            refreshView();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void doDismiss(View view) {
            if (view != null) {
                view.setEnabled(false);
            }
            if (((BaseDialog) PopTip.this).dismissAnimFlag || this.boxRoot == null) {
                return;
            }
            ((BaseDialog) PopTip.this).dismissAnimFlag = true;
            this.boxRoot.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.8
                @Override // java.lang.Runnable
                public void run() {
                    DialogXAnimInterface<PopTip> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doExitAnim(PopTip.this.f65893me, dialogImpl.boxBody);
                    BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PopTip.this.waitForDismiss();
                        }
                    }, DialogImpl.this.getExitAnimationDuration(null));
                }
            });
        }

        public DialogXAnimInterface<PopTip> getDialogXAnimImpl() {
            PopTip popTip = PopTip.this;
            if (popTip.dialogXAnimImpl == null) {
                popTip.dialogXAnimImpl = new DialogXAnimInterface<PopTip>() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.9
                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doExitAnim(PopTip popTip2, ViewGroup viewGroup) {
                        Activity ownActivity = PopTip.this.getOwnActivity();
                        DialogImpl dialogImpl = DialogImpl.this;
                        Context context = ownActivity == null ? dialogImpl.boxRoot.getContext() : PopTip.this.getOwnActivity();
                        int i10 = PopTip.this.exitAnimResId;
                        if (i10 == 0) {
                            i10 = C11401R.anim.anim_dialogx_default_exit;
                        }
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i10);
                        long exitAnimationDuration = DialogImpl.this.getExitAnimationDuration(animationLoadAnimation);
                        animationLoadAnimation.setDuration(exitAnimationDuration);
                        animationLoadAnimation.setFillAfter(true);
                        DialogImpl.this.boxBody.startAnimation(animationLoadAnimation);
                        DialogImpl.this.boxRoot.animate().alpha(LlmConfig.TEMPERATURE_MIN).setInterpolator(new AccelerateInterpolator()).setDuration(exitAnimationDuration);
                    }

                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doShowAnim(PopTip popTip2, ViewGroup viewGroup) {
                        Activity ownActivity = PopTip.this.getOwnActivity();
                        int i10 = PopTip.this.enterAnimResId;
                        if (i10 == 0) {
                            i10 = C11401R.anim.anim_dialogx_default_enter;
                        }
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(ownActivity, i10);
                        long enterAnimationDuration = DialogImpl.this.getEnterAnimationDuration(animationLoadAnimation);
                        animationLoadAnimation.setInterpolator(new DecelerateInterpolator(2.0f));
                        animationLoadAnimation.setDuration(enterAnimationDuration);
                        animationLoadAnimation.setFillAfter(true);
                        DialogImpl.this.boxBody.startAnimation(animationLoadAnimation);
                        DialogImpl.this.boxRoot.animate().setDuration(enterAnimationDuration).alpha(1.0f).setInterpolator(new DecelerateInterpolator()).setListener(null);
                    }
                };
            }
            return PopTip.this.dialogXAnimImpl;
        }

        public long getEnterAnimationDuration(Animation animation) {
            if (animation == null && this.boxBody.getAnimation() != null) {
                animation = this.boxBody.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
            long j10 = PopTip.overrideEnterDuration;
            if (j10 >= 0) {
                duration = j10;
            }
            return ((BaseDialog) PopTip.this).enterAnimDuration >= 0 ? ((BaseDialog) PopTip.this).enterAnimDuration : duration;
        }

        public long getExitAnimationDuration(Animation animation) {
            if (animation == null && this.boxBody.getAnimation() != null) {
                animation = this.boxBody.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
            long j10 = PopTip.overrideExitDuration;
            if (j10 >= 0) {
                duration = j10;
            }
            return ((BaseDialog) PopTip.this).exitAnimDuration != -1 ? ((BaseDialog) PopTip.this).exitAnimDuration : duration;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void init() {
            PopTip popTip = PopTip.this;
            if (popTip.messageTextInfo == null) {
                popTip.messageTextInfo = DialogX.popTextInfo;
            }
            if (popTip.buttonTextInfo == null) {
                popTip.buttonTextInfo = DialogX.buttonTextInfo;
            }
            if (((BaseDialog) popTip).backgroundColor == null) {
                ((BaseDialog) PopTip.this).backgroundColor = DialogX.backgroundColor;
            }
            PopTip popTip2 = PopTip.this;
            if (popTip2.autoDismissTimer == null) {
                popTip2.showShort();
            }
            this.boxRoot.setParentDialog(PopTip.this.f65893me);
            this.boxRoot.setAutoUnsafePlacePadding(true);
            this.boxRoot.setOnLifecycleCallBack(new DialogXBaseRelativeLayout.OnLifecycleCallBack() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.1
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onDismiss() {
                    List<PopTip> list = PopTip.popTipList;
                    if (list != null) {
                        list.remove(PopTip.this);
                        if (PopTip.popTipList.isEmpty()) {
                            PopTip.popTipList = null;
                        }
                    }
                    ((BaseDialog) PopTip.this).isShow = false;
                    Timer timer = PopTip.this.autoDismissTimer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    PopTip.this.getDialogLifecycleCallback().onDismiss(PopTip.this.f65893me);
                    PopTip popTip3 = PopTip.this;
                    popTip3.onDismiss(popTip3.f65893me);
                    PopTip popTip4 = PopTip.this;
                    popTip4.dialogImpl = null;
                    popTip4.setLifecycleState(AbstractC1035j.b.DESTROYED);
                    System.gc();
                }

                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onShow() {
                    ((BaseDialog) PopTip.this).isShow = true;
                    ((BaseDialog) PopTip.this).preShow = false;
                    PopTip.this.setLifecycleState(AbstractC1035j.b.CREATED);
                    DialogImpl.this.boxRoot.setAlpha(LlmConfig.TEMPERATURE_MIN);
                    PopTip.this.onDialogShow();
                    PopTip.this.getDialogLifecycleCallback().onShow(PopTip.this.f65893me);
                    PopTip popTip3 = PopTip.this;
                    popTip3.onShow(popTip3.f65893me);
                }
            });
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.boxBody.getLayoutParams();
            PopTip popTip3 = PopTip.this;
            if (popTip3.align == null) {
                popTip3.align = DialogXStyle.PopTipSettings.ALIGN.BOTTOM;
            }
            int i10 = C115026.f65894x462451d5[popTip3.align.ordinal()];
            if (i10 == 1) {
                layoutParams.removeRule(13);
                layoutParams.addRule(10);
            } else if (i10 == 2) {
                layoutParams.removeRule(13);
                layoutParams.addRule(12);
            } else if (i10 == 3) {
                layoutParams.removeRule(10);
                layoutParams.removeRule(12);
                layoutParams.addRule(13);
            }
            this.boxBody.setLayoutParams(layoutParams);
            this.boxRoot.setOnSafeInsetsChangeListener(new OnSafeInsetsChangeListener() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.2
                @Override // com.kongzue.dialogx.interfaces.OnSafeInsetsChangeListener
                public void onChange(Rect rect) {
                    DialogImpl dialogImpl = DialogImpl.this;
                    if (PopTip.this.align == DialogXStyle.PopTipSettings.ALIGN.TOP_INSIDE) {
                        dialogImpl.boxBody.setPadding(0, rect.top, 0, 0);
                    }
                }
            });
            this.boxRoot.setOnBackPressedListener(new DialogXBaseRelativeLayout.PrivateBackPressedListener() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.3
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.PrivateBackPressedListener
                public boolean onBackPressed() {
                    return false;
                }
            });
            this.boxRoot.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    DialogXAnimInterface<PopTip> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doShowAnim(PopTip.this.f65893me, dialogImpl.boxBody);
                    PopTip.this.setLifecycleState(AbstractC1035j.b.RESUMED);
                }
            });
            this.txtDialogxButton.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogImpl dialogImpl = DialogImpl.this;
                    PopTip popTip4 = PopTip.this;
                    OnDialogButtonClickListener<PopTip> onDialogButtonClickListener = popTip4.onButtonClickListener;
                    if (onDialogButtonClickListener == null) {
                        dialogImpl.doDismiss(view);
                    } else {
                        if (onDialogButtonClickListener.onClick(popTip4.f65893me, view)) {
                            return;
                        }
                        DialogImpl.this.doDismiss(view);
                    }
                }
            });
            PopTip.this.onDialogInit();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void refreshView() {
            if (this.boxRoot == null || PopTip.this.getOwnActivity() == null) {
                return;
            }
            this.boxRoot.setRootPadding(((BaseDialog) PopTip.this).screenPaddings[0], ((BaseDialog) PopTip.this).screenPaddings[1], ((BaseDialog) PopTip.this).screenPaddings[2], ((BaseDialog) PopTip.this).screenPaddings[3]);
            if (((BaseDialog) PopTip.this).backgroundColor != null) {
                PopTip popTip = PopTip.this;
                popTip.tintColor(this.boxBody, ((BaseDialog) popTip).backgroundColor.intValue());
                List<View> list = this.blurViews;
                if (list != null) {
                    Iterator<View> it = list.iterator();
                    while (it.hasNext()) {
                        ((BlurViewType) ((View) it.next())).setOverlayColor(((BaseDialog) PopTip.this).backgroundColor);
                    }
                }
            }
            OnBindView<PopTip> onBindView = PopTip.this.onBindView;
            if (onBindView == null || onBindView.getCustomView() == null) {
                this.boxCustom.setVisibility(8);
            } else {
                PopTip popTip2 = PopTip.this;
                popTip2.onBindView.bindParent(this.boxCustom, popTip2.f65893me);
                this.boxCustom.setVisibility(0);
            }
            PopTip popTip3 = PopTip.this;
            popTip3.showText(this.txtDialogxPopText, popTip3.message);
            PopTip popTip4 = PopTip.this;
            popTip4.showText(this.txtDialogxButton, popTip4.buttonText);
            BaseDialog.useTextInfo(this.txtDialogxPopText, PopTip.this.messageTextInfo);
            BaseDialog.useTextInfo(this.txtDialogxButton, PopTip.this.buttonTextInfo);
            int i10 = PopTip.this.iconResId;
            ImageView imageView = this.imgDialogxPopIcon;
            if (i10 != 0) {
                imageView.setVisibility(0);
                this.imgDialogxPopIcon.setImageResource(PopTip.this.iconResId);
                boolean zIsTintIcon = PopTip.this.isTintIcon();
                ImageView imageView2 = this.imgDialogxPopIcon;
                if (zIsTintIcon) {
                    imageView2.setImageTintList(this.txtDialogxPopText.getTextColors());
                } else {
                    imageView2.setImageTintList(null);
                }
            } else {
                imageView.setVisibility(8);
            }
            if (PopTip.this.backgroundRadius > -1.0f) {
                GradientDrawable gradientDrawable = (GradientDrawable) this.boxBody.getBackground();
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(PopTip.this.backgroundRadius);
                }
                this.boxBody.setOutlineProvider(new ViewOutlineProvider() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.6
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), PopTip.this.backgroundRadius);
                    }
                });
                this.boxBody.setClipToOutline(true);
                List<View> list2 = this.blurViews;
                if (list2 != null) {
                    Iterator<View> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((BlurViewType) ((View) it2.next())).setRadiusPx(Float.valueOf(PopTip.this.backgroundRadius));
                    }
                }
            }
            OnDialogButtonClickListener<PopTip> onDialogButtonClickListener = PopTip.this.onPopTipClickListener;
            LinearLayout linearLayout = this.boxBody;
            if (onDialogButtonClickListener != null) {
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.PopTip.DialogImpl.7
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        PopTip popTip5 = PopTip.this;
                        if (popTip5.onPopTipClickListener.onClick(popTip5.f65893me, view)) {
                            return;
                        }
                        PopTip.this.dismiss();
                    }
                });
            } else {
                linearLayout.setOnClickListener(null);
                this.boxBody.setClickable(false);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.boxBody.getLayoutParams();
            int[] iArr = PopTip.this.bodyMargin;
            int i11 = iArr[0];
            if (i11 != -1) {
                layoutParams.leftMargin = i11;
            }
            int i12 = iArr[1];
            if (i12 != -1) {
                layoutParams.topMargin = i12;
            }
            int i13 = iArr[2];
            if (i13 != -1) {
                layoutParams.rightMargin = i13;
            }
            int i14 = iArr[3];
            if (i14 != -1) {
                layoutParams.bottomMargin = i14;
            }
            this.boxBody.setLayoutParams(layoutParams);
            PopTip.this.onDialogRefreshUI();
        }
    }

    public PopTip(int i10, int i11, int i12, OnBindView<PopTip> onBindView) {
        this.iconResId = i10;
        this.message = getString(i11);
        this.buttonText = getString(i12);
        this.onBindView = onBindView;
    }

    public static PopTip build(DialogXStyle dialogXStyle) {
        return new PopTip().setStyle(dialogXStyle);
    }

    private void moveUp() {
        if (getDialogImpl() == null || getDialogImpl().boxBody == null || getDialogImpl() == null || getDialogImpl().boxBody == null) {
            return;
        }
        final LinearLayout linearLayout = getDialogImpl().boxBody;
        linearLayout.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopTip.2
            /* JADX WARN: Code duplicated, block: B:22:0x0064  */
            @Override // java.lang.Runnable
            public void run() {
                float y10;
                if (PopTip.this.getDialogImpl() == null) {
                    return;
                }
                if (((BaseDialog) PopTip.this).style.popTipSettings() != null) {
                    PopTip popTip = PopTip.this;
                    popTip.align = ((BaseDialog) popTip).style.popTipSettings().align();
                }
                PopTip popTip2 = PopTip.this;
                if (popTip2.align == null) {
                    popTip2.align = DialogXStyle.PopTipSettings.ALIGN.TOP;
                }
                int i10 = C115026.f65894x462451d5[popTip2.align.ordinal()];
                if (i10 == 1) {
                    y10 = linearLayout.getY() + (linearLayout.getHeight() * 1.3f);
                } else if (i10 == 2 || i10 == 3) {
                    y10 = linearLayout.getY() - (linearLayout.getHeight() * 1.3f);
                } else if (i10 == 4) {
                    y10 = (linearLayout.getY() + linearLayout.getHeight()) - linearLayout.getPaddingTop();
                } else if (i10 != 5) {
                    y10 = LlmConfig.TEMPERATURE_MIN;
                } else {
                    y10 = linearLayout.getY() - (linearLayout.getHeight() * 1.3f);
                }
                if (linearLayout.getTag() instanceof ValueAnimator) {
                    ((ValueAnimator) linearLayout.getTag()).end();
                }
                BaseDialog.log("#Animation from:" + linearLayout.getY() + " to:" + y10);
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(linearLayout.getY(), y10);
                linearLayout.setTag(valueAnimatorOfFloat);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.PopTip.2.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (PopTip.this.getDialogImpl() == null || !((BaseDialog) PopTip.this).isShow) {
                            valueAnimator.cancel();
                            return;
                        }
                        LinearLayout linearLayout2 = PopTip.this.getDialogImpl().boxBody;
                        if (linearLayout2 == null || !linearLayout2.isAttachedToWindow()) {
                            return;
                        }
                        linearLayout2.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                    }
                });
                valueAnimatorOfFloat.setDuration(((BaseDialog) PopTip.this).enterAnimDuration == -1 ? 300L : ((BaseDialog) PopTip.this).enterAnimDuration).setInterpolator(new DecelerateInterpolator(2.0f));
                valueAnimatorOfFloat.start();
            }
        });
    }

    public static PopTip tip(String str) {
        return show(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitForDismiss() {
        this.preRecycle = true;
        if (popTipList != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(popTipList);
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (!((PopTip) it.next()).preRecycle) {
                    return;
                }
            }
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                BaseDialog.dismiss(((PopTip) it2.next()).getDialogView());
            }
        }
    }

    public PopTip autoDismiss(long j10) {
        this.autoDismissDelay = j10;
        Timer timer = this.autoDismissTimer;
        if (timer != null) {
            timer.cancel();
        }
        if (j10 < 0) {
            return this;
        }
        Timer timer2 = new Timer();
        this.autoDismissTimer = timer2;
        timer2.schedule(new TimerTask() { // from class: com.kongzue.dialogx.dialogs.PopTip.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                PopTip.this.dismiss();
            }
        }, j10);
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void cleanActivityContext() {
        super.cleanActivityContext();
        BaseDialog.dismiss(getDialogView());
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public void dismiss() {
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopTip.4
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = PopTip.this.dialogImpl;
                if (dialogImpl == null) {
                    return;
                }
                dialogImpl.doDismiss(null);
            }
        });
    }

    public DialogXStyle.PopTipSettings.ALIGN getAlign() {
        return this.align;
    }

    public int getBackgroundColor() {
        return this.backgroundColor.intValue();
    }

    public CharSequence getButtonText() {
        return this.buttonText;
    }

    public TextInfo getButtonTextInfo() {
        return this.buttonTextInfo;
    }

    public View getCustomView() {
        OnBindView<PopTip> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    public DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    public DialogLifecycleCallback<PopTip> getDialogLifecycleCallback() {
        DialogLifecycleCallback<PopTip> dialogLifecycleCallback = this.dialogLifecycleCallback;
        return dialogLifecycleCallback == null ? new DialogLifecycleCallback<PopTip>() { // from class: com.kongzue.dialogx.dialogs.PopTip.5
        } : dialogLifecycleCallback;
    }

    public DialogXAnimInterface<PopTip> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    public long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    public long getExitAnimDuration() {
        return this.exitAnimDuration;
    }

    public int getIconResId() {
        return this.iconResId;
    }

    public int getMarginBottom() {
        return this.bodyMargin[3];
    }

    public int getMarginLeft() {
        return this.bodyMargin[0];
    }

    public int getMarginRight() {
        return this.bodyMargin[2];
    }

    public int getMarginTop() {
        return this.bodyMargin[1];
    }

    public CharSequence getMessage() {
        return this.message;
    }

    public TextInfo getMessageTextInfo() {
        return this.messageTextInfo;
    }

    public OnDialogButtonClickListener<PopTip> getOnButtonClickListener() {
        return this.onButtonClickListener;
    }

    public OnDialogButtonClickListener<PopTip> getOnPopTipClickListener() {
        return this.onPopTipClickListener;
    }

    public float getRadius() {
        return this.backgroundRadius;
    }

    public void hide() {
        this.isHide = true;
        if (getDialogView() != null) {
            getDialogView().setVisibility(8);
        }
    }

    public PopTip iconError() {
        setTintIcon(false);
        int iDefaultIconError = C11401R.mipmap.ico_dialogx_error;
        if (getStyle().popTipSettings() != null && getStyle().popTipSettings().defaultIconError() != 0) {
            iDefaultIconError = getStyle().popTipSettings().defaultIconError();
        }
        setIconResId(iDefaultIconError);
        return this;
    }

    public PopTip iconSuccess() {
        setTintIcon(false);
        int iDefaultIconSuccess = C11401R.mipmap.ico_dialogx_success;
        if (getStyle().popTipSettings() != null && getStyle().popTipSettings().defaultIconSuccess() != 0) {
            iDefaultIconSuccess = getStyle().popTipSettings().defaultIconSuccess();
        }
        setIconResId(iDefaultIconSuccess);
        return this;
    }

    public PopTip iconWarning() {
        setTintIcon(false);
        int iDefaultIconWarning = C11401R.mipmap.ico_dialogx_warning;
        if (getStyle().popTipSettings() != null && getStyle().popTipSettings().defaultIconWarning() != 0) {
            iDefaultIconWarning = getStyle().popTipSettings().defaultIconWarning();
        }
        setIconResId(iDefaultIconWarning);
        return this;
    }

    @Deprecated
    public boolean isAutoTintIconInLightOrDarkMode() {
        return isTintIcon();
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public boolean isCancelable() {
        return false;
    }

    public boolean isTintIcon() {
        if (this.tintIcon != null || getStyle().popTipSettings() == null) {
            return this.tintIcon == BaseDialog.BOOLEAN.TRUE;
        }
        return getStyle().popTipSettings().tintIcon();
    }

    public PopTip noAutoDismiss() {
        autoDismiss(-1L);
        return this;
    }

    public void onDismiss(PopTip popTip) {
    }

    public void onShow(PopTip popTip) {
    }

    public void refreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopTip.3
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = PopTip.this.dialogImpl;
                if (dialogImpl != null) {
                    dialogImpl.refreshView();
                }
            }
        });
    }

    public PopTip removeCustomView() {
        this.onBindView.clean();
        refreshUI();
        return this;
    }

    public void resetAutoDismissTimer() {
        autoDismiss(this.autoDismissDelay);
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void restartDialog() {
        PopTip popTip;
        if (getDialogView() != null) {
            BaseDialog.dismiss(getDialogView());
            this.isShow = false;
        }
        if (getDialogImpl().boxCustom != null) {
            getDialogImpl().boxCustom.removeAllViews();
        }
        if (DialogX.onlyOnePopTip) {
            List<PopTip> list = popTipList;
            if (list == null || list.isEmpty()) {
                popTip = null;
            } else {
                List<PopTip> list2 = popTipList;
                popTip = list2.get(list2.size() - 1);
            }
            if (popTip != null) {
                popTip.dismiss();
            }
        } else if (popTipList != null) {
            for (int i10 = 0; i10 < popTipList.size(); i10++) {
                popTipList.get(i10).moveUp();
            }
        }
        if (popTipList == null) {
            popTipList = new ArrayList();
        }
        popTipList.add(this);
        int iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_poptip_material : C11401R.layout.layout_dialogx_poptip_material_dark;
        if (this.style.popTipSettings() != null) {
            if (this.style.popTipSettings().layout(isLightTheme()) != 0) {
                iLayout = this.style.popTipSettings().layout(isLightTheme());
            }
            if (this.align == null) {
                if (this.style.popTipSettings().align() == null) {
                    this.align = DialogXStyle.PopTipSettings.ALIGN.BOTTOM;
                } else {
                    this.align = this.style.popTipSettings().align();
                }
            }
            int iEnterAnimResId = this.style.popTipSettings().enterAnimResId(isLightTheme());
            int iExitAnimResId = this.style.popTipSettings().exitAnimResId(isLightTheme());
            int i11 = this.enterAnimResId;
            if (i11 != 0 || (i11 = overrideEnterAnimRes) != 0) {
                iEnterAnimResId = i11;
            } else if (iEnterAnimResId == 0) {
                iEnterAnimResId = C11401R.anim.anim_dialogx_default_enter;
            }
            this.enterAnimResId = iEnterAnimResId;
            int i12 = this.exitAnimResId;
            if (i12 != 0 || (i12 = overrideExitAnimRes) != 0) {
                iExitAnimResId = i12;
            } else if (iExitAnimResId == 0) {
                iExitAnimResId = C11401R.anim.anim_dialogx_default_exit;
            }
            this.exitAnimResId = iExitAnimResId;
            long j10 = this.enterAnimDuration;
            if (j10 == -1) {
                j10 = overrideEnterDuration;
            }
            this.enterAnimDuration = j10;
            long j11 = this.exitAnimDuration;
            if (j11 == -1) {
                j11 = overrideExitDuration;
            }
            this.exitAnimDuration = j11;
        }
        this.enterAnimDuration = 0L;
        View viewCreateView = createView(iLayout);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65893me);
        }
        BaseDialog.show(viewCreateView);
    }

    @Deprecated
    public PopTip setAlign(DialogXStyle.PopTipSettings.ALIGN align) {
        this.align = align;
        return this;
    }

    public PopTip setAnimResId(int i10, int i11) {
        this.enterAnimResId = i10;
        this.exitAnimResId = i11;
        return this;
    }

    @Deprecated
    public PopTip setAutoTintIconInLightOrDarkMode(boolean z10) {
        setTintIcon(z10);
        return this;
    }

    public PopTip setBackgroundColor(int i10) {
        this.backgroundColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public PopTip setBackgroundColorRes(int i10) {
        this.backgroundColor = Integer.valueOf(getColor(i10));
        refreshUI();
        return this;
    }

    public PopTip setButton(int i10, OnDialogButtonClickListener<PopTip> onDialogButtonClickListener) {
        this.buttonText = getString(i10);
        this.onButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public PopTip setButtonTextInfo(TextInfo textInfo) {
        this.buttonTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public PopTip setCustomView(OnBindView<PopTip> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    public PopTip setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    public PopTip setDialogLifecycleCallback(DialogLifecycleCallback<PopTip> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65893me);
        }
        return this;
    }

    public PopTip setDialogXAnimImpl(DialogXAnimInterface<PopTip> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    public PopTip setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    public PopTip setEnterAnimResId(int i10) {
        this.enterAnimResId = i10;
        return this;
    }

    public PopTip setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    public PopTip setExitAnimResId(int i10) {
        this.exitAnimResId = i10;
        return this;
    }

    public PopTip setIconResId(int i10) {
        this.iconResId = i10;
        refreshUI();
        return this;
    }

    public PopTip setMargin(int i10, int i11, int i12, int i13) {
        int[] iArr = this.bodyMargin;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        refreshUI();
        return this;
    }

    public PopTip setMarginBottom(int i10) {
        this.bodyMargin[3] = i10;
        refreshUI();
        return this;
    }

    public PopTip setMarginLeft(int i10) {
        this.bodyMargin[0] = i10;
        refreshUI();
        return this;
    }

    public PopTip setMarginRight(int i10) {
        this.bodyMargin[2] = i10;
        refreshUI();
        return this;
    }

    public PopTip setMarginTop(int i10) {
        this.bodyMargin[1] = i10;
        refreshUI();
        return this;
    }

    public PopTip setMessage(int i10) {
        this.message = getString(i10);
        refreshUI();
        return this;
    }

    public PopTip setMessageTextInfo(TextInfo textInfo) {
        this.messageTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public PopTip setOnButtonClickListener(OnDialogButtonClickListener<PopTip> onDialogButtonClickListener) {
        this.onButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public PopTip setOnPopTipClickListener(OnDialogButtonClickListener<PopTip> onDialogButtonClickListener) {
        this.onPopTipClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public PopTip setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    public PopTip setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public PopTip setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    public PopTip setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    public PopTip setTintIcon(boolean z10) {
        this.tintIcon = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public PopTip show() {
        PopTip popTip;
        if (this.isHide && getDialogView() != null) {
            getDialogView().setVisibility(0);
            return this;
        }
        super.beforeShow();
        if (getDialogView() != null) {
            BaseDialog.show(getDialogView());
            return this;
        }
        if (DialogX.onlyOnePopTip) {
            List<PopTip> list = popTipList;
            if (list == null || list.isEmpty()) {
                popTip = null;
            } else {
                List<PopTip> list2 = popTipList;
                popTip = list2.get(list2.size() - 1);
            }
            if (popTip != null) {
                popTip.dismiss();
            }
        } else if (popTipList != null) {
            for (int i10 = 0; i10 < popTipList.size(); i10++) {
                popTipList.get(i10).moveUp();
            }
        }
        if (popTipList == null) {
            popTipList = new ArrayList();
        }
        popTipList.add(this);
        int iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_poptip_material : C11401R.layout.layout_dialogx_poptip_material_dark;
        if (this.style.popTipSettings() != null) {
            if (this.style.popTipSettings().layout(isLightTheme()) != 0) {
                iLayout = this.style.popTipSettings().layout(isLightTheme());
            }
            if (this.align == null) {
                if (this.style.popTipSettings().align() == null) {
                    this.align = DialogXStyle.PopTipSettings.ALIGN.BOTTOM;
                } else {
                    this.align = this.style.popTipSettings().align();
                }
            }
            int iEnterAnimResId = this.style.popTipSettings().enterAnimResId(isLightTheme());
            int iExitAnimResId = this.style.popTipSettings().exitAnimResId(isLightTheme());
            int i11 = this.enterAnimResId;
            if (i11 != 0 || (i11 = overrideEnterAnimRes) != 0) {
                iEnterAnimResId = i11;
            } else if (iEnterAnimResId == 0) {
                iEnterAnimResId = C11401R.anim.anim_dialogx_default_enter;
            }
            this.enterAnimResId = iEnterAnimResId;
            int i12 = this.exitAnimResId;
            if (i12 != 0 || (i12 = overrideExitAnimRes) != 0) {
                iExitAnimResId = i12;
            } else if (iExitAnimResId == 0) {
                iExitAnimResId = C11401R.anim.anim_dialogx_default_exit;
            }
            this.exitAnimResId = iExitAnimResId;
            long j10 = this.enterAnimDuration;
            if (j10 == -1) {
                j10 = overrideEnterDuration;
            }
            this.enterAnimDuration = j10;
            long j11 = this.exitAnimDuration;
            if (j11 == -1) {
                j11 = overrideExitDuration;
            }
            this.exitAnimDuration = j11;
        }
        View viewCreateView = createView(iLayout);
        this.dialogImpl = new DialogImpl(viewCreateView);
        if (viewCreateView != null) {
            viewCreateView.setTag(this.f65893me);
        }
        BaseDialog.show(viewCreateView);
        return this;
    }

    public PopTip showAlways() {
        return noAutoDismiss();
    }

    public PopTip showLong() {
        autoDismiss(3500L);
        if (!this.preShow && !this.isShow) {
            show();
        }
        return this;
    }

    public PopTip showShort() {
        autoDismiss(2000L);
        if (!this.preShow && !this.isShow) {
            show();
        }
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void shutdown() {
        dismiss();
    }

    public static PopTip tip(int i10) {
        return show(i10);
    }

    public static PopTip tip(String str, String str2) {
        return show(str, str2);
    }

    public static PopTip tip(int i10, int i11) {
        return show(i10, i11);
    }

    public static PopTip tip(int i10, String str) {
        return show(i10, str);
    }

    public static PopTip tip(int i10, String str, String str2) {
        return show(i10, str, str2);
    }

    public static PopTip build() {
        return new PopTip();
    }

    public PopTip setMessage(CharSequence charSequence) {
        this.message = charSequence;
        refreshUI();
        return this;
    }

    public PopTip setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public static PopTip build(OnBindView<PopTip> onBindView) {
        return new PopTip().setCustomView(onBindView);
    }

    public PopTip setButton(int i10) {
        this.buttonText = getString(i10);
        refreshUI();
        return this;
    }

    public PopTip setButton(CharSequence charSequence, OnDialogButtonClickListener<PopTip> onDialogButtonClickListener) {
        this.buttonText = charSequence;
        this.onButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public PopTip setButton(CharSequence charSequence) {
        this.buttonText = charSequence;
        refreshUI();
        return this;
    }

    public PopTip setButton(OnDialogButtonClickListener<PopTip> onDialogButtonClickListener) {
        this.onButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public PopTip(OnBindView<PopTip> onBindView) {
        this.onBindView = onBindView;
    }

    public PopTip(CharSequence charSequence) {
        this.message = charSequence;
    }

    public PopTip(int i10) {
        this.message = getString(i10);
    }

    public PopTip(int i10, CharSequence charSequence) {
        this.iconResId = i10;
        this.message = charSequence;
    }

    public PopTip(int i10, CharSequence charSequence, CharSequence charSequence2) {
        this.iconResId = i10;
        this.message = charSequence;
        this.buttonText = charSequence2;
    }

    public PopTip(int i10, int i11, int i12) {
        this.iconResId = i10;
        this.message = getString(i11);
        this.buttonText = getString(i12);
    }

    public PopTip(CharSequence charSequence, CharSequence charSequence2) {
        this.message = charSequence;
        this.buttonText = charSequence2;
    }

    public PopTip(int i10, int i11) {
        this.message = getString(i10);
        this.buttonText = getString(i11);
    }

    public PopTip(CharSequence charSequence, OnBindView<PopTip> onBindView) {
        this.message = charSequence;
        this.onBindView = onBindView;
    }

    public PopTip(int i10, OnBindView<PopTip> onBindView) {
        this.message = getString(i10);
        this.onBindView = onBindView;
    }

    public PopTip(int i10, CharSequence charSequence, OnBindView<PopTip> onBindView) {
        this.iconResId = i10;
        this.message = charSequence;
        this.onBindView = onBindView;
    }

    public PopTip(int i10, CharSequence charSequence, CharSequence charSequence2, OnBindView<PopTip> onBindView) {
        this.iconResId = i10;
        this.message = charSequence;
        this.buttonText = charSequence2;
        this.onBindView = onBindView;
    }

    public PopTip() {
    }

    public PopTip(CharSequence charSequence, CharSequence charSequence2, OnBindView<PopTip> onBindView) {
        this.message = charSequence;
        this.buttonText = charSequence2;
        this.onBindView = onBindView;
    }

    public PopTip(int i10, int i11, OnBindView<PopTip> onBindView) {
        this.message = getString(i10);
        this.buttonText = getString(i11);
        this.onBindView = onBindView;
    }

    public static PopTip show(OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(onBindView);
        popTip.show();
        return popTip;
    }

    public static PopTip show(CharSequence charSequence) {
        PopTip popTip = new PopTip(charSequence);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10) {
        PopTip popTip = new PopTip(i10);
        popTip.show();
        return popTip;
    }

    public static PopTip show(CharSequence charSequence, OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(charSequence, onBindView);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(i10, onBindView);
        popTip.show();
        return popTip;
    }

    public static PopTip show(CharSequence charSequence, CharSequence charSequence2) {
        PopTip popTip = new PopTip(charSequence, charSequence2);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, int i11) {
        PopTip popTip = new PopTip(i10, i11);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, CharSequence charSequence, OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(i10, charSequence, onBindView);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, CharSequence charSequence) {
        PopTip popTip = new PopTip(i10, charSequence);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, CharSequence charSequence, CharSequence charSequence2) {
        PopTip popTip = new PopTip(i10, charSequence, charSequence2);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, CharSequence charSequence, CharSequence charSequence2, OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(i10, charSequence, charSequence2, onBindView);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, int i11, int i12, OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(i10, i11, i12, onBindView);
        popTip.show();
        return popTip;
    }

    public static PopTip show(CharSequence charSequence, CharSequence charSequence2, OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(charSequence, charSequence2, onBindView);
        popTip.show();
        return popTip;
    }

    public static PopTip show(int i10, int i11, OnBindView<PopTip> onBindView) {
        PopTip popTip = new PopTip(i10, i11, onBindView);
        popTip.show();
        return popTip;
    }

    public PopTip show(Activity activity) {
        PopTip popTip;
        super.beforeShow();
        if (getDialogView() != null) {
            if (DialogX.onlyOnePopTip) {
                List<PopTip> list = popTipList;
                if (list == null || list.isEmpty()) {
                    popTip = null;
                } else {
                    List<PopTip> list2 = popTipList;
                    popTip = list2.get(list2.size() - 1);
                }
                if (popTip != null) {
                    popTip.dismiss();
                }
            } else if (popTipList != null) {
                for (int i10 = 0; i10 < popTipList.size(); i10++) {
                    popTipList.get(i10).moveUp();
                }
            }
            if (popTipList == null) {
                popTipList = new ArrayList();
            }
            popTipList.add(this);
            int iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_poptip_material : C11401R.layout.layout_dialogx_poptip_material_dark;
            if (this.style.popTipSettings() != null) {
                if (this.style.popTipSettings().layout(isLightTheme()) != 0) {
                    iLayout = this.style.popTipSettings().layout(isLightTheme());
                }
                if (this.align == null) {
                    if (this.style.popTipSettings().align() == null) {
                        this.align = DialogXStyle.PopTipSettings.ALIGN.BOTTOM;
                    } else {
                        this.align = this.style.popTipSettings().align();
                    }
                }
                int iEnterAnimResId = this.style.popTipSettings().enterAnimResId(isLightTheme());
                int iExitAnimResId = this.style.popTipSettings().exitAnimResId(isLightTheme());
                int i11 = this.enterAnimResId;
                if (i11 != 0 || (i11 = overrideEnterAnimRes) != 0) {
                    iEnterAnimResId = i11;
                } else if (iEnterAnimResId == 0) {
                    iEnterAnimResId = C11401R.anim.anim_dialogx_default_enter;
                }
                this.enterAnimResId = iEnterAnimResId;
                int i12 = this.exitAnimResId;
                if (i12 != 0 || (i12 = overrideExitAnimRes) != 0) {
                    iExitAnimResId = i12;
                } else if (iExitAnimResId == 0) {
                    iExitAnimResId = C11401R.anim.anim_dialogx_default_exit;
                }
                this.exitAnimResId = iExitAnimResId;
                long j10 = this.enterAnimDuration;
                if (j10 == -1) {
                    j10 = overrideEnterDuration;
                }
                this.enterAnimDuration = j10;
                long j11 = this.exitAnimDuration;
                if (j11 == -1) {
                    j11 = overrideExitDuration;
                }
                this.exitAnimDuration = j11;
            }
            View viewCreateView = createView(iLayout);
            this.dialogImpl = new DialogImpl(viewCreateView);
            if (viewCreateView != null) {
                viewCreateView.setTag(this.f65893me);
            }
            BaseDialog.show(activity, viewCreateView);
            return this;
        }
        BaseDialog.show(activity, getDialogView());
        return this;
    }
}
