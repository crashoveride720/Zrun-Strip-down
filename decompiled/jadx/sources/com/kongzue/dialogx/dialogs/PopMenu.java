package com.kongzue.dialogx.dialogs;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Outline;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.lifecycle.AbstractC1035j;
import com.artillery.ctc.uitls.MemoryConstants;
import com.kongzue.dialogx.C11401R;
import com.kongzue.dialogx.DialogX;
import com.kongzue.dialogx.interfaces.BaseDialog;
import com.kongzue.dialogx.interfaces.BlurViewType;
import com.kongzue.dialogx.interfaces.DialogConvertViewInterface;
import com.kongzue.dialogx.interfaces.DialogLifecycleCallback;
import com.kongzue.dialogx.interfaces.DialogXAnimInterface;
import com.kongzue.dialogx.interfaces.DialogXStyle;
import com.kongzue.dialogx.interfaces.MenuItemLayoutRefreshCallback;
import com.kongzue.dialogx.interfaces.OnBackPressedListener;
import com.kongzue.dialogx.interfaces.OnBackgroundMaskClickListener;
import com.kongzue.dialogx.interfaces.OnBindView;
import com.kongzue.dialogx.interfaces.OnIconChangeCallBack;
import com.kongzue.dialogx.interfaces.OnMenuItemClickListener;
import com.kongzue.dialogx.util.DialogXViewLoc;
import com.kongzue.dialogx.util.PopMenuArrayAdapter;
import com.kongzue.dialogx.util.TextInfo;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import com.kongzue.dialogx.util.views.PopMenuListView;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PopMenu extends BaseDialog {
    public static long overrideEnterDuration = -1;
    public static long overrideExitDuration = -1;
    private ViewTreeObserver.OnDrawListener baseViewDrawListener;
    protected WeakReference<View> baseViewWeakReference;
    private boolean closing;
    protected DialogImpl dialogImpl;
    protected DialogLifecycleCallback<PopMenu> dialogLifecycleCallback;
    protected DialogXAnimInterface<PopMenu> dialogXAnimImpl;
    protected boolean hideWithExitAnim;
    protected boolean isEnterAnimRunning;
    private boolean isHide;
    protected List<CharSequence> menuList;
    protected PopMenuArrayAdapter menuListAdapter;
    protected MenuItemLayoutRefreshCallback<PopMenu> menuMenuItemLayoutRefreshCallback;
    protected TextInfo menuTextInfo;
    protected OnBackPressedListener<PopMenu> onBackPressedListener;
    protected OnBackgroundMaskClickListener<PopMenu> onBackgroundMaskClickListener;
    protected OnBindView<PopMenu> onBindView;
    protected OnIconChangeCallBack<PopMenu> onIconChangeCallBack;
    protected OnMenuItemClickListener<PopMenu> onMenuItemClickListener;
    private int selectIndex;
    protected int selectItemYDeviation;
    private ViewTreeObserver viewTreeObserver;

    /* JADX INFO: renamed from: me */
    protected PopMenu f65890me = this;
    protected boolean bkgInterceptTouch = true;
    protected boolean overlayBaseView = true;
    protected int width = -1;
    protected int height = -1;
    protected boolean offScreen = false;
    protected float backgroundRadius = -1.0f;
    protected int pressedIndex = -1;
    protected int alignGravity = -1;
    protected DialogXViewLoc baseViewLoc = new DialogXViewLoc();

    public class DialogImpl implements DialogConvertViewInterface {
        private List<View> blurViews;
        public MaxRelativeLayout boxBody;
        public RelativeLayout boxCustom;
        public DialogXBaseRelativeLayout boxRoot;
        public PopMenuListView listMenu;

        public DialogImpl(View view) {
            if (view == null) {
                return;
            }
            PopMenu.this.setDialogView(view);
            this.boxRoot = (DialogXBaseRelativeLayout) view.findViewById(C11401R.id.box_root);
            this.boxBody = (MaxRelativeLayout) view.findViewById(C11401R.id.box_body);
            this.boxCustom = (RelativeLayout) view.findViewById(C11401R.id.box_custom);
            this.listMenu = (PopMenuListView) view.findViewById(C11401R.id.listMenu);
            this.boxBody.setVisibility(4);
            this.blurViews = PopMenu.this.findAllBlurView(view);
            this.boxBody.setX(-1.0f);
            this.boxBody.setY(-1.0f);
            init();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isUseBlurBackground() {
            return (((BaseDialog) PopMenu.this).style.popMenuSettings() == null || ((BaseDialog) PopMenu.this).style.popMenuSettings().blurBackgroundSettings() == null || !((BaseDialog) PopMenu.this).style.popMenuSettings().blurBackgroundSettings().blurBackground()) ? false : true;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void doDismiss(View view) {
            if (view != null) {
                view.setEnabled(false);
            }
            if (((BaseDialog) PopMenu.this).dismissAnimFlag || this.boxRoot == null) {
                return;
            }
            ((BaseDialog) PopMenu.this).dismissAnimFlag = true;
            this.boxRoot.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    DialogXAnimInterface<PopMenu> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doExitAnim(PopMenu.this.f65890me, dialogImpl.boxBody);
                    BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (PopMenu.this.baseViewDrawListener != null) {
                                ViewTreeObserver viewTreeObserver = PopMenu.this.viewTreeObserver;
                                RunnableC114797 runnableC114797 = RunnableC114797.this;
                                if (viewTreeObserver != null) {
                                    PopMenu popMenu = PopMenu.this;
                                    popMenu.removeDrawListener(popMenu.viewTreeObserver, PopMenu.this.baseViewDrawListener);
                                } else if (PopMenu.this.baseView() != null) {
                                    PopMenu popMenu2 = PopMenu.this;
                                    popMenu2.removeDrawListener(popMenu2.baseView().getViewTreeObserver(), PopMenu.this.baseViewDrawListener);
                                }
                                PopMenu.this.baseViewDrawListener = null;
                                PopMenu.this.viewTreeObserver = null;
                            }
                            BaseDialog.dismiss(PopMenu.this.getDialogView());
                        }
                    }, DialogImpl.this.getExitAnimationDuration(null));
                }
            });
        }

        public DialogXAnimInterface<PopMenu> getDialogXAnimImpl() {
            PopMenu popMenu = PopMenu.this;
            if (popMenu.dialogXAnimImpl == null) {
                popMenu.dialogXAnimImpl = new DialogXAnimInterface<PopMenu>() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.8
                    int selectMenuIndex = -1;

                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doExitAnim(PopMenu popMenu2, ViewGroup viewGroup) {
                        Activity ownActivity = PopMenu.this.getOwnActivity();
                        DialogImpl dialogImpl = DialogImpl.this;
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(ownActivity == null ? dialogImpl.boxRoot.getContext() : PopMenu.this.getOwnActivity(), C11401R.anim.anim_dialogx_default_exit);
                        long exitAnimationDuration = DialogImpl.this.getExitAnimationDuration(animationLoadAnimation);
                        animationLoadAnimation.setDuration(exitAnimationDuration);
                        DialogImpl.this.boxBody.startAnimation(animationLoadAnimation);
                        DialogImpl.this.boxRoot.animate().alpha(LlmConfig.TEMPERATURE_MIN).setInterpolator(new AccelerateInterpolator()).setDuration(exitAnimationDuration);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, LlmConfig.TEMPERATURE_MIN);
                        valueAnimatorOfFloat.setDuration(exitAnimationDuration);
                        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.8.3
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                DialogImpl dialogImpl2 = DialogImpl.this;
                                if (dialogImpl2.boxRoot == null || PopMenu.this.baseView() != null) {
                                    return;
                                }
                                DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                            }
                        });
                        valueAnimatorOfFloat.start();
                    }

                    @Override // com.kongzue.dialogx.interfaces.DialogXAnimInterface
                    public void doShowAnim(PopMenu popMenu2, ViewGroup viewGroup) {
                        long enterAnimationDuration = DialogImpl.this.getEnterAnimationDuration(null);
                        View viewBaseView = PopMenu.this.baseView();
                        DialogImpl dialogImpl = DialogImpl.this;
                        if (viewBaseView == null) {
                            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) dialogImpl.boxBody.getLayoutParams();
                            layoutParams.addRule(13);
                            layoutParams.width = PopMenu.this.getWidth() != -1 ? PopMenu.this.getWidth() : -1;
                            layoutParams.leftMargin = PopMenu.this.dip2px(50.0f);
                            layoutParams.rightMargin = PopMenu.this.dip2px(50.0f);
                            DialogImpl.this.boxBody.setLayoutParams(layoutParams);
                            DialogImpl.this.boxBody.setAlpha(LlmConfig.TEMPERATURE_MIN);
                            if (!DialogImpl.this.isUseBlurBackground()) {
                                DialogImpl dialogImpl2 = DialogImpl.this;
                                dialogImpl2.boxBody.setElevation(PopMenu.this.dip2px(20.0f));
                            }
                            DialogImpl.this.boxBody.setVisibility(0);
                            DialogImpl.this.boxBody.animate().alpha(1.0f).setDuration(enterAnimationDuration);
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
                            valueAnimatorOfFloat.setDuration(enterAnimationDuration);
                            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.8.2
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                    DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                                }
                            });
                            valueAnimatorOfFloat.start();
                            return;
                        }
                        final int bodyRealHeight = PopMenu.this.getBodyRealHeight();
                        DialogImpl.this.boxBody.getLayoutParams().height = 1;
                        DialogImpl dialogImpl3 = DialogImpl.this;
                        if (PopMenu.this.overlayBaseView && !dialogImpl3.listMenu.isCanScroll()) {
                            if (PopMenu.this.baseView() instanceof TextView) {
                                String string = ((TextView) PopMenu.this.baseView()).getText().toString();
                                for (CharSequence charSequence : PopMenu.this.menuList) {
                                    if (TextUtils.equals(charSequence.toString(), string)) {
                                        this.selectMenuIndex = PopMenu.this.menuList.indexOf(charSequence);
                                        break;
                                    }
                                }
                            }
                            int i10 = this.selectMenuIndex;
                            if (i10 != -1) {
                                int[] iArr = new int[2];
                                if (DialogImpl.this.listMenu.getChildAt(i10) != null) {
                                    int measuredHeight = DialogImpl.this.listMenu.getChildAt(this.selectMenuIndex).getMeasuredHeight();
                                    DialogImpl.this.listMenu.getChildAt(this.selectMenuIndex).getLocationInWindow(iArr);
                                    PopMenu popMenu3 = PopMenu.this;
                                    popMenu3.selectItemYDeviation = (int) (((popMenu3.baseView().getMeasuredHeight() / 2.0f) - (iArr[1] - DialogImpl.this.boxBody.getY())) - (measuredHeight / 2.0f));
                                }
                            }
                        }
                        PopMenu.this.refreshMenuLoc();
                        PopMenu popMenu4 = PopMenu.this;
                        popMenu4.selectItemYDeviation = (int) (popMenu4.getMenuLoc().getY() - PopMenu.this.baseViewLoc.getY());
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(LlmConfig.TEMPERATURE_MIN, 1.0f);
                        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator());
                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.8.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                                if (!((BaseDialog) PopMenu.this).isShow || PopMenu.this.getDialogImpl() == null || PopMenu.this.getDialogImpl().boxBody == null) {
                                    return;
                                }
                                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                                PopMenu popMenu5 = PopMenu.this;
                                popMenu5.isEnterAnimRunning = fFloatValue != 1.0f;
                                DialogXViewLoc menuLoc = popMenu5.getMenuLoc();
                                int i11 = fFloatValue == 1.0f ? -2 : (int) (bodyRealHeight * fFloatValue);
                                DialogImpl.this.boxBody.getLayoutParams().height = i11;
                                ViewGroup.LayoutParams layoutParams2 = DialogImpl.this.boxBody.getLayoutParams();
                                int width = PopMenu.this.getWidth();
                                C114808 c114808 = C114808.this;
                                layoutParams2.width = width == -1 ? PopMenu.this.baseView().getWidth() : PopMenu.this.getWidth();
                                float f10 = i11;
                                if (DialogImpl.this.boxBody.getY() + f10 > DialogImpl.this.boxRoot.getSafeHeight()) {
                                    DialogImpl dialogImpl4 = DialogImpl.this;
                                    dialogImpl4.boxBody.setY(dialogImpl4.boxRoot.getSafeHeight() - f10);
                                }
                                if (menuLoc.getX() == -1.0f) {
                                    menuLoc = PopMenu.this.baseViewLoc;
                                }
                                float x10 = menuLoc.getX();
                                float y10 = PopMenu.this.baseViewLoc.getY();
                                DialogImpl dialogImpl5 = DialogImpl.this;
                                PopMenu popMenu6 = PopMenu.this;
                                float useAreaHeight = y10 + (popMenu6.selectItemYDeviation * fFloatValue);
                                if (!popMenu6.offScreen) {
                                    if (x10 < LlmConfig.TEMPERATURE_MIN) {
                                        x10 = 0.0f;
                                    }
                                    if (useAreaHeight < LlmConfig.TEMPERATURE_MIN) {
                                        useAreaHeight = 0.0f;
                                    }
                                    if (dialogImpl5.boxBody.getWidth() + x10 > DialogImpl.this.boxRoot.getUseAreaWidth()) {
                                        x10 = DialogImpl.this.boxRoot.getUseAreaWidth() - DialogImpl.this.boxBody.getWidth();
                                    }
                                    if (DialogImpl.this.boxBody.getHeight() + useAreaHeight > DialogImpl.this.boxRoot.getUseAreaHeight()) {
                                        useAreaHeight = DialogImpl.this.boxRoot.getUseAreaHeight() - DialogImpl.this.boxBody.getHeight();
                                    }
                                }
                                DialogImpl.this.boxBody.setX(x10);
                                DialogImpl.this.boxBody.setY(useAreaHeight);
                                DialogImpl.this.boxBody.requestLayout();
                                if (DialogImpl.this.boxBody.getVisibility() != 0) {
                                    DialogImpl.this.boxBody.setVisibility(0);
                                }
                                if (DialogImpl.this.isUseBlurBackground()) {
                                    DialogImpl.this.boxRoot.setBkgAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                                }
                            }
                        });
                        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(2.0f));
                        valueAnimatorOfFloat2.setDuration(enterAnimationDuration);
                        valueAnimatorOfFloat2.start();
                    }
                };
            }
            return PopMenu.this.dialogXAnimImpl;
        }

        public long getEnterAnimationDuration(Animation animation) {
            if (animation == null && this.boxBody.getAnimation() != null) {
                animation = this.boxBody.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 150L : animation.getDuration();
            long j10 = PopMenu.overrideEnterDuration;
            if (j10 >= 0) {
                duration = j10;
            }
            return ((BaseDialog) PopMenu.this).enterAnimDuration >= 0 ? ((BaseDialog) PopMenu.this).enterAnimDuration : duration;
        }

        public long getExitAnimationDuration(Animation animation) {
            if (animation == null && this.boxBody.getAnimation() != null) {
                animation = this.boxBody.getAnimation();
            }
            long duration = (animation == null || animation.getDuration() == 0) ? 150L : animation.getDuration();
            long j10 = PopMenu.overrideExitDuration;
            if (j10 >= 0) {
                duration = j10;
            }
            return ((BaseDialog) PopMenu.this).exitAnimDuration != -1 ? ((BaseDialog) PopMenu.this).exitAnimDuration : duration;
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void init() {
            int iOverrideMenuDividerDrawableRes;
            int iOverrideMenuDividerHeight;
            PopMenu.this.closing = false;
            PopMenu popMenu = PopMenu.this;
            if (popMenu.menuListAdapter == null) {
                PopMenu popMenu2 = PopMenu.this;
                popMenu.menuListAdapter = new PopMenuArrayAdapter(popMenu2.f65890me, popMenu2.getOwnActivity(), PopMenu.this.menuList);
            }
            this.boxRoot.setParentDialog(PopMenu.this.f65890me);
            this.boxRoot.setOnLifecycleCallBack(new DialogXBaseRelativeLayout.OnLifecycleCallBack() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.1
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onDismiss() {
                    ((BaseDialog) PopMenu.this).isShow = false;
                    PopMenu.this.getDialogLifecycleCallback().onDismiss(PopMenu.this.f65890me);
                    PopMenu popMenu3 = PopMenu.this;
                    popMenu3.onDismiss(popMenu3.f65890me);
                    PopMenu popMenu4 = PopMenu.this;
                    popMenu4.menuListAdapter = null;
                    popMenu4.dialogImpl = null;
                    popMenu4.baseView(null);
                    PopMenu popMenu5 = PopMenu.this;
                    popMenu5.dialogLifecycleCallback = null;
                    popMenu5.setLifecycleState(AbstractC1035j.b.DESTROYED);
                    System.gc();
                }

                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.OnLifecycleCallBack
                public void onShow() {
                    ((BaseDialog) PopMenu.this).isShow = true;
                    ((BaseDialog) PopMenu.this).preShow = false;
                    PopMenu.this.setLifecycleState(AbstractC1035j.b.CREATED);
                    PopMenu.this.onDialogShow();
                    PopMenu.this.getDialogLifecycleCallback().onShow(PopMenu.this.f65890me);
                    PopMenu popMenu3 = PopMenu.this;
                    popMenu3.onShow(popMenu3.f65890me);
                    PopMenu.this.refreshUI();
                }
            });
            this.boxRoot.setOnBackPressedListener(new DialogXBaseRelativeLayout.PrivateBackPressedListener() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.2
                @Override // com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout.PrivateBackPressedListener
                public boolean onBackPressed() {
                    PopMenu popMenu3 = PopMenu.this;
                    OnBackPressedListener<PopMenu> onBackPressedListener = popMenu3.onBackPressedListener;
                    if (onBackPressedListener != null) {
                        if (!onBackPressedListener.onBackPressed(popMenu3.f65890me)) {
                            return true;
                        }
                        PopMenu.this.dismiss();
                        return true;
                    }
                    if (!popMenu3.isCancelable()) {
                        return true;
                    }
                    PopMenu.this.dismiss();
                    return true;
                }
            });
            PopMenuListView popMenuListView = this.listMenu;
            FrameLayout rootFrameLayout = PopMenu.this.getRootFrameLayout();
            PopMenu popMenu3 = PopMenu.this;
            popMenuListView.setMaxHeight(rootFrameLayout == null ? popMenu3.dip2px(500.0f) : popMenu3.getRootFrameLayout().getMeasuredHeight() - PopMenu.this.dip2px(150.0f));
            this.boxBody.setVisibility(4);
            this.boxBody.post(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    Integer colorNullable;
                    Float floatStyleAttr;
                    DialogXAnimInterface<PopMenu> dialogXAnimImpl = DialogImpl.this.getDialogXAnimImpl();
                    DialogImpl dialogImpl = DialogImpl.this;
                    dialogXAnimImpl.doShowAnim(PopMenu.this.f65890me, dialogImpl.boxBody);
                    PopMenu.this.setLifecycleState(AbstractC1035j.b.RESUMED);
                    if (((BaseDialog) PopMenu.this).style.popMenuSettings() == null || ((BaseDialog) PopMenu.this).style.popMenuSettings().blurBackgroundSettings() == null) {
                        colorNullable = null;
                        floatStyleAttr = null;
                    } else {
                        PopMenu popMenu4 = PopMenu.this;
                        colorNullable = popMenu4.getColorNullable(popMenu4.getIntStyleAttr(Integer.valueOf(((BaseDialog) popMenu4).style.popMenuSettings().blurBackgroundSettings().blurForwardColorRes(PopMenu.this.isLightTheme()))));
                        PopMenu popMenu5 = PopMenu.this;
                        floatStyleAttr = popMenu5.getFloatStyleAttr(Float.valueOf(((BaseDialog) popMenu5).style.popMenuSettings().blurBackgroundSettings().blurBackgroundRoundRadiusPx()));
                    }
                    if (DialogImpl.this.blurViews != null) {
                        Iterator it = DialogImpl.this.blurViews.iterator();
                        while (it.hasNext()) {
                            BlurViewType blurViewType = (BlurViewType) ((View) it.next());
                            blurViewType.setOverlayColor(((BaseDialog) PopMenu.this).backgroundColor == null ? colorNullable : ((BaseDialog) PopMenu.this).backgroundColor);
                            blurViewType.setRadiusPx(floatStyleAttr);
                        }
                    }
                }
            });
            if (((BaseDialog) PopMenu.this).style.popMenuSettings() != null) {
                iOverrideMenuDividerDrawableRes = ((BaseDialog) PopMenu.this).style.popMenuSettings().overrideMenuDividerDrawableRes(PopMenu.this.isLightTheme());
                iOverrideMenuDividerHeight = ((BaseDialog) PopMenu.this).style.popMenuSettings().overrideMenuDividerHeight(PopMenu.this.isLightTheme());
            } else {
                iOverrideMenuDividerDrawableRes = 0;
                iOverrideMenuDividerHeight = 0;
            }
            if (iOverrideMenuDividerDrawableRes == 0) {
                iOverrideMenuDividerDrawableRes = PopMenu.this.isLightTheme() ? C11401R.drawable.rect_dialogx_material_menu_split_divider : C11401R.drawable.rect_dialogx_material_menu_split_divider_night;
            }
            this.listMenu.setOverScrollMode(2);
            this.listMenu.setVerticalScrollBarEnabled(false);
            this.listMenu.setDivider(PopMenu.this.getResources().getDrawable(iOverrideMenuDividerDrawableRes));
            this.listMenu.setDividerHeight(iOverrideMenuDividerHeight);
            this.listMenu.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.4
                @Override // android.widget.AdapterView.OnItemClickListener
                public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                    PopMenu.this.selectIndex = i10;
                    if (PopMenu.this.closing) {
                        return;
                    }
                    OnMenuItemClickListener<PopMenu> onMenuItemClickListener = PopMenu.this.getOnMenuItemClickListener();
                    PopMenu popMenu4 = PopMenu.this;
                    if (onMenuItemClickListener.onClick(popMenu4.f65890me, popMenu4.menuList.get(i10), i10)) {
                        return;
                    }
                    PopMenu.this.dismiss();
                }
            });
            PopMenu.this.onDialogInit();
        }

        @Override // com.kongzue.dialogx.interfaces.DialogConvertViewInterface
        public void refreshView() {
            if (this.boxRoot == null || PopMenu.this.getOwnActivity() == null) {
                return;
            }
            this.boxRoot.setRootPadding(((BaseDialog) PopMenu.this).screenPaddings[0], ((BaseDialog) PopMenu.this).screenPaddings[1], ((BaseDialog) PopMenu.this).screenPaddings[2], ((BaseDialog) PopMenu.this).screenPaddings[3]);
            if (this.listMenu.getAdapter() == null) {
                this.listMenu.setAdapter((ListAdapter) PopMenu.this.menuListAdapter);
            } else {
                List<CharSequence> menuList = PopMenu.this.menuListAdapter.getMenuList();
                PopMenu popMenu = PopMenu.this;
                if (menuList != popMenu.menuList) {
                    PopMenu popMenu2 = PopMenu.this;
                    popMenu.menuListAdapter = new PopMenuArrayAdapter(popMenu2.f65890me, popMenu2.getOwnActivity(), PopMenu.this.menuList);
                    this.listMenu.setAdapter((ListAdapter) PopMenu.this.menuListAdapter);
                } else {
                    popMenu.menuListAdapter.notifyDataSetChanged();
                }
            }
            PopMenu popMenu3 = PopMenu.this;
            if (popMenu3.bkgInterceptTouch) {
                boolean zIsCancelable = popMenu3.isCancelable();
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.boxRoot;
                if (zIsCancelable) {
                    dialogXBaseRelativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.5
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            PopMenu popMenu4 = PopMenu.this;
                            OnBackgroundMaskClickListener<PopMenu> onBackgroundMaskClickListener = popMenu4.onBackgroundMaskClickListener;
                            if (onBackgroundMaskClickListener == null || !onBackgroundMaskClickListener.onClick(popMenu4.f65890me, view)) {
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
            if (PopMenu.this.backgroundRadius > -1.0f) {
                GradientDrawable gradientDrawable = (GradientDrawable) this.boxBody.getBackground();
                if (gradientDrawable != null) {
                    gradientDrawable.setCornerRadius(PopMenu.this.backgroundRadius);
                }
                this.boxBody.setOutlineProvider(new ViewOutlineProvider() { // from class: com.kongzue.dialogx.dialogs.PopMenu.DialogImpl.6
                    @Override // android.view.ViewOutlineProvider
                    public void getOutline(View view, Outline outline) {
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), PopMenu.this.backgroundRadius);
                    }
                });
                this.boxBody.setClipToOutline(true);
                List<View> list = this.blurViews;
                if (list != null) {
                    Iterator<View> it = list.iterator();
                    while (it.hasNext()) {
                        ((BlurViewType) ((View) it.next())).setRadiusPx(Float.valueOf(PopMenu.this.backgroundRadius));
                    }
                }
            }
            OnBindView<PopMenu> onBindView = PopMenu.this.onBindView;
            if (onBindView == null || onBindView.getCustomView() == null) {
                this.boxCustom.setVisibility(8);
            } else {
                PopMenu popMenu4 = PopMenu.this;
                popMenu4.onBindView.bindParent(this.boxCustom, popMenu4.f65890me);
                this.boxCustom.setVisibility(0);
            }
            int i10 = PopMenu.this.width;
            if (i10 != -1) {
                this.boxBody.setMaxWidth(i10);
                this.boxBody.setMinimumWidth(PopMenu.this.width);
            }
            int i11 = PopMenu.this.height;
            if (i11 != -1) {
                this.boxBody.setMaxHeight(i11);
                this.boxBody.setMinimumHeight(PopMenu.this.height);
            }
            if (((BaseDialog) PopMenu.this).backgroundColor != null) {
                PopMenu popMenu5 = PopMenu.this;
                popMenu5.tintColor(this.boxBody, ((BaseDialog) popMenu5).backgroundColor.intValue());
                List<View> list2 = this.blurViews;
                if (list2 != null) {
                    Iterator<View> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        ((BlurViewType) ((View) it2.next())).setOverlayColor(((BaseDialog) PopMenu.this).backgroundColor);
                    }
                }
            }
            PopMenu.this.onDialogRefreshUI();
        }
    }

    public PopMenu(View view, CharSequence[] charSequenceArr, OnBindView<PopMenu> onBindView) {
        baseView(view);
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(Arrays.asList(charSequenceArr));
        this.onBindView = onBindView;
    }

    public static PopMenu build(DialogXStyle dialogXStyle) {
        return new PopMenu().setStyle(dialogXStyle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBodyRealHeight() {
        if (getDialogImpl() == null) {
            return 0;
        }
        getDialogImpl().boxBody.measure(View.MeasureSpec.makeMeasureSpec(((View) getDialogImpl().boxBody.getParent()).getWidth(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(((View) getDialogImpl().boxBody.getParent()).getHeight(), Integer.MIN_VALUE));
        return getDialogImpl().boxBody.getMeasuredHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshMenuLoc() {
        if (getDialogImpl() == null || getDialogImpl().boxRoot == null) {
            return;
        }
        getDialogImpl().boxBody.setTag(null);
        DialogXViewLoc menuLoc = getMenuLoc();
        getDialogImpl().boxBody.setTag(menuLoc);
        if (!this.isEnterAnimRunning) {
            if (menuLoc.getX() != getDialogImpl().boxBody.getX()) {
                getDialogImpl().boxBody.setX(menuLoc.getX());
            }
            if (menuLoc.getY() != getDialogImpl().boxBody.getY()) {
                getDialogImpl().boxBody.setY(menuLoc.getY());
            }
        }
        if (getDialogImpl().boxBody.getWidth() != menuLoc.getW()) {
            getDialogImpl().boxBody.setLayoutParams(new RelativeLayout.LayoutParams((int) menuLoc.getW(), -2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDrawListener(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnDrawListener onDrawListener) {
        if (viewTreeObserver == null || onDrawListener == null || !viewTreeObserver.isAlive()) {
            return;
        }
        try {
            viewTreeObserver.removeOnDrawListener(onDrawListener);
        } catch (Exception unused) {
        }
    }

    public PopMenu baseView(View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.baseViewWeakReference) == null) {
            this.baseViewWeakReference = new WeakReference<>(view);
            return this;
        }
        weakReference.clear();
        this.baseViewWeakReference = null;
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public String dialogKey() {
        return getClass().getSimpleName() + "(" + Integer.toHexString(hashCode()) + ")";
    }

    public void dismiss() {
        this.closing = true;
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopMenu.2
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = PopMenu.this.dialogImpl;
                if (dialogImpl == null) {
                    return;
                }
                dialogImpl.doDismiss(null);
            }
        });
    }

    public int getAlignGravity() {
        return this.alignGravity;
    }

    public View getBaseView() {
        return baseView();
    }

    public View getCustomView() {
        OnBindView<PopMenu> onBindView = this.onBindView;
        if (onBindView == null) {
            return null;
        }
        return onBindView.getCustomView();
    }

    public DialogImpl getDialogImpl() {
        return this.dialogImpl;
    }

    public DialogLifecycleCallback<PopMenu> getDialogLifecycleCallback() {
        DialogLifecycleCallback<PopMenu> dialogLifecycleCallback = this.dialogLifecycleCallback;
        return dialogLifecycleCallback == null ? new DialogLifecycleCallback<PopMenu>() { // from class: com.kongzue.dialogx.dialogs.PopMenu.4
        } : dialogLifecycleCallback;
    }

    public DialogXAnimInterface<PopMenu> getDialogXAnimImpl() {
        return this.dialogXAnimImpl;
    }

    public int getHeight() {
        return this.height;
    }

    public List<CharSequence> getMenuList() {
        return this.menuList;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0178 A[PHI: r5 r8
      0x0178: PHI (r5v42 int) = (r5v17 int), (r5v47 int) binds: [B:77:0x0202, B:49:0x0154] A[DONT_GENERATE, DONT_INLINE]
      0x0178: PHI (r8v29 int) = (r8v9 int), (r8v38 int) binds: [B:77:0x0202, B:49:0x0154] A[DONT_GENERATE, DONT_INLINE]] */
    public DialogXViewLoc getMenuLoc() {
        int i10;
        int iMax;
        if (getDialogImpl().boxBody.getTag() instanceof DialogXViewLoc) {
            return (DialogXViewLoc) getDialogImpl().boxBody.getTag();
        }
        DialogXViewLoc dialogXViewLoc = new DialogXViewLoc();
        MaxRelativeLayout maxRelativeLayout = getDialogImpl().boxBody;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = getDialogImpl().boxRoot;
        int x10 = (int) this.baseViewLoc.getX();
        int y10 = (int) this.baseViewLoc.getY();
        if (this.alignGravity != -1) {
            int iMax2 = isAlignGravity(16) ? Math.max(0, ((baseView().getMeasuredHeight() / 2) + y10) - (maxRelativeLayout.getHeight() / 2)) : 0;
            if (isAlignGravity(1)) {
                iMax = Math.max(0, (getWidth() > 0 ? (baseView().getMeasuredWidth() / 2) - (getWidth() / 2) : 0) + x10);
            } else {
                iMax = 0;
            }
            if (isAlignGravity(17)) {
                iMax = Math.max(0, (getWidth() > 0 ? (baseView().getMeasuredWidth() / 2) - (getWidth() / 2) : 0) + x10);
                iMax2 = Math.max(0, ((baseView().getMeasuredHeight() / 2) + y10) - (maxRelativeLayout.getHeight() / 2));
            }
            if (this.overlayBaseView) {
                if (isAlignGravity(48)) {
                    iMax2 = (baseView().getMeasuredHeight() + y10) - maxRelativeLayout.getHeight();
                    if (iMax == 0) {
                        iMax = Math.max(0, (getWidth() > 0 ? (baseView().getMeasuredWidth() / 2) - (getWidth() / 2) : 0) + x10);
                    }
                }
                if (isAlignGravity(3)) {
                    iMax = Math.max(0, (baseView().getMeasuredWidth() + x10) - maxRelativeLayout.getWidth());
                    if (iMax2 == 0) {
                        iMax2 = Math.max(0, ((baseView().getMeasuredHeight() / 2) + y10) - (maxRelativeLayout.getHeight() / 2));
                    }
                }
                if (isAlignGravity(5)) {
                    if (iMax2 == 0) {
                        iMax2 = Math.max(0, ((baseView().getMeasuredHeight() / 2) + y10) - (maxRelativeLayout.getHeight() / 2));
                    }
                    iMax = x10;
                }
                if (!isAlignGravity(80)) {
                    y10 = iMax2;
                } else if (iMax == 0) {
                    iMax = Math.max(0, x10 + (getWidth() > 0 ? (baseView().getMeasuredWidth() / 2) - (getWidth() / 2) : 0));
                }
            } else {
                if (isAlignGravity(48)) {
                    iMax2 = Math.max(0, y10 - maxRelativeLayout.getHeight());
                    if (iMax == 0) {
                        iMax = Math.max(0, (getWidth() > 0 ? (baseView().getMeasuredWidth() / 2) - (getWidth() / 2) : 0) + x10);
                    }
                }
                if (isAlignGravity(3)) {
                    iMax = Math.max(0, x10 - maxRelativeLayout.getWidth());
                    if (iMax2 == 0) {
                        iMax2 = Math.max(0, ((baseView().getMeasuredHeight() / 2) + y10) - (maxRelativeLayout.getHeight() / 2));
                    }
                }
                if (isAlignGravity(5)) {
                    iMax = Math.max(0, baseView().getWidth() + x10);
                    if (iMax2 == 0) {
                        iMax2 = Math.max(0, ((baseView().getMeasuredHeight() / 2) + y10) - (maxRelativeLayout.getHeight() / 2));
                    }
                }
                if (isAlignGravity(80)) {
                    y10 = Math.max(0, y10 + baseView().getHeight());
                    if (iMax == 0) {
                        iMax = Math.max(0, x10 + (getWidth() > 0 ? (baseView().getMeasuredWidth() / 2) - (getWidth() / 2) : 0));
                    }
                } else {
                    y10 = iMax2;
                }
            }
            if (!this.offScreen) {
                if (iMax < 0) {
                    iMax = 0;
                }
                if (maxRelativeLayout.getWidth() + iMax > dialogXBaseRelativeLayout.getUseAreaWidth()) {
                    iMax = dialogXBaseRelativeLayout.getUseAreaWidth() - maxRelativeLayout.getWidth();
                }
                i10 = y10 >= 0 ? y10 : 0;
                y10 = maxRelativeLayout.getHeight() + i10 > dialogXBaseRelativeLayout.getUseAreaHeight() ? dialogXBaseRelativeLayout.getUseAreaHeight() - maxRelativeLayout.getHeight() : i10;
            }
            dialogXViewLoc.setX(iMax).setY(y10);
        } else {
            int height = this.height;
            if (height == -1) {
                height = baseView().getHeight();
            }
            int x11 = (int) this.baseViewLoc.getX();
            float y11 = this.baseViewLoc.getY();
            if (this.overlayBaseView) {
                height = 0;
            }
            int useAreaHeight = (int) (y11 + height + this.selectItemYDeviation);
            if (!this.offScreen) {
                if (x11 < 0) {
                    x11 = 0;
                }
                if (maxRelativeLayout.getWidth() + x11 > dialogXBaseRelativeLayout.getUseAreaWidth()) {
                    x11 = dialogXBaseRelativeLayout.getUseAreaWidth() - maxRelativeLayout.getWidth();
                }
                i10 = useAreaHeight >= 0 ? useAreaHeight : 0;
                useAreaHeight = maxRelativeLayout.getHeight() + i10 > dialogXBaseRelativeLayout.getUseAreaHeight() ? dialogXBaseRelativeLayout.getUseAreaHeight() - maxRelativeLayout.getHeight() : i10;
            }
            dialogXViewLoc.setX(x11).setY(useAreaHeight);
        }
        int width = this.width;
        if (width == -1) {
            width = baseView().getWidth();
        }
        int height2 = this.height;
        if (height2 == -1) {
            height2 = baseView().getHeight();
        }
        dialogXViewLoc.setW(width).setH(height2);
        return dialogXViewLoc;
    }

    public MenuItemLayoutRefreshCallback<PopMenu> getMenuMenuItemLayoutRefreshCallback() {
        return this.menuMenuItemLayoutRefreshCallback;
    }

    public TextInfo getMenuTextInfo() {
        TextInfo textInfo = this.menuTextInfo;
        return textInfo == null ? DialogX.menuTextInfo : textInfo;
    }

    public OnBackPressedListener<PopMenu> getOnBackPressedListener() {
        return this.onBackPressedListener;
    }

    public OnBackgroundMaskClickListener<PopMenu> getOnBackgroundMaskClickListener() {
        return this.onBackgroundMaskClickListener;
    }

    public OnIconChangeCallBack<PopMenu> getOnIconChangeCallBack() {
        return this.onIconChangeCallBack;
    }

    public OnMenuItemClickListener<PopMenu> getOnMenuItemClickListener() {
        OnMenuItemClickListener<PopMenu> onMenuItemClickListener = this.onMenuItemClickListener;
        return onMenuItemClickListener == null ? new OnMenuItemClickListener<PopMenu>() { // from class: com.kongzue.dialogx.dialogs.PopMenu.5
            @Override // com.kongzue.dialogx.interfaces.OnMenuItemClickListener
            public boolean onClick(PopMenu popMenu, CharSequence charSequence, int i10) {
                return false;
            }
        } : onMenuItemClickListener;
    }

    public int getPressedIndex() {
        return this.pressedIndex;
    }

    public float getRadius() {
        return this.backgroundRadius;
    }

    public int getSelectIndex() {
        return this.selectIndex;
    }

    public CharSequence getSelectMenuText() {
        List<CharSequence> list = this.menuList;
        return list == null ? "" : list.get(this.selectIndex);
    }

    public int getWidth() {
        return this.width;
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
            getDialogImpl().getDialogXAnimImpl().doExitAnim(this.f65890me, getDialogImpl().boxBody);
            BaseDialog.runOnMainDelay(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopMenu.6
                @Override // java.lang.Runnable
                public void run() {
                    if (PopMenu.this.getDialogView() != null) {
                        PopMenu.this.getDialogView().setVisibility(8);
                    }
                }
            }, getDialogImpl().getExitAnimationDuration(null));
        }
    }

    public boolean isAlignGravity(int i10) {
        return (this.alignGravity & i10) == i10;
    }

    public boolean isBkgInterceptTouch() {
        return this.bkgInterceptTouch;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public boolean isCancelable() {
        return true;
    }

    public boolean isOffScreen() {
        return this.offScreen;
    }

    public boolean isOverlayBaseView() {
        return this.overlayBaseView;
    }

    public void onDismiss(PopMenu popMenu) {
    }

    public void onShow(PopMenu popMenu) {
    }

    public void refreshUI() {
        if (getDialogImpl() == null) {
            return;
        }
        BaseDialog.runOnMain(new Runnable() { // from class: com.kongzue.dialogx.dialogs.PopMenu.3
            @Override // java.lang.Runnable
            public void run() {
                DialogImpl dialogImpl = PopMenu.this.dialogImpl;
                if (dialogImpl != null) {
                    dialogImpl.refreshView();
                }
            }
        });
    }

    public PopMenu removeCustomView() {
        this.onBindView.clean();
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void restartDialog() {
        if (getDialogView() != null) {
            ViewTreeObserver.OnDrawListener onDrawListener = this.baseViewDrawListener;
            if (onDrawListener != null) {
                ViewTreeObserver viewTreeObserver = this.viewTreeObserver;
                if (viewTreeObserver != null) {
                    removeDrawListener(viewTreeObserver, onDrawListener);
                } else if (baseView() != null) {
                    removeDrawListener(baseView().getViewTreeObserver(), this.baseViewDrawListener);
                }
                this.baseViewDrawListener = null;
            }
            BaseDialog.dismiss(getDialogView());
            this.isShow = false;
        }
        if (getDialogImpl().boxCustom != null) {
            getDialogImpl().boxCustom.removeAllViews();
        }
        show();
    }

    public PopMenu setAlignGravity(int i10) {
        this.alignGravity = i10;
        refreshMenuLoc();
        return this;
    }

    public PopMenu setBaseView(View view) {
        baseView(view);
        refreshUI();
        return this;
    }

    public PopMenu setBkgInterceptTouch(boolean z10) {
        this.bkgInterceptTouch = z10;
        return this;
    }

    public PopMenu setCustomView(OnBindView<PopMenu> onBindView) {
        this.onBindView = onBindView;
        refreshUI();
        return this;
    }

    public PopMenu setDialogImplMode(DialogX.IMPL_MODE impl_mode) {
        this.dialogImplMode = impl_mode;
        return this;
    }

    public PopMenu setDialogLifecycleCallback(DialogLifecycleCallback<PopMenu> dialogLifecycleCallback) {
        this.dialogLifecycleCallback = dialogLifecycleCallback;
        if (this.isShow) {
            dialogLifecycleCallback.onShow(this.f65890me);
        }
        return this;
    }

    public PopMenu setDialogXAnimImpl(DialogXAnimInterface<PopMenu> dialogXAnimInterface) {
        this.dialogXAnimImpl = dialogXAnimInterface;
        return this;
    }

    public PopMenu setHeight(int i10) {
        this.height = i10;
        refreshUI();
        return this;
    }

    public PopMenu setMenuList(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(Arrays.asList(strArr));
        refreshUI();
        return this;
    }

    public PopMenu setMenuMenuItemLayoutRefreshCallback(MenuItemLayoutRefreshCallback<PopMenu> menuItemLayoutRefreshCallback) {
        this.menuMenuItemLayoutRefreshCallback = menuItemLayoutRefreshCallback;
        return this;
    }

    public PopMenu setMenuTextInfo(TextInfo textInfo) {
        this.menuTextInfo = textInfo;
        return this;
    }

    public PopMenu setOffScreen(boolean z10) {
        this.offScreen = z10;
        return this;
    }

    public PopMenu setOnBackPressedListener(OnBackPressedListener<PopMenu> onBackPressedListener) {
        this.onBackPressedListener = onBackPressedListener;
        return this;
    }

    public PopMenu setOnBackgroundMaskClickListener(OnBackgroundMaskClickListener<PopMenu> onBackgroundMaskClickListener) {
        this.onBackgroundMaskClickListener = onBackgroundMaskClickListener;
        refreshUI();
        return this;
    }

    public PopMenu setOnIconChangeCallBack(OnIconChangeCallBack<PopMenu> onIconChangeCallBack) {
        this.onIconChangeCallBack = onIconChangeCallBack;
        return this;
    }

    public PopMenu setOnMenuItemClickListener(OnMenuItemClickListener<PopMenu> onMenuItemClickListener) {
        this.onMenuItemClickListener = onMenuItemClickListener;
        return this;
    }

    public PopMenu setOverlayBaseView(boolean z10) {
        this.overlayBaseView = z10;
        refreshUI();
        return this;
    }

    public PopMenu setPressedIndex(int i10) {
        this.pressedIndex = i10;
        refreshUI();
        return this;
    }

    public PopMenu setRadius(float f10) {
        this.backgroundRadius = f10;
        refreshUI();
        return this;
    }

    public PopMenu setRootPadding(int i10) {
        this.screenPaddings = new int[]{i10, i10, i10, i10};
        refreshUI();
        return this;
    }

    public PopMenu setStyle(DialogXStyle dialogXStyle) {
        this.style = dialogXStyle;
        return this;
    }

    public PopMenu setTheme(DialogX.THEME theme) {
        this.theme = theme;
        return this;
    }

    public PopMenu setWidth(int i10) {
        this.width = i10;
        refreshUI();
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public PopMenu show() {
        if (this.isHide && getDialogView() != null && this.isShow) {
            if (!this.hideWithExitAnim || getDialogImpl() == null) {
                getDialogView().setVisibility(0);
                return this;
            }
            getDialogImpl().boxBody.clearAnimation();
            getDialogView().setVisibility(0);
            getDialogImpl().boxRoot.animate().alpha(1.0f);
            getDialogImpl().getDialogXAnimImpl().doShowAnim(this.f65890me, getDialogImpl().boxBody);
            return this;
        }
        super.beforeShow();
        if (getDialogView() == null) {
            int iLayout = isLightTheme() ? C11401R.layout.layout_dialogx_popmenu_material : C11401R.layout.layout_dialogx_popmenu_material_dark;
            if (getStyle().popMenuSettings() != null && getStyle().popMenuSettings().layout(isLightTheme()) != 0) {
                iLayout = getStyle().popMenuSettings().layout(isLightTheme());
            }
            View viewCreateView = createView(iLayout);
            this.dialogImpl = new DialogImpl(viewCreateView);
            if (viewCreateView != null) {
                viewCreateView.setTag(this.f65890me);
            }
            BaseDialog.show(viewCreateView);
        } else {
            BaseDialog.show(getDialogView());
        }
        if (baseView() != null) {
            ViewTreeObserver viewTreeObserver = baseView().getViewTreeObserver();
            this.viewTreeObserver = viewTreeObserver;
            ViewTreeObserver.OnDrawListener onDrawListener = new ViewTreeObserver.OnDrawListener() { // from class: com.kongzue.dialogx.dialogs.PopMenu.1
                @Override // android.view.ViewTreeObserver.OnDrawListener
                public void onDraw() {
                    int[] iArr = new int[2];
                    View viewBaseView = PopMenu.this.baseView();
                    PopMenu popMenu = PopMenu.this;
                    if (viewBaseView != null) {
                        popMenu.baseView().getLocationInWindow(iArr);
                        if (PopMenu.this.getDialogImpl() == null || PopMenu.this.baseViewLoc.isSameLoc(iArr)) {
                            return;
                        }
                        PopMenu.this.baseViewLoc.set(iArr);
                        PopMenu.this.refreshMenuLoc();
                        return;
                    }
                    if (popMenu.viewTreeObserver != null) {
                        PopMenu popMenu2 = PopMenu.this;
                        popMenu2.removeDrawListener(popMenu2.viewTreeObserver, this);
                        PopMenu.this.viewTreeObserver = null;
                        PopMenu.this.baseViewDrawListener = null;
                    }
                }
            };
            this.baseViewDrawListener = onDrawListener;
            viewTreeObserver.addOnDrawListener(onDrawListener);
        }
        return this;
    }

    @Override // com.kongzue.dialogx.interfaces.BaseDialog
    public void shutdown() {
    }

    public static PopMenu build() {
        return new PopMenu();
    }

    public PopMenu setRootPadding(int i10, int i11, int i12, int i13) {
        this.screenPaddings = new int[]{i10, i11, i12, i13};
        refreshUI();
        return this;
    }

    public PopMenu setMenuList(List<CharSequence> list) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(list);
        refreshUI();
        return this;
    }

    public View baseView() {
        WeakReference<View> weakReference = this.baseViewWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public PopMenu setMenuList(CharSequence[] charSequenceArr) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(Arrays.asList(charSequenceArr));
        refreshUI();
        return this;
    }

    public PopMenu(View view, List<CharSequence> list) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(list);
        baseView(view);
    }

    public PopMenu(View view, CharSequence[] charSequenceArr) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(Arrays.asList(charSequenceArr));
        baseView(view);
    }

    public PopMenu(List<CharSequence> list) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(list);
    }

    public PopMenu(CharSequence[] charSequenceArr) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(Arrays.asList(charSequenceArr));
    }

    public PopMenu(OnBindView<PopMenu> onBindView) {
        this.onBindView = onBindView;
    }

    public PopMenu(View view, OnBindView<PopMenu> onBindView) {
        baseView(view);
        this.onBindView = onBindView;
    }

    public PopMenu(View view, List<CharSequence> list, OnBindView<PopMenu> onBindView) {
        baseView(view);
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(list);
        this.onBindView = onBindView;
    }

    public PopMenu() {
    }

    public PopMenu(List<CharSequence> list, OnBindView<PopMenu> onBindView) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(list);
        this.onBindView = onBindView;
    }

    public PopMenu(CharSequence[] charSequenceArr, OnBindView<PopMenu> onBindView) {
        ArrayList arrayList = new ArrayList();
        this.menuList = arrayList;
        arrayList.addAll(Arrays.asList(charSequenceArr));
        this.onBindView = onBindView;
    }

    public static PopMenu show(CharSequence[] charSequenceArr) {
        PopMenu popMenu = new PopMenu(charSequenceArr);
        popMenu.show();
        return popMenu;
    }

    public static PopMenu show(List<CharSequence> list) {
        PopMenu popMenu = new PopMenu(list);
        popMenu.show();
        return popMenu;
    }

    public static PopMenu show(View view, CharSequence[] charSequenceArr) {
        PopMenu popMenu = new PopMenu(view, charSequenceArr);
        popMenu.show();
        return popMenu;
    }

    public static PopMenu show(View view, List<CharSequence> list) {
        PopMenu popMenu = new PopMenu(view, list);
        popMenu.show();
        return popMenu;
    }

    public static PopMenu show(View view, CharSequence[] charSequenceArr, OnBindView<PopMenu> onBindView) {
        PopMenu popMenu = new PopMenu(view, charSequenceArr, onBindView);
        popMenu.show();
        return popMenu;
    }

    public static PopMenu show(View view, List<CharSequence> list, OnBindView<PopMenu> onBindView) {
        PopMenu popMenu = new PopMenu(view, list, onBindView);
        popMenu.show();
        return popMenu;
    }

    public static PopMenu show(CharSequence[] charSequenceArr, OnBindView<PopMenu> onBindView) {
        PopMenu popMenu = new PopMenu(charSequenceArr, onBindView);
        popMenu.show();
        return popMenu;
    }

    public static PopMenu show(List<CharSequence> list, OnBindView<PopMenu> onBindView) {
        PopMenu popMenu = new PopMenu(list, onBindView);
        popMenu.show();
        return popMenu;
    }
}
