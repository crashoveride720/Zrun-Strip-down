package com.baidu.navisdk.p159ui.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.baidu.navisdk.comapi.setting.BNSettingManager;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.function.EnumC4802b;
import com.baidu.navisdk.util.common.LogUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CustomLinearScrollView extends LinearLayout {
    public static final int STATUS_BOTTOM = 1;
    public static final int STATUS_TOP = 0;
    private static final String TAG = "CustomLinearScrollView";
    private int bottomHight;
    private int button;
    private boolean hasMoveScroll;
    private boolean interruptCurTouchEvent;
    private boolean isBreakCallback;
    private boolean isScrolling;
    private EventCatchListener mEventCatchListener;
    private int mFirstInitStatus;
    boolean mIsBeingDragged;
    public boolean mLastEventIsScroll;
    private int mLastY;
    private int mScrollEnd;
    private int mScrollStart;
    private Scroller mScroller;
    private List<OnStatusChangeListener> mStatusChangeListeners;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    private boolean needScroll;
    private int status;
    private boolean statusChange;
    private int topHight;

    public interface EventCatchListener {
        void onEventCatch(MotionEvent motionEvent);
    }

    public interface OnStatusChangeListener {
        void onProgressChange(int i10);

        void onStatusChange(int i10);
    }

    public CustomLinearScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mStatusChangeListeners = new ArrayList();
        this.bottomHight = 0;
        this.status = 0;
        this.statusChange = false;
        this.needScroll = true;
        this.hasMoveScroll = false;
        this.mLastEventIsScroll = false;
        this.mFirstInitStatus = 1;
        this.isBreakCallback = false;
        this.mIsBeingDragged = false;
        this.mEventCatchListener = null;
        initScroller(context);
    }

    private int getVelocity() {
        this.mVelocityTracker.computeCurrentVelocity(1000);
        return (int) this.mVelocityTracker.getYVelocity();
    }

    private void gotoBottom(boolean z10, boolean z11) {
        CustomLinearScrollView customLinearScrollView;
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("gotoBottom return : mScroller ： ");
            sb2.append(this.mScroller == null);
            sb2.append(" bottomHight = ");
            sb2.append(this.bottomHight);
            LogUtil.m37974e(TAG, sb2.toString());
        }
        if (this.mScroller == null || this.bottomHight == 0) {
            LogUtil.m37974e(TAG, "mScroller == null ");
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "gotoBottom showAnim:" + z10 + " needCallback" + z11 + ", getScrollY() = " + getScrollY());
        }
        int scrollY = (-this.bottomHight) - getScrollY();
        if (scrollY == 0) {
            LogUtil.m37974e(TAG, "gotoBottom retuen : already on the bottom!");
            return;
        }
        if (z10) {
            startScroll(0, getScrollY(), 0, scrollY);
            customLinearScrollView = this;
        } else {
            customLinearScrollView = this;
            customLinearScrollView.startScroll(0, getScrollY(), 0, scrollY, 0);
            if (z11 && !customLinearScrollView.mStatusChangeListeners.isEmpty()) {
                for (int i10 = 0; i10 < customLinearScrollView.mStatusChangeListeners.size(); i10++) {
                    OnStatusChangeListener onStatusChangeListener = customLinearScrollView.mStatusChangeListeners.get(i10);
                    onStatusChangeListener.onStatusChange(1);
                    onStatusChangeListener.onProgressChange(100);
                }
            }
        }
        customLinearScrollView.status = 1;
        customLinearScrollView.interruptCurTouchEvent = true;
        customLinearScrollView.statusChange = true;
        customLinearScrollView.isScrolling = true;
        customLinearScrollView.isBreakCallback = !z11;
        customLinearScrollView.hasMoveScroll = true;
        customLinearScrollView.mLastEventIsScroll = false;
        postInvalidate();
    }

    private boolean gotoTop(boolean z10, boolean z11) {
        CustomLinearScrollView customLinearScrollView;
        if (this.status == 0) {
            LogUtil.m37974e(TAG, "status == STATUS_TOP,return");
            return false;
        }
        if (this.mScroller == null) {
            LogUtil.m37974e(TAG, "mScroller == null,return");
            return false;
        }
        if (this.bottomHight == 0) {
            LogUtil.m37974e(TAG, "bottomHight == 0,return");
            return false;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e(TAG, "gotoTop showAnim:" + z10 + " needCallback" + z11 + " getScrollY：" + getScrollY() + " bottomHight：" + this.bottomHight);
        }
        if (z10) {
            startScroll(0, getScrollY(), 0, this.bottomHight);
            customLinearScrollView = this;
        } else {
            customLinearScrollView = this;
            customLinearScrollView.startScroll(0, getScrollY(), 0, this.bottomHight, 0);
        }
        customLinearScrollView.status = 0;
        customLinearScrollView.statusChange = true;
        customLinearScrollView.isScrolling = true;
        customLinearScrollView.isBreakCallback = !z11;
        customLinearScrollView.hasMoveScroll = true;
        customLinearScrollView.mLastEventIsScroll = false;
        postInvalidate();
        return true;
    }

    private void initScroller(Context context) {
        this.mScroller = new Scroller(context);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private void obtainVelocity(MotionEvent motionEvent) {
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
    }

    private void recycleVelocity() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void startScroll(int i10, int i11, int i12, int i13, int i14) {
        Scroller scroller = this.mScroller;
        if (scroller != null) {
            scroller.startScroll(i10, i11, i12, i13, i14);
        }
    }

    public void addOnStatusChangeListener(OnStatusChangeListener onStatusChangeListener) {
        if (this.mStatusChangeListeners.contains(onStatusChangeListener)) {
            return;
        }
        this.mStatusChangeListeners.add(onStatusChangeListener);
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(0, this.mScroller.getCurrY());
            invalidate();
            return;
        }
        LogUtil.m37974e(TAG, "computeScroll statusChange :" + this.statusChange);
        if (this.statusChange) {
            int scrollY = getScrollY();
            int i10 = (-this.bottomHight) / 2;
            List<OnStatusChangeListener> list = this.mStatusChangeListeners;
            if (scrollY < i10) {
                if (!list.isEmpty() && !this.isBreakCallback) {
                    for (int i11 = 0; i11 < this.mStatusChangeListeners.size(); i11++) {
                        OnStatusChangeListener onStatusChangeListener = this.mStatusChangeListeners.get(i11);
                        onStatusChangeListener.onStatusChange(1);
                        onStatusChangeListener.onProgressChange(100);
                    }
                }
                this.status = 1;
                LogUtil.m37974e(TAG, "STATUS_BOTTOM");
            } else {
                if (!list.isEmpty() && !this.isBreakCallback) {
                    for (int i12 = 0; i12 < this.mStatusChangeListeners.size(); i12++) {
                        OnStatusChangeListener onStatusChangeListener2 = this.mStatusChangeListeners.get(i12);
                        onStatusChangeListener2.onStatusChange(0);
                        onStatusChangeListener2.onProgressChange(0);
                    }
                }
                this.status = 0;
                LogUtil.m37974e(TAG, "STATUS_TOP");
            }
            this.statusChange = false;
        } else if (!this.mIsBeingDragged) {
            int scrollY2 = getScrollY();
            int i13 = (-this.bottomHight) / 2;
            List<OnStatusChangeListener> list2 = this.mStatusChangeListeners;
            if (scrollY2 < i13) {
                if (!list2.isEmpty() && !this.isBreakCallback) {
                    for (int i14 = 0; i14 < this.mStatusChangeListeners.size(); i14++) {
                        OnStatusChangeListener onStatusChangeListener3 = this.mStatusChangeListeners.get(i14);
                        if (this.status != 1) {
                            LogUtil.m37974e(TAG, "statusChange STATUS_BOTTOM");
                            onStatusChangeListener3.onStatusChange(1);
                        }
                        onStatusChangeListener3.onProgressChange(100);
                    }
                }
                this.status = 1;
                LogUtil.m37974e(TAG, "STATUS_BOTTOM");
            } else {
                if (!list2.isEmpty() && !this.isBreakCallback) {
                    for (int i15 = 0; i15 < this.mStatusChangeListeners.size(); i15++) {
                        OnStatusChangeListener onStatusChangeListener4 = this.mStatusChangeListeners.get(i15);
                        if (this.status != 0) {
                            LogUtil.m37974e(TAG, "statusChange STATUS_TOP");
                            onStatusChangeListener4.onStatusChange(0);
                        }
                        onStatusChangeListener4.onProgressChange(0);
                    }
                }
                this.status = 0;
                LogUtil.m37974e(TAG, "STATUS_TOP");
            }
        }
        this.isScrolling = false;
        if (this.hasMoveScroll) {
            if (this.status == 1) {
                scrollTo(0, -this.bottomHight);
            } else {
                scrollTo(0, 0);
            }
            this.hasMoveScroll = false;
        }
        this.isBreakCallback = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.interruptCurTouchEvent = false;
        }
        EventCatchListener eventCatchListener = this.mEventCatchListener;
        if (eventCatchListener != null) {
            eventCatchListener.onEventCatch(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getCurStatus() {
        return this.bottomHight == 0 ? this.mFirstInitStatus : this.status;
    }

    public void gotoBottomWithOutAnim() {
        gotoBottom(false, true);
    }

    public boolean gotoTopWithOutAnim() {
        if (EnumC4802b.FUNC_SETTING_BOTTOM_BAR.m21675b() && BNSettingManager.isBottomBarOpen()) {
            return gotoTop(false, true);
        }
        return false;
    }

    public boolean isScrolling() {
        return this.isScrolling;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        return this.mIsBeingDragged;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!EnumC4802b.FUNC_SETTING_BOTTOM_BAR.m21675b() || !BNSettingManager.isBottomBarOpen()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (!this.needScroll) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 2 && this.mIsBeingDragged) {
            return true;
        }
        int i10 = action & 255;
        if (i10 == 0) {
            this.mLastY = (int) motionEvent.getY();
            int scrollY = getScrollY();
            this.mScrollStart = scrollY;
            if (scrollY < (-this.bottomHight) / 2) {
                this.status = 1;
            } else {
                this.status = 0;
            }
        } else if (i10 == 2 && Math.abs(((int) motionEvent.getY()) - this.mLastY) > this.mTouchSlop) {
            this.mIsBeingDragged = true;
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.bottomHight == 0) {
            try {
                this.bottomHight = findViewById(C4662R.id.sub_scroll_layout).getHeight();
                View viewFindViewById = findViewById(C4662R.id.sub_fade_layer);
                if (viewFindViewById != null) {
                    this.button = viewFindViewById.getHeight();
                } else {
                    this.button = 0;
                }
                this.topHight = getHeight() - this.button;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            if (this.mFirstInitStatus == 1) {
                gotoBottom(false, true);
            }
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("CustomLinearScrollView: onLayout", " bottomHight:" + this.bottomHight + " button:" + this.button + "topHight: " + this.topHight);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:48:0x0107  */
    /* JADX WARN: Code duplicated, block: B:50:0x0110  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00d5, please report this as an issue */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        int i11;
        int i12;
        if (!EnumC4802b.FUNC_SETTING_BOTTOM_BAR.m21675b() || !BNSettingManager.isBottomBarOpen()) {
            return super.onTouchEvent(motionEvent);
        }
        if (!this.needScroll) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.isScrolling) {
            super.onTouchEvent(motionEvent);
            return true;
        }
        if (this.interruptCurTouchEvent) {
            return true;
        }
        motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        obtainVelocity(motionEvent);
        if (action == 0) {
            if (this.status == 1) {
                if (y10 < this.bottomHight + this.button) {
                    LogUtil.m37974e(TAG, "onTouchEvent ACTION_DOWN return status_bottom getY:" + y10);
                    return false;
                }
            } else if (y10 < this.button) {
                LogUtil.m37974e(TAG, "onTouchEvent ACTION_DOWN return status_top getY:" + y10);
                return false;
            }
            LogUtil.m37974e(TAG, "onTouchEvent ACTION_DOWN status " + this.status + "  " + this.mScrollStart + "  ");
            this.mIsBeingDragged = true;
            this.mLastY = y10;
        } else if (action == 1) {
            if (this.mIsBeingDragged) {
                this.mIsBeingDragged = false;
                int scrollY = getScrollY();
                this.mScrollEnd = scrollY;
                i10 = scrollY - this.mScrollStart;
                LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP " + this.mScrollEnd + "  " + this.mScrollStart + "  " + i10);
                i11 = this.status;
                i12 = this.mScrollEnd;
                if (i11 == 0) {
                    if ((-(i12 - this.mScrollStart)) > this.bottomHight / 3) {
                        startScroll(0, getScrollY(), 0, -(this.bottomHight + i10));
                        LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 1");
                        this.status = 1;
                        this.statusChange = true;
                        this.hasMoveScroll = true;
                    } else {
                        startScroll(0, getScrollY(), 0, -i10);
                        this.hasMoveScroll = true;
                        LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 2");
                    }
                } else if (i12 - this.mScrollStart > (this.topHight - this.bottomHight) / 3) {
                    this.status = 0;
                    this.statusChange = true;
                    this.hasMoveScroll = true;
                    startScroll(0, getScrollY(), 0, this.bottomHight - i10);
                    LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 3");
                } else {
                    startScroll(0, getScrollY(), 0, -i10);
                    this.hasMoveScroll = true;
                    LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 4");
                }
                this.isScrolling = true;
                this.mLastEventIsScroll = true;
                postInvalidate();
                recycleVelocity();
            }
        } else if (action == 2) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            int i13 = this.mLastY - y10;
            int scrollY2 = getScrollY();
            int i14 = (int) ((scrollY2 / this.bottomHight) * 100.0f);
            if (!this.mStatusChangeListeners.isEmpty()) {
                for (int i15 = 0; i15 < this.mStatusChangeListeners.size(); i15++) {
                    this.mStatusChangeListeners.get(i15).onProgressChange(Math.abs(i14));
                }
            }
            if (i13 > 0 && i13 + scrollY2 > 0) {
                LogUtil.m37974e(TAG, "onTouchEvent ACTION_MOVE break move1 dy:" + i13 + " scrollY:" + scrollY2);
            } else if ((-(scrollY2 + i13)) > this.bottomHight) {
                LogUtil.m37974e(TAG, "onTouchEvent ACTION_MOVE break move2 " + i13 + "  " + scrollY2);
            } else {
                scrollBy(0, i13);
                this.mLastY = y10;
            }
        } else if (action == 3) {
            if (this.mIsBeingDragged) {
                this.mIsBeingDragged = false;
                int scrollY3 = getScrollY();
                this.mScrollEnd = scrollY3;
                i10 = scrollY3 - this.mScrollStart;
                LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP " + this.mScrollEnd + "  " + this.mScrollStart + "  " + i10);
                i11 = this.status;
                i12 = this.mScrollEnd;
                if (i11 == 0) {
                    if ((-(i12 - this.mScrollStart)) > this.bottomHight / 3) {
                        startScroll(0, getScrollY(), 0, -(this.bottomHight + i10));
                        LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 1");
                        this.status = 1;
                        this.statusChange = true;
                        this.hasMoveScroll = true;
                    } else {
                        startScroll(0, getScrollY(), 0, -i10);
                        this.hasMoveScroll = true;
                        LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 2");
                    }
                } else if (i12 - this.mScrollStart > (this.topHight - this.bottomHight) / 3) {
                    this.status = 0;
                    this.statusChange = true;
                    this.hasMoveScroll = true;
                    startScroll(0, getScrollY(), 0, this.bottomHight - i10);
                    LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 3");
                } else {
                    startScroll(0, getScrollY(), 0, -i10);
                    this.hasMoveScroll = true;
                    LogUtil.m37974e(TAG, "onTouchEvent ACTION_UP 4");
                }
                this.isScrolling = true;
                this.mLastEventIsScroll = true;
                postInvalidate();
                recycleVelocity();
            }
        }
        return true;
    }

    public void removeOnStatusChangeListener(OnStatusChangeListener onStatusChangeListener) {
        if (this.mStatusChangeListeners.contains(onStatusChangeListener)) {
            this.mStatusChangeListeners.remove(onStatusChangeListener);
        }
    }

    public void setInitScrollStatus(int i10) {
        this.mFirstInitStatus = i10;
    }

    public void setOnEventCatchListener(EventCatchListener eventCatchListener) {
        this.mEventCatchListener = eventCatchListener;
    }

    public void setScrollSupport(boolean z10) {
        LogUtil.m37974e(TAG, "setScrollSupport needScroll:" + z10);
        this.needScroll = z10;
    }

    private void startScroll(int i10, int i11, int i12, int i13) {
        Scroller scroller = this.mScroller;
        if (scroller != null) {
            scroller.startScroll(i10, i11, i12, i13);
        }
    }

    public CustomLinearScrollView(Context context) {
        this(context, null);
        initScroller(context);
    }

    @TargetApi(11)
    public CustomLinearScrollView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mStatusChangeListeners = new ArrayList();
        this.bottomHight = 0;
        this.status = 0;
        this.statusChange = false;
        this.needScroll = true;
        this.hasMoveScroll = false;
        this.mLastEventIsScroll = false;
        this.mFirstInitStatus = 1;
        this.isBreakCallback = false;
        this.mIsBeingDragged = false;
        this.mEventCatchListener = null;
        initScroller(context);
    }

    public boolean gotoTop() {
        if (EnumC4802b.FUNC_SETTING_BOTTOM_BAR.m21675b() && BNSettingManager.isBottomBarOpen()) {
            return gotoTop(true, true);
        }
        return false;
    }

    public void gotoBottom() {
        if (EnumC4802b.FUNC_SETTING_BOTTOM_BAR.m21675b() && BNSettingManager.isBottomBarOpen()) {
            gotoBottom(true, true);
        }
    }
}
