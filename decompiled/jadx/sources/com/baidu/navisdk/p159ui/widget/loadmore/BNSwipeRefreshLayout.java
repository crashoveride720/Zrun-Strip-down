package com.baidu.navisdk.p159ui.widget.loadmore;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.C0762c1;
import androidx.core.view.C0791j0;
import androidx.core.view.InterfaceC0787i0;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: loaded from: classes3.dex */
public class BNSwipeRefreshLayout extends FrameLayout implements InterfaceC0787i0 {
    private static final int ACTION_LOAD_MORE = 1;
    private static final int ACTION_PULL_REFRESH = 0;
    private static final int GUIDANCE_VIEW_HEIGHT_DEFAULT = 80;
    public static final int NOT_OVER_TRIGGER_POINT = 1;
    public static final int OVER_TRIGGER_POINT = 2;
    public static final int START = 3;
    public static final String TAG = "BNSwipeRefreshLayout";
    private final BNSwipeView footerView;
    private float guidanceViewFlowHeight;
    private float guidanceViewHeight;
    private final BNSwipeView headerView;
    private boolean isConfirm;
    private boolean isNeedTranslateTargetY;
    private int mCurrentAction;
    private boolean mPullLoadEnable;
    private boolean mPullRefreshEnable;
    private volatile boolean mRefreshing;
    private ValueAnimator mResetFootViewValueAnimator;
    private ValueAnimator mStartLoadMoreAnimator;
    private View mTargetView;
    private BNSwipeRefreshListener onRefreshListener;
    private C0791j0 parentHelper;

    public static class BNSwipeAnimatorListener implements Animator.AnimatorListener {
        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public interface BNSwipeRefreshListener {
        void onLoadMorePullStateChange(float f10, int i10);

        void onLoading();

        void onRefresh();

        void onRefreshPulStateChange(float f10, int i10);
    }

