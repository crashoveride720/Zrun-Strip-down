package com.kongzue.dialogx.dialogs;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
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
import com.kongzue.dialogx.util.PopValueAnimator;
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
public class PopNotification extends BaseDialog implements NoTouchInterface {
    public static final int TIME_NO_AUTO_DISMISS_DELAY = -1;
    public static int overrideEnterAnimRes = 0;
    public static long overrideEnterDuration = -1;
    public static int overrideExitAnimRes = 0;
    public static long overrideExitDuration = -1;
    protected static List<PopNotification> popNotificationList;
    protected DialogXStyle.PopNotificationSettings.ALIGN align;
    protected Timer autoDismissTimer;
    protected CharSequence buttonText;
    private float defaultTop;
    protected DialogImpl dialogImpl;
    protected DialogLifecycleCallback<PopNotification> dialogLifecycleCallback;
    protected DialogXAnimInterface<PopNotification> dialogXAnimImpl;
    protected Bitmap iconBitmap;
    protected Drawable iconDrawable;
    protected int iconResId;
    protected int iconSize;
    private boolean isHide;
    protected CharSequence message;
    protected TextInfo messageTextInfo;
    protected OnBindView<PopNotification> onBindView;
    protected OnDialogButtonClickListener<PopNotification> onButtonClickListener;
    protected OnDialogButtonClickListener<PopNotification> onPopNotificationClickListener;
    protected BaseDialog.BOOLEAN tintIcon;
    protected CharSequence title;
    protected TextInfo titleTextInfo;

    /* JADX INFO: renamed from: me */
    protected PopNotification f65891me = this;
    protected int enterAnimResId = 0;
    protected int exitAnimResId = 0;
    protected boolean autoTintIconInLightOrDarkMode = true;
    protected float backgroundRadius = -1.0f;
    protected boolean slideToClose = true;
    protected TextInfo buttonTextInfo = new TextInfo().setBold(true);
    protected int[] bodyMargin = {-1, -1, -1, -1};
    protected long autoDismissDelay = Long.MIN_VALUE;
    protected boolean preRecycle = false;

