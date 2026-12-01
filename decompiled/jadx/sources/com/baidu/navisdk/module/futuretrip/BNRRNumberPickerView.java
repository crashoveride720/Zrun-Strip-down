package com.baidu.navisdk.module.futuretrip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.widget.C0871h;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.p159ui.widget.expandlayout.BNExpandConstraintLayout;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.C3582i;
import com.google.gson.stream.C10685a;
import com.zijun.voicelib.llm.LlmConfig;
import org.bouncycastle.crypto.generators.C17173b;
import p490n6.C16412h0;
import retrofit2.C18130t;

/* JADX INFO: loaded from: classes2.dex */
public class BNRRNumberPickerView extends View {
    private static final boolean DEFAULT_CURRENT_ITEM_INDEX_EFFECT = false;
    private static final int DEFAULT_DIVIDER_COLOR = -695533;
    private static final int DEFAULT_DIVIDER_HEIGHT = 2;
    private static final int DEFAULT_DIVIDER_MARGIN_HORIZONTAL = 0;
    private static final int DEFAULT_INTERVAL_REVISE_DURATION = 300;
    private static final int DEFAULT_ITEM_PADDING_DP_H = 5;
    private static final int DEFAULT_ITEM_PADDING_DP_V = 2;
    private static final int DEFAULT_MARGIN_END_OF_HINT_DP = 8;
    private static final int DEFAULT_MARGIN_START_OF_HINT_DP = 8;
    private static final int DEFAULT_MAX_SCROLL_BY_INDEX_DURATION = 600;
    private static final int DEFAULT_MIN_SCROLL_BY_INDEX_DURATION = 300;
    private static final boolean DEFAULT_RESPOND_CHANGE_IN_MAIN_THREAD = true;
    private static final boolean DEFAULT_RESPOND_CHANGE_ON_DETACH = false;
    private static final int DEFAULT_SHOW_COUNT = 3;
    private static final boolean DEFAULT_SHOW_DIVIDER = true;
    private static final int DEFAULT_TEXT_COLOR_NORMAL = -13421773;
    private static final int DEFAULT_TEXT_COLOR_SELECTED = -695533;
    private static final int DEFAULT_TEXT_SIZE_HINT_SP = 14;
    private static final int DEFAULT_TEXT_SIZE_NORMAL_SP = 14;
    private static final int DEFAULT_TEXT_SIZE_SELECTED_SP = 16;
    private static final boolean DEFAULT_WRAP_SELECTOR_WHEEL = true;
    private static final int HANDLER_INTERVAL_REFRESH = 32;
    private static final int HANDLER_WHAT_LISTENER_VALUE_CHANGED = 2;
    private static final int HANDLER_WHAT_REFRESH = 1;
    private static final int HANDLER_WHAT_REQUEST_LAYOUT = 3;
    private static final int LEFT_TO_RIGHT_SIDE = 0;
    private static final int MIDDLE_TO_BOTH_SIDE = 1;
    private static final int RIGHT_TO_LEFT_SIDE = 2;
    private static final String TAG = "NumberPickerView";
    private static final String TEXT_ELLIPSIZE_END = "end";
    private static final String TEXT_ELLIPSIZE_MIDDLE = "middle";
    private static final String TEXT_ELLIPSIZE_START = "start";
    private float curYPos;
    private float currY;
    private float dividerY0;
    private float dividerY1;
    private float downY;
    private float downYGlobal;
    private float downYPos;
    private String mAlterHint;
    private CharSequence[] mAlterTextArrayWithMeasureHint;
    private CharSequence[] mAlterTextArrayWithoutMeasureHint;
    private int mCurrDrawFirstItemIndex;
    private int mCurrDrawFirstItemY;
    private int mCurrDrawGlobalY;
    private boolean mCurrentItemIndexEffect;
    private String[] mDisplayedValues;
    private int mDividerColor;
    private int mDividerHeight;
    private boolean mDividerIgnorePadding;
    private int mDividerIndex0;
    private int mDividerIndex1;
    private int mDividerMarginL;
    private int mDividerMarginR;
    private String mEmptyItemHint;
    private boolean mFlagMayPress;
    private boolean mForbiddenScroll;
    private float mFriction;
    private final int mGap;
    private Handler mHandlerInMainThread;
    private Handler mHandlerInNewThread;
    private HandlerThread mHandlerThread;
    private boolean mHasInit;
    private String mHintText;
    private int mIgnoreStartIndex;
    private int mInScrollingPickedNewValue;
    private int mInScrollingPickedOldValue;
    private int mItemHeight;
    private int mItemPaddingHorizontal;
    private int mItemPaddingVertical;
    private int mMarginEndOfHint;
    private int mMarginStartOfHint;
    private int mMaxHeightOfDisplayedValues;
    private int mMaxShowIndex;
    private int mMaxValue;
    private int mMaxWidthOfAlterArrayWithMeasureHint;
    private int mMaxWidthOfAlterArrayWithoutMeasureHint;
    private int mMaxWidthOfDisplayedValues;
    private int mMinShowIndex;
    private int mMinValue;
    private int mMiniVelocityFling;
    private int mNotWrapLimitYBottom;
    private int mNotWrapLimitYTop;
    private OnScrollListener mOnScrollListener;
    private OnValueChangeListener mOnValueChangeListener;
    private OnValueChangeListenerInScrolling mOnValueChangeListenerInScrolling;
    private OnValueChangeListenerRelativeToRaw mOnValueChangeListenerRaw;
    private final Paint mPaintDivider;
    private final Paint mPaintHint;
    private final TextPaint mPaintText;
    private boolean mPendingWrapToLinear;
    private int mPrevPickedIndex;
    private boolean mRespondChangeInMainThread;
    private boolean mRespondChangeOnDetach;
    private int mScaledTouchSlop;
    private int mScrollState;
    private C0871h mScroller;
    private int mSelectScaleDirection;
    private int mShowCount;
    private boolean mShowDivider;
    private int mSpecModeH;
    private int mSpecModeW;
    private float mTextCenterX;
    private int mTextColorHint;
    private int mTextColorNormal;
    private int mTextColorSelected;
    private String mTextEllipsize;
    private int mTextSizeHint;
    private float mTextSizeHintCenterYOffset;
    private int mTextSizeNormal;
    private float mTextSizeNormalCenterYOffset;
    private int mTextSizeSelected;
    private float mTextSizeSelectedCenterYOffset;
    private VelocityTracker mVelocityTracker;
    private float mViewCenterX;
    private int mViewHeight;
    private int mViewWidth;
    private int mWidthOfAlterHint;
    private int mWidthOfHintText;
    private boolean mWrapSelectorWheel;
    private boolean mWrapSelectorWheelCheck;

    public interface OnScrollListener {
        public static final int SCROLL_STATE_FLING = 2;
        public static final int SCROLL_STATE_IDLE = 0;
        public static final int SCROLL_STATE_TOUCH_SCROLL = 1;

        void onScrollStateChange(BNRRNumberPickerView bNRRNumberPickerView, int i10);
    }

    public interface OnValueChangeListener {
        void onValueChange(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11);
    }

    public interface OnValueChangeListenerInScrolling {
        void onValueChangeInScrolling(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11);
    }

