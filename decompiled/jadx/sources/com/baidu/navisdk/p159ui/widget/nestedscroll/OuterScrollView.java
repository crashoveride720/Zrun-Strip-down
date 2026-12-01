package com.baidu.navisdk.p159ui.widget.nestedscroll;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.OverScroller;
import androidx.core.view.C0762c1;
import androidx.core.widget.NestedScrollView;
import com.baidu.baidumaps.common.util.ScreenUtils;
import com.baidu.navisdk.C4820j;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4771s;
import com.baidu.navisdk.model.datastruct.EnumC4915u;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class OuterScrollView extends NestedScrollView implements C4751a.a {
    private static final int ONE_LEVEL_VEL = 1000;
    private static final String TAG = "OuterScrollView";
    private static final int TWO_LEVEL_VEL = 10000;
    protected BlankLinearLayout blankLayout;
    private LinearLayout contentLayout;
    protected boolean enablePageScrollStatus;
    private boolean isDownOnMap;
    protected boolean isStartNestFling;
    protected boolean isSupport3Status;
    protected Field lastScrollYField;
    protected int mBottomStatusContentHeight;
    protected FlingHelper mFlingHelper;
    protected OnScrollChangeListener mListener;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private OnScrollViewTouchListener mOnScrollViewTouchListener;
    protected int mOrientation;
    protected int mScreenHeight;
    protected int mSpecialStatusContentHeight;
    protected EnumC4915u mStatus;
    protected int mTopStatusContentHeight;
    protected VelocityTracker mVelocityTracker;
    protected boolean scrollAvailable;
    protected int scroll_height;
    protected Field scrollerField;
    protected int view_height;

    /* JADX INFO: renamed from: com.baidu.navisdk.ui.widget.nestedscroll.OuterScrollView$2 */
    public static /* synthetic */ class C72322 {
        static final /* synthetic */ int[] $SwitchMap$com$baidu$navisdk$model$datastruct$ScrollStatus;

        static {
            int[] iArr = new int[EnumC4915u.values().length];
            $SwitchMap$com$baidu$navisdk$model$datastruct$ScrollStatus = iArr;
            try {
                iArr[EnumC4915u.BOTTOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$baidu$navisdk$model$datastruct$ScrollStatus[EnumC4915u.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$baidu$navisdk$model$datastruct$ScrollStatus[EnumC4915u.SPECIFIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static abstract class OnScrollChangeListener {
        public void onScroll(int i10) {
        }

        public void onScrollEnd() {
        }

        public void onScrollProgress(float f10) {
        }

        public void onScrollStart() {
        }

        public void onStatusChanged(EnumC4915u enumC4915u, EnumC4915u enumC4915u2) {
        }
    }

    public static abstract class OnScrollViewTouchListener {
        public void onScrollViewContentTouchDown() {
        }

        public void onScrollViewContentTouchUp() {
        }

        public void onScrollViewTouchDown() {
        }

        public void onScrollViewTouchUp() {
        }
    }

    public OuterScrollView(Context context) {
        super(context);
        this.scrollAvailable = true;
        this.isDownOnMap = false;
        this.mStatus = EnumC4915u.BOTTOM;
        this.scroll_height = 0;
        this.view_height = 0;
        this.isStartNestFling = false;
        this.enablePageScrollStatus = true;
        this.isSupport3Status = false;
        this.mOrientation = 1;
        init(context);
    }

    private boolean canMoveMap(MotionEvent motionEvent, View view) {
        boolean zIsPointInsideView = isPointInsideView(motionEvent.getY(), view);
        if (motionEvent.getAction() == 0) {
            this.isDownOnMap = zIsPointInsideView;
        }
        if (motionEvent.getAction() == 1) {
            this.isDownOnMap = false;
        }
        return this.isDownOnMap && zIsPointInsideView && motionEvent.getAction() != 1;
    }

    private int getBottomToSpecialMidValue() {
        return getScrollToBottomValue() + ((getScrollToSpecialValue() - getScrollToBottomValue()) / 2);
    }

    private int getBottomToTopMidValue() {
        return getScrollToBottomValue() + ((getScrollToTopValue() - getScrollToBottomValue()) / 2);
    }

    private int getSpecialToTopMidValue() {
        return getScrollToSpecialValue() + ((getScrollToTopValue() - getScrollToSpecialValue()) / 2);
    }

    private void initVelocityTrackerIfNotExists() {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
    }

    private boolean isPointInsideView(float f10, View view) {
        Rect rect = new Rect();
        view.getHitRect(rect);
        return f10 > ((float) rect.top) && f10 < ((float) (rect.bottom - getScrollY()));
    }

    private void recycleVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public void abortAnimation() {
        try {
            if (this.scrollerField == null) {
                this.scrollerField = FlingHelper.getDeclaredField(this, "mScroller");
            }
            Field field = this.scrollerField;
            Object obj = field != null ? field.get(this) : null;
            if (obj == null) {
                return;
            }
            obj.getClass().getMethod("abortAnimation", null).invoke(obj, null);
        } catch (IllegalAccessException e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("OuterScrollView abortAnimation IllegalAccessException!", e10);
            }
        } catch (NoSuchMethodException e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("OuterScrollView abortAnimation NoSuchMethodException!", e11);
            }
        } catch (InvocationTargetException e12) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("OuterScrollView abortAnimation InvocationTargetException!", e12);
            }
        }
    }

    public EnumC4915u calculateNextStatus(int i10, int i11) {
        return this.isSupport3Status ? calculateNextWhen3Status(i10, i11) : calculateNextWhen2Status(i10, i11);
    }

    public EnumC4915u calculateNextWhen2Status(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "calculateNextStatus() --> velocityY = " + i10 + ", scrollY = " + i11 + ", bottomToTopMidValue = " + getBottomToTopMidValue() + ", mStatus = " + this.mStatus);
        }
        int i12 = C72322.$SwitchMap$com$baidu$navisdk$model$datastruct$ScrollStatus[this.mStatus.ordinal()];
        if (i12 == 1) {
            return ((i10 >= 0 || Math.abs(i10) <= 1000) && i11 <= getBottomToTopMidValue()) ? EnumC4915u.BOTTOM : EnumC4915u.TOP;
        }
        if (i12 != 2) {
            return EnumC4915u.BOTTOM;
        }
        if (i10 > 1000 || i11 < getBottomToTopMidValue()) {
            return EnumC4915u.BOTTOM;
        }
        return i11 > getScrollToTopValue() ? EnumC4915u.TOP : EnumC4915u.TOP;
    }

    public EnumC4915u calculateNextWhen3Status(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "calculateNextStatus() --> velocityY = " + i10 + ", scrollY = " + i11 + ", bottomToSpecialMidValue = " + getBottomToSpecialMidValue() + ", specialToTopMidValue = " + getSpecialToTopMidValue() + ", mStatus = " + this.mStatus);
        }
        int i12 = C72322.$SwitchMap$com$baidu$navisdk$model$datastruct$ScrollStatus[this.mStatus.ordinal()];
        if (i12 == 1) {
            if ((i10 >= 0 || Math.abs(i10) <= 10000) && i11 <= getSpecialToTopMidValue()) {
                return ((i10 >= 0 || Math.abs(i10) <= 1000) && i11 <= getBottomToSpecialMidValue()) ? EnumC4915u.BOTTOM : EnumC4915u.SPECIFIC;
            }
            return EnumC4915u.TOP;
        }
        if (i12 == 2) {
            if (i10 > 10000 || i11 < getBottomToSpecialMidValue()) {
                return EnumC4915u.BOTTOM;
            }
            return (i10 > 1000 || i11 < getSpecialToTopMidValue()) ? EnumC4915u.SPECIFIC : EnumC4915u.TOP;
        }
        if (i12 != 3) {
            return EnumC4915u.BOTTOM;
        }
        if (i10 > 1000 || i11 < getBottomToSpecialMidValue()) {
            return EnumC4915u.BOTTOM;
        }
        return ((i10 >= 0 || Math.abs(i10) <= 1000) && i11 <= getSpecialToTopMidValue()) ? EnumC4915u.SPECIFIC : EnumC4915u.TOP;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    @SuppressLint({"RestrictedApi"})
    public int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        int measuredHeight = 0;
        int bottom = getChildAt(0).getBottom();
        int scrollY = getScrollY();
        int iMax = Math.max(0, bottom - height);
        if (scrollY < 0) {
            bottom -= scrollY;
        } else if (scrollY > iMax) {
            bottom += scrollY - iMax;
        }
        this.scroll_height = bottom;
        BlankLinearLayout blankLinearLayout = this.blankLayout;
        if (blankLinearLayout != null) {
            measuredHeight = blankLinearLayout.getMeasuredHeight();
            LinearLayout linearLayout = this.contentLayout;
            if (linearLayout != null && linearLayout.getChildAt(1) != null) {
                measuredHeight += this.contentLayout.getChildAt(1).getMeasuredHeight();
            }
        }
        if (measuredHeight > 0) {
            this.scroll_height = measuredHeight;
        }
        return this.scroll_height;
    }

    @Override // androidx.core.widget.NestedScrollView
    public void fling(int i10) {
        int scrollToBottomValue;
        int scrollToBottomValue2;
        if (!this.enablePageScrollStatus) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "fling() --> 1 --> velocityY = " + i10);
            }
            super.fling(i10);
            return;
        }
        if (this.scrollerField == null) {
            this.scrollerField = FlingHelper.getDeclaredField(this, "mScroller");
        }
        if (this.lastScrollYField == null) {
            this.lastScrollYField = FlingHelper.getDeclaredField(this, "mLastScrollerY");
        }
        try {
            Field field = this.scrollerField;
            Object obj = field != null ? field.get(this) : null;
            OverScroller overScroller = obj instanceof OverScroller ? (OverScroller) obj : null;
            if (overScroller == null || this.lastScrollYField == null) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "fling() --> 4 --> velocityY = " + i10);
                }
                super.fling(i10);
                return;
            }
            try {
                if (getChildCount() > 0) {
                    startNestedScroll(2, 1);
                    if (this.enablePageScrollStatus) {
                        EnumC4915u enumC4915u = this.mStatus;
                        if (enumC4915u == EnumC4915u.TOP) {
                            scrollToBottomValue = getScrollToTopValue();
                            scrollToBottomValue2 = getScrollToTopValue();
                        } else if (this.isSupport3Status && enumC4915u == EnumC4915u.SPECIFIC) {
                            scrollToBottomValue = getScrollToSpecialValue();
                            scrollToBottomValue2 = getScrollToSpecialValue();
                        } else {
                            scrollToBottomValue = getScrollToBottomValue();
                            scrollToBottomValue2 = getScrollToBottomValue();
                        }
                    } else {
                        scrollToBottomValue = Integer.MIN_VALUE;
                        scrollToBottomValue2 = Integer.MAX_VALUE;
                    }
                    int i11 = scrollToBottomValue;
                    int i12 = scrollToBottomValue2;
                    if (LogUtil.LOGGABLE) {
                        LogUtil.m37974e(TAG, "fling() --> getScrollX = " + getScrollX() + ", getScrollY = " + getScrollY() + " velocityY = " + i10 + ", minY = " + i11 + ", maxY = " + i12);
                    }
                    overScroller.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, i11, i12, 0, 0);
                    this.lastScrollYField.set(this, Integer.valueOf(getScrollY()));
                    C0762c1.m4001f0(this);
                }
            } catch (IllegalAccessException e10) {
                if (LogUtil.LOGGABLE) {
                    LogUtil.printException("OuterScrollView fling  IllegalAccessException!", e10);
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "fling() --> 3 --> velocityY = " + i10);
                }
                super.fling(i10);
            }
        } catch (IllegalAccessException e11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("OuterScrollView fling  IllegalAccessException!", e11);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "fling() --> 2 --> velocityY = " + i10);
            }
            super.fling(i10);
        }
    }

    public LinearLayout getContentLayout() {
        return this.contentLayout;
    }

    public int getMaxScrollVal() {
        return getScrollToTopValue() - getScrollToBottomValue();
    }

    public String getName() {
        return "OuterScrollView-OnEvent";
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public int getNestedScrollAxes() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "getNestedScrollAxes");
        }
        return super.getNestedScrollAxes();
    }

    public int getScreenHeight() {
        boolean zM21710e = C4820j.m21710e();
        int i10 = this.mOrientation;
        if (zM21710e) {
            return i10 == 1 ? ScreenUtils.getViewScreenHeight(getContext()) : this.mScreenHeight;
        }
        return i10 == 1 ? ScreenUtil.getInstance().getHeightPixels() : this.mScreenHeight;
    }

    public int getScrollToBottomValue() {
        return 0;
    }

    public int getScrollToSpecialValue() {
        int i10 = this.mSpecialStatusContentHeight;
        return i10 == 0 ? getMaxScrollVal() / 2 : i10 - this.mBottomStatusContentHeight;
    }

    public int getScrollToTopValue() {
        return this.mTopStatusContentHeight - this.mBottomStatusContentHeight;
    }

    public float getSpecialStatusPercent() {
        int maxScrollVal = getMaxScrollVal();
        if (maxScrollVal == 0) {
            return 0.5f;
        }
        return (getScrollToSpecialValue() * 1.0f) / (maxScrollVal * 1.0f);
    }

    public EnumC4915u getStatus() {
        return this.mStatus;
    }

    public void init(Context context) {
        this.mOrientation = context.getResources().getConfiguration().orientation;
        LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_layout_out_scroll_view, this);
        this.blankLayout = (BlankLinearLayout) findViewById(C4662R.id.ll_blank);
        LinearLayout linearLayout = (LinearLayout) findViewById(C4662R.id.ll_content);
        this.contentLayout = linearLayout;
        linearLayout.setMinimumHeight(getScreenHeight());
        this.mFlingHelper = new FlingHelper(context);
        this.mMaximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.mMinimumVelocity = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
    }

    public boolean isNeedStopScroll(int i10) {
        return this.scroll_height - this.view_height == i10;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C4751a.m21395a().m21400a(this, C4771s.class, new Class[0]);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        this.mOrientation = configuration.orientation;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C4751a.m21395a().m21399a((C4751a.a) this);
        recycleVelocityTracker();
    }

    @Override // com.baidu.navisdk.framework.message.C4751a.a
    public void onEvent(Object obj) {
        View childAt;
        if (obj instanceof C4771s) {
            BlankLinearLayout blankLinearLayout = this.blankLayout;
            if (blankLinearLayout != null) {
                blankLinearLayout.requestLayout();
            }
            LinearLayout linearLayout = this.contentLayout;
            if (linearLayout != null && (childAt = linearLayout.getChildAt(1)) != null) {
                childAt.requestLayout();
            }
            if (this.mStatus == EnumC4915u.TOP) {
                post(new Runnable() { // from class: com.baidu.navisdk.ui.widget.nestedscroll.OuterScrollView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        OuterScrollView outerScrollView = OuterScrollView.this;
                        if (outerScrollView.mStatus == EnumC4915u.TOP) {
                            outerScrollView.scrollTo(0, outerScrollView.getScrollToTopValue());
                        }
                    }
                });
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onInterceptTouchEvent() --> event = " + motionEvent);
        }
        BlankLinearLayout blankLinearLayout = this.blankLayout;
        if (!(blankLinearLayout == null ? false : canMoveMap(motionEvent, blankLinearLayout)) && this.mOnScrollViewTouchListener != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.mOnScrollViewTouchListener.onScrollViewContentTouchDown();
            } else if (action == 1) {
                this.mOnScrollViewTouchListener.onScrollViewContentTouchUp();
            }
        }
        if (this.mOnScrollViewTouchListener != null) {
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                this.mOnScrollViewTouchListener.onScrollViewTouchDown();
            } else if (action2 == 1) {
                this.mOnScrollViewTouchListener.onScrollViewTouchUp();
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            this.view_height = i13 - i11;
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int screenHeight = getScreenHeight();
        int i12 = this.mBottomStatusContentHeight;
        this.blankLayout.setMinHeight(screenHeight - i12);
        super.onMeasure(i10, i11);
        int i13 = this.mBottomStatusContentHeight;
        if (i13 != i12) {
            this.blankLayout.setMinHeight(screenHeight - i13);
            super.onMeasure(i10, i11);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedFling() --> target = " + view + ", velocityX = " + f10 + ", velocityY = " + f11 + ", consumed = " + z10);
        }
        return super.onNestedFling(view, f10, f11, z10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        EnumC4915u enumC4915u;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedPreFling() --> target = " + view + ", velocityX = " + f10 + ", velocityY = " + f11);
        }
        EnumC4915u enumC4915u2 = this.mStatus;
        EnumC4915u enumC4915u3 = EnumC4915u.SPECIFIC;
        if (enumC4915u2 != enumC4915u3) {
            if (f11 > LlmConfig.TEMPERATURE_MIN && view.canScrollVertically(1)) {
                return false;
            }
            if (f11 < LlmConfig.TEMPERATURE_MIN && view.canScrollVertically(-1)) {
                return false;
            }
        }
        this.isStartNestFling = true;
        if (view.getScrollY() != 0 && (enumC4915u = this.mStatus) != EnumC4915u.BOTTOM && enumC4915u != enumC4915u3) {
            return super.onNestedPreFling(view, f10, f11);
        }
        if (this.enablePageScrollStatus) {
            int i10 = -((int) f11);
            EnumC4915u enumC4915uCalculateNextStatus = calculateNextStatus(i10, getScrollY());
            if (enumC4915uCalculateNextStatus != EnumC4915u.NULL) {
                updateStatus(enumC4915uCalculateNextStatus, true, i10);
            }
        } else {
            int iMax = ((int) Math.max(Math.abs(f11), Math.abs(this.mFlingHelper.getVelocityByDistance(f11 < LlmConfig.TEMPERATURE_MIN ? getScrollY() : getMaxScrollVal() - getScrollY())))) + 500;
            if (f11 < LlmConfig.TEMPERATURE_MIN) {
                iMax = -iMax;
            }
            fling(iMax);
        }
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0779g0
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 != 0) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedPreScroll() --> target = " + view + ", dx = " + i10 + ", dy = " + i11 + ", consumed = " + Arrays.toString(iArr));
        }
        boolean z10 = i11 > 0 && getScrollY() < getScrollToTopValue();
        boolean z11 = i11 < 0 && getScrollY() >= 0 && !view.canScrollVertically(-1);
        if (!z10 && !z11) {
            super.onNestedPreScroll(view, i10, i11, iArr, i12);
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedPreScroll() --> scroll scrollview!");
        }
        scrollBy(0, i11);
        iArr[1] = i11;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0783h0
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedScroll() --> target = " + view + ", dxConsumed = " + i10 + ", dyConsumed = " + i11 + ", dxUnconsumed = " + i12 + ", dyUnconsumed = " + i13);
        }
        iArr[0] = iArr[0] + i12;
        iArr[1] = iArr[1] + i13;
        super.onNestedScroll(view, i10, i11, i12, i14, i13);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedScrollAccepted() --> child = " + view + ", target = " + view2 + ", axes = " + i10);
        }
        super.onNestedScrollAccepted(view, view2, i10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i10, int i11, int i12, int i13) {
        OnScrollChangeListener onScrollChangeListener = this.mListener;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onScroll(i11);
            int maxScrollVal = getMaxScrollVal();
            this.mListener.onScrollProgress(maxScrollVal == 0 ? LlmConfig.TEMPERATURE_MIN : (i11 * 1.0f) / (maxScrollVal * 1.0f));
        }
        boolean zIsNeedStopScroll = isNeedStopScroll(i11);
        if (i11 == 0 || zIsNeedStopScroll) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onScrollChanged abortAnimation " + i11 + ",scroll_height: " + this.scroll_height + ", view_height:" + this.view_height);
            }
            abortAnimation();
        }
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.mScreenHeight = i11;
        this.blankLayout.setMinHeight(i11 - this.mBottomStatusContentHeight);
        this.contentLayout.setMinimumHeight(i11);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0779g0
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onStartNestedScroll() --> child = " + view + ", target = " + view2 + ", axes = " + i10 + ", scrollAvailable = " + this.scrollAvailable);
        }
        if (i11 == 0 && this.scrollAvailable && getScrollY() == getMaxScrollVal()) {
            return super.onStartNestedScroll(view, view2, i10, i11);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.InterfaceC0779g0
    public void onStopNestedScroll(View view, int i10) {
        EnumC4915u enumC4915uCalculateNextStatus;
        if (i10 != 0) {
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onStopNestedScroll() --> target = " + view + ", isStartNestFling = " + this.isStartNestFling);
        }
        if (this.isStartNestFling) {
            this.isStartNestFling = false;
        } else if (this.enablePageScrollStatus && (enumC4915uCalculateNextStatus = calculateNextStatus(0, getScrollY())) != EnumC4915u.NULL) {
            updateStatus(enumC4915uCalculateNextStatus, true);
        }
        super.onStopNestedScroll(view, i10);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onTouchEvent() --> scrollAvailable = " + this.scrollAvailable + ", event = " + motionEvent);
        }
        if (!this.scrollAvailable) {
            return false;
        }
        int action = motionEvent.getAction();
        if (this.mOnScrollViewTouchListener != null) {
            int action2 = motionEvent.getAction();
            if (action2 == 0) {
                this.mOnScrollViewTouchListener.onScrollViewTouchDown();
            } else if (action2 == 1) {
                this.mOnScrollViewTouchListener.onScrollViewTouchUp();
            }
        }
        BlankLinearLayout blankLinearLayout = this.blankLayout;
        if (blankLinearLayout == null ? false : canMoveMap(motionEvent, blankLinearLayout)) {
            return false;
        }
        if (this.mOnScrollViewTouchListener != null) {
            int action3 = motionEvent.getAction();
            if (action3 == 0) {
                this.mOnScrollViewTouchListener.onScrollViewContentTouchDown();
            } else if (action3 == 1) {
                this.mOnScrollViewTouchListener.onScrollViewContentTouchUp();
            }
        }
        initVelocityTrackerIfNotExists();
        this.mVelocityTracker.addMovement(motionEvent);
        if (action != 1) {
            if (action == 3) {
                recycleVelocityTracker();
            }
        } else {
            if (this.enablePageScrollStatus) {
                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int yVelocity = (int) this.mVelocityTracker.getYVelocity();
                EnumC4915u enumC4915uCalculateNextStatus = calculateNextStatus(yVelocity, getScrollY());
                if (enumC4915uCalculateNextStatus != EnumC4915u.NULL) {
                    updateStatus(enumC4915uCalculateNextStatus, true, yVelocity);
                }
                recycleVelocityTracker();
                return true;
            }
            recycleVelocityTracker();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void removeBlankViewClickListener() {
        BlankLinearLayout blankLinearLayout = this.blankLayout;
        if (blankLinearLayout != null) {
            blankLinearLayout.setClickable(false);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "scrollTo --> x = " + i10 + ", y = " + i11 + ", getScrollToBottomValue() = " + getScrollToBottomValue() + ", getScrollToTopValue() = " + getScrollToTopValue());
        }
        if (i11 < getScrollToBottomValue()) {
            i11 = getScrollToBottomValue();
        }
        if (i11 > getScrollToTopValue()) {
            i11 = getScrollToTopValue();
        }
        super.scrollTo(i10, i11);
    }

    public void setBlankViewClickListener(View.OnClickListener onClickListener) {
        BlankLinearLayout blankLinearLayout = this.blankLayout;
        if (blankLinearLayout != null) {
            blankLinearLayout.setOnClickListener(onClickListener);
            this.blankLayout.setClickable(onClickListener != null);
        }
    }

    public void setBottomStatusContentHeight(int i10) {
        this.mBottomStatusContentHeight = i10;
    }

    public void setEnablePageScrollStatus(boolean z10) {
        this.enablePageScrollStatus = z10;
    }

    public void setScrollAvailable(boolean z10) {
        this.scrollAvailable = z10;
    }

    public void setScrollChangeListener(OnScrollChangeListener onScrollChangeListener) {
        this.mListener = onScrollChangeListener;
    }

    public void setScrollViewTouchListener(OnScrollViewTouchListener onScrollViewTouchListener) {
        this.mOnScrollViewTouchListener = onScrollViewTouchListener;
    }

    public void setSpecialStatusContentHeight(int i10) {
        this.mSpecialStatusContentHeight = i10;
    }

    public void setStatus(EnumC4915u enumC4915u) {
        this.mStatus = enumC4915u;
    }

    public void setSupport3Status(boolean z10) {
        this.isSupport3Status = z10;
    }

    public void setTopStatusContentHeight(int i10) {
        this.mTopStatusContentHeight = i10;
    }

    public void updateStatus(EnumC4915u enumC4915u, boolean z10, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "updateStatus() --> status = " + enumC4915u + ", smooth = " + z10 + ", velocityY = " + i10);
        }
        OnScrollChangeListener onScrollChangeListener = this.mListener;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onStatusChanged(this.mStatus, enumC4915u);
        }
        this.mStatus = enumC4915u;
        int i11 = C72322.$SwitchMap$com$baidu$navisdk$model$datastruct$ScrollStatus[enumC4915u.ordinal()];
        if (i11 == 1) {
            if (!z10) {
                scrollTo(0, getScrollToBottomValue());
                return;
            }
            int scrollY = getScrollY() - getScrollToBottomValue();
            if (i10 < 0) {
                i10 = 0;
            }
            int velocityByDistance = this.mFlingHelper.getVelocityByDistance(scrollY);
            int i12 = -Math.max(Math.abs(i10), Math.abs(velocityByDistance + 500));
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "updateBottomStatus --> velocityY = " + i10 + ", scrollDistance = " + scrollY + ", needVelocity = " + velocityByDistance + ", finalVelocity = " + i12);
            }
            if (velocityByDistance > 0) {
                fling(i12);
                return;
            }
            return;
        }
        if (i11 == 2) {
            if (!z10) {
                scrollTo(0, getScrollToTopValue());
                return;
            }
            int scrollToTopValue = getScrollToTopValue() - getScrollY();
            if (i10 < 0) {
                i10 = 0;
            }
            int velocityByDistance2 = this.mFlingHelper.getVelocityByDistance(scrollToTopValue);
            int iMax = Math.max(Math.abs(i10), Math.abs(velocityByDistance2 + 500));
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "updateTopStatus --> velocityY = " + i10 + ", scrollDistance = " + scrollToTopValue + ", needVelocity = " + velocityByDistance2 + ", finalVelocity = " + iMax);
            }
            if (velocityByDistance2 > 0) {
                fling(iMax);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        if (!z10) {
            scrollTo(0, getScrollToSpecialValue());
            return;
        }
        int scrollY2 = getScrollY() - getScrollToSpecialValue();
        int iAbs = Math.abs(scrollY2);
        if ((scrollY2 >= 0 && i10 < 0) || (scrollY2 < 0 && i10 > 0)) {
            i10 = 0;
        }
        int velocityByDistance3 = this.mFlingHelper.getVelocityByDistance(iAbs);
        int iMax2 = Math.max(Math.abs(i10), Math.abs(velocityByDistance3 + 500));
        if (scrollY2 >= 0) {
            iMax2 = -iMax2;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "updateSpecialStatus --> velocityY = " + i10 + ", scrollDistance = " + iAbs + ", needVelocity = " + velocityByDistance3 + ", finalVelocity = " + iMax2);
        }
        if (velocityByDistance3 > 0) {
            fling(iMax2);
        }
    }

    public OuterScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.scrollAvailable = true;
        this.isDownOnMap = false;
        this.mStatus = EnumC4915u.BOTTOM;
        this.scroll_height = 0;
        this.view_height = 0;
        this.isStartNestFling = false;
        this.enablePageScrollStatus = true;
        this.isSupport3Status = false;
        this.mOrientation = 1;
        init(context);
    }

    public OuterScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.scrollAvailable = true;
        this.isDownOnMap = false;
        this.mStatus = EnumC4915u.BOTTOM;
        this.scroll_height = 0;
        this.view_height = 0;
        this.isStartNestFling = false;
        this.enablePageScrollStatus = true;
        this.isSupport3Status = false;
        this.mOrientation = 1;
        init(context);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        EnumC4915u enumC4915uCalculateNextStatus;
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onStopNestedScroll() --> target = " + view + ", isStartNestFling = " + this.isStartNestFling);
        }
        if (this.isStartNestFling) {
            this.isStartNestFling = false;
        } else if (this.enablePageScrollStatus && (enumC4915uCalculateNextStatus = calculateNextStatus(0, getScrollY())) != EnumC4915u.NULL) {
            updateStatus(enumC4915uCalculateNextStatus, true);
        }
        super.onStopNestedScroll(view);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onStartNestedScroll() --> child = " + view + ", target = " + view2 + ", axes = " + i10 + ", scrollAvailable = " + this.scrollAvailable);
        }
        if (this.scrollAvailable && getScrollY() == getMaxScrollVal()) {
            return super.onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedScroll() --> target = " + view + ", dxConsumed = " + i10 + ", dyConsumed = " + i11 + ", dxUnconsumed = " + i12 + ", dyUnconsumed = " + i13);
        }
        super.onNestedScroll(view, i10, i11, i12, i13);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onNestedPreScroll() --> target = " + view + ", dx = " + i10 + ", dy = " + i11 + ", consumed = " + Arrays.toString(iArr));
        }
        boolean z10 = i11 > 0 && getScrollY() < getScrollToTopValue();
        boolean z11 = i11 < 0 && getScrollY() >= 0 && !view.canScrollVertically(-1);
        if (z10 || z11) {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onNestedPreScroll() --> scroll scrollview!");
            }
            scrollBy(0, i11);
            iArr[1] = i11;
        }
        super.onNestedPreScroll(view, i10, i11, iArr);
    }

    public void updateStatus(EnumC4915u enumC4915u, boolean z10) {
        updateStatus(enumC4915u, z10, 0);
    }
}
