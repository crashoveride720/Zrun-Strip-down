package com.baidu.navisdk.p159ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.C1167l;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: loaded from: classes3.dex */
public class TwoStateScrollView extends LinearLayout {
    private static final String TAG = "com.baidu.navisdk.ui.widget.TwoStateScrollView";
    public int blankSpaceHeight;
    public int bottomMargin;
    boolean enableBg;
    boolean enableBottomAnim;
    boolean enableTitleAnim;
    public int foldableHeight;
    private boolean gotoFlag;
    public boolean hasActionDown;
    boolean hasMoveScroll;
    private boolean heightsInited;
    protected boolean isNotInterruptBlankTouchEvent;
    public boolean isScrolling;
    private int mBottomAnimHeight;
    private View mBottomView;
    private int mBottomViewHeight;
    private EventCatchListener mEventCatchListener;
    public int mLastY;
    private OnStatusChangeListener mOnStatusChangeListener;
    private OnUpdateStatusValueListener mOnUpdateStatusValueListener;
    private int mScrollEnd;
    public int mScrollStart;
    public Scroller mScroller;
    private int mTitleAnimHeight;
    private View mTitleContainer;
    private VelocityTracker mVelocityTracker;
    private View mViewBg;
    public boolean needScroll;
    private boolean needStatusChangeAlways;
    public int persistantHeight;
    public DragState status;
    boolean statusChange;
    public int topMargin;

    public enum DragState {
        TOP,
        BOTTOM
    }

    public interface EventCatchListener {
        void onEventCatch(MotionEvent motionEvent);
    }

    public interface OnStatusChangeListener {
        void onStatusChange(DragState dragState);
    }

    public interface OnUpdateStatusValueListener {
        void onUpdateStatusValue(int i10);
    }