    public interface OnValueChangeListenerRelativeToRaw {
        void onValueChangeRelativeToRaw(BNRRNumberPickerView bNRRNumberPickerView, int i10, int i11, String[] strArr);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView$a */
    public class HandlerC5096a extends Handler {
        public HandlerC5096a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int willPickIndexByGlobalY;
            int i10;
            if (LogUtil.LOGGABLE) {
                BNRRNumberPickerView.this.log("mHandlerInNewThread::handleMessage --> isScrollFinish = " + BNRRNumberPickerView.this.mScroller.m4418g() + ", msg = " + message);
            }
            int i11 = message.what;
            if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                BNRRNumberPickerView.this.respondPickedValueChanged(message.arg1, message.arg2, message.obj);
                return;
            }
            boolean zM4418g = BNRRNumberPickerView.this.mScroller.m4418g();
            BNRRNumberPickerView bNRRNumberPickerView = BNRRNumberPickerView.this;
            int i12 = 0;
            if (!zM4418g) {
                if (bNRRNumberPickerView.mScrollState == 0) {
                    BNRRNumberPickerView.this.onScrollStateChange(1);
                }
                BNRRNumberPickerView.this.mHandlerInNewThread.sendMessageDelayed(BNRRNumberPickerView.this.getMsg(1, 0, 0, message.obj), 32L);
                return;
            }
            int i13 = bNRRNumberPickerView.mCurrDrawFirstItemY;
            BNRRNumberPickerView bNRRNumberPickerView2 = BNRRNumberPickerView.this;
            if (i13 != 0) {
                if (bNRRNumberPickerView2.mScrollState == 0) {
                    BNRRNumberPickerView.this.onScrollStateChange(1);
                }
                int i14 = BNRRNumberPickerView.this.mCurrDrawFirstItemY;
                int i15 = (-BNRRNumberPickerView.this.mItemHeight) / 2;
                BNRRNumberPickerView bNRRNumberPickerView3 = BNRRNumberPickerView.this;
                if (i14 < i15) {
                    i10 = (int) (((bNRRNumberPickerView3.mItemHeight + BNRRNumberPickerView.this.mCurrDrawFirstItemY) * 300.0f) / BNRRNumberPickerView.this.mItemHeight);
                    BNRRNumberPickerView.this.mScroller.m4419h(0, BNRRNumberPickerView.this.mCurrDrawGlobalY, 0, BNRRNumberPickerView.this.mItemHeight + BNRRNumberPickerView.this.mCurrDrawFirstItemY, i10 * 3);
                    BNRRNumberPickerView bNRRNumberPickerView4 = BNRRNumberPickerView.this;
                    willPickIndexByGlobalY = bNRRNumberPickerView4.getWillPickIndexByGlobalY(bNRRNumberPickerView4.mCurrDrawGlobalY + BNRRNumberPickerView.this.mItemHeight + BNRRNumberPickerView.this.mCurrDrawFirstItemY);
                } else {
                    i10 = (int) (((-bNRRNumberPickerView3.mCurrDrawFirstItemY) * 300.0f) / BNRRNumberPickerView.this.mItemHeight);
                    BNRRNumberPickerView.this.mScroller.m4419h(0, BNRRNumberPickerView.this.mCurrDrawGlobalY, 0, BNRRNumberPickerView.this.mCurrDrawFirstItemY, i10 * 3);
                    BNRRNumberPickerView bNRRNumberPickerView5 = BNRRNumberPickerView.this;
                    willPickIndexByGlobalY = bNRRNumberPickerView5.getWillPickIndexByGlobalY(bNRRNumberPickerView5.mCurrDrawGlobalY + BNRRNumberPickerView.this.mCurrDrawFirstItemY);
                }
                i12 = i10;
                BNRRNumberPickerView.this.postInvalidate();
            } else {
                bNRRNumberPickerView2.onScrollStateChange(0);
                BNRRNumberPickerView bNRRNumberPickerView6 = BNRRNumberPickerView.this;
                willPickIndexByGlobalY = bNRRNumberPickerView6.getWillPickIndexByGlobalY(bNRRNumberPickerView6.mCurrDrawGlobalY);
            }
            BNRRNumberPickerView bNRRNumberPickerView7 = BNRRNumberPickerView.this;
            Message msg = bNRRNumberPickerView7.getMsg(2, bNRRNumberPickerView7.mPrevPickedIndex, willPickIndexByGlobalY, message.obj);
            if (LogUtil.LOGGABLE) {
                BNRRNumberPickerView.this.log("HANDLER_WHAT_LISTENER_VALUE_CHANGED mPrevPickedIndex:" + BNRRNumberPickerView.this.mPrevPickedIndex);
                BNRRNumberPickerView.this.log("HANDLER_WHAT_LISTENER_VALUE_CHANGED willPickIndex:" + willPickIndexByGlobalY);
            }
            boolean z10 = BNRRNumberPickerView.this.mRespondChangeInMainThread;
            BNRRNumberPickerView bNRRNumberPickerView8 = BNRRNumberPickerView.this;
            if (z10) {
                bNRRNumberPickerView8.mHandlerInMainThread.sendMessageDelayed(msg, ((long) i12) * 2);
            } else {
                bNRRNumberPickerView8.mHandlerInNewThread.sendMessageDelayed(msg, ((long) i12) * 2);
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.futuretrip.BNRRNumberPickerView$b */
    public class HandlerC5097b extends Handler {
        public HandlerC5097b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (LogUtil.LOGGABLE) {
                BNRRNumberPickerView.this.log("mHandlerInMainThread::handleMessage --> msg = " + message);
            }
            int i10 = message.what;
            if (i10 == 2) {
                BNRRNumberPickerView.this.respondPickedValueChanged(message.arg1, message.arg2, message.obj);
            } else {
                if (i10 != 3) {
                    return;
                }
                BNRRNumberPickerView.this.requestLayout();
            }
        }
    }

    public BNRRNumberPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTextColorNormal = DEFAULT_TEXT_COLOR_NORMAL;
        this.mTextColorSelected = -695533;
        this.mTextColorHint = -695533;
        this.mTextSizeNormal = 0;
        this.mTextSizeSelected = 0;
        this.mTextSizeHint = 0;
        this.mWidthOfHintText = 0;
        this.mWidthOfAlterHint = 0;
        this.mMarginStartOfHint = 0;
        this.mMarginEndOfHint = 0;
        this.mItemPaddingVertical = 0;
        this.mItemPaddingHorizontal = 0;
        this.mDividerColor = -695533;
        this.mDividerHeight = 2;
        this.mDividerMarginL = 0;
        this.mDividerMarginR = 0;
        this.mShowCount = 3;
        this.mDividerIndex0 = 0;
        this.mDividerIndex1 = 0;
        this.mMinShowIndex = -1;
        this.mMaxShowIndex = -1;
        this.mMinValue = 0;
        this.mMaxValue = 0;
        this.mMaxWidthOfDisplayedValues = 0;
        this.mMaxHeightOfDisplayedValues = 0;
        this.mMaxWidthOfAlterArrayWithMeasureHint = 0;
        this.mMaxWidthOfAlterArrayWithoutMeasureHint = 0;
        this.mPrevPickedIndex = 0;
        this.mMiniVelocityFling = BNExpandConstraintLayout.MIN_DISTANCE;
        this.mScaledTouchSlop = 8;
        this.mSelectScaleDirection = 1;
        this.mDividerIgnorePadding = false;
        this.mFriction = 1.0f;
        this.mTextSizeNormalCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mTextSizeSelectedCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mTextSizeHintCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mShowDivider = true;
        this.mWrapSelectorWheel = true;
        this.mCurrentItemIndexEffect = false;
        this.mHasInit = false;
        this.mWrapSelectorWheelCheck = true;
        this.mPendingWrapToLinear = false;
        this.mRespondChangeOnDetach = false;
        this.mRespondChangeInMainThread = true;
        this.mPaintDivider = new Paint();
        this.mPaintText = new TextPaint();
        this.mPaintHint = new Paint();
        this.mScrollState = 0;
        this.mGap = 0;
        this.downYGlobal = LlmConfig.TEMPERATURE_MIN;
        this.downY = LlmConfig.TEMPERATURE_MIN;
        this.currY = LlmConfig.TEMPERATURE_MIN;
        this.mFlagMayPress = false;
        this.mCurrDrawFirstItemIndex = 0;
        this.mCurrDrawFirstItemY = 0;
        this.mCurrDrawGlobalY = 0;
        this.mSpecModeW = 0;
        this.mSpecModeH = 0;
        initAttr(context, attributeSet);
        init(context);
    }

    private void calculateFirstItemParameterByGlobalY() {
        int iFloor = (int) Math.floor(this.mCurrDrawGlobalY / this.mItemHeight);
        this.mCurrDrawFirstItemIndex = iFloor;
        int i10 = this.mCurrDrawGlobalY;
        int i11 = this.mItemHeight;
        int i12 = -(i10 - (iFloor * i11));
        this.mCurrDrawFirstItemY = i12;
        if (this.mOnValueChangeListenerInScrolling != null) {
            int i13 = -i12;
            int i14 = i11 / 2;
            int i15 = this.mShowCount;
            if (i13 > i14) {
                this.mInScrollingPickedNewValue = iFloor + 1 + (i15 / 2);
            } else {
                this.mInScrollingPickedNewValue = iFloor + (i15 / 2);
            }
            int oneRecycleSize = this.mInScrollingPickedNewValue % getOneRecycleSize();
            this.mInScrollingPickedNewValue = oneRecycleSize;
            if (oneRecycleSize < 0) {
                this.mInScrollingPickedNewValue = oneRecycleSize + getOneRecycleSize();
            }
            int i16 = this.mInScrollingPickedOldValue;
            int i17 = this.mInScrollingPickedNewValue;
            if (i16 != i17) {
                respondPickedValueChangedInScrolling(i17, i16);
            }
            this.mInScrollingPickedOldValue = this.mInScrollingPickedNewValue;
        }
    }

    private void click(MotionEvent motionEvent) {
        float y10 = motionEvent.getY();
        for (int i10 = 0; i10 < this.mShowCount; i10++) {
            int i11 = this.mItemHeight;
            if (i11 * i10 <= y10 && y10 < i11 * (i10 + 1)) {
                clickItem(i10);
                return;
            }
        }
    }