    public BNSwipeRefreshLayout(Context context) {
        super(context);
        this.headerView = new BNSwipeView(getContext());
        this.footerView = new BNSwipeView(getContext());
        this.mPullRefreshEnable = true;
        this.mPullLoadEnable = true;
        this.mRefreshing = false;
        this.guidanceViewHeight = LlmConfig.TEMPERATURE_MIN;
        this.guidanceViewFlowHeight = LlmConfig.TEMPERATURE_MIN;
        this.mCurrentAction = -1;
        this.isConfirm = false;
        this.isNeedTranslateTargetY = true;
        initView(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    private void handlerAction() {
        FrameLayout.LayoutParams layoutParams;
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        enumC7268i.m38116c(TAG, "--handlerAction,mRefreshing:" + this.mRefreshing + ",guidanceViewHeight:" + this.guidanceViewHeight + ",guidanceViewFlowHeight:" + this.guidanceViewFlowHeight);
        if (this.mRefreshing) {
            return;
        }
        this.isConfirm = false;
        if (this.mPullRefreshEnable && this.mCurrentAction == 0) {
            ViewGroup.LayoutParams layoutParams2 = this.headerView.getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
                int i10 = layoutParams.height;
                if (i10 >= this.guidanceViewHeight) {
                    startRefresh(i10);
                    BNSwipeRefreshListener bNSwipeRefreshListener = this.onRefreshListener;
                    if (bNSwipeRefreshListener != null) {
                        bNSwipeRefreshListener.onRefreshPulStateChange(1.0f, 3);
                    }
                } else if (i10 > 0) {
                    resetHeaderView(i10);
                } else {
                    resetRefreshState();
                }
            } else {
                layoutParams = null;
            }
        } else {
            layoutParams = null;
        }
        if (this.mPullLoadEnable && this.mCurrentAction == 1) {
            ViewGroup.LayoutParams layoutParams3 = this.footerView.getLayoutParams();
            if (layoutParams3 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams3;
            }
            if (layoutParams != null) {
                enumC7268i.m38116c(TAG, "--handlerAction,lp.height:" + layoutParams.height + ",guidanceViewHeight:" + this.guidanceViewHeight + ",guidanceViewFlowHeight:" + this.guidanceViewFlowHeight);
                int i11 = layoutParams.height;
                if (i11 < this.guidanceViewHeight) {
                    if (i11 > 0) {
                        resetFootView(i11);
                        return;
                    } else {
                        resetLoadMoreState();
                        return;
                    }
                }
                startLoadMore(i11);
                BNSwipeRefreshListener bNSwipeRefreshListener2 = this.onRefreshListener;
                if (bNSwipeRefreshListener2 != null) {
                    bNSwipeRefreshListener2.onLoadMorePullStateChange(1.0f, 3);
                }
            }
        }
    }

    private void initView(Context context, AttributeSet attributeSet) {
        if (getChildCount() > 1) {
            C3552j.m15396a("WXSwipeLayout should not have more than one child");
            return;
        }
        this.parentHelper = new C0791j0(this);
        float fDipToPx = dipToPx(context, 80.0f);
        this.guidanceViewHeight = fDipToPx;
        this.guidanceViewFlowHeight = fDipToPx * 1.5f;
    }

    private boolean moveGuidanceView(float f10) {
        FrameLayout.LayoutParams layoutParams;
        if (this.mRefreshing) {
            return false;
        }
        if (!canChildScrollUp() && this.mPullRefreshEnable && this.mCurrentAction == 0) {
            ViewGroup.LayoutParams layoutParams2 = this.headerView.getLayoutParams();
            layoutParams = layoutParams2 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams2 : null;
            if (layoutParams == null) {
                return false;
            }
            int i10 = (int) (layoutParams.height + f10);
            layoutParams.height = i10;
            if (i10 < 0) {
                layoutParams.height = 0;
            }
            float f11 = layoutParams.height;
            float f12 = this.guidanceViewFlowHeight;
            if (f11 > f12) {
                layoutParams.height = (int) f12;
            }
            BNSwipeRefreshListener bNSwipeRefreshListener = this.onRefreshListener;
            if (bNSwipeRefreshListener != null) {
                float f13 = layoutParams.height;
                float f14 = this.guidanceViewHeight;
                if (f13 >= f14) {
                    bNSwipeRefreshListener.onRefreshPulStateChange(f13 / f14, 2);
                } else {
                    bNSwipeRefreshListener.onRefreshPulStateChange(f13 / f14, 1);
                }
            }
            if (layoutParams.height == 0) {
                this.isConfirm = false;
                this.mCurrentAction = -1;
            }
            this.headerView.setLayoutParams(layoutParams);
            this.headerView.setProgressRotation(layoutParams.height / this.guidanceViewFlowHeight);
            moveTargetView(layoutParams.height);
            return true;
        }
        if (canChildScrollDown() || !this.mPullLoadEnable || this.mCurrentAction != 1) {
            return false;
        }
        ViewGroup.LayoutParams layoutParams3 = this.footerView.getLayoutParams();
        layoutParams = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams == null) {
            return false;
        }
        EnumC7268i enumC7268i = EnumC7268i.COMMON_UI;
        enumC7268i.m38116c(TAG, "--moveGuidanceView,lp.height:" + layoutParams.height + ",guidanceViewHeight:" + this.guidanceViewHeight + ",guidanceViewFlowHeight:" + this.guidanceViewFlowHeight);
        int i11 = (int) (((float) layoutParams.height) - f10);
        layoutParams.height = i11;
        if (i11 < 0) {
            layoutParams.height = 0;
        }
        float f15 = layoutParams.height;
        float f16 = this.guidanceViewFlowHeight;
        if (f15 > f16) {
            layoutParams.height = (int) f16;
        }
        BNSwipeRefreshListener bNSwipeRefreshListener2 = this.onRefreshListener;
        if (bNSwipeRefreshListener2 != null) {
            float f17 = layoutParams.height;
            float f18 = this.guidanceViewHeight;
            if (f17 >= f18) {
                bNSwipeRefreshListener2.onLoadMorePullStateChange(f17 / f18, 2);
            } else {
                bNSwipeRefreshListener2.onLoadMorePullStateChange(f17 / f18, 1);
            }
        }
        if (layoutParams.height == 0) {
            this.isConfirm = false;
            this.mCurrentAction = -1;
            enumC7268i.m38116c(TAG, "--moveGuidanceView,mCurrentAction:-1");
        }
        this.footerView.setLayoutParams(layoutParams);
        this.footerView.setProgressRotation(layoutParams.height / this.guidanceViewFlowHeight);
        moveTargetView(-layoutParams.height);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveTargetView(float f10) {
        if (this.isNeedTranslateTargetY) {
            this.mTargetView.setTranslationY(f10);
        }
    }

    private void resetFootView(int i10) {
        EnumC7268i.COMMON_UI.m38116c(TAG, "--resetFootView,headerViewHeight:" + i10 + ",resetFootViewValueAnimator:" + this.mResetFootViewValueAnimator);
        this.footerView.stopAnimation();
        this.footerView.setStartEndTrim(0.5f, 1.25f);
        ValueAnimator valueAnimator = this.mResetFootViewValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mResetFootViewValueAnimator.removeAllListeners();
            this.mResetFootViewValueAnimator.cancel();
            this.mResetFootViewValueAnimator.setFloatValues(i10, LlmConfig.TEMPERATURE_MIN);
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i10, LlmConfig.TEMPERATURE_MIN);
            this.mResetFootViewValueAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L);
        }
        this.mResetFootViewValueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ViewGroup.LayoutParams layoutParams = BNSwipeRefreshLayout.this.footerView.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.height = (int) ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                BNSwipeRefreshLayout.this.footerView.setLayoutParams(layoutParams2);
                BNSwipeRefreshLayout.this.moveTargetView(-layoutParams2.height);
            }
        });
        this.mResetFootViewValueAnimator.addListener(new BNSwipeAnimatorListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.8
            @Override // com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.BNSwipeAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                EnumC7268i.COMMON_UI.m38116c(BNSwipeRefreshLayout.TAG, "--resetFootView,onAnimationEnd,animation:" + animator);
                BNSwipeRefreshLayout.this.resetLoadMoreState();
            }
        });
        this.mResetFootViewValueAnimator.start();
    }

    private void resetFootViewResetAnimImmediately() {
        EnumC7268i.COMMON_UI.m38116c(TAG, "--resetFootViewResetAnimImmediately,resetFootViewValueAnimatort:" + this.mResetFootViewValueAnimator);
        this.footerView.stopAnimation();
        this.footerView.setStartEndTrim(0.5f, 1.25f);
        ValueAnimator valueAnimator = this.mResetFootViewValueAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.mResetFootViewValueAnimator.removeAllUpdateListeners();
            this.mResetFootViewValueAnimator.cancel();
        }
    }

    private void resetHeaderView(int i10) {
        this.headerView.stopAnimation();
        this.headerView.setStartEndTrim(LlmConfig.TEMPERATURE_MIN, 0.75f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i10, LlmConfig.TEMPERATURE_MIN);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.LayoutParams layoutParams = BNSwipeRefreshLayout.this.headerView.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BNSwipeRefreshLayout.this.headerView.setLayoutParams(layoutParams2);
                BNSwipeRefreshLayout.this.moveTargetView(layoutParams2.height);
            }
        });
        valueAnimatorOfFloat.addListener(new BNSwipeAnimatorListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.4
            @Override // com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.BNSwipeAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BNSwipeRefreshLayout.this.resetRefreshState();
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetLoadMoreState() {
        EnumC7268i.COMMON_UI.m38116c(TAG, "--resetLoadMoreState");
        this.mRefreshing = false;
        this.isConfirm = false;
        this.mCurrentAction = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetRefreshState() {
        this.mRefreshing = false;
        this.isConfirm = false;
        this.mCurrentAction = -1;
    }

    private void setGuidanceView() {
        addView(this.headerView, new FrameLayout.LayoutParams(-1, 0));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 80;
        addView(this.footerView, layoutParams);
    }

    private void startLoadMore(int i10) {
        EnumC7268i.COMMON_UI.m38116c(TAG, "--startLoadMore,headerViewHeight:" + i10);
        this.mRefreshing = true;
        resetFootViewResetAnimImmediately();
        ValueAnimator valueAnimator = this.mStartLoadMoreAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.mStartLoadMoreAnimator.removeAllListeners();
            this.mStartLoadMoreAnimator.cancel();
            this.mStartLoadMoreAnimator.setFloatValues(i10, this.guidanceViewHeight);
        } else {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i10, this.guidanceViewHeight);
            this.mStartLoadMoreAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.setDuration(300L);
        }
        this.mStartLoadMoreAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ViewGroup.LayoutParams layoutParams = BNSwipeRefreshLayout.this.footerView.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.height = (int) ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                BNSwipeRefreshLayout.this.footerView.setLayoutParams(layoutParams2);
                BNSwipeRefreshLayout.this.moveTargetView(-layoutParams2.height);
            }
        });
        this.mStartLoadMoreAnimator.addListener(new BNSwipeAnimatorListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.6
            @Override // com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.BNSwipeAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                EnumC7268i.COMMON_UI.m38116c(BNSwipeRefreshLayout.TAG, "--startLoadMore,onAnimationEnd,animation:" + animator);
                BNSwipeRefreshLayout.this.footerView.startAnimation();
                if (BNSwipeRefreshLayout.this.onRefreshListener != null) {
                    BNSwipeRefreshLayout.this.onRefreshListener.onLoading();
                }
            }
        });
        this.mStartLoadMoreAnimator.start();
    }

    private void startRefresh(int i10) {
        this.mRefreshing = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i10, this.guidanceViewHeight);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                ViewGroup.LayoutParams layoutParams = BNSwipeRefreshLayout.this.headerView.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.height = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BNSwipeRefreshLayout.this.headerView.setLayoutParams(layoutParams2);
                BNSwipeRefreshLayout.this.moveTargetView(layoutParams2.height);
            }
        });
        valueAnimatorOfFloat.addListener(new BNSwipeAnimatorListener() { // from class: com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.2
            @Override // com.baidu.navisdk.ui.widget.loadmore.BNSwipeRefreshLayout.BNSwipeAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                BNSwipeRefreshLayout.this.headerView.startAnimation();
                if (BNSwipeRefreshLayout.this.onRefreshListener != null) {
                    BNSwipeRefreshLayout.this.onRefreshListener.onRefresh();
                }
            }
        });
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.start();
    }

    public boolean canChildScrollDown() {
        View view = this.mTargetView;
        if (view == null) {
            return false;
        }
        return C0762c1.m4000f(view, 1);
    }

    public boolean canChildScrollUp() {
        View view = this.mTargetView;
        if (view == null) {
            return false;
        }
        return C0762c1.m4000f(view, -1);
    }

    public float dipToPx(Context context, float f10) {
        return TypedValue.applyDimension(1, f10, context.getResources().getDisplayMetrics());
    }

    public void finishLoadMore() {
        EnumC7268i.COMMON_UI.m38116c(TAG, "--finishLoadMore,mCurrentAction:" + this.mCurrentAction + ",ACTION_LOAD_MORE:1");
        if (this.mCurrentAction == 1) {
            BNSwipeView bNSwipeView = this.footerView;
            resetFootView(bNSwipeView == null ? 0 : bNSwipeView.getMeasuredHeight());
        }
    }

    public void finishRefresh() {
        if (this.mCurrentAction == 0) {
            BNSwipeView bNSwipeView = this.headerView;
            resetHeaderView(bNSwipeView == null ? 0 : bNSwipeView.getMeasuredHeight());
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.parentHelper.m4194a();
    }

    public boolean isLoadMoreEnable() {
        return this.mPullLoadEnable;
    }

    public boolean isRefreshEnable() {
        return this.mPullRefreshEnable;
    }

    public boolean isRefreshing() {
        return this.mRefreshing;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mTargetView = getChildAt(0);
        setGuidanceView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeView(this.headerView);
        removeView(this.footerView);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mPullRefreshEnable || this.mPullLoadEnable) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if ((this.mPullRefreshEnable || this.mPullLoadEnable) && Math.abs(i11) <= 200) {
            if (!this.isConfirm) {
                if (i11 < 0 && !canChildScrollUp()) {
                    this.mCurrentAction = 0;
                    this.isConfirm = true;
                } else if (i11 > 0 && !canChildScrollDown()) {
                    this.mCurrentAction = 1;
                    this.isConfirm = true;
                }
            }
            EnumC7268i.COMMON_UI.m38116c(TAG, "--onNestedPreScroll,mCurrentAction:" + this.mCurrentAction);
            if (moveGuidanceView(-i11)) {
                iArr[1] = iArr[1] + i11;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.parentHelper.m4195b(view, view2, i10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.parentHelper.m4197d(view);
        handlerAction();
    }

    public void setFooterView(int i10) {
        this.footerView.setGuidanceView(i10);
    }

    public void setGuidanceViewHeight(int i10, int i11) {
        this.guidanceViewHeight = i10;
        this.guidanceViewFlowHeight = i11;
    }

    public void setHeaderView(int i10) {
        this.headerView.setGuidanceView(i10);
    }

    public void setLoadMoreEnable(boolean z10) {
        this.mPullLoadEnable = z10;
    }

    public void setNeedTranslateTargetY(boolean z10) {
        this.isNeedTranslateTargetY = z10;
    }

    public void setOnRefreshListener(BNSwipeRefreshListener bNSwipeRefreshListener) {
        this.onRefreshListener = bNSwipeRefreshListener;
    }

    public void setRefreshEnable(boolean z10) {
        this.mPullRefreshEnable = z10;
    }

    public void setFooterView(View view) {
        this.footerView.setGuidanceView(view);
    }

    public void setHeaderView(View view) {
        this.headerView.setGuidanceView(view);
    }

    public BNSwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.headerView = new BNSwipeView(getContext());
        this.footerView = new BNSwipeView(getContext());
        this.mPullRefreshEnable = true;
        this.mPullLoadEnable = true;
        this.mRefreshing = false;
        this.guidanceViewHeight = LlmConfig.TEMPERATURE_MIN;
        this.guidanceViewFlowHeight = LlmConfig.TEMPERATURE_MIN;
        this.mCurrentAction = -1;
        this.isConfirm = false;
        this.isNeedTranslateTargetY = true;
        initView(context, attributeSet);
    }

    public BNSwipeRefreshLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.headerView = new BNSwipeView(getContext());
        this.footerView = new BNSwipeView(getContext());
        this.mPullRefreshEnable = true;
        this.mPullLoadEnable = true;
        this.mRefreshing = false;
        this.guidanceViewHeight = LlmConfig.TEMPERATURE_MIN;
        this.guidanceViewFlowHeight = LlmConfig.TEMPERATURE_MIN;
        this.mCurrentAction = -1;
        this.isConfirm = false;
        this.isNeedTranslateTargetY = true;
        initView(context, attributeSet);
    }

    @TargetApi(21)
    public BNSwipeRefreshLayout(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.headerView = new BNSwipeView(getContext());
        this.footerView = new BNSwipeView(getContext());
        this.mPullRefreshEnable = true;
        this.mPullLoadEnable = true;
        this.mRefreshing = false;
        this.guidanceViewHeight = LlmConfig.TEMPERATURE_MIN;
        this.guidanceViewFlowHeight = LlmConfig.TEMPERATURE_MIN;
        this.mCurrentAction = -1;
        this.isConfirm = false;
        this.isNeedTranslateTargetY = true;
        initView(context, attributeSet);
    }
}