    public TwoStateScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.foldableHeight = 0;
        this.heightsInited = false;
        this.statusChange = false;
        this.needScroll = false;
        this.hasMoveScroll = false;
        this.enableTitleAnim = false;
        this.enableBg = false;
        this.enableBottomAnim = false;
        this.gotoFlag = false;
        this.needStatusChangeAlways = false;
        this.hasActionDown = false;
        this.topMargin = 0;
        this.bottomMargin = 0;
        this.status = DragState.TOP;
        this.mEventCatchListener = null;
        this.mScroller = new Scroller(context);
    }

    private void checkBottomAnimHeight() {
        int i10 = this.mBottomAnimHeight;
        int i11 = this.blankSpaceHeight;
        if (i10 > i11) {
            this.mBottomAnimHeight = i11;
        }
    }

    private void checkTitleAnimHeight() {
        int i10 = this.mTitleAnimHeight;
        int i11 = this.blankSpaceHeight;
        if (i10 > i11) {
            this.mTitleAnimHeight = i11;
        }
    }

    private int getVelocity() {
        this.mVelocityTracker.computeCurrentVelocity(1000);
        return (int) this.mVelocityTracker.getYVelocity();
    }

    private void onScrollChanged(int i10) {
        View view;
        View view2;
        int i11;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onScrollChanged: currScrollY --> " + i10);
        }
        OnUpdateStatusValueListener onUpdateStatusValueListener = this.mOnUpdateStatusValueListener;
        if (onUpdateStatusValueListener != null) {
            int i12 = this.foldableHeight;
            onUpdateStatusValueListener.onUpdateStatusValue((int) (((((double) (i12 + i10)) * 1.0d) / ((double) i12)) * 100.0d));
        }
        int i13 = i10 <= 0 ? -i10 : 0;
        if (this.enableTitleAnim && this.mTitleContainer != null && (i11 = this.mTitleAnimHeight) > 0) {
            double d10 = 1.0d - ((((double) i13) * 1.0d) / ((double) i11));
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "onScrollChanged: remainingPercentage --> " + d10);
            }
            if (d10 < 0.0d) {
                d10 = 0.0d;
            }
            this.mTitleContainer.setAlpha((float) d10);
            this.mTitleContainer.invalidate();
        }
        if (this.enableBg && (view2 = this.mViewBg) != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            layoutParams.height = getMeasuredHeight() - i13;
            this.mViewBg.setLayoutParams(layoutParams);
        }
        if (!this.enableBottomAnim || (view = this.mBottomView) == null || this.mBottomViewHeight <= 0) {
            return;
        }
        view.setVisibility(0);
        double d11 = 1.0d - ((((double) i13) * 1.0d) / ((double) this.mBottomAnimHeight));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onScrollChanged: remainingPercentage2 --> " + d11);
        }
        int i14 = (int) ((d11 >= 0.0d ? d11 : 0.0d) * ((double) this.mBottomViewHeight));
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "onScrollChanged: marginBottom --> " + i14 + ", bottomBarMarginB: " + (this.mBottomViewHeight - i14));
        }
        ViewGroup.LayoutParams layoutParams2 = this.mBottomView.getLayoutParams();
        if (layoutParams2 == null || !(layoutParams2 instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, -(this.mBottomViewHeight - i14));
        this.mBottomView.setLayoutParams(layoutParams2);
        this.mBottomView.invalidate();
        setBottomMargin(i14);
        invalidate();
    }

    private void recycleVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mScroller.computeScrollOffset()) {
            int currY = this.mScroller.getCurrY();
            scrollTo(0, currY);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "computeScroll: scrollTo: y --> " + currY);
            }
            invalidate();
            onScrollChanged(currY);
            return;
        }
        if (this.statusChange) {
            int scrollY = getScrollY();
            int i10 = (-this.foldableHeight) / 2;
            OnStatusChangeListener onStatusChangeListener = this.mOnStatusChangeListener;
            if (scrollY < i10) {
                if (onStatusChangeListener != null && !this.gotoFlag) {
                    onStatusChangeListener.onStatusChange(DragState.BOTTOM);
                }
                this.status = DragState.BOTTOM;
            } else {
                if (onStatusChangeListener != null && !this.gotoFlag) {
                    onStatusChangeListener.onStatusChange(DragState.TOP);
                }
                this.status = DragState.TOP;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(TAG, "computeScroll: onStatusChange --> status: " + this.status + ", gotoFlag: " + this.gotoFlag + ", scrollY: " + getScrollY());
            }
            this.statusChange = false;
        }
        this.isScrolling = false;
        if (this.hasMoveScroll) {
            EnumC7268i enumC7268i3 = EnumC7268i.UGC;
            if (enumC7268i3.m38120d()) {
                enumC7268i3.m38122e(TAG, "computeScroll: hasMoveScroll --> " + this.hasMoveScroll + ", status: " + this.status);
            }
            if (this.status == DragState.BOTTOM) {
                scrollTo(0, -this.foldableHeight);
                onScrollChanged(-this.foldableHeight);
            } else {
                scrollTo(0, 0);
                onScrollChanged(0);
            }
            this.hasMoveScroll = false;
            if (this.needStatusChangeAlways) {
                this.statusChange = true;
            }
        }
        this.gotoFlag = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        super.dispatchTouchEvent(motionEvent);
        EventCatchListener eventCatchListener = this.mEventCatchListener;
        if (eventCatchListener != null) {
            eventCatchListener.onEventCatch(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public DragState getCurStatus() {
        return this.status;
    }

    public int getFoldableHeight() {
        return this.foldableHeight;
    }

    public int getTopMargin() {
        return this.topMargin;
    }

    public boolean goToBottom(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "goToBottom: " + i10);
        }
        if (!this.heightsInited) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "goToBottom: heightsInited --> " + this.heightsInited);
            }
            return false;
        }
        if (this.status == DragState.BOTTOM) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "goToBottom: status already --> " + this.status);
            }
            return false;
        }
        Scroller scroller = this.mScroller;
        if (scroller != null) {
            scroller.startScroll(0, getScrollY(), 0, -this.foldableHeight, i10);
            this.statusChange = true;
            this.isScrolling = true;
            this.gotoFlag = true;
            this.hasMoveScroll = true;
            postInvalidate();
        }
        return true;
    }

    public boolean goToTop(int i10) {
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "goToTop: " + i10);
        }
        if (!this.heightsInited) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "gotoTop: heightsInited --> " + this.heightsInited);
            }
            return false;
        }
        if (this.status == DragState.TOP) {
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "gotoTop: status already --> " + this.status);
            }
            return false;
        }
        Scroller scroller = this.mScroller;
        if (scroller != null) {
            scroller.startScroll(0, getScrollY(), 0, this.foldableHeight, i10);
            this.statusChange = true;
            this.isScrolling = true;
            this.gotoFlag = true;
            this.hasMoveScroll = true;
            postInvalidate();
        }
        return true;
    }

    public void obtainVelocity(MotionEvent motionEvent) {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.needScroll) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.isScrolling) {
            super.onTouchEvent(motionEvent);
            EnumC7268i enumC7268i = EnumC7268i.UGC;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(TAG, "onTouchEvent: isScrolling --> " + this.isScrolling);
            }
            return true;
        }
        int y10 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        obtainVelocity(motionEvent);
        if (action == 0) {
            int scrollY = getScrollY();
            this.mScrollStart = scrollY;
            if (scrollY < (-this.foldableHeight) / 2) {
                this.status = DragState.BOTTOM;
            } else {
                this.status = DragState.TOP;
            }
            EnumC7268i enumC7268i2 = EnumC7268i.UGC;
            if (enumC7268i2.m38120d()) {
                enumC7268i2.m38122e(TAG, "onTouchEvent: --> ACTION_DOWN: status:" + this.status + ", mScrollStart " + this.mScrollStart);
            }
            if (this.status == DragState.BOTTOM) {
                if (y10 < this.blankSpaceHeight) {
                    if (this.isNotInterruptBlankTouchEvent) {
                        return super.onTouchEvent(motionEvent);
                    }
                    if (enumC7268i2.m38120d()) {
                        enumC7268i2.m38122e(TAG, "onTouchEvent: --> return status_bottom: " + y10);
                    }
                    return false;
                }
            } else if (y10 < (getMeasuredHeight() - this.persistantHeight) - this.foldableHeight) {
                if (enumC7268i2.m38120d()) {
                    enumC7268i2.m38122e(TAG, "onTouchEvent: --> return status_top: " + y10);
                }
                return false;
            }
            this.hasActionDown = true;
            this.mLastY = y10;
        } else if (action != 1) {
            if (action == 2) {
                if (!this.mScroller.isFinished()) {
                    this.mScroller.abortAnimation();
                }
                int i10 = this.mLastY - y10;
                int scrollY2 = getScrollY();
                EnumC7268i enumC7268i3 = EnumC7268i.UGC;
                if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(TAG, "onTouchEvent: --> ACTION_MOVE: dy:" + i10 + ", scrollY " + scrollY2);
                }
                if (i10 <= 0 || i10 + scrollY2 <= 0) {
                    if ((-scrollY2) - i10 <= this.foldableHeight) {
                        onScrollChanged(scrollY2);
                        scrollBy(0, i10);
                        this.mLastY = y10;
                    } else if (enumC7268i3.m38120d()) {
                        enumC7268i3.m38122e(TAG, "onTouchEvent: --> break ACTION_MOVE 2: dy: " + i10 + ", scrollY: " + scrollY2);
                    }
                } else if (enumC7268i3.m38120d()) {
                    enumC7268i3.m38122e(TAG, "onTouchEvent: --> break ACTION_MOVE 1: dy: " + i10 + ", scrollY: " + scrollY2);
                }
            }
        } else if (this.hasActionDown) {
            this.hasActionDown = false;
            int scrollY3 = getScrollY();
            this.mScrollEnd = scrollY3;
            int i11 = scrollY3 - this.mScrollStart;
            EnumC7268i enumC7268i4 = EnumC7268i.UGC;
            if (enumC7268i4.m38120d()) {
                enumC7268i4.m38122e(TAG, "onTouchEvent: --> ACTION_UP: mScrollEnd: " + this.mScrollEnd + ", mScrollStart: " + this.mScrollStart + ", dScrollY: " + i11);
            }
            DragState dragState = this.status;
            DragState dragState2 = DragState.TOP;
            int i12 = this.mScrollEnd;
            if (dragState == dragState2) {
                int i13 = -(i12 - this.mScrollStart);
                int i14 = this.foldableHeight;
                if (i13 > i14 / 3) {
                    int i15 = -(i14 + i11);
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e(TAG, "onTouchEvent: startScroll 1 --> from: " + getScrollY() + ", scrollDistance: " + i15);
                    }
                    if (i15 != 0) {
                        this.mScroller.startScroll(0, getScrollY(), 0, i15);
                        this.status = DragState.BOTTOM;
                        this.statusChange = true;
                        this.hasMoveScroll = true;
                        this.isScrolling = true;
                        postInvalidate();
                        recycleVelocity();
                    }
                } else {
                    int i16 = -i11;
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e(TAG, "onTouchEvent: startScroll 2 --> from: " + getScrollY() + ", scrollDistance: " + i16);
                    }
                    if (i16 != 0) {
                        this.mScroller.startScroll(0, getScrollY(), 0, i16);
                        this.hasMoveScroll = true;
                        this.isScrolling = true;
                        postInvalidate();
                        recycleVelocity();
                    }
                }
            } else {
                int i17 = i12 - this.mScrollStart;
                int i18 = this.foldableHeight;
                if (i17 > i18 / 3) {
                    int i19 = i18 - i11;
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e(TAG, "onTouchEvent: startScroll 3 --> from: " + getScrollY() + ", scrollDistance: " + i19);
                    }
                    if (i19 != 0) {
                        this.status = dragState2;
                        this.statusChange = true;
                        this.hasMoveScroll = true;
                        this.mScroller.startScroll(0, getScrollY(), 0, i19);
                        this.isScrolling = true;
                        postInvalidate();
                        recycleVelocity();
                    }
                } else {
                    int i20 = -i11;
                    if (enumC7268i4.m38120d()) {
                        enumC7268i4.m38122e(TAG, "onTouchEvent: startScroll 4 --> from: " + getScrollY() + ", scrollDistance: " + i20);
                    }
                    if (i20 != 0) {
                        this.mScroller.startScroll(0, getScrollY(), 0, i20);
                        this.hasMoveScroll = true;
                        this.isScrolling = true;
                        postInvalidate();
                        recycleVelocity();
                    }
                }
            }
        }
        return true;
    }

    public void setBottomMargin(int i10) {
        this.bottomMargin = i10;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, i10);
        setLayoutParams(layoutParams);
    }

    public void setBottomView(View view, int i10, int i11) {
        this.mBottomView = view;
        this.mBottomViewHeight = i10;
        this.mBottomAnimHeight = i11;
        if (this.heightsInited) {
            checkBottomAnimHeight();
        }
    }

    public void setEnableBg(boolean z10) {
        this.enableBg = z10;
    }

    public void setEnableBottomAnim(boolean z10) {
        this.enableBottomAnim = z10;
    }

    public void setHeights(int i10, int i11) {
        this.persistantHeight = i10;
        int i12 = i11 - i10;
        this.blankSpaceHeight = i12;
        this.foldableHeight = i12;
        checkTitleAnimHeight();
        checkBottomAnimHeight();
        this.heightsInited = true;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setHeights: --> foldableHeight: " + this.foldableHeight + ", persistantHeight: " + i10 + ", blankSpaceHeight: " + this.blankSpaceHeight);
        }
    }

    public void setNeedStatusChangeAlways(boolean z10) {
        this.needStatusChangeAlways = z10;
    }

    public void setNotInterruptBlankTouchEvent(boolean z10) {
        this.isNotInterruptBlankTouchEvent = z10;
    }

    public void setOnEventCatchListener(EventCatchListener eventCatchListener) {
        this.mEventCatchListener = eventCatchListener;
    }

    public void setOnStatusChangeListener(OnStatusChangeListener onStatusChangeListener) {
        this.mOnStatusChangeListener = onStatusChangeListener;
    }

    public void setOnUpdateStatusValueListener(OnUpdateStatusValueListener onUpdateStatusValueListener) {
        this.mOnUpdateStatusValueListener = onUpdateStatusValueListener;
    }

    public void setScrollSupport(boolean z10) {
        this.needScroll = z10;
        EnumC7268i enumC7268i = EnumC7268i.UGC;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e(TAG, "setScrollSupport : needScroll --> " + z10);
        }
    }

    public void setTitleAnimEnabled(boolean z10) {
        this.enableTitleAnim = z10;
    }

    public void setTitleView(View view, int i10) {
        this.mTitleContainer = view;
        this.mTitleAnimHeight = i10;
        if (this.heightsInited) {
            checkTitleAnimHeight();
        }
    }

    public void setTopMargin(int i10) {
        this.topMargin = i10;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(marginLayoutParams.leftMargin, i10, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        setLayoutParams(layoutParams);
    }

    public void setViewBg(View view) {
        this.mViewBg = view;
    }

    public TwoStateScrollView(Context context) {
        this(context, null);
        this.mScroller = new Scroller(context);
    }

    public TwoStateScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.foldableHeight = 0;
        this.heightsInited = false;
        this.statusChange = false;
        this.needScroll = false;
        this.hasMoveScroll = false;
        this.enableTitleAnim = false;
        this.enableBg = false;
        this.enableBottomAnim = false;
        this.gotoFlag = false;
        this.needStatusChangeAlways = false;
        this.hasActionDown = false;
        this.topMargin = 0;
        this.bottomMargin = 0;
        this.status = DragState.TOP;
        this.mEventCatchListener = null;
        this.mScroller = new Scroller(context);
    }

    public boolean goToTop() {
        return goToTop(C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION);
    }

    public boolean goToBottom() {
        return goToBottom(C1167l.e.DEFAULT_SWIPE_ANIMATION_DURATION);
    }
}