    private void clickItem(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.mShowCount)) {
            return;
        }
        scrollByIndexSmoothly(i10 - (i11 / 2));
    }

    private String[] convertCharSequenceArrayToStringArray(CharSequence[] charSequenceArr) {
        if (charSequenceArr == null) {
            return null;
        }
        String[] strArr = new String[charSequenceArr.length];
        for (int i10 = 0; i10 < charSequenceArr.length; i10++) {
            strArr[i10] = charSequenceArr[i10].toString();
        }
        return strArr;
    }

    private void correctPositionByDefaultValue(int i10, boolean z10) {
        int i11 = i10 - ((this.mShowCount - 1) / 2);
        this.mCurrDrawFirstItemIndex = i11;
        int indexByRawIndex = getIndexByRawIndex(i11, getOneRecycleSize(), z10);
        this.mCurrDrawFirstItemIndex = indexByRawIndex;
        int i12 = this.mItemHeight;
        if (i12 == 0) {
            this.mCurrentItemIndexEffect = true;
            return;
        }
        this.mCurrDrawGlobalY = i12 * indexByRawIndex;
        int i13 = indexByRawIndex + (this.mShowCount / 2);
        this.mInScrollingPickedOldValue = i13;
        int oneRecycleSize = i13 % getOneRecycleSize();
        this.mInScrollingPickedOldValue = oneRecycleSize;
        if (oneRecycleSize < 0) {
            this.mInScrollingPickedOldValue = oneRecycleSize + getOneRecycleSize();
        }
        this.mInScrollingPickedNewValue = this.mInScrollingPickedOldValue;
        calculateFirstItemParameterByGlobalY();
    }

    private int dp2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void drawContent(Canvas canvas) {
        float evaluateSize;
        float f10;
        int evaluateColor;
        float evaluateSize2;
        float f11 = LlmConfig.TEMPERATURE_MIN;
        int i10 = 0;
        while (true) {
            if (i10 >= this.mShowCount + 1) {
                return;
            }
            float f12 = this.mCurrDrawFirstItemY + (this.mItemHeight * i10);
            int indexByRawIndex = getIndexByRawIndex(this.mCurrDrawFirstItemIndex + i10, getOneRecycleSize(), this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
            int i11 = this.mShowCount / 2;
            if (i10 == i11) {
                int i12 = this.mItemHeight;
                f10 = (this.mCurrDrawFirstItemY + i12) / i12;
                evaluateColor = getEvaluateColor(f10, this.mTextColorNormal, this.mTextColorSelected);
                evaluateSize2 = getEvaluateSize(f10, this.mTextSizeNormal, this.mTextSizeSelected);
                evaluateSize = getEvaluateSize(f10, this.mTextSizeNormalCenterYOffset, this.mTextSizeSelectedCenterYOffset);
            } else {
                int i13 = i11 + 1;
                int i14 = this.mTextColorNormal;
                if (i10 == i13) {
                    float f13 = 1.0f - f11;
                    int evaluateColor2 = getEvaluateColor(f13, i14, this.mTextColorSelected);
                    float evaluateSize3 = getEvaluateSize(f13, this.mTextSizeNormal, this.mTextSizeSelected);
                    float evaluateSize4 = getEvaluateSize(f13, this.mTextSizeNormalCenterYOffset, this.mTextSizeSelectedCenterYOffset);
                    f10 = f11;
                    evaluateColor = evaluateColor2;
                    evaluateSize2 = evaluateSize3;
                    evaluateSize = evaluateSize4;
                } else {
                    float f14 = this.mTextSizeNormal;
                    evaluateSize = this.mTextSizeNormalCenterYOffset;
                    f10 = f11;
                    evaluateColor = i14;
                    evaluateSize2 = f14;
                }
            }
            this.mPaintText.setColor(evaluateColor);
            this.mPaintText.setTextSize(evaluateSize2);
            if (indexByRawIndex < 0 || indexByRawIndex >= getOneRecycleSize()) {
                if (!TextUtils.isEmpty(this.mEmptyItemHint)) {
                    setPaintAlign();
                    setTextCenterX(this.mEmptyItemHint);
                    canvas.drawText(this.mEmptyItemHint, this.mTextCenterX, f12 + (this.mItemHeight / 2) + evaluateSize, this.mPaintText);
                }
            } else if (indexByRawIndex >= this.mIgnoreStartIndex) {
                CharSequence charSequenceEllipsize = this.mDisplayedValues[indexByRawIndex + this.mMinShowIndex];
                if (this.mTextEllipsize != null) {
                    charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.mPaintText, getWidth() - (this.mItemPaddingHorizontal * 2), getEllipsizeType());
                }
                setPaintAlign();
                setTextCenterX(charSequenceEllipsize.toString());
                canvas.drawText(charSequenceEllipsize.toString(), this.mTextCenterX, f12 + (this.mItemHeight / 2) + evaluateSize, this.mPaintText);
            }
            i10++;
            f11 = f10;
        }
    }

    private void drawHint(Canvas canvas) {
        if (TextUtils.isEmpty(this.mHintText)) {
            return;
        }
        canvas.drawText(this.mHintText, this.mViewCenterX + ((this.mMaxWidthOfDisplayedValues + this.mWidthOfHintText) / 2) + this.mMarginStartOfHint, ((this.dividerY0 + this.dividerY1) / 2.0f) + this.mTextSizeHintCenterYOffset, this.mPaintHint);
    }

    private void drawLine(Canvas canvas) {
        if (this.mShowDivider) {
            if (!this.mDividerIgnorePadding) {
                canvas.drawLine(getPaddingLeft() + this.mDividerMarginL, this.dividerY0, (this.mViewWidth - getPaddingRight()) - this.mDividerMarginR, this.dividerY0, this.mPaintDivider);
                canvas.drawLine(getPaddingLeft() + this.mDividerMarginL, this.dividerY1, (this.mViewWidth - getPaddingRight()) - this.mDividerMarginR, this.dividerY1, this.mPaintDivider);
                return;
            }
            float f10 = this.mDividerMarginL;
            float f11 = this.dividerY0;
            canvas.drawLine(f10, f11, this.mViewWidth - this.mDividerMarginR, f11, this.mPaintDivider);
            float f12 = this.mDividerMarginL;
            float f13 = this.dividerY1;
            canvas.drawLine(f12, f13, this.mViewWidth - this.mDividerMarginR, f13, this.mPaintDivider);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    private TextUtils.TruncateAt getEllipsizeType() {
        byte b10;
        String str = this.mTextEllipsize;
        int iHashCode = str.hashCode();
        if (iHashCode != -1074341483) {
            if (iHashCode != 100571) {
                if (iHashCode == 109757538 && str.equals("start")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (str.equals("end")) {
                b10 = 2;
            } else {
                b10 = -1;
            }
        } else if (str.equals(TEXT_ELLIPSIZE_MIDDLE)) {
            b10 = 1;
        } else {
            b10 = -1;
        }
        if (b10 == 0) {
            return TextUtils.TruncateAt.START;
        }
        if (b10 == 1) {
            return TextUtils.TruncateAt.MIDDLE;
        }
        if (b10 == 2) {
            return TextUtils.TruncateAt.END;
        }
        C16412h0.m82600a("Illegal text ellipsize type.");
        return null;
    }

    private int getEvaluateColor(float f10, int i10, int i11) {
        int i12 = (i10 & (-16777216)) >>> 24;
        int i13 = (i10 & 16711680) >>> 16;
        int i14 = (i10 & 65280) >>> 8;
        int i15 = i10 & 255;
        return ((int) (i15 + (((i11 & 255) - i15) * f10))) | (((int) (i12 + (((((-16777216) & i11) >>> 24) - i12) * f10))) << 24) | (((int) (i13 + ((((16711680 & i11) >>> 16) - i13) * f10))) << 16) | (((int) (i14 + ((((65280 & i11) >>> 8) - i14) * f10))) << 8);
    }

    private float getEvaluateSize(float f10, float f11, float f12) {
        return f11 + ((f12 - f11) * f10);
    }

    private int getIndexByRawIndex(int i10, int i11, boolean z10) {
        if (i11 <= 0) {
            return 0;
        }
        if (!z10) {
            return i10;
        }
        int i12 = i10 % i11;
        return i12 < 0 ? i12 + i11 : i12;
    }

    private int getMaxWidthOfTextArray(CharSequence[] charSequenceArr, Paint paint) {
        if (charSequenceArr == null) {
            return 0;
        }
        int iMax = 0;
        for (CharSequence charSequence : charSequenceArr) {
            if (charSequence != null) {
                iMax = Math.max(getTextWidth(charSequence, paint), iMax);
            }
        }
        return iMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Message getMsg(int i10, int i11, int i12, Object obj) {
        Message messageObtain = Message.obtain();
        messageObtain.what = i10;
        messageObtain.arg1 = i11;
        messageObtain.arg2 = i12;
        messageObtain.obj = obj;
        return messageObtain;
    }

    private float getTextCenterYOffset(Paint.FontMetrics fontMetrics) {
        return fontMetrics == null ? LlmConfig.TEMPERATURE_MIN : Math.abs(fontMetrics.top + fontMetrics.bottom) / 2.0f;
    }

    private int getTextWidth(CharSequence charSequence, Paint paint) {
        if (TextUtils.isEmpty(charSequence)) {
            return 0;
        }
        return (int) (paint.measureText(charSequence.toString()) + 0.5f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getWillPickIndexByGlobalY(int i10) {
        int i11 = this.mItemHeight;
        boolean z10 = false;
        if (i11 == 0) {
            return 0;
        }
        int i12 = (i10 / i11) + (this.mShowCount / 2);
        int oneRecycleSize = getOneRecycleSize();
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            z10 = true;
        }
        int indexByRawIndex = getIndexByRawIndex(i12, oneRecycleSize, z10);
        if (indexByRawIndex >= 0 && indexByRawIndex < getOneRecycleSize()) {
            return indexByRawIndex + this.mMinShowIndex;
        }
        if (LogUtil.LOGGABLE) {
            log("getWillPickIndexByGlobalY illegal index : " + indexByRawIndex + " getOneRecycleSize() : " + getOneRecycleSize() + " gmWrapSelectorWheelCheck : " + this.mWrapSelectorWheelCheck + " mMinShowIndex : " + this.mMinShowIndex + " mWrapSelectorWheel : " + this.mWrapSelectorWheel);
        }
        return this.mMinShowIndex;
    }

    private void inflateDisplayedValuesIfNull() {
        if (this.mDisplayedValues == null) {
            this.mDisplayedValues = new String[]{"0"};
        }
    }

    private void init(Context context) {
        this.mScroller = C0871h.m4412c(context);
        this.mMiniVelocityFling = ViewConfiguration.get(getContext()).getScaledMinimumFlingVelocity();
        this.mScaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (this.mTextSizeNormal == 0) {
            this.mTextSizeNormal = sp2px(context, 14.0f);
        }
        if (this.mTextSizeSelected == 0) {
            this.mTextSizeSelected = sp2px(context, 16.0f);
        }
        if (this.mTextSizeHint == 0) {
            this.mTextSizeHint = sp2px(context, 14.0f);
        }
        if (this.mMarginStartOfHint == 0) {
            this.mMarginStartOfHint = dp2px(context, 8.0f);
        }
        if (this.mMarginEndOfHint == 0) {
            this.mMarginEndOfHint = dp2px(context, 8.0f);
        }
        this.mPaintDivider.setColor(this.mDividerColor);
        this.mPaintDivider.setAntiAlias(true);
        this.mPaintDivider.setStyle(Paint.Style.STROKE);
        this.mPaintDivider.setStrokeWidth(this.mDividerHeight);
        this.mPaintText.setColor(this.mTextColorNormal);
        this.mPaintText.setAntiAlias(true);
        TextPaint textPaint = this.mPaintText;
        Paint.Align align = Paint.Align.CENTER;
        textPaint.setTextAlign(align);
        this.mPaintHint.setColor(this.mTextColorHint);
        this.mPaintHint.setAntiAlias(true);
        this.mPaintHint.setTextAlign(align);
        this.mPaintHint.setTextSize(this.mTextSizeHint);
        int i10 = this.mShowCount;
        if (i10 % 2 == 0) {
            this.mShowCount = i10 + 1;
        }
        if (this.mMinShowIndex == -1 || this.mMaxShowIndex == -1) {
            updateValueForInit();
        }
        initHandler();
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4662R.styleable.NumberPickerView);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i10);
            if (index == C4662R.styleable.NumberPickerView_npv_ShowCount) {
                this.mShowCount = typedArrayObtainStyledAttributes.getInt(index, 3);
            } else if (index == C4662R.styleable.NumberPickerView_npv_DividerColor) {
                this.mDividerColor = typedArrayObtainStyledAttributes.getColor(index, -695533);
            } else if (index == C4662R.styleable.NumberPickerView_npv_DividerHeight) {
                this.mDividerHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 2);
            } else if (index == C4662R.styleable.NumberPickerView_npv_DividerMarginLeft) {
                this.mDividerMarginL = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == C4662R.styleable.NumberPickerView_npv_DividerMarginRight) {
                this.mDividerMarginR = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0);
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextArray) {
                this.mDisplayedValues = convertCharSequenceArrayToStringArray(typedArrayObtainStyledAttributes.getTextArray(index));
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextColorNormal) {
                this.mTextColorNormal = typedArrayObtainStyledAttributes.getColor(index, DEFAULT_TEXT_COLOR_NORMAL);
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextColorSelected) {
                this.mTextColorSelected = typedArrayObtainStyledAttributes.getColor(index, -695533);
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextColorHint) {
                this.mTextColorHint = typedArrayObtainStyledAttributes.getColor(index, -695533);
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextSizeNormal) {
                this.mTextSizeNormal = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sp2px(context, 14.0f));
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextSizeSelected) {
                this.mTextSizeSelected = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sp2px(context, 16.0f));
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextSizeHint) {
                this.mTextSizeHint = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, sp2px(context, 14.0f));
            } else if (index == C4662R.styleable.NumberPickerView_npv_MinValue) {
                this.mMinShowIndex = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == C4662R.styleable.NumberPickerView_npv_MaxValue) {
                this.mMaxShowIndex = typedArrayObtainStyledAttributes.getInteger(index, 0);
            } else if (index == C4662R.styleable.NumberPickerView_npv_WrapSelectorWheel) {
                this.mWrapSelectorWheel = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == C4662R.styleable.NumberPickerView_npv_ShowDivider) {
                this.mShowDivider = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == C4662R.styleable.NumberPickerView_npv_HintText) {
                this.mHintText = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == C4662R.styleable.NumberPickerView_npv_AlternativeHint) {
                this.mAlterHint = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == C4662R.styleable.NumberPickerView_npv_EmptyItemHint) {
                this.mEmptyItemHint = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == C4662R.styleable.NumberPickerView_npv_MarginStartOfHint) {
                this.mMarginStartOfHint = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dp2px(context, 8.0f));
            } else if (index == C4662R.styleable.NumberPickerView_npv_MarginEndOfHint) {
                this.mMarginEndOfHint = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dp2px(context, 8.0f));
            } else if (index == C4662R.styleable.NumberPickerView_npv_ItemPaddingVertical) {
                this.mItemPaddingVertical = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dp2px(context, 2.0f));
            } else if (index == C4662R.styleable.NumberPickerView_npv_ItemPaddingHorizontal) {
                this.mItemPaddingHorizontal = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, dp2px(context, 5.0f));
            } else if (index == C4662R.styleable.NumberPickerView_npv_AlternativeTextArrayWithMeasureHint) {
                this.mAlterTextArrayWithMeasureHint = typedArrayObtainStyledAttributes.getTextArray(index);
            } else if (index == C4662R.styleable.NumberPickerView_npv_AlternativeTextArrayWithoutMeasureHint) {
                this.mAlterTextArrayWithoutMeasureHint = typedArrayObtainStyledAttributes.getTextArray(index);
            } else if (index == C4662R.styleable.NumberPickerView_npv_RespondChangeOnDetached) {
                this.mRespondChangeOnDetach = typedArrayObtainStyledAttributes.getBoolean(index, false);
            } else if (index == C4662R.styleable.NumberPickerView_npv_RespondChangeInMainThread) {
                this.mRespondChangeInMainThread = typedArrayObtainStyledAttributes.getBoolean(index, true);
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextEllipsize) {
                this.mTextEllipsize = typedArrayObtainStyledAttributes.getString(index);
            } else if (index == C4662R.styleable.NumberPickerView_npv_TextGravity) {
                this.mSelectScaleDirection = typedArrayObtainStyledAttributes.getInt(index, 1);
            } else if (index == C4662R.styleable.NumberPickerView_npv_DividerIgnorePadding) {
                this.mDividerIgnorePadding = typedArrayObtainStyledAttributes.getBoolean(index, false);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void initHandler() {
        HandlerThread handlerThread = new HandlerThread("HandlerThread-For-Refreshing");
        this.mHandlerThread = handlerThread;
        handlerThread.start();
        this.mHandlerInNewThread = new HandlerC5096a(this.mHandlerThread.getLooper());
        this.mHandlerInMainThread = new HandlerC5097b();
    }

    private void internalSetWrapToLinear() {
        correctPositionByDefaultValue(getPickedIndexRelativeToRaw() - this.mMinShowIndex, false);
        this.mWrapSelectorWheel = false;
        postInvalidate();
    }

    private boolean isStringEqual(String str, String str2) {
        if (str == null) {
            return str2 == null;
        }
        return str.equals(str2);
    }

    private int limitY(int i10) {
        if (!this.mWrapSelectorWheel || !this.mWrapSelectorWheelCheck) {
            int i11 = this.mNotWrapLimitYBottom;
            if (i10 < i11) {
                return i11;
            }
            int i12 = this.mNotWrapLimitYTop;
            if (i10 > i12) {
                return i12;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void log(String str) {
        if (getTag() != null) {
            LogUtil.m37974e(TAG, "" + getTag() + HttpClient.ENDFLAG + str);
        }
    }

    private int measureHeight(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        this.mSpecModeH = mode;
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int paddingTop = getPaddingTop() + getPaddingBottom() + (this.mShowCount * (this.mMaxHeightOfDisplayedValues + (this.mItemPaddingVertical * 2)));
        return mode == Integer.MIN_VALUE ? Math.min(paddingTop, size) : paddingTop;
    }

    private int measureWidth(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        this.mSpecModeW = mode;
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight() + Math.max(this.mMaxWidthOfAlterArrayWithMeasureHint, Math.max(this.mMaxWidthOfDisplayedValues, this.mMaxWidthOfAlterArrayWithoutMeasureHint) + (((Math.max(this.mWidthOfHintText, this.mWidthOfAlterHint) != 0 ? this.mMarginStartOfHint : 0) + Math.max(this.mWidthOfHintText, this.mWidthOfAlterHint) + (Math.max(this.mWidthOfHintText, this.mWidthOfAlterHint) == 0 ? 0 : this.mMarginEndOfHint) + (this.mItemPaddingHorizontal * 2)) * 2));
        return mode == Integer.MIN_VALUE ? Math.min(paddingLeft, size) : paddingLeft;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScrollStateChange(int i10) {
        if (this.mScrollState == i10) {
            return;
        }
        this.mScrollState = i10;
        OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChange(this, i10);
        }
    }

    private int refineValueByLimit(int i10, int i11, int i12, boolean z10) {
        if (z10) {
            if (i10 > i12) {
                return (((i10 - i12) % getOneRecycleSize()) + i11) - 1;
            }
            if (i10 < i11) {
                return ((i10 - i11) % getOneRecycleSize()) + i12 + 1;
            }
        } else {
            if (i10 > i12) {
                return i12;
            }
            if (i10 < i11) {
                return i11;
            }
        }
        return i10;
    }

    private void releaseVelocityTracker() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void respondPickedValueChanged(int i10, int i11, Object obj) {
        onScrollStateChange(0);
        if (LogUtil.LOGGABLE) {
            log("respondPickedValueChanged oldVal:" + i10 + ",newVal:" + i11);
            StringBuilder sb2 = new StringBuilder("respondPickedValueChanged respondChange:");
            sb2.append(obj);
            log(sb2.toString());
            if (obj != null) {
                log("respondPickedValueChanged respondChange is boolean:" + (obj instanceof Boolean));
            }
        }
        this.mPrevPickedIndex = i11;
        if (i10 != i11 && (obj == null || !(obj instanceof Boolean) || ((Boolean) obj).booleanValue())) {
            OnValueChangeListener onValueChangeListener = this.mOnValueChangeListener;
            if (onValueChangeListener != null) {
                int i12 = this.mMinValue;
                onValueChangeListener.onValueChange(this, i10 + i12, i12 + i11);
            }
            OnValueChangeListenerRelativeToRaw onValueChangeListenerRelativeToRaw = this.mOnValueChangeListenerRaw;
            if (onValueChangeListenerRelativeToRaw != null) {
                onValueChangeListenerRelativeToRaw.onValueChangeRelativeToRaw(this, i10, i11, this.mDisplayedValues);
            }
        }
        log("respondPickedValueChanged mPrevPickedIndex:" + this.mPrevPickedIndex);
        if (this.mPendingWrapToLinear) {
            this.mPendingWrapToLinear = false;
            internalSetWrapToLinear();
        }
    }

    private void respondPickedValueChangedInScrolling(int i10, int i11) {
        this.mOnValueChangeListenerInScrolling.onValueChangeInScrolling(this, i10, i11);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060 A[PHI: r0 r2
      0x0060: PHI (r0v4 int) = (r0v3 int), (r0v10 int) binds: [B:22:0x005d, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r2v10 int) = (r2v9 int), (r2v22 int) binds: [B:22:0x005d, B:18:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    private void scrollByIndexSmoothly(int i10, boolean z10, boolean z11) {
        int pickedIndexRelativeToRaw;
        int pickedIndexRelativeToRaw2;
        int i11;
        int i12;
        int i13;
        if (LogUtil.LOGGABLE) {
            log("scrollByIndexSmoothly --> deltaIndex = " + i10 + ", needRespond = " + z10 + ", needtime = " + z11);
        }
        if ((!this.mWrapSelectorWheel || !this.mWrapSelectorWheelCheck) && ((pickedIndexRelativeToRaw2 = (pickedIndexRelativeToRaw = getPickedIndexRelativeToRaw()) + i10) > (i11 = this.mMaxShowIndex) || pickedIndexRelativeToRaw2 < (i11 = this.mMinShowIndex))) {
            i10 = i11 - pickedIndexRelativeToRaw;
        }
        int i14 = this.mCurrDrawFirstItemY;
        int i15 = this.mItemHeight;
        if (i14 < (-i15) / 2) {
            i14 += i15;
            i12 = (int) ((i14 * 300.0f) / i15);
            if (i10 < 0) {
                i12 = -i12;
                i13 = i12 - (i10 * 300);
            } else {
                i13 = i12 + (i10 * 300);
            }
        } else {
            i12 = (int) (((-i14) * 300.0f) / i15);
            if (i10 < 0) {
                i13 = i12 - (i10 * 300);
            } else {
                i13 = i12 + (i10 * 300);
            }
        }
        int i16 = i14 + (i10 * i15);
        if (i13 < 300) {
            i13 = 300;
        }
        if (i13 > 600) {
            i13 = 600;
        }
        int i17 = z11 ? i13 : 0;
        this.mScroller.m4419h(0, this.mCurrDrawGlobalY, 0, i16, i17);
        Handler handler = this.mHandlerInNewThread;
        if (z10) {
            handler.sendMessageDelayed(getMsg(1), i17 / 4);
        } else {
            handler.sendMessageDelayed(getMsg(1, 0, 0, Boolean.FALSE), i17 / 4);
        }
        postInvalidate();
    }

    private void setPaintAlign() {
        int i10 = this.mSelectScaleDirection;
        if (i10 == 1) {
            this.mPaintText.setTextAlign(Paint.Align.CENTER);
            return;
        }
        TextPaint textPaint = this.mPaintText;
        if (i10 == 2) {
            textPaint.setTextAlign(Paint.Align.RIGHT);
        } else {
            textPaint.setTextAlign(Paint.Align.LEFT);
        }
    }

    private void setTextCenterX(String str) {
        log("setTextCenterX mViewCenterX:" + this.mViewCenterX);
        float f10 = this.mViewCenterX;
        int i10 = this.mSelectScaleDirection;
        if (i10 == 0) {
            this.mTextCenterX = f10 - (this.mMaxWidthOfDisplayedValues / 2);
        } else if (i10 == 2) {
            this.mTextCenterX = f10 + f10;
        } else {
            this.mTextCenterX = f10;
        }
    }

    private int sp2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    private void stopRefreshing() {
        Handler handler = this.mHandlerInNewThread;
        if (handler != null) {
            handler.removeMessages(1);
        }
    }

    private void updateContent(String[] strArr) {
        this.mDisplayedValues = strArr;
        updateWrapStateByContent();
    }

    private void updateContentAndIndex(String[] strArr) {
        this.mMinShowIndex = 0;
        this.mMaxShowIndex = strArr.length - 1;
        this.mDisplayedValues = strArr;
        updateWrapStateByContent();
    }

    private void updateDividerAttr() {
        int i10 = this.mShowCount;
        int i11 = i10 / 2;
        this.mDividerIndex0 = i11;
        int i12 = i11 + 1;
        this.mDividerIndex1 = i12;
        int i13 = this.mViewHeight;
        this.dividerY0 = (i11 * i13) / i10;
        this.dividerY1 = (i12 * i13) / i10;
        if (this.mDividerMarginL < 0) {
            this.mDividerMarginL = 0;
        }
        if (this.mDividerMarginR < 0) {
            this.mDividerMarginR = 0;
        }
        if (this.mDividerMarginL + this.mDividerMarginR != 0 && getPaddingLeft() + this.mDividerMarginL >= (this.mViewWidth - getPaddingRight()) - this.mDividerMarginR) {
            int paddingLeft = getPaddingLeft() + this.mDividerMarginL + getPaddingRight();
            int i14 = this.mDividerMarginR;
            int i15 = (paddingLeft + i14) - this.mViewWidth;
            int i16 = this.mDividerMarginL;
            float f10 = i16;
            float f11 = i15;
            int i17 = (int) (f10 - ((f11 * f10) / (i16 + i14)));
            this.mDividerMarginL = i17;
            float f12 = i14;
            this.mDividerMarginR = (int) (f12 - ((f11 * f12) / (i17 + i14)));
        }
    }

    private void updateFontAttr() {
        int i10 = this.mTextSizeNormal;
        int i11 = this.mItemHeight;
        if (i10 > i11) {
            this.mTextSizeNormal = i11;
        }
        if (this.mTextSizeSelected > i11) {
            this.mTextSizeSelected = i11;
        }
        Paint paint = this.mPaintHint;
        if (paint == null) {
            C16412h0.m82600a("mPaintHint should not be null.");
            return;
        }
        paint.setTextSize(this.mTextSizeHint);
        this.mTextSizeHintCenterYOffset = getTextCenterYOffset(this.mPaintHint.getFontMetrics());
        this.mWidthOfHintText = getTextWidth(this.mHintText, this.mPaintHint);
        TextPaint textPaint = this.mPaintText;
        if (textPaint == null) {
            C16412h0.m82600a("mPaintText should not be null.");
            return;
        }
        textPaint.setTextSize(this.mTextSizeSelected);
        this.mTextSizeSelectedCenterYOffset = getTextCenterYOffset(this.mPaintText.getFontMetrics());
        this.mPaintText.setTextSize(this.mTextSizeNormal);
        this.mTextSizeNormalCenterYOffset = getTextCenterYOffset(this.mPaintText.getFontMetrics());
    }

    private void updateMaxHeightOfDisplayedValues() {
        float textSize = this.mPaintText.getTextSize();
        this.mPaintText.setTextSize(this.mTextSizeSelected);
        this.mMaxHeightOfDisplayedValues = (int) (((double) (this.mPaintText.getFontMetrics().bottom - this.mPaintText.getFontMetrics().top)) + 0.5d);
        this.mPaintText.setTextSize(textSize);
    }

    private void updateMaxWHOfDisplayedValues(boolean z10) {
        updateMaxWidthOfDisplayedValues();
        updateMaxHeightOfDisplayedValues();
        if (z10) {
            if (this.mSpecModeW == Integer.MIN_VALUE || this.mSpecModeH == Integer.MIN_VALUE) {
                this.mHandlerInMainThread.sendEmptyMessage(3);
            }
        }
    }

    private void updateMaxWidthOfDisplayedValues() {
        float textSize = this.mPaintText.getTextSize();
        this.mPaintText.setTextSize(this.mTextSizeSelected);
        this.mMaxWidthOfDisplayedValues = getMaxWidthOfTextArray(this.mDisplayedValues, this.mPaintText);
        this.mMaxWidthOfAlterArrayWithMeasureHint = getMaxWidthOfTextArray(this.mAlterTextArrayWithMeasureHint, this.mPaintText);
        this.mMaxWidthOfAlterArrayWithoutMeasureHint = getMaxWidthOfTextArray(this.mAlterTextArrayWithoutMeasureHint, this.mPaintText);
        this.mPaintText.setTextSize(this.mTextSizeHint);
        this.mWidthOfAlterHint = getTextWidth(this.mAlterHint, this.mPaintText);
        this.mPaintText.setTextSize(textSize);
    }

    private void updateNotWrapYLimit() {
        this.mNotWrapLimitYTop = 0;
        this.mNotWrapLimitYBottom = (-this.mShowCount) * this.mItemHeight;
        if (this.mDisplayedValues != null) {
            int oneRecycleSize = getOneRecycleSize();
            int i10 = this.mShowCount / 2;
            int i11 = this.mItemHeight;
            this.mNotWrapLimitYTop = ((oneRecycleSize - i10) - 1) * i11;
            this.mNotWrapLimitYBottom = (-i10) * i11;
        }
    }

    private void updateValue() {
        inflateDisplayedValuesIfNull();
        updateWrapStateByContent();
        this.mMinShowIndex = 0;
        this.mMaxShowIndex = this.mDisplayedValues.length - 1;
    }

    private void updateValueForInit() {
        inflateDisplayedValuesIfNull();
        updateWrapStateByContent();
        if (this.mMinShowIndex == -1) {
            this.mMinShowIndex = 0;
        }
        if (this.mMaxShowIndex == -1) {
            this.mMaxShowIndex = this.mDisplayedValues.length - 1;
        }
        setMinAndMaxShowIndex(this.mMinShowIndex, this.mMaxShowIndex, false);
    }

    private void updateWrapStateByContent() {
        this.mWrapSelectorWheelCheck = this.mDisplayedValues.length > this.mShowCount;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mItemHeight != 0 && this.mScroller.m4415b()) {
            this.mCurrDrawGlobalY = this.mScroller.m4417f();
            calculateFirstItemParameterByGlobalY();
            postInvalidate();
        }
    }

    public void forbiddenScroll(boolean z10) {
        this.mForbiddenScroll = z10;
    }

    public String getContentByCurrValue() {
        return this.mDisplayedValues[getValue() - this.mMinValue];
    }

    public String[] getDisplayedValues() {
        return this.mDisplayedValues;
    }

    public int getMaxValue() {
        return this.mMaxValue;
    }

    public int getMinValue() {
        return this.mMinValue;
    }

    public int getOneRecycleSize() {
        if (LogUtil.LOGGABLE) {
            log("getOneRecycleSize mMaxShowIndex:" + this.mMaxShowIndex + ",mMinShowIndex:" + this.mMinShowIndex + ",final:" + ((this.mMaxShowIndex - this.mMinShowIndex) + 1));
        }
        return (this.mMaxShowIndex - this.mMinShowIndex) + 1;
    }

    public int getPickedIndexRelativeToRaw() {
        int i10 = this.mCurrDrawFirstItemY;
        if (i10 == 0) {
            return getWillPickIndexByGlobalY(this.mCurrDrawGlobalY);
        }
        int i11 = this.mItemHeight;
        int i12 = (-i11) / 2;
        int i13 = this.mCurrDrawGlobalY;
        return i10 < i12 ? getWillPickIndexByGlobalY(i13 + i11 + i10) : getWillPickIndexByGlobalY(i13 + i10);
    }

    public int getRawContentSize() {
        String[] strArr = this.mDisplayedValues;
        if (strArr != null) {
            return strArr.length;
        }
        return 0;
    }

    public int getValue() {
        return getPickedIndexRelativeToRaw() + this.mMinValue;
    }

    public boolean getWrapSelectorWheel() {
        return this.mWrapSelectorWheel;
    }

    public boolean getWrapSelectorWheelAbsolutely() {
        return this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        HandlerThread handlerThread = this.mHandlerThread;
        if (handlerThread == null || !handlerThread.isAlive()) {
            initHandler();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mHandlerThread.quit();
        if (this.mItemHeight == 0) {
            return;
        }
        if (!this.mScroller.m4418g()) {
            this.mScroller.m4414a();
            this.mCurrDrawGlobalY = this.mScroller.m4417f();
            calculateFirstItemParameterByGlobalY();
            int i10 = this.mCurrDrawFirstItemY;
            if (i10 != 0) {
                int i11 = this.mItemHeight;
                int i12 = (-i11) / 2;
                int i13 = this.mCurrDrawGlobalY;
                if (i10 < i12) {
                    this.mCurrDrawGlobalY = i13 + i11 + i10;
                } else {
                    this.mCurrDrawGlobalY = i13 + i10;
                }
                calculateFirstItemParameterByGlobalY();
            }
            onScrollStateChange(0);
        }
        int willPickIndexByGlobalY = getWillPickIndexByGlobalY(this.mCurrDrawGlobalY);
        int i14 = this.mPrevPickedIndex;
        if (willPickIndexByGlobalY != i14 && this.mRespondChangeOnDetach) {
            try {
                OnValueChangeListener onValueChangeListener = this.mOnValueChangeListener;
                if (onValueChangeListener != null) {
                    int i15 = this.mMinValue;
                    onValueChangeListener.onValueChange(this, i14 + i15, i15 + willPickIndexByGlobalY);
                }
                OnValueChangeListenerRelativeToRaw onValueChangeListenerRelativeToRaw = this.mOnValueChangeListenerRaw;
                if (onValueChangeListenerRelativeToRaw != null) {
                    onValueChangeListenerRelativeToRaw.onValueChangeRelativeToRaw(this, this.mPrevPickedIndex, willPickIndexByGlobalY, this.mDisplayedValues);
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.mPrevPickedIndex = willPickIndexByGlobalY;
        log("onDetachedFromWindow mPrevPickedIndex:" + this.mPrevPickedIndex);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        drawContent(canvas);
        drawLine(canvas);
        drawHint(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        updateMaxWHOfDisplayedValues(false);
        setMeasuredDimension(measureWidth(i10), measureHeight(i11));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        int value;
        super.onSizeChanged(i10, i11, i12, i13);
        this.mViewWidth = i10;
        this.mViewHeight = i11;
        this.mItemHeight = i11 / this.mShowCount;
        this.mViewCenterX = ((i10 + getPaddingLeft()) - getPaddingRight()) / 2.0f;
        boolean z10 = false;
        if (getOneRecycleSize() <= 1) {
            value = 0;
        } else if (this.mHasInit) {
            value = getValue() - this.mMinValue;
        } else if (this.mCurrentItemIndexEffect) {
            value = this.mCurrDrawFirstItemIndex + ((this.mShowCount - 1) / 2);
        } else {
            value = 0;
        }
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            z10 = true;
        }
        correctPositionByDefaultValue(value, z10);
        updateFontAttr();
        updateNotWrapYLimit();
        updateDividerAttr();
        this.mHasInit = true;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0114  */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0114, please report this as an issue */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (LogUtil.LOGGABLE) {
            log("onTouchEvent --> mForbiddenScroll = " + this.mForbiddenScroll + ", mItemHeight = " + this.mItemHeight + ", event = " + motionEvent);
        }
        if (this.mForbiddenScroll || this.mItemHeight == 0) {
            return true;
        }
        this.curYPos = motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            this.downYPos = this.curYPos;
        }
        if (LogUtil.LOGGABLE) {
            log("onTouchEvent --> curYPos = " + this.curYPos + ", downYPos = " + this.downYPos + ", mInScrollingPickedNewValue = " + this.mInScrollingPickedNewValue + ", mIgnoreStartIndex = " + this.mIgnoreStartIndex);
        }
        if (this.downYPos - this.curYPos < LlmConfig.TEMPERATURE_MIN) {
            int i10 = this.mInScrollingPickedNewValue;
            int i11 = this.mIgnoreStartIndex;
            if (i10 < i11) {
                smoothScrollToValue(i11);
                return true;
            }
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        this.currY = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mFlagMayPress = true;
            this.mHandlerInNewThread.removeMessages(1);
            stopScrolling();
            this.downY = this.currY;
            this.downYGlobal = this.mCurrDrawGlobalY;
            onScrollStateChange(0);
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            if (LogUtil.LOGGABLE) {
                log("ACTION_UP --> mFlagMayPress = " + this.mFlagMayPress);
            }
            if (this.mFlagMayPress) {
                click(motionEvent);
            } else {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000);
                int yVelocity = (int) (velocityTracker.getYVelocity() * this.mFriction);
                if (Math.abs(yVelocity) > this.mMiniVelocityFling) {
                    this.mScroller.m4416e(0, this.mCurrDrawGlobalY, 0, -yVelocity, Integer.MIN_VALUE, Integer.MAX_VALUE, limitY(Integer.MIN_VALUE), limitY(Integer.MAX_VALUE));
                    invalidate();
                    onScrollStateChange(2);
                }
                this.mHandlerInNewThread.sendMessageDelayed(getMsg(1), 0L);
                releaseVelocityTracker();
            }
        } else if (action == 2) {
            float f10 = this.downY - this.currY;
            if (this.mFlagMayPress) {
                int i12 = this.mScaledTouchSlop;
                if ((-i12) >= f10 || f10 >= i12) {
                    this.mFlagMayPress = false;
                    this.mCurrDrawGlobalY = limitY((int) (this.downYGlobal + f10));
                    if (LogUtil.LOGGABLE) {
                        log("ACTION_MOVE --> mCurrDrawGlobalY = " + this.mCurrDrawGlobalY);
                    }
                    calculateFirstItemParameterByGlobalY();
                    invalidate();
                }
            } else {
                this.mFlagMayPress = false;
                this.mCurrDrawGlobalY = limitY((int) (this.downYGlobal + f10));
                if (LogUtil.LOGGABLE) {
                    log("ACTION_MOVE --> mCurrDrawGlobalY = " + this.mCurrDrawGlobalY);
                }
                calculateFirstItemParameterByGlobalY();
                invalidate();
            }
            onScrollStateChange(1);
        } else if (action == 3) {
            if (LogUtil.LOGGABLE) {
                log("ACTION_UP --> mCurrDrawGlobalY = " + this.mCurrDrawGlobalY + ", downYGlobal = " + this.downYGlobal);
            }
            this.downYGlobal = this.mCurrDrawGlobalY;
            stopScrolling();
            this.mHandlerInNewThread.sendMessageDelayed(getMsg(1), 0L);
        }
        return true;
    }

    public void refreshByNewDisplayedValues(String[] strArr) {
        int minValue = getMinValue();
        int maxValue = (getMaxValue() - minValue) + 1;
        int length = strArr.length - 1;
        if ((length - minValue) + 1 > maxValue) {
            setDisplayedValues(strArr);
            setMaxValue(length);
        } else {
            setMaxValue(length);
            setDisplayedValues(strArr);
        }
    }

    public void resetDisplayValues() {
        this.mDisplayedValues = null;
        this.mMaxValue = 0;
        this.mMinValue = 0;
    }

    public void resetPrevPickedIndex(int i10) {
        this.mPrevPickedIndex = i10;
    }

    public void setContentTextTypeface(Typeface typeface) {
        this.mPaintText.setTypeface(typeface);
    }

    public void setDisplayedValues(String[] strArr) {
        stopRefreshing();
        stopScrolling();
        if (strArr == null) {
            C16412h0.m82600a("newDisplayedValues should not be null.");
            return;
        }
        if ((this.mMaxValue - this.mMinValue) + 1 > strArr.length) {
            C18130t.m88372a("mMaxValue - mMinValue + 1 should not be greater than mDisplayedValues.length, now ((mMaxValue - mMinValue + 1) is ", (this.mMaxValue - this.mMinValue) + 1, " newDisplayedValues.length is ", strArr.length, ", you need to set MaxValue and MinValue before setDisplayedValues(String[])");
            return;
        }
        updateContent(strArr);
        updateMaxWHOfDisplayedValues(true);
        this.mPrevPickedIndex = this.mMinShowIndex;
        log("setDisplayedValues mPrevPickedIndex:" + this.mPrevPickedIndex);
        correctPositionByDefaultValue(0, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        postInvalidate();
        this.mHandlerInMainThread.sendEmptyMessage(3);
    }

    public void setDisplayedValuesAndPickedIndex(String[] strArr, int i10, boolean z10) {
        stopScrolling();
        if (strArr == null) {
            C16412h0.m82600a("newDisplayedValues should not be null.");
            return;
        }
        if (i10 < 0) {
            C3091e0.m13616a("pickedIndex should not be negative, now pickedIndex is ", i10);
            return;
        }
        updateContent(strArr);
        updateMaxWHOfDisplayedValues(true);
        updateNotWrapYLimit();
        updateValue();
        this.mPrevPickedIndex = this.mMinShowIndex + i10;
        log("setDisplayedValuesAndPickedIndex mPrevPickedIndex:" + this.mPrevPickedIndex);
        correctPositionByDefaultValue(i10, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        if (z10) {
            this.mHandlerInNewThread.sendMessageDelayed(getMsg(1), 0L);
            postInvalidate();
        }
    }

    public void setDividerColor(int i10) {
        if (this.mDividerColor == i10) {
            return;
        }
        this.mDividerColor = i10;
        this.mPaintDivider.setColor(i10);
        postInvalidate();
    }

    public void setFriction(float f10) {
        if (f10 <= LlmConfig.TEMPERATURE_MIN) {
            C10685a.m61658a("you should set a a positive float friction, now friction is ", f10);
        } else {
            ViewConfiguration.get(getContext());
            this.mFriction = ViewConfiguration.getScrollFriction() / f10;
        }
    }

    public void setHintText(String str) {
        if (isStringEqual(this.mHintText, str)) {
            return;
        }
        this.mHintText = str;
        this.mTextSizeHintCenterYOffset = getTextCenterYOffset(this.mPaintHint.getFontMetrics());
        this.mWidthOfHintText = getTextWidth(this.mHintText, this.mPaintHint);
        this.mHandlerInMainThread.sendEmptyMessage(3);
    }

    public void setHintTextColor(int i10) {
        if (this.mTextColorHint == i10) {
            return;
        }
        this.mTextColorHint = i10;
        this.mPaintHint.setColor(i10);
        postInvalidate();
    }

    public void setHintTextTypeface(Typeface typeface) {
        this.mPaintHint.setTypeface(typeface);
    }

    public void setIgnoreStartIndex(int i10) {
        this.mIgnoreStartIndex = i10;
    }

    public void setMaxValue(int i10) {
        String[] strArr = this.mDisplayedValues;
        if (strArr == null) {
            C3582i.m15514a("mDisplayedValues should not be null");
            return;
        }
        int i11 = i10 - this.mMinValue;
        if (i11 + 1 <= strArr.length) {
            this.mMaxValue = i10;
            int i12 = this.mMinShowIndex;
            int i13 = i11 + i12;
            this.mMaxShowIndex = i13;
            setMinAndMaxShowIndex(i12, i13);
            updateNotWrapYLimit();
            return;
        }
        throw new IllegalArgumentException("(maxValue - mMinValue + 1) should not be greater than mDisplayedValues.length now  (maxValue - mMinValue + 1) is " + ((i10 - this.mMinValue) + 1) + " and mDisplayedValues.length is " + this.mDisplayedValues.length);
    }

    public void setMinAndMaxShowIndex(int i10, int i11, boolean z10) {
        if (LogUtil.LOGGABLE) {
            log("setMinAndMaxShowIndex,params,minShowIndex:" + i10 + ",maxShowIndex:" + i11);
        }
        if (i10 > i11) {
            C17173b.m84765a("minShowIndex should be less than maxShowIndex, minShowIndex is ", i10, ", maxShowIndex is ", i11, ".");
            return;
        }
        if (this.mDisplayedValues == null) {
            C16412h0.m82600a("mDisplayedValues should not be null, you need to set mDisplayedValues first.");
            return;
        }
        if (LogUtil.LOGGABLE) {
            log("setMinAndMaxShowIndex,mDisplayedValues.length - 1:" + (this.mDisplayedValues.length - 1));
        }
        if (i10 < 0 || i10 > this.mDisplayedValues.length - 1) {
            i10 = 0;
        }
        String[] strArr = this.mDisplayedValues;
        if (i11 < 0 || i11 > strArr.length - 1) {
            int length = strArr.length;
            i11 = length - 1;
        }
        if (LogUtil.LOGGABLE) {
            log("setMinAndMaxShowIndex,mMinShowIndex:" + this.mMinShowIndex + ",mMaxShowIndex:" + this.mMaxShowIndex);
        }
        this.mMinShowIndex = i10;
        this.mMaxShowIndex = i11;
        if (z10) {
            this.mPrevPickedIndex = i10;
            log("setMinAndMaxShowIndex mPrevPickedIndex:" + this.mPrevPickedIndex);
            correctPositionByDefaultValue(0, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
            postInvalidate();
        }
    }

    public void setMinValue(int i10) {
        this.mMinValue = i10;
        this.mMinShowIndex = 0;
        updateNotWrapYLimit();
    }

    public void setNormalTextColor(int i10) {
        if (this.mTextColorNormal == i10) {
            return;
        }
        this.mTextColorNormal = i10;
        postInvalidate();
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
    }

    public void setOnValueChangeListenerInScrolling(OnValueChangeListenerInScrolling onValueChangeListenerInScrolling) {
        this.mOnValueChangeListenerInScrolling = onValueChangeListenerInScrolling;
    }

    public void setOnValueChangedListener(OnValueChangeListener onValueChangeListener) {
        this.mOnValueChangeListener = onValueChangeListener;
    }

    public void setOnValueChangedListenerRelativeToRaw(OnValueChangeListenerRelativeToRaw onValueChangeListenerRelativeToRaw) {
        this.mOnValueChangeListenerRaw = onValueChangeListenerRelativeToRaw;
    }

    public void setPickedIndexRelativeToMin(int i10) {
        if (i10 < 0 || i10 >= getOneRecycleSize()) {
            return;
        }
        this.mPrevPickedIndex = this.mMinShowIndex + i10;
        log("setPickedIndexRelativeToMin mPrevPickedIndex:" + this.mPrevPickedIndex);
        correctPositionByDefaultValue(i10, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        postInvalidate();
    }

    public void setPickedIndexRelativeToRaw(int i10) {
        boolean z10 = false;
        if (LogUtil.LOGGABLE) {
            log("setPickedIndexRelativeToRaw pickedIndexToRaw:" + i10);
            log("setPickedIndexRelativeToRaw mMaxShowIndex:" + this.mMaxShowIndex);
            log("setPickedIndexRelativeToRaw mMinShowIndex:" + this.mMinShowIndex);
            StringBuilder sb2 = new StringBuilder("setPickedIndexRelativeToRaw (mMinShowIndex <= pickedIndexToRaw):");
            sb2.append(this.mMinShowIndex <= i10);
            log(sb2.toString());
            StringBuilder sb3 = new StringBuilder("setPickedIndexRelativeToRaw (pickedIndexToRaw <= mMaxShowIndex):");
            sb3.append(i10 <= this.mMaxShowIndex);
            log(sb3.toString());
        }
        int i11 = this.mMinShowIndex;
        if (i11 > -1 && i11 <= i10 && i10 <= this.mMaxShowIndex) {
            this.mPrevPickedIndex = i10;
            log("setPickedIndexRelativeToRaw mPrevPickedIndex:" + this.mPrevPickedIndex);
            int i12 = i10 - this.mMinShowIndex;
            if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
                z10 = true;
            }
            correctPositionByDefaultValue(i12, z10);
            postInvalidate();
        }
        log("setPickedIndexRelativeToRaw mPrevPickedIndex:" + this.mPrevPickedIndex);
    }

    public void setSelectedTextColor(int i10) {
        if (this.mTextColorSelected == i10) {
            return;
        }
        this.mTextColorSelected = i10;
        postInvalidate();
    }

    public void setValue(int i10) {
        int i11 = this.mMinValue;
        if (i10 < i11) {
            if (LogUtil.LOGGABLE) {
                C3091e0.m13616a("should not set a value less than mMinValue, value is ", i10);
                return;
            }
            i10 = i11;
        }
        int i12 = this.mMaxValue;
        if (i10 > i12) {
            if (LogUtil.LOGGABLE) {
                C3091e0.m13616a("should not set a value greater than mMaxValue, value is ", i10);
                return;
            }
            i10 = i12;
        }
        setPickedIndexRelativeToRaw(i10 - i11);
    }

    public void setWrapSelectorWheel(boolean z10) {
        if (this.mWrapSelectorWheel != z10) {
            if (z10) {
                this.mWrapSelectorWheel = z10;
                updateWrapStateByContent();
                postInvalidate();
            } else if (this.mScrollState == 0) {
                internalSetWrapToLinear();
            } else {
                this.mPendingWrapToLinear = true;
            }
        }
    }

    public void smoothScrollToValue(int i10, int i11, boolean z10) {
        int oneRecycleSize;
        boolean z11 = false;
        int iRefineValueByLimit = refineValueByLimit(i10, this.mMinValue, this.mMaxValue, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        int i12 = this.mMinValue;
        int i13 = this.mMaxValue;
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            z11 = true;
        }
        int iRefineValueByLimit2 = refineValueByLimit(i11, i12, i13, z11);
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            oneRecycleSize = iRefineValueByLimit2 - iRefineValueByLimit;
            int oneRecycleSize2 = getOneRecycleSize() / 2;
            if (oneRecycleSize < (-oneRecycleSize2) || oneRecycleSize2 < oneRecycleSize) {
                oneRecycleSize = oneRecycleSize > 0 ? oneRecycleSize - getOneRecycleSize() : oneRecycleSize + getOneRecycleSize();
            }
        } else {
            oneRecycleSize = iRefineValueByLimit2 - iRefineValueByLimit;
        }
        setValue(iRefineValueByLimit);
        if (iRefineValueByLimit == iRefineValueByLimit2) {
            return;
        }
        scrollByIndexSmoothly(oneRecycleSize, z10, true);
    }

    public void smoothScrollToValueQuick(int i10, int i11, boolean z10, boolean z11) {
        boolean z12 = false;
        int iRefineValueByLimit = refineValueByLimit(i10, this.mMinValue, this.mMaxValue, this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck);
        int i12 = this.mMinValue;
        int i13 = this.mMaxValue;
        if (this.mWrapSelectorWheel && this.mWrapSelectorWheelCheck) {
            z12 = true;
        }
        int iRefineValueByLimit2 = refineValueByLimit(i11, i12, i13, z12);
        if (iRefineValueByLimit == iRefineValueByLimit2) {
            return;
        }
        scrollByIndexSmoothly(iRefineValueByLimit2 - iRefineValueByLimit, z10, z11);
    }

    public void stopScrolling() {
        C0871h c0871h = this.mScroller;
        if (c0871h == null || c0871h.m4418g()) {
            return;
        }
        C0871h c0871h2 = this.mScroller;
        c0871h2.m4419h(0, c0871h2.m4417f(), 0, 0, 1);
        this.mScroller.m4414a();
        postInvalidate();
    }

    public void stopScrollingAndCorrectPosition() {
        stopScrolling();
        Handler handler = this.mHandlerInNewThread;
        if (handler != null) {
            handler.sendMessageDelayed(getMsg(1), 0L);
        }
    }

    private Message getMsg(int i10) {
        return getMsg(i10, 0, 0, null);
    }

    public void smoothScrollToValue(int i10, boolean z10) {
        smoothScrollToValue(getValue(), i10, z10);
    }

    public void smoothScrollToValue(int i10, int i11) {
        smoothScrollToValue(i10, i11, true);
    }

    public void smoothScrollToValue(int i10) {
        smoothScrollToValue(getValue(), i10, true);
    }

    public void setDisplayedValues(String[] strArr, boolean z10) {
        setDisplayedValuesAndPickedIndex(strArr, 0, z10);
    }

    public BNRRNumberPickerView(Context context) {
        super(context);
        this.mTextColorNormal = DEFAULT_TEXT_COLOR_NORMAL;
        this.mTextColorSelected = -695533;
        this.mTextColorHint = -695533;
        this.mTextSizeNormal = 0;
        this.mTextSizeSelected = 0;
        this.mTextSizeHint = 0;
        this.mWidthOfHintText = 0;
        this.mWidthOfAlterHint = 0;
        this.mMarginStartOfHint = 0;
        this.mMarginEndOfHint = 0;
        this.mItemPaddingVertical = 0;
        this.mItemPaddingHorizontal = 0;
        this.mDividerColor = -695533;
        this.mDividerHeight = 2;
        this.mDividerMarginL = 0;
        this.mDividerMarginR = 0;
        this.mShowCount = 3;
        this.mDividerIndex0 = 0;
        this.mDividerIndex1 = 0;
        this.mMinShowIndex = -1;
        this.mMaxShowIndex = -1;
        this.mMinValue = 0;
        this.mMaxValue = 0;
        this.mMaxWidthOfDisplayedValues = 0;
        this.mMaxHeightOfDisplayedValues = 0;
        this.mMaxWidthOfAlterArrayWithMeasureHint = 0;
        this.mMaxWidthOfAlterArrayWithoutMeasureHint = 0;
        this.mPrevPickedIndex = 0;
        this.mMiniVelocityFling = BNExpandConstraintLayout.MIN_DISTANCE;
        this.mScaledTouchSlop = 8;
        this.mSelectScaleDirection = 1;
        this.mDividerIgnorePadding = false;
        this.mFriction = 1.0f;
        this.mTextSizeNormalCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mTextSizeSelectedCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mTextSizeHintCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mShowDivider = true;
        this.mWrapSelectorWheel = true;
        this.mCurrentItemIndexEffect = false;
        this.mHasInit = false;
        this.mWrapSelectorWheelCheck = true;
        this.mPendingWrapToLinear = false;
        this.mRespondChangeOnDetach = false;
        this.mRespondChangeInMainThread = true;
        this.mPaintDivider = new Paint();
        this.mPaintText = new TextPaint();
        this.mPaintHint = new Paint();
        this.mScrollState = 0;
        this.mGap = 0;
        this.downYGlobal = LlmConfig.TEMPERATURE_MIN;
        this.downY = LlmConfig.TEMPERATURE_MIN;
        this.currY = LlmConfig.TEMPERATURE_MIN;
        this.mFlagMayPress = false;
        this.mCurrDrawFirstItemIndex = 0;
        this.mCurrDrawFirstItemY = 0;
        this.mCurrDrawGlobalY = 0;
        this.mSpecModeW = 0;
        this.mSpecModeH = 0;
        init(context);
    }

    private void scrollByIndexSmoothly(int i10) {
        scrollByIndexSmoothly(i10, true, true);
    }

    public void setMinAndMaxShowIndex(int i10, int i11) {
        setMinAndMaxShowIndex(i10, i11, true);
    }

    public BNRRNumberPickerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mTextColorNormal = DEFAULT_TEXT_COLOR_NORMAL;
        this.mTextColorSelected = -695533;
        this.mTextColorHint = -695533;
        this.mTextSizeNormal = 0;
        this.mTextSizeSelected = 0;
        this.mTextSizeHint = 0;
        this.mWidthOfHintText = 0;
        this.mWidthOfAlterHint = 0;
        this.mMarginStartOfHint = 0;
        this.mMarginEndOfHint = 0;
        this.mItemPaddingVertical = 0;
        this.mItemPaddingHorizontal = 0;
        this.mDividerColor = -695533;
        this.mDividerHeight = 2;
        this.mDividerMarginL = 0;
        this.mDividerMarginR = 0;
        this.mShowCount = 3;
        this.mDividerIndex0 = 0;
        this.mDividerIndex1 = 0;
        this.mMinShowIndex = -1;
        this.mMaxShowIndex = -1;
        this.mMinValue = 0;
        this.mMaxValue = 0;
        this.mMaxWidthOfDisplayedValues = 0;
        this.mMaxHeightOfDisplayedValues = 0;
        this.mMaxWidthOfAlterArrayWithMeasureHint = 0;
        this.mMaxWidthOfAlterArrayWithoutMeasureHint = 0;
        this.mPrevPickedIndex = 0;
        this.mMiniVelocityFling = BNExpandConstraintLayout.MIN_DISTANCE;
        this.mScaledTouchSlop = 8;
        this.mSelectScaleDirection = 1;
        this.mDividerIgnorePadding = false;
        this.mFriction = 1.0f;
        this.mTextSizeNormalCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mTextSizeSelectedCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mTextSizeHintCenterYOffset = LlmConfig.TEMPERATURE_MIN;
        this.mShowDivider = true;
        this.mWrapSelectorWheel = true;
        this.mCurrentItemIndexEffect = false;
        this.mHasInit = false;
        this.mWrapSelectorWheelCheck = true;
        this.mPendingWrapToLinear = false;
        this.mRespondChangeOnDetach = false;
        this.mRespondChangeInMainThread = true;
        this.mPaintDivider = new Paint();
        this.mPaintText = new TextPaint();
        this.mPaintHint = new Paint();
        this.mScrollState = 0;
        this.mGap = 0;
        this.downYGlobal = LlmConfig.TEMPERATURE_MIN;
        this.downY = LlmConfig.TEMPERATURE_MIN;
        this.currY = LlmConfig.TEMPERATURE_MIN;
        this.mFlagMayPress = false;
        this.mCurrDrawFirstItemIndex = 0;
        this.mCurrDrawFirstItemY = 0;
        this.mCurrDrawGlobalY = 0;
        this.mSpecModeW = 0;
        this.mSpecModeH = 0;
        initAttr(context, attributeSet);
        init(context);
    }
}
