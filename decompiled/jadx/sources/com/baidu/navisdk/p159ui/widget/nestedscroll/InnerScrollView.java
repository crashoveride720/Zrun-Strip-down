package com.baidu.navisdk.p159ui.widget.nestedscroll;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.C0762c1;
import androidx.core.widget.NestedScrollView;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.common.ScreenUtil;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class InnerScrollView extends NestedScrollView {
    private static final String TAG = "InnerScrollView";
    private boolean isRunAnim;
    private Field lastScrollYField;
    private int mBoundHeight;
    private ViewGroup mContainer;
    private int mContentHeight;
    private ViewGroup mContentView;
    private final int mDrag;
    private boolean mDragging;
    private FlingHelper mFlingHelper;
    private View mFooterView;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mLastY;
    private int mMaxFlingVelocity;
    private int mMinFlingVelocity;
    private final int[] mNestedOffsets;
    private final int[] mScrollConsumed;
    private final int[] mScrollOffset;
    private int mScrollViewHeight;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private Field scrollerField;

    public final class ProgressAnimation extends Animation {
        private final int boundHeight;
        private final float endProgress;
        private int scrolledY;
        private final float startProgress;

        private ProgressAnimation(int i10) {
            this.startProgress = LlmConfig.TEMPERATURE_MIN;
            this.endProgress = 1.0f;
            this.scrolledY = 0;
            InnerScrollView.this.isRunAnim = true;
            this.boundHeight = i10;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            float f11 = (f10 * 1.0f) + LlmConfig.TEMPERATURE_MIN;
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(InnerScrollView.TAG, "applyTransformation: progress = " + f11 + ", getScrollY() = " + InnerScrollView.this.getScrollY());
                StringBuilder sb2 = new StringBuilder("applyTransformation: dy = ");
                sb2.append((int) (((float) (InnerScrollView.this.getScrollY() - this.boundHeight)) * f11));
                LogUtil.m37974e(InnerScrollView.TAG, sb2.toString());
            }
            int i10 = this.boundHeight;
            int i11 = this.scrolledY;
            int i12 = ((int) (i10 * f11)) - i11;
            if (f11 == 1.0f) {
                InnerScrollView.this.scrollByWithLimit(0, -(i10 - i11));
                InnerScrollView.this.isRunAnim = false;
            } else {
                this.scrolledY = i11 + i12;
                InnerScrollView.this.scrollByWithLimit(0, -i12);
            }
        }

        @Override // android.view.animation.Animation
        public void initialize(int i10, int i11, int i12, int i13) {
            super.initialize(i10, i11, i12, i13);
            setDuration(100L);
            setInterpolator(new AccelerateInterpolator());
        }
    }

    public InnerScrollView(Context context) {
        super(context);
        this.mBoundHeight = 500;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mNestedOffsets = new int[2];
        this.mDrag = 2;
        this.mScrollViewHeight = -1;
        init(context);
    }

    private void init(Context context) {
        LayoutInflater.from(getContext()).inflate(C4662R.layout.nsdk_layout_inner_scroll_view, this);
        setNestedScrollingEnabled(true);
        setFillViewport(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mContainer = (ViewGroup) findViewById(C4662R.id.inner_scroll_container);
        this.mContentView = (ViewGroup) findViewById(C4662R.id.inner_scroll_content);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mFooterView = new View(context);
        this.mFlingHelper = new FlingHelper(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollByWithLimit(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "scrollByWithLimit() --> dx = " + i10 + ", dy = " + i11 + ", getScrollX() = " + getScrollX() + ", getScrollY() = " + getScrollY());
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        int scrollX = getScrollX() + i10;
        int scrollY = getScrollY() + i11;
        if (scrollY < 0) {
            scrollY = 0;
        } else if (scrollY > getMaxScrollDis()) {
            scrollY = getMaxScrollDis();
        }
        scrollTo(scrollX, scrollY);
    }

    public void addContentLayout(View view) {
        ViewGroup viewGroup = this.mContentView;
        if (viewGroup != null) {
            viewGroup.addView(view);
        } else if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "addContentLayout mContentView == null ");
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public void fling(int i10) {
        int i11;
        int i12;
        int i13;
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
                    LogUtil.m37974e(TAG, "fling() --> 3 --> velocityY = " + i10);
                }
                super.fling(i10);
                return;
            }
            try {
                if (getChildCount() <= 0) {
                    return;
                }
                startNestedScroll(2, 1);
                int splineFlingDistance = (int) this.mFlingHelper.getSplineFlingDistance(i10);
                if (i10 <= 0 || (this.mContentHeight - getScrollViewHeight()) - getScrollY() > splineFlingDistance) {
                    i12 = Integer.MIN_VALUE;
                    i13 = Integer.MAX_VALUE;
                } else {
                    int scrollViewHeight = this.mContentHeight - getScrollViewHeight();
                    if (scrollViewHeight < 0) {
                        scrollViewHeight = 0;
                    }
                    i12 = scrollViewHeight;
                    i13 = i12;
                }
                if (LogUtil.LOGGABLE) {
                    LogUtil.m37974e(TAG, "fling() --> getScrollX = " + getScrollX() + ", getScrollY = " + getScrollY() + ", velocityY = " + i10 + ", mContentHeight = " + this.mContentHeight + ", minY = " + i12 + ", maxY = " + i13);
                }
                i11 = i10;
                try {
                    overScroller.fling(getScrollX(), getScrollY(), 0, i11, 0, 0, i12, i13, 0, 0);
                    this.lastScrollYField.set(this, Integer.valueOf(getScrollY()));
                    C0762c1.m4001f0(this);
                    return;
                } catch (IllegalAccessException e10) {
                    e = e10;
                }
            } catch (IllegalAccessException e11) {
                e = e11;
                i11 = i10;
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("InnerScrollView fling  IllegalAccessException!", e);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "fling() --> 2 --> velocityY = " + i11);
            }
            super.fling(i11);
        } catch (IllegalAccessException e12) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("InnerScrollView fling  IllegalAccessException!", e12);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "fling() --> 1 --> velocityY = " + i10);
            }
            super.fling(i10);
        }
    }

    public ViewGroup getContentLayout() {
        return this.mContentView;
    }

    public int getMaxScrollDis() {
        return getScrollHeight() - getScrollViewHeight();
    }

    public int getScrollHeight() {
        return this.mContentHeight + this.mBoundHeight;
    }

    public int getScrollViewHeight() {
        int i10 = this.mScrollViewHeight;
        return i10 > 0 ? i10 : this.mContentHeight;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mContainer.addView(this.mFooterView, getChildCount(), new FrameLayout.LayoutParams(-1, this.mBoundHeight <= 0 ? 0 : ScreenUtil.getInstance().getHeightPixels()));
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onInterceptTouchEvent() --> event = " + motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.mInitialTouchY = y10;
            this.mLastY = y10;
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            startNestedScroll(2);
        } else if (action == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll();
        } else if (action == 2) {
            motionEvent.getX();
            int y11 = (int) (motionEvent.getY() + 0.5f);
            if (!this.mDragging) {
                int i10 = y11 - this.mInitialTouchY;
                int iAbs = Math.abs(i10);
                int i11 = this.mTouchSlop;
                if (iAbs > i11) {
                    this.mLastY = this.mInitialTouchY + (i11 * (i10 < 0 ? -1 : 1));
                    this.mDragging = true;
                }
            }
        } else if (action == 3) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
            stopNestedScroll();
            this.mDragging = false;
        }
        return this.mDragging;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onLayout: changed = " + z10 + ", l = " + i10 + ", t = " + i11 + ", r = , b = " + i13);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.mContentView.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), MemoryConstants.f12967GB), 0);
        this.mContentHeight = this.mContentView.getMeasuredHeight() + getPaddingTop() + getPaddingBottom();
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "onMeasure --> widthMeasureSpec = " + i10 + ", heightMeasureSpec = " + i11 + ", contentHeight = " + this.mContentView.getMeasuredHeight() + ", getPaddingLeft() = " + getPaddingLeft() + ", getPaddingRight() = " + getPaddingRight() + ", getPaddingTop() = " + getPaddingTop() + ", getPaddingBottom() = " + getPaddingBottom());
        }
        setMeasuredDimension(i10, getScrollViewHeight());
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("onTouchEvent() --> event = ");
            motionEvent2 = motionEvent;
            sb2.append(motionEvent2);
            LogUtil.m37974e(TAG, sb2.toString());
        } else {
            motionEvent2 = motionEvent;
        }
        int action = motionEvent2.getAction();
        int y10 = (int) (motionEvent2.getY() + 0.5f);
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent2);
        if (action == 0) {
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        int[] iArr2 = this.mNestedOffsets;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEventObtain);
        if (action == 0) {
            this.mLastY = (int) (y10 + 0.5f);
            startNestedScroll(2);
            return true;
        }
        if (action == 1) {
            this.mDragging = false;
            this.mContentView.getLocalVisibleRect(new Rect());
            boolean localVisibleRect = this.mFooterView.getLocalVisibleRect(new Rect());
            this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
            int i10 = -((int) this.mVelocityTracker.getYVelocity());
            if (localVisibleRect) {
                startAnimation(new ProgressAnimation(getScrollY() - (this.mContentHeight - getScrollViewHeight())));
            } else {
                float f10 = i10;
                if (!dispatchNestedPreFling(LlmConfig.TEMPERATURE_MIN, f10)) {
                    dispatchNestedFling(LlmConfig.TEMPERATURE_MIN, f10, true);
                    startNestedScroll(2);
                    int i11 = this.mMaxFlingVelocity;
                    fling(Math.max(-i11, Math.min(i10, i11)));
                }
            }
            stopNestedScroll();
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        } else if (action == 2) {
            int i12 = this.mLastY - y10;
            Rect rect = new Rect();
            boolean localVisibleRect2 = this.mContentView.getLocalVisibleRect(rect);
            Rect rect2 = new Rect();
            boolean localVisibleRect3 = this.mFooterView.getLocalVisibleRect(rect2);
            boolean z10 = i12 < 0 && localVisibleRect2 && rect.top != 0 && getScrollY() > 0;
            boolean z11 = i12 > 0 && (!localVisibleRect3 || rect2.bottom < this.mBoundHeight);
            boolean z12 = z10 || z11;
            if (dispatchNestedPreScroll(0, i12, this.mScrollConsumed, this.mScrollOffset)) {
                i12 -= this.mScrollConsumed[1];
                int[] iArr3 = this.mScrollOffset;
                motionEventObtain.offsetLocation(iArr3[0], iArr3[1]);
                int[] iArr4 = this.mNestedOffsets;
                int i13 = iArr4[0];
                int[] iArr5 = this.mScrollOffset;
                iArr4[0] = i13 + iArr5[0];
                iArr4[1] = iArr4[1] + iArr5[1];
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(TAG, "onTouchEvent --> contentViewRevealRect = " + rect);
                LogUtil.m37974e(TAG, "onTouchEvent --> footViewRevealRect = " + rect2);
                LogUtil.m37974e(TAG, "onTouchEvent --> isFootViewReveal = " + localVisibleRect3 + ", isCouldScrollTop = " + z10 + ", isCouldScrollBottom = " + z11 + ", isCouldScroll = " + z12);
            }
            if (!this.mDragging) {
                int iAbs = Math.abs(i12);
                int i14 = this.mTouchSlop;
                if (iAbs > i14) {
                    i12 = i12 > 0 ? i12 - i14 : i12 + i14;
                    this.mDragging = true;
                }
            }
            if (this.mDragging) {
                this.mLastY = y10 - this.mScrollOffset[1];
                if (z12) {
                    if (!z11 || localVisibleRect3) {
                        scrollByWithLimit(0, i12 / 2);
                    } else {
                        scrollByWithLimit(0, i12);
                    }
                }
            }
        } else if (action == 3) {
            this.mDragging = false;
            VelocityTracker velocityTracker2 = this.mVelocityTracker;
            if (velocityTracker2 != null) {
                velocityTracker2.clear();
            }
        }
        motionEventObtain.recycle();
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void scrollTo(int i10, int i11) {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "scrollTo: x = " + i10 + ", y = " + i11);
        }
        super.scrollTo(0, i11);
    }

    public void setBoundHeight(int i10) {
        this.mBoundHeight = i10;
        if (i10 < 0) {
            this.mBoundHeight = 0;
        }
    }

    public void setContentLayoutVisibility(int i10) {
        ViewGroup viewGroup = this.mContentView;
        if (viewGroup != null) {
            viewGroup.setVisibility(i10);
        }
    }

    public void setScrollViewHeight(int i10) {
        this.mScrollViewHeight = i10;
    }

    public InnerScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mBoundHeight = 500;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mNestedOffsets = new int[2];
        this.mDrag = 2;
        this.mScrollViewHeight = -1;
        init(context);
    }

    public InnerScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mBoundHeight = 500;
        this.mScrollOffset = new int[2];
        this.mScrollConsumed = new int[2];
        this.mNestedOffsets = new int[2];
        this.mDrag = 2;
        this.mScrollViewHeight = -1;
        init(context);
    }
}