    /* JADX INFO: renamed from: com.kongzue.dialogx.dialogs.PopNotification$6 */
    public static /* synthetic */ class C114866 {

        /* JADX INFO: renamed from: $SwitchMap$com$kongzue$dialogx$interfaces$DialogXStyle$PopNotificationSettings$ALIGN */
        static final /* synthetic */ int[] f65892x81ac079;

        static {
            int[] iArr = new int[DialogXStyle.PopNotificationSettings.ALIGN.values().length];
            f65892x81ac079 = iArr;
            try {
                iArr[DialogXStyle.PopNotificationSettings.ALIGN.TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65892x81ac079[DialogXStyle.PopNotificationSettings.ALIGN.BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65892x81ac079[DialogXStyle.PopNotificationSettings.ALIGN.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65892x81ac079[DialogXStyle.PopNotificationSettings.ALIGN.TOP_INSIDE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65892x81ac079[DialogXStyle.PopNotificationSettings.ALIGN.BOTTOM_INSIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public class DialogImpl implements DialogConvertViewInterface {
        private List<View> blurViews;
        public ViewGroup boxBody;
        public RelativeLayout boxCustom;
        public DialogXBaseRelativeLayout boxRoot;
        public ImageView imgDialogxPopIcon;
        public TextView txtDialogxButton;
        public TextView txtDialogxPopMessage;
        public TextView txtDialogxPopTitle;

        public DialogImpl(View view) {
            if (view == null) {
                return;
            }
            PopNotification.this.setDialogView(view);
            this.boxRoot = (DialogXBaseRelativeLayout) view.findViewById(C11401R.id.box_root);
            this.boxBody = (ViewGroup) view.findViewById(C11401R.id.box_body);
            this.imgDialogxPopIcon = (ImageView) view.findViewById(C11401R.id.img_dialogx_pop_icon);
            this.txtDialogxPopTitle = (TextView) view.findViewById(C11401R.id.txt_dialogx_pop_title);
            this.txtDialogxPopMessage = (TextView) view.findViewById(C11401R.id.txt_dialogx_pop_message);
            this.txtDialogxButton = (TextView) view.findViewById(C11401R.id.txt_dialogx_button);
            this.boxCustom = (RelativeLayout) view.findViewById(C11401R.id.box_custom);
            this.blurViews = PopNotification.this.findAllBlurView(view);
            init();
            PopNotification.this.dialogImpl = this;
            refreshView();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void doDismiss(View view) {
            if (view != null) {
                view.setEnabled(false);
            }
            if (((BaseDialog) PopNotification.this).dismissAnimFlag || this.boxRoot == null) {
                return;
            }
            ((BaseDialog) PopNotification.this).dismissAnimFlag = true;
            this.boxRoot.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.9
                @Override // java.lang.Runnable
                public void run() {
                    DialogXAnimInterface<PopNotification> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doExitAnim(PopNotification.this.f65891me, dialogImpl.boxBody);
                    BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.9.1
                        @Override // java.lang.Runnable
                        public void run() {
                            PopNotification.this.waitForDismiss();
                        }
                    }, DialogImpl.this.getExitAnimationDuration(null));
                }
            });
        }

        public DialogXAnimInterface<PopNotification> getDialogXAnimImpl() {
            PopNotification popNotification = PopNotification.this;
            if (popNotification.dialogXAnimImpl == null) {
                popNotification.dialogXAnimImpl = new DialogXAnimInterface<PopNotification>() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.10
                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doExitAnim(PopNotification popNotification2, ViewGroup viewGroup) {
                        Activity ownActivity = PopNotification.this.getOwnActivity();
                        DialogImpl dialogImpl = DialogImpl.this;
                        Context context = ownActivity == null ? dialogImpl.boxRoot.getContext() : PopNotification.this.getOwnActivity();
                        int i10 = PopNotification.this.exitAnimResId;
                        if (i10 == 0) {
                            i10 = C11401R.anim.anim_dialogx_notification_exit;
                        }
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i10);
                        long exitAnimationDuration = DialogImpl.this.getExitAnimationDuration(animationLoadAnimation);
                        animationLoadAnimation.setDuration(exitAnimationDuration);
                        animationLoadAnimation.setFillAfter(true);
                        DialogImpl.this.boxBody.startAnimation(animationLoadAnimation);
                        DialogImpl.this.boxRoot.animate().alpha(LlmConfig.TEMPERATURE_MIN).setInterpolator(new AccelerateInterpolator()).setDuration(exitAnimationDuration);
                    }

                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doShowAnim(PopNotification popNotification2, ViewGroup viewGroup) {
                        Activity ownActivity = PopNotification.this.getOwnActivity();
                        int i10 = PopNotification.this.enterAnimResId;
                        if (i10 == 0) {
                            i10 = C11401R.anim.anim_dialogx_notification_enter;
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
            return PopNotification.this.dialogXAnimImpl;
        }

        public long getEnterAnimationDuration(Animation animation) {
            if (animation == null && this.boxBody.getAnimation() != null) {
                animation = this.boxBody.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
            long j10 = PopNotification.overrideEnterDuration;
            if (j10 >= 0) {
                duration = j10;
            }
            return ((BaseDialog) PopNotification.this).enterAnimDuration >= 0 ? ((BaseDialog) PopNotification.this).enterAnimDuration : duration;
        }

        public long getExitAnimationDuration(Animation animation) {
            if (animation == null && this.boxBody.getAnimation() != null) {
                animation = this.boxBody.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
            long j10 = PopNotification.overrideExitDuration;
            if (j10 >= 0) {
                duration = j10;
            }
            return ((BaseDialog) PopNotification.this).exitAnimDuration != -1 ? ((BaseDialog) PopNotification.this).exitAnimDuration : duration;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void init() {
            PopNotification popNotification = PopNotification.this;
            if (popNotification.titleTextInfo == null) {
                popNotification.titleTextInfo = DialogX.titleTextInfo;
            }
            if (popNotification.messageTextInfo == null) {
                popNotification.messageTextInfo = DialogX.messageTextInfo;
            }
            if (popNotification.buttonTextInfo == null) {
                popNotification.buttonTextInfo = DialogX.buttonTextInfo;
            }
            if (((BaseDialog) popNotification).backgroundColor == null) {
                ((BaseDialog) PopNotification.this).backgroundColor = DialogX.backgroundColor;
            }
            PopNotification popNotification2 = PopNotification.this;
            if (popNotification2.autoDismissTimer == null) {
                popNotification2.showShort();
            }
            this.boxRoot.setClickable(false);
            this.boxRoot.setFocusable(false);
            this.boxRoot.setParentDialog(PopNotification.this.f65891me);
            this.boxRoot.setAutoUnsafePlacePadding(false);
            this.boxRoot.setOnLifecycleCallBack(new DialogXBaseRelativeLayout.OnLifecycleCallBack() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.1
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onDismiss() {
                    List<PopNotification> list = PopNotification.popNotificationList;
                    if (list != null) {
                        list.remove(PopNotification.this);
                        if (PopNotification.popNotificationList.isEmpty()) {
                            PopNotification.popNotificationList = null;
                        }
                    }
                    Timer timer = PopNotification.this.autoDismissTimer;
                    if (timer != null) {
                        timer.cancel();
                    }
                    ((BaseDialog) PopNotification.this).isShow = false;
                    PopNotification.this.getDialogLifecycleCallback().onDismiss(PopNotification.this.f65891me);
                    PopNotification popNotification3 = PopNotification.this;
                    popNotification3.onDismiss(popNotification3.f65891me);
                    PopNotification popNotification4 = PopNotification.this;
                    popNotification4.dialogImpl = null;
                    popNotification4.setLifecycleState(AbstractC1035j.b.DESTROYED);
                    System.gc();
                }

                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onShow() {
                    ((BaseDialog) PopNotification.this).isShow = true;
                    ((BaseDialog) PopNotification.this).preShow = false;
                    PopNotification.this.setLifecycleState(AbstractC1035j.b.CREATED);
                    DialogImpl.this.boxRoot.setAlpha(LlmConfig.TEMPERATURE_MIN);
                    PopNotification.this.onDialogShow();
                    PopNotification.this.getDialogLifecycleCallback().onShow(PopNotification.this.f65891me);
                    PopNotification popNotification3 = PopNotification.this;
                    popNotification3.onShow(popNotification3.f65891me);
                }
            });
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.boxBody.getLayoutParams();
            PopNotification popNotification3 = PopNotification.this;
            if (popNotification3.align == null) {
                popNotification3.align = DialogXStyle.PopNotificationSettings.ALIGN.TOP;
            }
            int i10 = C114866.f65892x81ac079[popNotification3.align.ordinal()];
            if (i10 == 1) {
                layoutParams.removeRule(13);
                layoutParams.addRule(10);
            } else if (i10 == 2) {
                layoutParams.removeRule(13);
                layoutParams.addRule(12);
                this.boxRoot.setAutoUnsafePlacePadding(true);
            } else if (i10 == 3) {
                layoutParams.removeRule(10);
                layoutParams.removeRule(12);
                layoutParams.addRule(13);
            }
            this.boxBody.setLayoutParams(layoutParams);
            this.boxRoot.setOnSafeInsetsChangeListener(new OnSafeInsetsChangeListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.2
                @Override // com.kongzue.dialogx.interfaces.OnSafeInsetsChangeListener
                public void onChange(Rect rect) {
                    DialogImpl dialogImpl = DialogImpl.this;
                    PopNotification popNotification4 = PopNotification.this;
                    DialogXStyle.PopNotificationSettings.ALIGN align = popNotification4.align;
                    if (align == DialogXStyle.PopNotificationSettings.ALIGN.TOP) {
                        dialogImpl.boxBody.setY(popNotification4.defaultTop = rect.top + popNotification4.bodyMargin[1]);
                    } else if (align == DialogXStyle.PopNotificationSettings.ALIGN.TOP_INSIDE) {
                        dialogImpl.boxBody.setPadding(0, rect.top, 0, 0);
                    }
                }
            });
            this.boxRoot.setOnBackPressedListener(new DialogXBaseRelativeLayout.PrivateBackPressedListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.3
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.PrivateBackPressedListener
                public boolean onBackPressed() {
                    return false;
                }
            });
            this.boxRoot.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    Integer colorNullable;
                    Float floatStyleAttr;
                    DialogXAnimInterface<PopNotification> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doShowAnim(PopNotification.this.f65891me, dialogImpl.boxBody);
                    if (!DialogX.onlyOnePopNotification && PopNotification.popNotificationList != null) {
                        for (int i11 = 0; i11 < PopNotification.popNotificationList.size() - 1; i11++) {
                            PopNotification.popNotificationList.get(i11).moveUp(DialogImpl.this.boxBody.getHeight());
                        }
                    }
                    if (PopNotification.this.getStyle().popNotificationSettings() == null || PopNotification.this.getStyle().popNotificationSettings().blurBackgroundSettings() == null || !PopNotification.this.getStyle().popNotificationSettings().blurBackgroundSettings().blurBackground()) {
                        colorNullable = null;
                        floatStyleAttr = null;
                    } else {
                        Integer num = ((BaseDialog) PopNotification.this).backgroundColor;
                        DialogImpl dialogImpl2 = DialogImpl.this;
                        if (num == null) {
                            PopNotification popNotification4 = PopNotification.this;
                            colorNullable = popNotification4.getColorNullable(popNotification4.getIntStyleAttr(Integer.valueOf(popNotification4.getStyle().popNotificationSettings().blurBackgroundSettings().blurForwardColorRes(PopNotification.this.isLightTheme()))));
                        } else {
                            colorNullable = ((BaseDialog) PopNotification.this).backgroundColor;
                        }
                        PopNotification popNotification5 = PopNotification.this;
                        floatStyleAttr = popNotification5.getFloatStyleAttr(Float.valueOf(popNotification5.getStyle().popNotificationSettings().blurBackgroundSettings().blurBackgroundRoundRadiusPx()));
                    }
                    if (DialogImpl.this.blurViews != null) {
                        Iterator it = DialogImpl.this.blurViews.iterator();
                        while (it.hasNext()) {
                            BlurViewType blurViewType = (BlurViewType) ((View) it.next());
                            blurViewType.setOverlayColor(((BaseDialog) PopNotification.this).backgroundColor == null ? colorNullable : ((BaseDialog) PopNotification.this).backgroundColor);
                            blurViewType.setRadiusPx(floatStyleAttr);
                        }
                    }
                    PopNotification.this.setLifecycleState(AbstractC1035j.b.RESUMED);
                }
            });
            this.boxBody.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    PopNotification popNotification4 = PopNotification.this;
                    OnDialogButtonClickListener<PopNotification> onDialogButtonClickListener = popNotification4.onPopNotificationClickListener;
                    if (onDialogButtonClickListener == null) {
                        popNotification4.dismiss();
                    } else {
                        if (onDialogButtonClickListener.onClick(popNotification4.f65891me, view)) {
                            return;
                        }
                        PopNotification.this.dismiss();
                    }
                }
            });
            this.txtDialogxButton.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogImpl dialogImpl = DialogImpl.this;
                    PopNotification popNotification4 = PopNotification.this;
                    OnDialogButtonClickListener<PopNotification> onDialogButtonClickListener = popNotification4.onButtonClickListener;
                    if (onDialogButtonClickListener == null) {
                        dialogImpl.doDismiss(view);
                    } else {
                        if (onDialogButtonClickListener.onClick(popNotification4.f65891me, view)) {
                            return;
                        }
                        DialogImpl.this.doDismiss(view);
                    }
                }
            });
            PopNotification.this.onDialogInit();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void refreshView() {
            if (this.boxRoot == null || PopNotification.this.getOwnActivity() == null) {
                return;
            }
            this.boxRoot.setRootPadding(((BaseDialog) PopNotification.this).screenPaddings[0], ((BaseDialog) PopNotification.this).screenPaddings[1], ((BaseDialog) PopNotification.this).screenPaddings[2], ((BaseDialog) PopNotification.this).screenPaddings[3]);
            if (((BaseDialog) PopNotification.this).backgroundColor != null) {
                PopNotification popNotification = PopNotification.this;
                popNotification.tintColor(this.boxBody, ((BaseDialog) popNotification).backgroundColor.intValue());
                List<View> list = this.blurViews;
                if (list != null) {
                    Iterator<View> it = list.iterator();
                    while (it.hasNext()) {
                        ((BlurViewType) ((View) it.next())).setOverlayColor(((BaseDialog) PopNotification.this).backgroundColor);
                    }
                }
            }
            OnBindView<PopNotification> onBindView = PopNotification.this.onBindView;
            if (onBindView == null || onBindView.getCustomView() == null) {
                this.boxCustom.setVisibility(8);
            } else {
                PopNotification popNotification2 = PopNotification.this;
                popNotification2.onBindView.bindParent(this.boxCustom, popNotification2.f65891me);
                this.boxCustom.setVisibility(0);
            }
            if (PopNotification.this.backgroundRadius > -1.0f) {
                GradientDrawable gradientDrawable = (GradientDrawable) this.boxBody.getBackground();
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(PopNotification.this.backgroundRadius);
                }
                this.boxBody.setOutlineProvider(new ViewOutlineProvider() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.7
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), PopNotification.this.backgroundRadius);
                    }
                });
                this.boxBody.setClipToOutline(true);
                List<View> list2 = this.blurViews;
                if (list2 != null) {
                    Iterator<View> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((BlurViewType) ((View) it2.next())).setRadiusPx(Float.valueOf(PopNotification.this.backgroundRadius));
                    }
                }
            }
            PopNotification popNotification3 = PopNotification.this;
            popNotification3.showText(this.txtDialogxPopTitle, popNotification3.title);
            PopNotification popNotification4 = PopNotification.this;
            popNotification4.showText(this.txtDialogxPopMessage, popNotification4.message);
            PopNotification popNotification5 = PopNotification.this;
            popNotification5.showText(this.txtDialogxButton, popNotification5.buttonText);
            BaseDialog.useTextInfo(this.txtDialogxPopTitle, PopNotification.this.titleTextInfo);
            BaseDialog.useTextInfo(this.txtDialogxPopMessage, PopNotification.this.messageTextInfo);
            BaseDialog.useTextInfo(this.txtDialogxButton, PopNotification.this.buttonTextInfo);
            Bitmap bitmap = PopNotification.this.iconBitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                PopNotification popNotification6 = PopNotification.this;
                if (popNotification6.iconDrawable != null) {
                    this.imgDialogxPopIcon.setVisibility(0);
                    this.imgDialogxPopIcon.setImageDrawable(PopNotification.this.iconDrawable);
                } else {
                    int i10 = popNotification6.iconResId;
                    ImageView imageView = this.imgDialogxPopIcon;
                    if (i10 != 0) {
                        imageView.setVisibility(0);
                        this.imgDialogxPopIcon.setImageResource(PopNotification.this.iconResId);
                    } else {
                        imageView.setVisibility(8);
                    }
                }
            } else {
                this.imgDialogxPopIcon.setVisibility(0);
                this.imgDialogxPopIcon.setImageBitmap(PopNotification.this.iconBitmap);
            }
            PopNotification popNotification7 = PopNotification.this;
            if (popNotification7.tintIcon == BaseDialog.BOOLEAN.TRUE) {
                boolean z10 = popNotification7.autoTintIconInLightOrDarkMode;
                ImageView imageView2 = this.imgDialogxPopIcon;
                if (z10) {
                    imageView2.setImageTintList(this.txtDialogxPopTitle.getTextColors());
                } else {
                    imageView2.setImageTintList(null);
                }
            } else {
                this.imgDialogxPopIcon.setImageTintList(null);
            }
            if (PopNotification.this.iconSize > 0) {
                ViewGroup.LayoutParams layoutParams = this.imgDialogxPopIcon.getLayoutParams();
                int i11 = PopNotification.this.iconSize;
                layoutParams.width = i11;
                layoutParams.height = i11;
                this.imgDialogxPopIcon.setLayoutParams(layoutParams);
            }
            boolean z11 = PopNotification.this.slideToClose;
            ViewGroup viewGroup = this.boxBody;
            if (z11) {
                viewGroup.setOnTouchListener(new View.OnTouchListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.8
                    boolean touchDown;
                    float touchY;

                    /* JADX WARN: Code duplicated, block: B:16:0x004d  */
                    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
                    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
                    /* JADX WARN: Code duplicated, block: B:21:0x00a1  */
                    /* JADX WARN: Code duplicated, block: B:22:0x00a4  */
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        float y10;
                        float f10;
                        DialogImpl dialogImpl;
                        long j10;
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            this.touchDown = true;
                            this.touchY = motionEvent.getY();
                        } else if (action == 1) {
                            y10 = DialogImpl.this.boxBody.getY();
                            f10 = PopNotification.this.defaultTop - DialogX.touchSlideTriggerThreshold;
                            dialogImpl = DialogImpl.this;
                            if (y10 < f10) {
                                dialogImpl.doDismiss(view);
                            } else {
                                PopValueAnimator popValueAnimatorOfFloat = PopValueAnimator.ofFloat(dialogImpl.boxBody.getY(), PopNotification.this.defaultTop);
                                DialogImpl.this.boxBody.setTag(popValueAnimatorOfFloat);
                                popValueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.8.1
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                        if (PopNotification.this.getDialogImpl() == null || !((BaseDialog) PopNotification.this).isShow) {
                                            valueAnimator.cancel();
                                            return;
                                        }
                                        ViewGroup viewGroup2 = PopNotification.this.getDialogImpl().boxBody;
                                        if (viewGroup2 == null || !viewGroup2.isAttachedToWindow()) {
                                            return;
                                        }
                                        viewGroup2.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                                    }
                                });
                                if (((BaseDialog) PopNotification.this).enterAnimDuration == -1) {
                                    j10 = 300;
                                } else {
                                    j10 = ((BaseDialog) PopNotification.this).enterAnimDuration;
                                }
                                popValueAnimatorOfFloat.setDuration(j10).setInterpolator(new DecelerateInterpolator(2.0f));
                                popValueAnimatorOfFloat.start();
                                if (Math.abs(DialogImpl.this.boxBody.getY() - PopNotification.this.defaultTop) <= 1.0f && motionEvent.getY() <= this.touchY) {
                                    DialogImpl.this.boxBody.callOnClick();
                                }
                            }
                        } else if (action != 2) {
                            if (action == 3) {
                                y10 = DialogImpl.this.boxBody.getY();
                                f10 = PopNotification.this.defaultTop - DialogX.touchSlideTriggerThreshold;
                                dialogImpl = DialogImpl.this;
                                if (y10 < f10) {
                                    dialogImpl.doDismiss(view);
                                } else {
                                    PopValueAnimator popValueAnimatorOfFloat2 = PopValueAnimator.ofFloat(dialogImpl.boxBody.getY(), PopNotification.this.defaultTop);
                                    DialogImpl.this.boxBody.setTag(popValueAnimatorOfFloat2);
                                    popValueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.DialogImpl.8.1
                                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                            if (PopNotification.this.getDialogImpl() == null || !((BaseDialog) PopNotification.this).isShow) {
                                                valueAnimator.cancel();
                                                return;
                                            }
                                            ViewGroup viewGroup2 = PopNotification.this.getDialogImpl().boxBody;
                                            if (viewGroup2 == null || !viewGroup2.isAttachedToWindow()) {
                                                return;
                                            }
                                            viewGroup2.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                                        }
                                    });
                                    if (((BaseDialog) PopNotification.this).enterAnimDuration == -1) {
                                        j10 = 300;
                                    } else {
                                        j10 = ((BaseDialog) PopNotification.this).enterAnimDuration;
                                    }
                                    popValueAnimatorOfFloat2.setDuration(j10).setInterpolator(new DecelerateInterpolator(2.0f));
                                    popValueAnimatorOfFloat2.start();
                                    if (Math.abs(DialogImpl.this.boxBody.getY() - PopNotification.this.defaultTop) <= 1.0f) {
                                        DialogImpl.this.boxBody.callOnClick();
                                    }
                                }
                            }
                        } else if (this.touchDown) {
                            float y11 = motionEvent.getY() - this.touchY;
                            float y12 = DialogImpl.this.boxBody.getY() + y11;
                            float f11 = PopNotification.this.defaultTop;
                            DialogImpl dialogImpl2 = DialogImpl.this;
                            if (y12 < f11) {
                                ViewGroup viewGroup2 = dialogImpl2.boxBody;
                                viewGroup2.setY(viewGroup2.getY() + y11);
                            } else {
                                dialogImpl2.boxBody.setY(PopNotification.this.defaultTop);
                            }
                        }
                        return false;
                    }
                });
            } else {
                viewGroup.setOnTouchListener(null);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.boxBody.getLayoutParams();
            int[] iArr = PopNotification.this.bodyMargin;
            int i12 = iArr[0];
            if (i12 != -1) {
                layoutParams2.leftMargin = i12;
            }
            int i13 = iArr[1];
            if (i13 != -1) {
                layoutParams2.topMargin = i13;
            }
            int i14 = iArr[2];
            if (i14 != -1) {
                layoutParams2.rightMargin = i14;
            }
            int i15 = iArr[3];
            if (i15 != -1) {
                layoutParams2.bottomMargin = i15;
            }
            this.boxBody.setLayoutParams(layoutParams2);
            PopNotification.this.onDialogRefreshUI();
        }
    }

    public PopNotification(int i10, int i11, int i12, int i13, OnBindView<PopNotification> onBindView) {
        this.iconResId = i10;
        this.title = getString(i11);
        this.message = getString(i12);
        this.buttonText = getString(i13);
        this.onBindView = onBindView;
    }

    public static PopNotification build(DialogXStyle dialogXStyle) {
        return new PopNotification().setStyle(dialogXStyle);
    }

    private boolean isNoSetCustomDelay() {
        return this.autoDismissDelay == Long.MIN_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    public void moveUp(int i10) {
        float f10;
        float paddingTop;
        if (getDialogImpl() == null || getDialogImpl().boxBody == null) {
            return;
        }
        ViewGroup viewGroup = getDialogImpl().boxBody;
        if (getDialogImpl() == null || viewGroup == null) {
            return;
        }
        if (this.style.popNotificationSettings() != null) {
            this.align = this.style.popNotificationSettings().align();
        }
        if (this.align == null) {
            this.align = DialogXStyle.PopNotificationSettings.ALIGN.TOP;
        }
        float y10 = viewGroup.getY();
        if (viewGroup.getTag() instanceof PopValueAnimator) {
            ((PopValueAnimator) viewGroup.getTag()).end();
            y10 = ((PopValueAnimator) viewGroup.getTag()).getEndValue();
        }
        int i11 = C114866.f65892x81ac079[this.align.ordinal()];
        if (i11 == 1) {
            f10 = (i10 * 1.1f) + y10;
        } else if (i11 == 2 || i11 == 3) {
            paddingTop = i10 * 1.1f;
            f10 = y10 - paddingTop;
        } else if (i11 == 4) {
            y10 += i10;
            paddingTop = viewGroup.getPaddingTop();
            f10 = y10 - paddingTop;
        } else if (i11 != 5) {
            f10 = LlmConfig.TEMPERATURE_MIN;
        } else {
            paddingTop = i10 * 1.1f;
            f10 = y10 - paddingTop;
        }
        PopValueAnimator popValueAnimatorOfFloat = PopValueAnimator.ofFloat(viewGroup.getY(), f10);
        viewGroup.setTag(popValueAnimatorOfFloat);
        popValueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.PopNotification.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (PopNotification.this.getDialogImpl() == null || !((BaseDialog) PopNotification.this).isShow) {
                    valueAnimator.cancel();
                    return;
                }
                ViewGroup viewGroup2 = PopNotification.this.getDialogImpl().boxBody;
                if (viewGroup2 == null || !viewGroup2.isAttachedToWindow()) {
                    return;
                }
                viewGroup2.setY(PopNotification.this.defaultTop = ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        long j10 = this.enterAnimDuration;
        if (j10 == -1) {
            j10 = 300;
        }
        popValueAnimatorOfFloat.setDuration(j10).setInterpolator(new DecelerateInterpolator(2.0f));
        popValueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void waitForDismiss() {
        this.preRecycle = true;
        List<PopNotification> list = popNotificationList;
        if (list != null) {
            Iterator<PopNotification> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().preRecycle) {
                    return;
                }
            }
            Iterator it2 = new CopyOnWriteArrayList(popNotificationList).iterator();
            while (it2.hasNext()) {
                BaseDialog.dismiss(((PopNotification) it2.next()).getDialogView());
            }
        }
    }

    public PopNotification autoDismiss(long j10) {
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
        timer2.schedule(new TimerTask() { // from class: com.kongzue.dialogx.dialogs.PopNotification.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                PopNotification.this.dismiss();
            }
        }, j10);
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public void dismiss() {
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopNotification.4
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = PopNotification.this.dialogImpl;
                if (dialogImpl == null) {
                    return;
                }
                dialogImpl.doDismiss(null);
            }
        });
    }

    public DialogXStyle.PopNotificationSettings.ALIGN getAlign() {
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
        OnBindView<PopNotification> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    public DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    public DialogLifecycleCallback<PopNotification> getDialogLifecycleCallback() {
        DialogLifecycleCallback<PopNotification> dialogLifecycleCallback = this.dialogLifecycleCallback;
        return dialogLifecycleCallback == null ? new DialogLifecycleCallback<PopNotification>() { // from class: com.kongzue.dialogx.dialogs.PopNotification.5
        } : dialogLifecycleCallback;
    }

    public DialogXAnimInterface<PopNotification> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    public long getEnterAnimDuration() {
        return this.enterAnimDuration;
    }

    public long getExitAnimDuration() {
        return this.exitAnimDuration;
    }

    public Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public Drawable getIconDrawable() {
        return this.iconDrawable;
    }

    public int getIconResId() {
        return this.iconResId;
    }

    public int getIconSize() {
        return this.iconSize;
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

    public OnDialogButtonClickListener<PopNotification> getOnButtonClickListener() {
        return this.onButtonClickListener;
    }

    public OnDialogButtonClickListener<PopNotification> getOnPopNotificationClickListener() {
        return this.onPopNotificationClickListener;
    }

    public float getRadius() {
        return this.backgroundRadius;
    }

    public boolean getTintIcon() {
        return this.tintIcon == BaseDialog.BOOLEAN.TRUE;
    }

    public CharSequence getTitle() {
        return this.title;
    }

    public TextInfo getTitleTextInfo() {
        return this.titleTextInfo;
    }

    public void hide() {
        this.isHide = true;
        if (getDialogView() != null) {
            getDialogView().setVisibility(8);
        }
    }

    public PopNotification iconError() {
        setTintIcon(false);
        int iDefaultIconError = C11401R.mipmap.ico_dialogx_error;
        if (getStyle().popNotificationSettings() != null && getStyle().popNotificationSettings().defaultIconError() != 0) {
            iDefaultIconError = getStyle().popNotificationSettings().defaultIconError();
        }
        setIconSize(dip2px(26.0f));
        setIconResId(iDefaultIconError);
        return this;
    }

    public PopNotification iconSuccess() {
        setTintIcon(false);
        int iDefaultIconSuccess = C11401R.mipmap.ico_dialogx_success;
        if (getStyle().popNotificationSettings() != null && getStyle().popNotificationSettings().defaultIconSuccess() != 0) {
            iDefaultIconSuccess = getStyle().popNotificationSettings().defaultIconSuccess();
        }
        setIconSize(dip2px(26.0f));
        setIconResId(iDefaultIconSuccess);
        return this;
    }

    public PopNotification iconWarning() {
        setTintIcon(false);
        int iDefaultIconWarning = C11401R.mipmap.ico_dialogx_warning;
        if (getStyle().popNotificationSettings() != null && getStyle().popNotificationSettings().defaultIconWarning() != 0) {
            iDefaultIconWarning = getStyle().popNotificationSettings().defaultIconWarning();
        }
        setIconSize(dip2px(26.0f));
        setIconResId(iDefaultIconWarning);
        return this;
    }

    public boolean isAutoTintIconInLightOrDarkMode() {
        return this.autoTintIconInLightOrDarkMode;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public boolean isCancelable() {
        return false;
    }

    public boolean isSlideToClose() {
        return this.slideToClose;
    }

    public PopNotification noAutoDismiss() {
        autoDismiss(-1L);
        return this;
    }

    public void onDismiss(PopNotification popNotification) {
    }

    public void onShow(PopNotification popNotification) {
    }

    public void refreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopNotification.3
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = PopNotification.this.dialogImpl;
                if (dialogImpl != null) {
                    dialogImpl.refreshView();
                }
            }
        });
    }

    public PopNotification removeCustomView() {
        this.onBindView.clean();
        refreshUI();
        return this;
    }

    public void resetAutoDismissTimer() {
        autoDismiss(this.autoDismissDelay);
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void restartDialog() {
        PopNotification popNotification;
        if (getDialogView() != null) {
            BaseDialog.dismiss(getDialogView());
            this.isShow = false;
        }
        if (getDialogImpl().boxCustom != null) {
            getDialogImpl().boxCustom.removeAllViews();
        }
        if (DialogX.onlyOnePopNotification) {
            List<PopNotification> list = popNotificationList;
            if (list == null || list.isEmpty()) {
                popNotification = null;
            } else {
                List<PopNotification> list2 = popNotificationList;
                popNotification = list2.get(list2.size() - 1);
            }
            if (popNotification != null) {
                popNotification.dismiss();
            }
        }
        if (popNotificationList == null) {
            popNotificationList = new ArrayList();
        }
        popNotificationList.add(this);
        int iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_popnotification_material : C11401R.layout.layout_dialogx_popnotification_material_dark;
        if (this.style.popNotificationSettings() != null) {
            if (this.style.popNotificationSettings().layout(isLightTheme()) != 0) {
                iLayout = this.style.popNotificationSettings().layout(isLightTheme());
            }
            DialogXStyle.PopNotificationSettings.ALIGN align = this.style.popNotificationSettings().align();
            this.align = align;
            if (align == null) {
                this.align = DialogXStyle.PopNotificationSettings.ALIGN.TOP;
            }
            int iEnterAnimResId = this.style.popNotificationSettings().enterAnimResId(isLightTheme());
            int iExitAnimResId = this.style.popNotificationSettings().exitAnimResId(isLightTheme());
            int i10 = this.enterAnimResId;
            if (i10 != 0 || (i10 = overrideEnterAnimRes) != 0) {
                iEnterAnimResId = i10;
            } else if (iEnterAnimResId == 0) {
                iEnterAnimResId = C11401R.anim.anim_dialogx_notification_enter;
            }
            this.enterAnimResId = iEnterAnimResId;
            int i11 = this.exitAnimResId;
            if (i11 != 0 || (i11 = overrideExitAnimRes) != 0) {
                iExitAnimResId = i11;
            } else if (iExitAnimResId == 0) {
                iExitAnimResId = C11401R.anim.anim_dialogx_notification_exit;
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
            viewCreateView.setTag(this.f65891me);
        }
        BaseDialog.show(viewCreateView);
    }

    public PopNotification setAlign(DialogXStyle.PopNotificationSettings.ALIGN align) {
        this.align = align;
        return this;
    }

    public PopNotification setAnimResId(int i10, int i11) {
        this.enterAnimResId = i10;
        this.exitAnimResId = i11;
        return this;
    }

    public PopNotification setAutoTintIconInLightOrDarkMode(boolean z10) {
        this.autoTintIconInLightOrDarkMode = z10;
        refreshUI();
        return this;
    }

    public PopNotification setBackgroundColor(int i10) {
        this.backgroundColor = Integer.valueOf(i10);
        refreshUI();
        return this;
    }

    public PopNotification setBackgroundColorRes(int i10) {
        this.backgroundColor = Integer.valueOf(getColor(i10));
        refreshUI();
        return this;
    }

    public PopNotification setButton(int i10, OnDialogButtonClickListener<PopNotification> onDialogButtonClickListener) {
        this.buttonText = getString(i10);
        this.onButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public PopNotification setButtonTextInfo(TextInfo textInfo) {
        this.buttonTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public PopNotification setCustomView(OnBindView<PopNotification> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    public PopNotification setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    public PopNotification setDialogLifecycleCallback(DialogLifecycleCallback<PopNotification> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65891me);
        }
        return this;
    }

    public PopNotification setDialogXAnimImpl(DialogXAnimInterface<PopNotification> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    public PopNotification setEnterAnimDuration(long j10) {
        this.enterAnimDuration = j10;
        return this;
    }

    public PopNotification setEnterAnimResId(int i10) {
        this.enterAnimResId = i10;
        return this;
    }

    public PopNotification setExitAnimDuration(long j10) {
        this.exitAnimDuration = j10;
        return this;
    }

    public PopNotification setExitAnimResId(int i10) {
        this.exitAnimResId = i10;
        return this;
    }

    public PopNotification setIcon(Bitmap bitmap) {
        this.iconBitmap = bitmap;
        refreshUI();
        return this;
    }

    public PopNotification setIconResId(int i10) {
        this.iconResId = i10;
        refreshUI();
        return this;
    }

    public PopNotification setIconSize(int i10) {
        this.iconSize = i10;
        refreshUI();
        return this;
    }

    public PopNotification setMargin(int i10, int i11, int i12, int i13) {
        int[] iArr = this.bodyMargin;
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        refreshUI();
        return this;
    }

    public PopNotification setMarginBottom(int i10) {
        this.bodyMargin[3] = i10;
        refreshUI();
        return this;
    }

    public PopNotification setMarginLeft(int i10) {
        this.bodyMargin[0] = i10;
        refreshUI();
        return this;
    }

    public PopNotification setMarginRight(int i10) {
        this.bodyMargin[2] = i10;
        refreshUI();
        return this;
    }

    public PopNotification setMarginTop(int i10) {
        this.bodyMargin[1] = i10;
        refreshUI();
        return this;
    }

    public PopNotification setMessage(int i10) {
        this.message = getString(i10);
        refreshUI();
        return this;
    }

    public PopNotification setMessageTextInfo(TextInfo textInfo) {
        this.messageTextInfo = textInfo;
        refreshUI();
        return this;
    }

    public PopNotification setOnButtonClickListener(OnDialogButtonClickListener<PopNotification> onDialogButtonClickListener) {
        this.onButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public PopNotification setOnPopNotificationClickListener(OnDialogButtonClickListener<PopNotification> onDialogButtonClickListener) {
        this.onPopNotificationClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public PopNotification setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    public PopNotification setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public PopNotification setSlideToClose(boolean z10) {
        this.slideToClose = z10;
        refreshUI();
        return this;
    }

    public PopNotification setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    public PopNotification setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    public PopNotification setTintIcon(boolean z10) {
        this.tintIcon = z10 ? BaseDialog.BOOLEAN.TRUE : BaseDialog.BOOLEAN.FALSE;
        refreshUI();
        return this;
    }

    public PopNotification setTitle(CharSequence charSequence) {
        this.title = charSequence;
        refreshUI();
        return this;
    }

    public PopNotification setTitleTextInfo(TextInfo textInfo) {
        this.titleTextInfo = textInfo;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public PopNotification show() {
        PopNotification popNotification;
        if (this.isHide && getDialogView() != null) {
            getDialogView().setVisibility(0);
            return this;
        }
        super.beforeShow();
        if (getDialogView() != null) {
            BaseDialog.show(getDialogView());
            return this;
        }
        if (DialogX.onlyOnePopNotification) {
            List<PopNotification> list = popNotificationList;
            if (list == null || list.isEmpty()) {
                popNotification = null;
            } else {
                List<PopNotification> list2 = popNotificationList;
                popNotification = list2.get(list2.size() - 1);
            }
            if (popNotification != null) {
                popNotification.dismiss();
            }
        }
        if (popNotificationList == null) {
            popNotificationList = new ArrayList();
        }
        popNotificationList.add(this);
        int iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_popnotification_material : C11401R.layout.layout_dialogx_popnotification_material_dark;
        if (this.style.popNotificationSettings() != null) {
            if (this.style.popNotificationSettings().layout(isLightTheme()) != 0) {
                iLayout = this.style.popNotificationSettings().layout(isLightTheme());
            }
            DialogXStyle.PopNotificationSettings.ALIGN align = this.style.popNotificationSettings().align();
            this.align = align;
            if (align == null) {
                this.align = DialogXStyle.PopNotificationSettings.ALIGN.TOP;
            }
            int iEnterAnimResId = this.style.popNotificationSettings().enterAnimResId(isLightTheme());
            int iExitAnimResId = this.style.popNotificationSettings().exitAnimResId(isLightTheme());
            int i10 = this.enterAnimResId;
            if (i10 != 0 || (i10 = overrideEnterAnimRes) != 0) {
                iEnterAnimResId = i10;
            } else if (iEnterAnimResId == 0) {
                iEnterAnimResId = C11401R.anim.anim_dialogx_notification_enter;
            }
            this.enterAnimResId = iEnterAnimResId;
            int i11 = this.exitAnimResId;
            if (i11 != 0 || (i11 = overrideExitAnimRes) != 0) {
                iExitAnimResId = i11;
            } else if (iExitAnimResId == 0) {
                iExitAnimResId = C11401R.anim.anim_dialogx_notification_exit;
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
            viewCreateView.setTag(this.f65891me);
        }
        BaseDialog.show(viewCreateView);
        return this;
    }

    public PopNotification showAlways() {
        return noAutoDismiss();
    }

    public PopNotification showLong() {
        autoDismiss(3500L);
        if (!this.preShow && !this.isShow) {
            show();
        }
        return this;
    }

    public PopNotification showShort() {
        if (isNoSetCustomDelay()) {
            autoDismiss(2000L);
        }
        if (!this.preShow && !this.isShow) {
            show();
        }
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void shutdown() {
        dismiss();
    }

    public PopNotification setIcon(Drawable drawable) {
        this.iconDrawable = drawable;
        return this;
    }

    public static PopNotification build() {
        return new PopNotification();
    }

    public PopNotification setMessage(CharSequence charSequence) {
        this.message = charSequence;
        refreshUI();
        return this;
    }

    public PopNotification setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public static PopNotification build(OnBindView<PopNotification> onBindView) {
        return new PopNotification().setCustomView(onBindView);
    }

    public PopNotification setButton(int i10) {
        this.buttonText = getString(i10);
        refreshUI();
        return this;
    }

    public PopNotification setButton(CharSequence charSequence, OnDialogButtonClickListener<PopNotification> onDialogButtonClickListener) {
        this.buttonText = charSequence;
        this.onButtonClickListener = onDialogButtonClickListener;
        refreshUI();
        return this;
    }

    public PopNotification setButton(CharSequence charSequence) {
        this.buttonText = charSequence;
        refreshUI();
        return this;
    }

    public PopNotification setButton(OnDialogButtonClickListener<PopNotification> onDialogButtonClickListener) {
        this.onButtonClickListener = onDialogButtonClickListener;
        return this;
    }

    public PopNotification(OnBindView<PopNotification> onBindView) {
        this.onBindView = onBindView;
    }

    public PopNotification(CharSequence charSequence) {
        this.title = charSequence;
    }

    public PopNotification(CharSequence charSequence, CharSequence charSequence2) {
        this.title = charSequence;
        this.message = charSequence2;
    }

    public PopNotification(int i10) {
        this.title = getString(i10);
    }

    public PopNotification(int i10, int i11) {
        this.title = getString(i10);
        this.message = getString(i11);
    }

    public PopNotification(int i10, CharSequence charSequence) {
        this.iconResId = i10;
        this.title = charSequence;
    }

    public PopNotification(int i10, CharSequence charSequence, CharSequence charSequence2) {
        this.iconResId = i10;
        this.title = charSequence;
        this.message = charSequence2;
    }

    public PopNotification(int i10, int i11, int i12) {
        this.iconResId = i10;
        this.title = getString(i11);
        this.message = getString(i12);
    }

    public PopNotification(CharSequence charSequence, OnBindView<PopNotification> onBindView) {
        this.title = charSequence;
        this.onBindView = onBindView;
    }

    public PopNotification(CharSequence charSequence, CharSequence charSequence2, OnBindView<PopNotification> onBindView) {
        this.title = charSequence;
        this.message = charSequence2;
        this.onBindView = onBindView;
    }

    public PopNotification(int i10, OnBindView<PopNotification> onBindView) {
        this.title = getString(i10);
        this.onBindView = onBindView;
    }

    public PopNotification(int i10, int i11, OnBindView<PopNotification> onBindView) {
        this.title = getString(i10);
        this.message = getString(i11);
        this.onBindView = onBindView;
    }

    public PopNotification(int i10, CharSequence charSequence, OnBindView<PopNotification> onBindView) {
        this.iconResId = i10;
        this.title = charSequence;
        this.onBindView = onBindView;
    }

    public PopNotification(int i10, CharSequence charSequence, CharSequence charSequence2, OnBindView<PopNotification> onBindView) {
        this.iconResId = i10;
        this.title = charSequence;
        this.message = charSequence2;
        this.onBindView = onBindView;
    }

    public PopNotification(int i10, int i11, int i12, OnBindView<PopNotification> onBindView) {
        this.iconResId = i10;
        this.title = getString(i11);
        this.message = getString(i12);
        this.onBindView = onBindView;
    }

    public static PopNotification show(OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(onBindView);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(CharSequence charSequence) {
        PopNotification popNotification = new PopNotification(charSequence);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(CharSequence charSequence, CharSequence charSequence2) {
        PopNotification popNotification = new PopNotification(charSequence, charSequence2);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10) {
        PopNotification popNotification = new PopNotification(i10);
        popNotification.show();
        return popNotification;
    }

    public PopNotification(int i10, int i11, int i12, int i13) {
        this.iconResId = i10;
        this.title = getString(i11);
        this.message = getString(i12);
        this.buttonText = getString(i13);
    }

    public static PopNotification show(int i10, int i11) {
        PopNotification popNotification = new PopNotification(i10, i11);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(CharSequence charSequence, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(charSequence, onBindView);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(CharSequence charSequence, CharSequence charSequence2, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(charSequence, charSequence2, onBindView);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(i10, onBindView);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, int i11, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(i10, i11, onBindView);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, CharSequence charSequence, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(i10, charSequence, onBindView);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, CharSequence charSequence, CharSequence charSequence2, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(i10, charSequence, charSequence2, onBindView);
        popNotification.show();
        return popNotification;
    }

    public PopNotification() {
    }

    public static PopNotification show(int i10, CharSequence charSequence) {
        PopNotification popNotification = new PopNotification(i10, charSequence);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, CharSequence charSequence, CharSequence charSequence2) {
        PopNotification popNotification = new PopNotification(i10, charSequence, charSequence2);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, int i11, int i12) {
        PopNotification popNotification = new PopNotification(i10, i11, i12);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, int i11, int i12, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(i10, i11, i12, onBindView);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, int i11, int i12, int i13) {
        PopNotification popNotification = new PopNotification(i10, i11, i12, i13);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, int i11, int i12, int i13, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(i10, i11, i12, i13, onBindView);
        popNotification.show();
        return popNotification;
    }

    public PopNotification(int i10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        this.iconResId = i10;
        this.title = charSequence;
        this.message = charSequence2;
        this.buttonText = charSequence3;
    }

    public static PopNotification show(int i10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        PopNotification popNotification = new PopNotification(i10, charSequence, charSequence2, charSequence3);
        popNotification.show();
        return popNotification;
    }

    public static PopNotification show(int i10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, OnBindView<PopNotification> onBindView) {
        PopNotification popNotification = new PopNotification(i10, charSequence, charSequence2, charSequence3, onBindView);
        popNotification.show();
        return popNotification;
    }

    public PopNotification show(Activity activity) {
        PopNotification popNotification;
        super.beforeShow();
        if (getDialogView() != null) {
            if (DialogX.onlyOnePopNotification) {
                List<PopNotification> list = popNotificationList;
                if (list == null || list.isEmpty()) {
                    popNotification = null;
                } else {
                    List<PopNotification> list2 = popNotificationList;
                    popNotification = list2.get(list2.size() - 1);
                }
                if (popNotification != null) {
                    popNotification.dismiss();
                }
            }
            if (popNotificationList == null) {
                popNotificationList = new ArrayList();
            }
            popNotificationList.add(this);
            int iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_popnotification_material : C11401R.layout.layout_dialogx_popnotification_material_dark;
            if (this.style.popNotificationSettings() != null) {
                if (this.style.popNotificationSettings().layout(isLightTheme()) != 0) {
                    iLayout = this.style.popNotificationSettings().layout(isLightTheme());
                }
                DialogXStyle.PopNotificationSettings.ALIGN align = this.style.popNotificationSettings().align();
                this.align = align;
                if (align == null) {
                    this.align = DialogXStyle.PopNotificationSettings.ALIGN.TOP;
                }
                int iEnterAnimResId = this.style.popNotificationSettings().enterAnimResId(isLightTheme());
                int iExitAnimResId = this.style.popNotificationSettings().exitAnimResId(isLightTheme());
                int i10 = this.enterAnimResId;
                if (i10 != 0 || (i10 = overrideEnterAnimRes) != 0) {
                    iEnterAnimResId = i10;
                } else if (iEnterAnimResId == 0) {
                    iEnterAnimResId = C11401R.anim.anim_dialogx_notification_enter;
                }
                this.enterAnimResId = iEnterAnimResId;
                int i11 = this.exitAnimResId;
                if (i11 != 0 || (i11 = overrideExitAnimRes) != 0) {
                    iExitAnimResId = i11;
                } else if (iExitAnimResId == 0) {
                    iExitAnimResId = C11401R.anim.anim_dialogx_notification_exit;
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
                viewCreateView.setTag(this.f65891me);
            }
            BaseDialog.show(activity, viewCreateView);
            return this;
        }
        BaseDialog.show(activity, getDialogView());
        return this;
    }

    public PopNotification(int i10, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, OnBindView<PopNotification> onBindView) {
        this.iconResId = i10;
        this.title = charSequence;
        this.message = charSequence2;
        this.buttonText = charSequence3;
        this.onBindView = onBindView;
    }
}
