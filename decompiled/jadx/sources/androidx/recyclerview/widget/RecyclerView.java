package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.C0750a;
import androidx.core.view.C0762c1;
import androidx.core.view.C0766d0;
import androidx.core.view.C0775f0;
import androidx.core.view.C0776f1;
import androidx.core.view.InterfaceC0771e0;
import androidx.core.view.InterfaceC0815p0;
import androidx.core.widget.C0867d;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.R$attr;
import androidx.recyclerview.R$dimen;
import androidx.recyclerview.R$styleable;
import androidx.room.C1205k0;
import androidx.room.C1207l0;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.baidu.p051a.C2896l;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.jieli.jl_audio_decode.constant.ErrorCode;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bouncycastle.crypto.macs.C17175a;
import p490n6.C16412h0;
import p566q1.C17547q;
import p614rp.C18229i;
import p614rp.C18248r0;
import p630t1.C18595i;
import p646u1.C18921b;
import p646u1.C18939t;
import p742y.C20340s0;
import retrofit2.C18111b0;
import retrofit2.C18113c0;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC0815p0, InterfaceC0771e0 {
    static final boolean DEBUG = false;
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static final Interpolator sQuinticInterpolator;
    C1180y mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    AbstractC1126h mAdapter;
    C1151a mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private InterfaceC1129k mChildDrawingOrderCallback;
    C1161f mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private C1130l mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    RunnableC1166k mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private InterfaceC1138t mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    AbstractC1131m mItemAnimator;
    private AbstractC1131m.b mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<AbstractC1133o> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    AbstractC1134p mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final C1143y mObserver;
    private List<InterfaceC1136r> mOnChildAttachStateListeners;
    private AbstractC1137s mOnFlingListener;
    private final ArrayList<InterfaceC1138t> mOnItemTouchListeners;
    final List<AbstractC1122d0> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    boolean mPostedAnimatorRunner;
    RunnableC1166k.b mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final C1141w mRecycler;
    InterfaceC1142x mRecyclerListener;
    final List<InterfaceC1142x> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private AbstractC1139u mScrollListener;
    private List<AbstractC1139u> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private C0775f0 mScrollingChildHelper;
    final C1116a0 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final RunnableC1120c0 mViewFlinger;
    private final C1160e0.b mViewInfoProcessCallback;
    final C1160e0 mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean POST_UPDATES_ON_ANIMATION = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a */
    public class RunnableC1115a implements Runnable {
        public RunnableC1115a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.mFirstLayoutComplete || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.mIsAttached) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.mLayoutSuppressed) {
                recyclerView2.mLayoutWasDefered = true;
            } else {
                recyclerView2.consumePendingUpdateOperations();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a0 */
    public static class C1116a0 {

        /* JADX INFO: renamed from: b */
        public SparseArray<Object> f5086b;

        /* JADX INFO: renamed from: m */
        public int f5097m;

        /* JADX INFO: renamed from: n */
        public long f5098n;

        /* JADX INFO: renamed from: o */
        public int f5099o;

        /* JADX INFO: renamed from: p */
        public int f5100p;

        /* JADX INFO: renamed from: q */
        public int f5101q;

        /* JADX INFO: renamed from: a */
        public int f5085a = -1;

        /* JADX INFO: renamed from: c */
        public int f5087c = 0;

        /* JADX INFO: renamed from: d */
        public int f5088d = 0;

        /* JADX INFO: renamed from: e */
        public int f5089e = 1;

        /* JADX INFO: renamed from: f */
        public int f5090f = 0;

        /* JADX INFO: renamed from: g */
        public boolean f5091g = false;

        /* JADX INFO: renamed from: h */
        public boolean f5092h = false;

        /* JADX INFO: renamed from: i */
        public boolean f5093i = false;

        /* JADX INFO: renamed from: j */
        public boolean f5094j = false;

        /* JADX INFO: renamed from: k */
        public boolean f5095k = false;

        /* JADX INFO: renamed from: l */
        public boolean f5096l = false;

        /* JADX INFO: renamed from: a */
        public void m5867a(int i10) {
            if ((this.f5089e & i10) != 0) {
                return;
            }
            C1205k0.m6521a("Layout state should be one of ", Integer.toBinaryString(i10), " but it is ", Integer.toBinaryString(this.f5089e));
        }

        /* JADX INFO: renamed from: b */
        public int m5868b() {
            return this.f5092h ? this.f5087c - this.f5088d : this.f5090f;
        }

        /* JADX INFO: renamed from: c */
        public int m5869c() {
            return this.f5085a;
        }

        /* JADX INFO: renamed from: d */
        public boolean m5870d() {
            return this.f5085a != -1;
        }

        /* JADX INFO: renamed from: e */
        public boolean m5871e() {
            return this.f5092h;
        }

        /* JADX INFO: renamed from: f */
        public void m5872f(AbstractC1126h abstractC1126h) {
            this.f5089e = 1;
            this.f5090f = abstractC1126h.getItemCount();
            this.f5092h = false;
            this.f5093i = false;
            this.f5094j = false;
        }

        /* JADX INFO: renamed from: g */
        public boolean m5873g() {
            return this.f5096l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f5085a + ", mData=" + this.f5086b + ", mItemCount=" + this.f5090f + ", mIsMeasuring=" + this.f5094j + ", mPreviousLayoutItemCount=" + this.f5087c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f5088d + ", mStructureChanged=" + this.f5091g + ", mInPreLayout=" + this.f5092h + ", mRunSimpleAnimations=" + this.f5095k + ", mRunPredictiveAnimations=" + this.f5096l + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b */
    public class RunnableC1117b implements Runnable {
        public RunnableC1117b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC1131m abstractC1131m = RecyclerView.this.mItemAnimator;
            if (abstractC1131m != null) {
                abstractC1131m.mo5934v();
            }
            RecyclerView.this.mPostedAnimatorRunner = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b0 */
    public static abstract class AbstractC1118b0 {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c */
    public class InterpolatorC1119c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c0 */
    public class RunnableC1120c0 implements Runnable {

        /* JADX INFO: renamed from: a */
        public int f5103a;

        /* JADX INFO: renamed from: b */
        public int f5104b;

        /* JADX INFO: renamed from: c */
        public OverScroller f5105c;

        /* JADX INFO: renamed from: d */
        public Interpolator f5106d;

        /* JADX INFO: renamed from: e */
        public boolean f5107e;

        /* JADX INFO: renamed from: f */
        public boolean f5108f;

        public RunnableC1120c0() {
            Interpolator interpolator = RecyclerView.sQuinticInterpolator;
            this.f5106d = interpolator;
            this.f5107e = false;
            this.f5108f = false;
            this.f5105c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* JADX INFO: renamed from: a */
        public final int m5874a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        /* JADX INFO: renamed from: b */
        public void m5875b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f5104b = 0;
            this.f5103a = 0;
            Interpolator interpolator = this.f5106d;
            Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
            if (interpolator != interpolator2) {
                this.f5106d = interpolator2;
                this.f5105c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f5105c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
            m5877d();
        }

        /* JADX INFO: renamed from: c */
        public final void m5876c() {
            RecyclerView.this.removeCallbacks(this);
            C0762c1.m4003g0(RecyclerView.this, this);
        }

        /* JADX INFO: renamed from: d */
        public void m5877d() {
            if (this.f5107e) {
                this.f5108f = true;
            } else {
                m5876c();
            }
        }

        /* JADX INFO: renamed from: e */
        public void m5878e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = m5874a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.f5106d != interpolator) {
                this.f5106d = interpolator;
                this.f5105c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f5104b = 0;
            this.f5103a = 0;
            RecyclerView.this.setScrollState(2);
            this.f5105c.startScroll(0, 0, i10, i11, i13);
            m5877d();
        }

        /* JADX INFO: renamed from: f */
        public void m5879f() {
            RecyclerView.this.removeCallbacks(this);
            this.f5105c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mLayout == null) {
                m5879f();
                return;
            }
            this.f5108f = false;
            this.f5107e = true;
            recyclerView.consumePendingUpdateOperations();
            OverScroller overScroller = this.f5105c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f5103a;
                int i14 = currY - this.f5104b;
                this.f5103a = currX;
                this.f5104b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.dispatchNestedPreScroll(i13, i14, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.mReusableIntPair;
                    i13 -= iArr2[0];
                    i14 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.considerReleasingGlowsOnScroll(i13, i14);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.mAdapter != null) {
                    int[] iArr3 = recyclerView3.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.scrollStep(i13, i14, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.mReusableIntPair;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    i13 -= i15;
                    i14 -= i16;
                    AbstractC1144z abstractC1144z = recyclerView4.mLayout.mSmoothScroller;
                    if (abstractC1144z != null && !abstractC1144z.isPendingInitialRun() && abstractC1144z.isRunning()) {
                        int iM5868b = RecyclerView.this.mState.m5868b();
                        if (iM5868b == 0) {
                            abstractC1144z.stop();
                        } else if (abstractC1144z.getTargetPosition() >= iM5868b) {
                            abstractC1144z.setTargetPosition(iM5868b - 1);
                            abstractC1144z.onAnimation(i15, i16);
                        } else {
                            abstractC1144z.onAnimation(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = i13;
                int i18 = i14;
                if (!RecyclerView.this.mItemDecorations.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.mReusableIntPair;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.dispatchNestedScroll(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.mReusableIntPair;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.dispatchOnScrolled(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                AbstractC1144z abstractC1144z2 = RecyclerView.this.mLayout.mSmoothScroller;
                if ((abstractC1144z2 == null || !abstractC1144z2.isPendingInitialRun()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.absorbGlows(i12, currVelocity);
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                        RecyclerView.this.mPrefetchRegistry.m6313b();
                    }
                } else {
                    m5877d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC1166k runnableC1166k = recyclerView7.mGapWorker;
                    if (runnableC1166k != null) {
                        runnableC1166k.m6307f(recyclerView7, i10, i11);
                    }
                }
            }
            AbstractC1144z abstractC1144z3 = RecyclerView.this.mLayout.mSmoothScroller;
            if (abstractC1144z3 != null && abstractC1144z3.isPendingInitialRun()) {
                abstractC1144z3.onAnimation(0, 0);
            }
            this.f5107e = false;
            if (this.f5108f) {
                m5876c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.stopNestedScroll(1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d */
    public class C1121d implements C1160e0.b {
        public C1121d() {
        }

        @Override // androidx.recyclerview.widget.C1160e0.b
        /* JADX INFO: renamed from: a */
        public void mo5880a(AbstractC1122d0 abstractC1122d0, AbstractC1131m.c cVar, AbstractC1131m.c cVar2) {
            RecyclerView.this.animateAppearance(abstractC1122d0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C1160e0.b
        /* JADX INFO: renamed from: b */
        public void mo5881b(AbstractC1122d0 abstractC1122d0) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mLayout.removeAndRecycleView(abstractC1122d0.itemView, recyclerView.mRecycler);
        }

        @Override // androidx.recyclerview.widget.C1160e0.b
        /* JADX INFO: renamed from: c */
        public void mo5882c(AbstractC1122d0 abstractC1122d0, AbstractC1131m.c cVar, AbstractC1131m.c cVar2) {
            RecyclerView.this.mRecycler.m5977K(abstractC1122d0);
            RecyclerView.this.animateDisappearance(abstractC1122d0, cVar, cVar2);
        }

        @Override // androidx.recyclerview.widget.C1160e0.b
        /* JADX INFO: renamed from: d */
        public void mo5883d(AbstractC1122d0 abstractC1122d0, AbstractC1131m.c cVar, AbstractC1131m.c cVar2) {
            abstractC1122d0.setIsRecyclable(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mDataSetHasChangedAfterLayout) {
                if (recyclerView.mItemAnimator.mo5915b(abstractC1122d0, abstractC1122d0, cVar, cVar2)) {
                    RecyclerView.this.postAnimationRunner();
                }
            } else if (recyclerView.mItemAnimator.mo5917d(abstractC1122d0, cVar, cVar2)) {
                RecyclerView.this.postAnimationRunner();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d0 */
    public static abstract class AbstractC1122d0 {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        AbstractC1126h<? extends AbstractC1122d0> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        AbstractC1122d0 mShadowedHolder = null;
        AbstractC1122d0 mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        C1141w mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public AbstractC1122d0(View view) {
            if (view != null) {
                this.itemView = view;
            } else {
                C16412h0.m82600a("itemView may not be null");
                throw null;
            }
        }

        private void createPayloadsIfNeeded() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }

        public void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                createPayloadsIfNeeded();
                this.mPayloads.add(obj);
            }
        }

        public void addFlags(int i10) {
            this.mFlags = i10 | this.mFlags;
        }

        public void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        public void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        public void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        public void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        public boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && C0762c1.m3980Q(this.itemView);
        }

        public void flagRemovedAndOffsetPosition(int i10, int i11, boolean z10) {
            addFlags(8);
            offsetPosition(i11, z10);
            this.mPosition = i10;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.getAdapterPositionInRecyclerView(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final AbstractC1126h<? extends AbstractC1122d0> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            AbstractC1126h adapter;
            int adapterPositionInRecyclerView;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (adapterPositionInRecyclerView = this.mOwnerRecyclerView.getAdapterPositionInRecyclerView(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, adapterPositionInRecyclerView);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i10 = this.mPreLayoutPosition;
            return i10 == -1 ? this.mPosition : i10;
        }

        public List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        public boolean hasAnyOfTheFlags(int i10) {
            return (i10 & this.mFlags) != 0;
        }

        public boolean isAdapterPositionUnknown() {
            return (this.mFlags & 512) != 0 || isInvalid();
        }

        public boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !C0762c1.m3980Q(this.itemView);
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        public boolean isScrap() {
            return this.mScrapContainer != null;
        }

        public boolean isTmpDetached() {
            return (this.mFlags & 256) != 0;
        }

        public boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        public boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        public void offsetPosition(int i10, boolean z10) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z10) {
                this.mPreLayoutPosition += i10;
            }
            this.mPosition += i10;
            if (this.itemView.getLayoutParams() != null) {
                ((C1135q) this.itemView.getLayoutParams()).f5137c = true;
            }
        }

        public void onEnteredHiddenState(RecyclerView recyclerView) {
            int i10 = this.mPendingAccessibilityState;
            if (i10 != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i10;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = C0762c1.m4038y(this.itemView);
            }
            recyclerView.setChildImportantForAccessibilityInternal(this, 4);
        }

        public void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.setChildImportantForAccessibilityInternal(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.clearNestedRecyclerViewIfNotNested(this);
        }

        public void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        public void setFlags(int i10, int i11) {
            this.mFlags = (i10 & i11) | (this.mFlags & (~i11));
        }

        public final void setIsRecyclable(boolean z10) {
            int i10 = this.mIsRecyclableCount;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.mIsRecyclableCount = i11;
            if (i11 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i11 == 1) {
                this.mFlags |= 16;
            } else if (z10 && i11 == 0) {
                this.mFlags &= -17;
            }
        }

        public void setScrapContainer(C1141w c1141w, boolean z10) {
            this.mScrapContainer = c1141w;
            this.mInChangeScrap = z10;
        }

        public boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public void stopIgnoring() {
            this.mFlags &= ErrorCode.ERR_ENC_FAILURE;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb2.append(" scrap ");
                sb2.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb2.append(" invalid");
            }
            if (!isBound()) {
                sb2.append(" unbound");
            }
            if (needsUpdate()) {
                sb2.append(" update");
            }
            if (isRemoved()) {
                sb2.append(" removed");
            }
            if (shouldIgnore()) {
                sb2.append(" ignored");
            }
            if (isTmpDetached()) {
                sb2.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb2.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb2.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        public void unScrap() {
            this.mScrapContainer.m5977K(this);
        }

        public boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e */
    public class C1123e implements C1161f.b {
        public C1123e() {
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: a */
        public View mo5884a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: b */
        public void mo5885b(View view) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: c */
        public int mo5886c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: d */
        public AbstractC1122d0 mo5887d(View view) {
            return RecyclerView.getChildViewHolderInt(view);
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: e */
        public void mo5888e(int i10) {
            AbstractC1122d0 childViewHolderInt;
            View viewMo5884a = mo5884a(i10);
            if (viewMo5884a != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(viewMo5884a)) != null) {
                if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                    sb2.append(childViewHolderInt);
                    C1178w.m6392a(sb2, RecyclerView.this.exceptionLabel());
                    return;
                }
                childViewHolderInt.addFlags(256);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: f */
        public void mo5889f(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.dispatchChildAttached(view);
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: g */
        public void mo5890g() {
            int iMo5886c = mo5886c();
            for (int i10 = 0; i10 < iMo5886c; i10++) {
                View viewMo5884a = mo5884a(i10);
                RecyclerView.this.dispatchChildDetached(viewMo5884a);
                viewMo5884a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: h */
        public int mo5891h(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: i */
        public void mo5892i(View view) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: j */
        public void mo5893j(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.C1161f.b
        /* JADX INFO: renamed from: k */
        public void mo5894k(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                    StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                    sb2.append(childViewHolderInt);
                    C1178w.m6392a(sb2, RecyclerView.this.exceptionLabel());
                    return;
                }
                childViewHolderInt.clearTmpDetachFlag();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f */
    public class C1124f implements C1151a.a {
        public C1124f() {
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: a */
        public void mo5895a(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForMove(i10, i11);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: b */
        public void mo5896b(C1151a.b bVar) {
            m5903i(bVar);
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: c */
        public void mo5897c(C1151a.b bVar) {
            m5903i(bVar);
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: d */
        public void mo5898d(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForRemove(i10, i11, false);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: e */
        public void mo5899e(int i10, int i11, Object obj) {
            RecyclerView.this.viewRangeUpdate(i10, i11, obj);
            RecyclerView.this.mItemsChanged = true;
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: f */
        public AbstractC1122d0 mo5900f(int i10) {
            AbstractC1122d0 abstractC1122d0FindViewHolderForPosition = RecyclerView.this.findViewHolderForPosition(i10, true);
            if (abstractC1122d0FindViewHolderForPosition == null || RecyclerView.this.mChildHelper.m6229n(abstractC1122d0FindViewHolderForPosition.itemView)) {
                return null;
            }
            return abstractC1122d0FindViewHolderForPosition;
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: g */
        public void mo5901g(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForInsert(i10, i11);
            RecyclerView.this.mItemsAddedOrRemoved = true;
        }

        @Override // androidx.recyclerview.widget.C1151a.a
        /* JADX INFO: renamed from: h */
        public void mo5902h(int i10, int i11) {
            RecyclerView.this.offsetPositionRecordsForRemove(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mItemsAddedOrRemoved = true;
            recyclerView.mState.f5088d += i11;
        }

        /* JADX INFO: renamed from: i */
        public void m5903i(C1151a.b bVar) {
            int i10 = bVar.f5215a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.mLayout.onItemsAdded(recyclerView, bVar.f5216b, bVar.f5218d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.mLayout.onItemsRemoved(recyclerView2, bVar.f5216b, bVar.f5218d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.mLayout.onItemsUpdated(recyclerView3, bVar.f5216b, bVar.f5218d, bVar.f5217c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.mLayout.onItemsMoved(recyclerView4, bVar.f5216b, bVar.f5218d, 1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$g */
    public static /* synthetic */ class C1125g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5113a;

        static {
            int[] iArr = new int[AbstractC1126h.a.values().length];
            f5113a = iArr;
            try {
                iArr[AbstractC1126h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5113a[AbstractC1126h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$i */
    public static class C1127i extends Observable<AbstractC1128j> {
        /* JADX INFO: renamed from: a */
        public boolean m5904a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* JADX INFO: renamed from: b */
        public void m5905b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1128j) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m5906c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1128j) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i10, i11, 1);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m5907d(int i10, int i11) {
            m5908e(i10, i11, null);
        }

        /* JADX INFO: renamed from: e */
        public void m5908e(int i10, int i11, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1128j) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i10, i11, obj);
            }
        }

        /* JADX INFO: renamed from: f */
        public void m5909f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1128j) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i10, i11);
            }
        }

        /* JADX INFO: renamed from: g */
        public void m5910g(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1128j) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i10, i11);
            }
        }

        /* JADX INFO: renamed from: h */
        public void m5911h() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AbstractC1128j) ((Observable) this).mObservers.get(size)).onStateRestorationPolicyChanged();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$k */
    public interface InterfaceC1129k {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$l */
    public static class C1130l {
        /* JADX INFO: renamed from: a */
        public EdgeEffect m5912a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m */
    public static abstract class AbstractC1131m {

        /* JADX INFO: renamed from: a */
        public b f5118a = null;

        /* JADX INFO: renamed from: b */
        public ArrayList<a> f5119b = new ArrayList<>();

        /* JADX INFO: renamed from: c */
        public long f5120c = 120;

        /* JADX INFO: renamed from: d */
        public long f5121d = 120;

        /* JADX INFO: renamed from: e */
        public long f5122e = 250;

        /* JADX INFO: renamed from: f */
        public long f5123f = 250;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m$a */
        public interface a {
            /* JADX INFO: renamed from: a */
            void m5936a();
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m$b */
        public interface b {
            /* JADX INFO: renamed from: a */
            void mo5937a(AbstractC1122d0 abstractC1122d0);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m$c */
        public static class c {

            /* JADX INFO: renamed from: a */
            public int f5124a;

            /* JADX INFO: renamed from: b */
            public int f5125b;

            /* JADX INFO: renamed from: c */
            public int f5126c;

            /* JADX INFO: renamed from: d */
            public int f5127d;

            /* JADX INFO: renamed from: a */
            public c m5938a(AbstractC1122d0 abstractC1122d0) {
                return m5939b(abstractC1122d0, 0);
            }

            /* JADX INFO: renamed from: b */
            public c m5939b(AbstractC1122d0 abstractC1122d0, int i10) {
                View view = abstractC1122d0.itemView;
                this.f5124a = view.getLeft();
                this.f5125b = view.getTop();
                this.f5126c = view.getRight();
                this.f5127d = view.getBottom();
                return this;
            }
        }

        /* JADX INFO: renamed from: e */
        public static int m5913e(AbstractC1122d0 abstractC1122d0) {
            int i10 = abstractC1122d0.mFlags;
            int i11 = i10 & 14;
            if (abstractC1122d0.isInvalid()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int oldPosition = abstractC1122d0.getOldPosition();
                int absoluteAdapterPosition = abstractC1122d0.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i11 | 2048;
                }
            }
            return i11;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo5914a(AbstractC1122d0 abstractC1122d0, c cVar, c cVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo5915b(AbstractC1122d0 abstractC1122d0, AbstractC1122d0 abstractC1122d1, c cVar, c cVar2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo5916c(AbstractC1122d0 abstractC1122d0, c cVar, c cVar2);

        /* JADX INFO: renamed from: d */
        public abstract boolean mo5917d(AbstractC1122d0 abstractC1122d0, c cVar, c cVar2);

        /* JADX INFO: renamed from: f */
        public abstract boolean mo5918f(AbstractC1122d0 abstractC1122d0);

        /* JADX INFO: renamed from: g */
        public boolean mo5919g(AbstractC1122d0 abstractC1122d0, List<Object> list) {
            return mo5918f(abstractC1122d0);
        }

        /* JADX INFO: renamed from: h */
        public final void m5920h(AbstractC1122d0 abstractC1122d0) {
            m5931s(abstractC1122d0);
            b bVar = this.f5118a;
            if (bVar != null) {
                bVar.mo5937a(abstractC1122d0);
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m5921i() {
            int size = this.f5119b.size();
            int i10 = 0;
            while (true) {
                ArrayList<a> arrayList = this.f5119b;
                if (i10 >= size) {
                    arrayList.clear();
                    return;
                } else {
                    arrayList.get(i10).m5936a();
                    i10++;
                }
            }
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo5922j(AbstractC1122d0 abstractC1122d0);

        /* JADX INFO: renamed from: k */
        public abstract void mo5923k();

        /* JADX INFO: renamed from: l */
        public long m5924l() {
            return this.f5120c;
        }

        /* JADX INFO: renamed from: m */
        public long m5925m() {
            return this.f5123f;
        }

        /* JADX INFO: renamed from: n */
        public long m5926n() {
            return this.f5122e;
        }

        /* JADX INFO: renamed from: o */
        public long m5927o() {
            return this.f5121d;
        }

        /* JADX INFO: renamed from: p */
        public abstract boolean mo5928p();

        /* JADX INFO: renamed from: q */
        public final boolean m5929q(a aVar) {
            boolean zMo5928p = mo5928p();
            if (aVar != null) {
                if (!zMo5928p) {
                    aVar.m5936a();
                    return zMo5928p;
                }
                this.f5119b.add(aVar);
            }
            return zMo5928p;
        }

        /* JADX INFO: renamed from: r */
        public c m5930r() {
            return new c();
        }

        /* JADX INFO: renamed from: s */
        public void m5931s(AbstractC1122d0 abstractC1122d0) {
        }

        /* JADX INFO: renamed from: t */
        public c m5932t(C1116a0 c1116a0, AbstractC1122d0 abstractC1122d0) {
            return m5930r().m5938a(abstractC1122d0);
        }

        /* JADX INFO: renamed from: u */
        public c m5933u(C1116a0 c1116a0, AbstractC1122d0 abstractC1122d0, int i10, List<Object> list) {
            return m5930r().m5938a(abstractC1122d0);
        }

        /* JADX INFO: renamed from: v */
        public abstract void mo5934v();

        /* JADX INFO: renamed from: w */
        public void m5935w(b bVar) {
            this.f5118a = bVar;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n */
    public class C1132n implements AbstractC1131m.b {
        public C1132n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1131m.b
        /* JADX INFO: renamed from: a */
        public void mo5937a(AbstractC1122d0 abstractC1122d0) {
            abstractC1122d0.setIsRecyclable(true);
            if (abstractC1122d0.mShadowedHolder != null && abstractC1122d0.mShadowingHolder == null) {
                abstractC1122d0.mShadowedHolder = null;
            }
            abstractC1122d0.mShadowingHolder = null;
            if (abstractC1122d0.shouldBeKeptAsChild() || RecyclerView.this.removeAnimatingView(abstractC1122d0.itemView) || !abstractC1122d0.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC1122d0.itemView, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$r */
    public interface InterfaceC1136r {
        /* JADX INFO: renamed from: a */
        void mo5952a(View view);

        /* JADX INFO: renamed from: b */
        void mo5953b(View view);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$s */
    public static abstract class AbstractC1137s {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo5954a(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$t */
    public interface InterfaceC1138t {
        boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);

        void onRequestDisallowInterceptTouchEvent(boolean z10);

        void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$u */
    public static abstract class AbstractC1139u {
        public void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        }

        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$v */
    public static class C1140v {

        /* JADX INFO: renamed from: a */
        public SparseArray<a> f5139a = new SparseArray<>();

        /* JADX INFO: renamed from: b */
        public int f5140b = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$v$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public final ArrayList<AbstractC1122d0> f5141a = new ArrayList<>();

            /* JADX INFO: renamed from: b */
            public int f5142b = 5;

            /* JADX INFO: renamed from: c */
            public long f5143c = 0;

            /* JADX INFO: renamed from: d */
            public long f5144d = 0;
        }

        /* JADX INFO: renamed from: a */
        public void m5955a() {
            this.f5140b++;
        }

        /* JADX INFO: renamed from: b */
        public void m5956b() {
            for (int i10 = 0; i10 < this.f5139a.size(); i10++) {
                this.f5139a.valueAt(i10).f5141a.clear();
            }
        }

        /* JADX INFO: renamed from: c */
        public void m5957c() {
            this.f5140b--;
        }

        /* JADX INFO: renamed from: d */
        public void m5958d(int i10, long j10) {
            a aVarM5961g = m5961g(i10);
            aVarM5961g.f5144d = m5964j(aVarM5961g.f5144d, j10);
        }

        /* JADX INFO: renamed from: e */
        public void m5959e(int i10, long j10) {
            a aVarM5961g = m5961g(i10);
            aVarM5961g.f5143c = m5964j(aVarM5961g.f5143c, j10);
        }

        /* JADX INFO: renamed from: f */
        public AbstractC1122d0 m5960f(int i10) {
            a aVar = this.f5139a.get(i10);
            if (aVar == null || aVar.f5141a.isEmpty()) {
                return null;
            }
            ArrayList<AbstractC1122d0> arrayList = aVar.f5141a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!arrayList.get(size).isAttachedToTransitionOverlay()) {
                    return arrayList.remove(size);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public final a m5961g(int i10) {
            a aVar = this.f5139a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f5139a.put(i10, aVar2);
            return aVar2;
        }

        /* JADX INFO: renamed from: h */
        public void m5962h(AbstractC1126h abstractC1126h, AbstractC1126h abstractC1126h2, boolean z10) {
            if (abstractC1126h != null) {
                m5957c();
            }
            if (!z10 && this.f5140b == 0) {
                m5956b();
            }
            if (abstractC1126h2 != null) {
                m5955a();
            }
        }

        /* JADX INFO: renamed from: i */
        public void m5963i(AbstractC1122d0 abstractC1122d0) {
            int itemViewType = abstractC1122d0.getItemViewType();
            ArrayList<AbstractC1122d0> arrayList = m5961g(itemViewType).f5141a;
            if (this.f5139a.get(itemViewType).f5142b <= arrayList.size()) {
                return;
            }
            abstractC1122d0.resetInternal();
            arrayList.add(abstractC1122d0);
        }

        /* JADX INFO: renamed from: j */
        public long m5964j(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        /* JADX INFO: renamed from: k */
        public boolean m5965k(int i10, long j10, long j11) {
            long j12 = m5961g(i10).f5144d;
            return j12 == 0 || j10 + j12 < j11;
        }

        /* JADX INFO: renamed from: l */
        public boolean m5966l(int i10, long j10, long j11) {
            long j12 = m5961g(i10).f5143c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$w */
    public final class C1141w {

        /* JADX INFO: renamed from: a */
        public final ArrayList<AbstractC1122d0> f5145a;

        /* JADX INFO: renamed from: b */
        public ArrayList<AbstractC1122d0> f5146b;

        /* JADX INFO: renamed from: c */
        public final ArrayList<AbstractC1122d0> f5147c;

        /* JADX INFO: renamed from: d */
        public final List<AbstractC1122d0> f5148d;

        /* JADX INFO: renamed from: e */
        public int f5149e;

        /* JADX INFO: renamed from: f */
        public int f5150f;

        /* JADX INFO: renamed from: g */
        public C1140v f5151g;

        public C1141w() {
            ArrayList<AbstractC1122d0> arrayList = new ArrayList<>();
            this.f5145a = arrayList;
            this.f5146b = null;
            this.f5147c = new ArrayList<>();
            this.f5148d = Collections.unmodifiableList(arrayList);
            this.f5149e = 2;
            this.f5150f = 2;
        }

        /* JADX INFO: renamed from: A */
        public void m5967A() {
            for (int size = this.f5147c.size() - 1; size >= 0; size--) {
                m5968B(size);
            }
            this.f5147c.clear();
            if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                RecyclerView.this.mPrefetchRegistry.m6313b();
            }
        }

        /* JADX INFO: renamed from: B */
        public void m5968B(int i10) {
            m5981a(this.f5147c.get(i10), true);
            this.f5147c.remove(i10);
        }

        /* JADX INFO: renamed from: C */
        public void m5969C(View view) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else if (childViewHolderInt.wasReturnedFromScrap()) {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            m5970D(childViewHolderInt);
            if (RecyclerView.this.mItemAnimator == null || childViewHolderInt.isRecyclable()) {
                return;
            }
            RecyclerView.this.mItemAnimator.mo5922j(childViewHolderInt);
        }

        /* JADX INFO: renamed from: D */
        public void m5970D(AbstractC1122d0 abstractC1122d0) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (abstractC1122d0.isScrap() || abstractC1122d0.itemView.getParent() != null) {
                StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(abstractC1122d0.isScrap());
                sb2.append(" isAttached:");
                sb2.append(abstractC1122d0.itemView.getParent() != null);
                sb2.append(RecyclerView.this.exceptionLabel());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (abstractC1122d0.isTmpDetached()) {
                StringBuilder sb3 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
                sb3.append(abstractC1122d0);
                C1178w.m6392a(sb3, RecyclerView.this.exceptionLabel());
                return;
            }
            if (abstractC1122d0.shouldIgnore()) {
                C18229i.m88596a("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.", RecyclerView.this.exceptionLabel());
                return;
            }
            boolean zDoesTransientStatePreventRecycling = abstractC1122d0.doesTransientStatePreventRecycling();
            AbstractC1126h abstractC1126h = RecyclerView.this.mAdapter;
            if ((abstractC1126h != null && zDoesTransientStatePreventRecycling && abstractC1126h.onFailedToRecycleView(abstractC1122d0)) || abstractC1122d0.isRecyclable()) {
                if (this.f5150f <= 0 || abstractC1122d0.hasAnyOfTheFlags(526)) {
                    z10 = false;
                } else {
                    int size = this.f5147c.size();
                    if (size >= this.f5150f && size > 0) {
                        m5968B(0);
                        size--;
                    }
                    if (RecyclerView.ALLOW_THREAD_GAP_WORK && size > 0 && !RecyclerView.this.mPrefetchRegistry.m6315d(abstractC1122d0.mPosition)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.mPrefetchRegistry.m6315d(this.f5147c.get(i10).mPosition)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f5147c.add(size, abstractC1122d0);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    m5981a(abstractC1122d0, true);
                }
                z11 = z10;
            } else {
                z12 = false;
            }
            RecyclerView.this.mViewInfoStore.m6212q(abstractC1122d0);
            if (z11 || z12 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            abstractC1122d0.mBindingAdapter = null;
            abstractC1122d0.mOwnerRecyclerView = null;
        }

        /* JADX INFO: renamed from: E */
        public void m5971E(View view) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.hasAnyOfTheFlags(12) && childViewHolderInt.isUpdated() && !RecyclerView.this.canReuseUpdatedViewHolder(childViewHolderInt)) {
                if (this.f5146b == null) {
                    this.f5146b = new ArrayList<>();
                }
                childViewHolderInt.setScrapContainer(this, true);
                this.f5146b.add(childViewHolderInt);
                return;
            }
            if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !RecyclerView.this.mAdapter.hasStableIds()) {
                C18229i.m88596a("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.", RecyclerView.this.exceptionLabel());
            } else {
                childViewHolderInt.setScrapContainer(this, false);
                this.f5145a.add(childViewHolderInt);
            }
        }

        /* JADX INFO: renamed from: F */
        public void m5972F(C1140v c1140v) {
            C1140v c1140v2 = this.f5151g;
            if (c1140v2 != null) {
                c1140v2.m5957c();
            }
            this.f5151g = c1140v;
            if (c1140v == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f5151g.m5955a();
        }

        /* JADX INFO: renamed from: G */
        public void m5973G(AbstractC1118b0 abstractC1118b0) {
        }

        /* JADX INFO: renamed from: H */
        public void m5974H(int i10) {
            this.f5149e = i10;
            m5978L();
        }

        /* JADX INFO: renamed from: I */
        public final boolean m5975I(AbstractC1122d0 abstractC1122d0, int i10, int i11, long j10) {
            abstractC1122d0.mBindingAdapter = null;
            abstractC1122d0.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = abstractC1122d0.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 != RecyclerView.FOREVER_NS && !this.f5151g.m5965k(itemViewType, nanoTime, j10)) {
                return false;
            }
            RecyclerView.this.mAdapter.bindViewHolder(abstractC1122d0, i10);
            this.f5151g.m5958d(abstractC1122d0.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            m5982b(abstractC1122d0);
            if (!RecyclerView.this.mState.m5871e()) {
                return true;
            }
            abstractC1122d0.mPreLayoutPosition = i11;
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:67:0x0147  */
        /* JADX WARN: Code duplicated, block: B:73:0x0173  */
        /* JADX WARN: Code duplicated, block: B:75:0x0179  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a0  */
        /* JADX WARN: Code duplicated, block: B:85:0x01ac  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b2  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c0  */
        /* JADX WARN: Code duplicated, block: B:91:0x01c6 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:93:0x01c9  */
        /* JADX INFO: renamed from: J */
        public AbstractC1122d0 m5976J(int i10, boolean z10, long j10) {
            AbstractC1122d0 abstractC1122d0CreateViewHolder;
            boolean z11;
            AbstractC1122d0 abstractC1122d0;
            boolean z12;
            boolean zM5975I;
            ViewGroup.LayoutParams layoutParams;
            RecyclerView recyclerView;
            C1135q c1135q;
            int iM6125m;
            RecyclerView recyclerViewFindNestedRecyclerView;
            if (i10 < 0 || i10 >= RecyclerView.this.mState.m5868b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.mState.m5868b() + RecyclerView.this.exceptionLabel());
            }
            if (RecyclerView.this.mState.m5871e()) {
                abstractC1122d0CreateViewHolder = m5989i(i10);
                if (abstractC1122d0CreateViewHolder != null) {
                    z11 = true;
                }
                if (abstractC1122d0CreateViewHolder == null && (abstractC1122d0CreateViewHolder = m5994n(i10, z10)) != null) {
                    if (m5979M(abstractC1122d0CreateViewHolder)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            abstractC1122d0CreateViewHolder.addFlags(4);
                            if (abstractC1122d0CreateViewHolder.isScrap()) {
                                RecyclerView.this.removeDetachedView(abstractC1122d0CreateViewHolder.itemView, false);
                                abstractC1122d0CreateViewHolder.unScrap();
                            } else if (abstractC1122d0CreateViewHolder.wasReturnedFromScrap()) {
                                abstractC1122d0CreateViewHolder.clearReturnedFromScrapFlag();
                            }
                            m5970D(abstractC1122d0CreateViewHolder);
                        }
                        abstractC1122d0CreateViewHolder = null;
                    }
                }
                if (abstractC1122d0CreateViewHolder == null) {
                    iM6125m = RecyclerView.this.mAdapterHelper.m6125m(i10);
                    if (iM6125m >= 0 || iM6125m >= RecyclerView.this.mAdapter.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM6125m + ").state:" + RecyclerView.this.mState.m5868b() + RecyclerView.this.exceptionLabel());
                    }
                    int itemViewType = RecyclerView.this.mAdapter.getItemViewType(iM6125m);
                    if (RecyclerView.this.mAdapter.hasStableIds() && (abstractC1122d0CreateViewHolder = m5993m(RecyclerView.this.mAdapter.getItemId(iM6125m), itemViewType, z10)) != null) {
                        abstractC1122d0CreateViewHolder.mPosition = iM6125m;
                        z11 = true;
                    }
                    if (abstractC1122d0CreateViewHolder == null) {
                        AbstractC1122d0 abstractC1122d0M5960f = m5990j().m5960f(itemViewType);
                        if (abstractC1122d0M5960f != null) {
                            abstractC1122d0M5960f.resetInternal();
                            if (RecyclerView.FORCE_INVALIDATE_DISPLAY_LIST) {
                                m5999s(abstractC1122d0M5960f);
                            }
                        }
                        abstractC1122d0CreateViewHolder = abstractC1122d0M5960f;
                    }
                    if (abstractC1122d0CreateViewHolder == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != RecyclerView.FOREVER_NS && !this.f5151g.m5966l(itemViewType, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView2 = RecyclerView.this;
                        abstractC1122d0CreateViewHolder = recyclerView2.mAdapter.createViewHolder(recyclerView2, itemViewType);
                        if (RecyclerView.ALLOW_THREAD_GAP_WORK && (recyclerViewFindNestedRecyclerView = RecyclerView.findNestedRecyclerView(abstractC1122d0CreateViewHolder.itemView)) != null) {
                            abstractC1122d0CreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewFindNestedRecyclerView);
                        }
                        this.f5151g.m5959e(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                    }
                }
                abstractC1122d0 = abstractC1122d0CreateViewHolder;
                z12 = z11;
                if (z12 && !RecyclerView.this.mState.m5871e() && abstractC1122d0.hasAnyOfTheFlags(8192)) {
                    abstractC1122d0.setFlags(0, 8192);
                    if (RecyclerView.this.mState.f5095k) {
                        int iM5913e = AbstractC1131m.m5913e(abstractC1122d0) | 4096;
                        RecyclerView recyclerView3 = RecyclerView.this;
                        RecyclerView.this.recordAnimationInfoIfBouncedHiddenView(abstractC1122d0, recyclerView3.mItemAnimator.m5933u(recyclerView3.mState, abstractC1122d0, iM5913e, abstractC1122d0.getUnmodifiedPayloads()));
                    }
                }
                if (RecyclerView.this.mState.m5871e() || !abstractC1122d0.isBound()) {
                    if (abstractC1122d0.isBound() || abstractC1122d0.needsUpdate() || abstractC1122d0.isInvalid()) {
                        zM5975I = m5975I(abstractC1122d0, RecyclerView.this.mAdapterHelper.m6125m(i10), i10, j10);
                    }
                    layoutParams = abstractC1122d0.itemView.getLayoutParams();
                    recyclerView = RecyclerView.this;
                    if (layoutParams == null) {
                        c1135q = (C1135q) recyclerView.generateDefaultLayoutParams();
                        abstractC1122d0.itemView.setLayoutParams(c1135q);
                    } else if (recyclerView.checkLayoutParams(layoutParams)) {
                        c1135q = (C1135q) layoutParams;
                    } else {
                        c1135q = (C1135q) RecyclerView.this.generateLayoutParams(layoutParams);
                        abstractC1122d0.itemView.setLayoutParams(c1135q);
                    }
                    c1135q.f5135a = abstractC1122d0;
                    c1135q.f5138d = !z12 && zM5975I;
                    return abstractC1122d0;
                }
                abstractC1122d0.mPreLayoutPosition = i10;
                zM5975I = false;
                layoutParams = abstractC1122d0.itemView.getLayoutParams();
                recyclerView = RecyclerView.this;
                if (layoutParams == null) {
                    c1135q = (C1135q) recyclerView.generateDefaultLayoutParams();
                    abstractC1122d0.itemView.setLayoutParams(c1135q);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    c1135q = (C1135q) RecyclerView.this.generateLayoutParams(layoutParams);
                    abstractC1122d0.itemView.setLayoutParams(c1135q);
                } else {
                    c1135q = (C1135q) layoutParams;
                }
                c1135q.f5135a = abstractC1122d0;
                c1135q.f5138d = !z12 && zM5975I;
                return abstractC1122d0;
            }
            abstractC1122d0CreateViewHolder = null;
            z11 = false;
            if (abstractC1122d0CreateViewHolder == null) {
                if (m5979M(abstractC1122d0CreateViewHolder)) {
                    if (!z10) {
                        abstractC1122d0CreateViewHolder.addFlags(4);
                        if (abstractC1122d0CreateViewHolder.isScrap()) {
                            RecyclerView.this.removeDetachedView(abstractC1122d0CreateViewHolder.itemView, false);
                            abstractC1122d0CreateViewHolder.unScrap();
                        } else if (abstractC1122d0CreateViewHolder.wasReturnedFromScrap()) {
                            abstractC1122d0CreateViewHolder.clearReturnedFromScrapFlag();
                        }
                        m5970D(abstractC1122d0CreateViewHolder);
                    }
                    abstractC1122d0CreateViewHolder = null;
                } else {
                    z11 = true;
                }
            }
            if (abstractC1122d0CreateViewHolder == null) {
                iM6125m = RecyclerView.this.mAdapterHelper.m6125m(i10);
                if (iM6125m >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM6125m + ").state:" + RecyclerView.this.mState.m5868b() + RecyclerView.this.exceptionLabel());
            }
            abstractC1122d0 = abstractC1122d0CreateViewHolder;
            z12 = z11;
            if (z12) {
                abstractC1122d0.setFlags(0, 8192);
                if (RecyclerView.this.mState.f5095k) {
                    int iM5913e2 = AbstractC1131m.m5913e(abstractC1122d0) | 4096;
                    RecyclerView recyclerView4 = RecyclerView.this;
                    RecyclerView.this.recordAnimationInfoIfBouncedHiddenView(abstractC1122d0, recyclerView4.mItemAnimator.m5933u(recyclerView4.mState, abstractC1122d0, iM5913e2, abstractC1122d0.getUnmodifiedPayloads()));
                }
            }
            if (RecyclerView.this.mState.m5871e()) {
                if (abstractC1122d0.isBound()) {
                }
                zM5975I = m5975I(abstractC1122d0, RecyclerView.this.mAdapterHelper.m6125m(i10), i10, j10);
            } else {
                if (abstractC1122d0.isBound()) {
                }
                zM5975I = m5975I(abstractC1122d0, RecyclerView.this.mAdapterHelper.m6125m(i10), i10, j10);
            }
            layoutParams = abstractC1122d0.itemView.getLayoutParams();
            recyclerView = RecyclerView.this;
            if (layoutParams == null) {
                c1135q = (C1135q) recyclerView.generateDefaultLayoutParams();
                abstractC1122d0.itemView.setLayoutParams(c1135q);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                c1135q = (C1135q) RecyclerView.this.generateLayoutParams(layoutParams);
                abstractC1122d0.itemView.setLayoutParams(c1135q);
            } else {
                c1135q = (C1135q) layoutParams;
            }
            c1135q.f5135a = abstractC1122d0;
            c1135q.f5138d = !z12 && zM5975I;
            return abstractC1122d0;
        }

        /* JADX INFO: renamed from: K */
        public void m5977K(AbstractC1122d0 abstractC1122d0) {
            if (abstractC1122d0.mInChangeScrap) {
                this.f5146b.remove(abstractC1122d0);
            } else {
                this.f5145a.remove(abstractC1122d0);
            }
            abstractC1122d0.mScrapContainer = null;
            abstractC1122d0.mInChangeScrap = false;
            abstractC1122d0.clearReturnedFromScrapFlag();
        }

        /* JADX INFO: renamed from: L */
        public void m5978L() {
            AbstractC1134p abstractC1134p = RecyclerView.this.mLayout;
            this.f5150f = this.f5149e + (abstractC1134p != null ? abstractC1134p.mPrefetchMaxCountObserved : 0);
            for (int size = this.f5147c.size() - 1; size >= 0 && this.f5147c.size() > this.f5150f; size--) {
                m5968B(size);
            }
        }

        /* JADX INFO: renamed from: M */
        public boolean m5979M(AbstractC1122d0 abstractC1122d0) {
            if (abstractC1122d0.isRemoved()) {
                return RecyclerView.this.mState.m5871e();
            }
            int i10 = abstractC1122d0.mPosition;
            if (i10 < 0 || i10 >= RecyclerView.this.mAdapter.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC1122d0 + RecyclerView.this.exceptionLabel());
            }
            if (RecyclerView.this.mState.m5871e() || RecyclerView.this.mAdapter.getItemViewType(abstractC1122d0.mPosition) == abstractC1122d0.getItemViewType()) {
                return !RecyclerView.this.mAdapter.hasStableIds() || abstractC1122d0.getItemId() == RecyclerView.this.mAdapter.getItemId(abstractC1122d0.mPosition);
            }
            return false;
        }

        /* JADX INFO: renamed from: N */
        public void m5980N(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f5147c.size() - 1; size >= 0; size--) {
                AbstractC1122d0 abstractC1122d0 = this.f5147c.get(size);
                if (abstractC1122d0 != null && (i12 = abstractC1122d0.mPosition) >= i10 && i12 < i13) {
                    abstractC1122d0.addFlags(2);
                    m5968B(size);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m5981a(AbstractC1122d0 abstractC1122d0, boolean z10) {
            RecyclerView.clearNestedRecyclerViewIfNotNested(abstractC1122d0);
            View view = abstractC1122d0.itemView;
            C1180y c1180y = RecyclerView.this.mAccessibilityDelegate;
            if (c1180y != null) {
                C0750a c0750aM6394n = c1180y.m6394n();
                C0762c1.m4019o0(view, c0750aM6394n instanceof C1180y.a ? ((C1180y.a) c0750aM6394n).m6396n(view) : null);
            }
            if (z10) {
                m5988h(abstractC1122d0);
            }
            abstractC1122d0.mBindingAdapter = null;
            abstractC1122d0.mOwnerRecyclerView = null;
            m5990j().m5963i(abstractC1122d0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5982b(AbstractC1122d0 abstractC1122d0) {
            if (RecyclerView.this.isAccessibilityEnabled()) {
                View view = abstractC1122d0.itemView;
                if (C0762c1.m4038y(view) == 0) {
                    C0762c1.m4037x0(view, 1);
                }
                C1180y c1180y = RecyclerView.this.mAccessibilityDelegate;
                if (c1180y == null) {
                    return;
                }
                C0750a c0750aM6394n = c1180y.m6394n();
                if (c0750aM6394n instanceof C1180y.a) {
                    ((C1180y.a) c0750aM6394n).m6397o(view);
                }
                C0762c1.m4019o0(view, c0750aM6394n);
            }
        }

        /* JADX INFO: renamed from: c */
        public void m5983c(View view, int i10) {
            C1135q c1135q;
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            RecyclerView recyclerView = RecyclerView.this;
            if (childViewHolderInt == null) {
                C18229i.m88596a("The view does not have a ViewHolder. You cannot pass arbitrary views to this method, they should be created by the Adapter", recyclerView.exceptionLabel());
                return;
            }
            int iM6125m = recyclerView.mAdapterHelper.m6125m(i10);
            if (iM6125m < 0 || iM6125m >= RecyclerView.this.mAdapter.getItemCount()) {
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM6125m + ").state:" + RecyclerView.this.mState.m5868b() + RecyclerView.this.exceptionLabel());
            }
            m5975I(childViewHolderInt, iM6125m, i10, RecyclerView.FOREVER_NS);
            ViewGroup.LayoutParams layoutParams = childViewHolderInt.itemView.getLayoutParams();
            RecyclerView recyclerView2 = RecyclerView.this;
            if (layoutParams == null) {
                c1135q = (C1135q) recyclerView2.generateDefaultLayoutParams();
                childViewHolderInt.itemView.setLayoutParams(c1135q);
            } else if (recyclerView2.checkLayoutParams(layoutParams)) {
                c1135q = (C1135q) layoutParams;
            } else {
                c1135q = (C1135q) RecyclerView.this.generateLayoutParams(layoutParams);
                childViewHolderInt.itemView.setLayoutParams(c1135q);
            }
            c1135q.f5137c = true;
            c1135q.f5135a = childViewHolderInt;
            c1135q.f5138d = childViewHolderInt.itemView.getParent() == null;
        }

        /* JADX INFO: renamed from: d */
        public void m5984d() {
            this.f5145a.clear();
            m5967A();
        }

        /* JADX INFO: renamed from: e */
        public void m5985e() {
            int size = this.f5147c.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f5147c.get(i10).clearOldPosition();
            }
            int size2 = this.f5145a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                this.f5145a.get(i11).clearOldPosition();
            }
            ArrayList<AbstractC1122d0> arrayList = this.f5146b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    this.f5146b.get(i12).clearOldPosition();
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public void m5986f() {
            this.f5145a.clear();
            ArrayList<AbstractC1122d0> arrayList = this.f5146b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX INFO: renamed from: g */
        public int m5987g(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.mState.m5868b()) {
                return !RecyclerView.this.mState.m5871e() ? i10 : RecyclerView.this.mAdapterHelper.m6125m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.mState.m5868b() + RecyclerView.this.exceptionLabel());
        }

        /* JADX INFO: renamed from: h */
        public void m5988h(AbstractC1122d0 abstractC1122d0) {
            RecyclerView recyclerView;
            InterfaceC1142x interfaceC1142x = RecyclerView.this.mRecyclerListener;
            if (interfaceC1142x != null) {
                interfaceC1142x.m6007a(abstractC1122d0);
            }
            int size = RecyclerView.this.mRecyclerListeners.size();
            int i10 = 0;
            while (true) {
                recyclerView = RecyclerView.this;
                if (i10 >= size) {
                    break;
                }
                recyclerView.mRecyclerListeners.get(i10).m6007a(abstractC1122d0);
                i10++;
            }
            AbstractC1126h abstractC1126h = recyclerView.mAdapter;
            if (abstractC1126h != null) {
                abstractC1126h.onViewRecycled(abstractC1122d0);
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (recyclerView2.mState != null) {
                recyclerView2.mViewInfoStore.m6212q(abstractC1122d0);
            }
        }

        /* JADX INFO: renamed from: i */
        public AbstractC1122d0 m5989i(int i10) {
            int size;
            int iM6125m;
            ArrayList<AbstractC1122d0> arrayList = this.f5146b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    AbstractC1122d0 abstractC1122d0 = this.f5146b.get(i11);
                    if (!abstractC1122d0.wasReturnedFromScrap() && abstractC1122d0.getLayoutPosition() == i10) {
                        abstractC1122d0.addFlags(32);
                        return abstractC1122d0;
                    }
                }
                if (RecyclerView.this.mAdapter.hasStableIds() && (iM6125m = RecyclerView.this.mAdapterHelper.m6125m(i10)) > 0 && iM6125m < RecyclerView.this.mAdapter.getItemCount()) {
                    long itemId = RecyclerView.this.mAdapter.getItemId(iM6125m);
                    for (int i12 = 0; i12 < size; i12++) {
                        AbstractC1122d0 abstractC1122d1 = this.f5146b.get(i12);
                        if (!abstractC1122d1.wasReturnedFromScrap() && abstractC1122d1.getItemId() == itemId) {
                            abstractC1122d1.addFlags(32);
                            return abstractC1122d1;
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: j */
        public C1140v m5990j() {
            if (this.f5151g == null) {
                this.f5151g = new C1140v();
            }
            return this.f5151g;
        }

        /* JADX INFO: renamed from: k */
        public int m5991k() {
            return this.f5145a.size();
        }

        /* JADX INFO: renamed from: l */
        public List<AbstractC1122d0> m5992l() {
            return this.f5148d;
        }

        /* JADX INFO: renamed from: m */
        public AbstractC1122d0 m5993m(long j10, int i10, boolean z10) {
            for (int size = this.f5145a.size() - 1; size >= 0; size--) {
                AbstractC1122d0 abstractC1122d0 = this.f5145a.get(size);
                if (abstractC1122d0.getItemId() == j10 && !abstractC1122d0.wasReturnedFromScrap()) {
                    if (i10 == abstractC1122d0.getItemViewType()) {
                        abstractC1122d0.addFlags(32);
                        if (abstractC1122d0.isRemoved() && !RecyclerView.this.mState.m5871e()) {
                            abstractC1122d0.setFlags(2, 14);
                        }
                        return abstractC1122d0;
                    }
                    if (!z10) {
                        this.f5145a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC1122d0.itemView, false);
                        m6006z(abstractC1122d0.itemView);
                    }
                }
            }
            int size2 = this.f5147c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC1122d0 abstractC1122d1 = this.f5147c.get(size2);
                if (abstractC1122d1.getItemId() == j10 && !abstractC1122d1.isAttachedToTransitionOverlay()) {
                    if (i10 == abstractC1122d1.getItemViewType()) {
                        if (!z10) {
                            this.f5147c.remove(size2);
                        }
                        return abstractC1122d1;
                    }
                    if (!z10) {
                        m5968B(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: n */
        public AbstractC1122d0 m5994n(int i10, boolean z10) {
            View viewM6220e;
            int size = this.f5145a.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC1122d0 abstractC1122d0 = this.f5145a.get(i11);
                if (!abstractC1122d0.wasReturnedFromScrap() && abstractC1122d0.getLayoutPosition() == i10 && !abstractC1122d0.isInvalid() && (RecyclerView.this.mState.f5092h || !abstractC1122d0.isRemoved())) {
                    abstractC1122d0.addFlags(32);
                    return abstractC1122d0;
                }
            }
            if (z10 || (viewM6220e = RecyclerView.this.mChildHelper.m6220e(i10)) == null) {
                int size2 = this.f5147c.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    AbstractC1122d0 abstractC1122d1 = this.f5147c.get(i12);
                    if (!abstractC1122d1.isInvalid() && abstractC1122d1.getLayoutPosition() == i10 && !abstractC1122d1.isAttachedToTransitionOverlay()) {
                        if (!z10) {
                            this.f5147c.remove(i12);
                        }
                        return abstractC1122d1;
                    }
                }
                return null;
            }
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewM6220e);
            RecyclerView.this.mChildHelper.m6234s(viewM6220e);
            int iM6228m = RecyclerView.this.mChildHelper.m6228m(viewM6220e);
            if (iM6228m != -1) {
                RecyclerView.this.mChildHelper.m6219d(iM6228m);
                m5971E(viewM6220e);
                childViewHolderInt.addFlags(8224);
                return childViewHolderInt;
            }
            StringBuilder sb2 = new StringBuilder("layout index should not be -1 after unhiding a view:");
            sb2.append(childViewHolderInt);
            C1177v.m6391a(sb2, RecyclerView.this.exceptionLabel());
            return null;
        }

        /* JADX INFO: renamed from: o */
        public View m5995o(int i10) {
            return this.f5145a.get(i10).itemView;
        }

        /* JADX INFO: renamed from: p */
        public View m5996p(int i10) {
            return m5997q(i10, false);
        }

        /* JADX INFO: renamed from: q */
        public View m5997q(int i10, boolean z10) {
            return m5976J(i10, z10, RecyclerView.FOREVER_NS).itemView;
        }

        /* JADX INFO: renamed from: r */
        public final void m5998r(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m5998r((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX INFO: renamed from: s */
        public final void m5999s(AbstractC1122d0 abstractC1122d0) {
            View view = abstractC1122d0.itemView;
            if (view instanceof ViewGroup) {
                m5998r((ViewGroup) view, false);
            }
        }

        /* JADX INFO: renamed from: t */
        public void m6000t() {
            int size = this.f5147c.size();
            for (int i10 = 0; i10 < size; i10++) {
                C1135q c1135q = (C1135q) this.f5147c.get(i10).itemView.getLayoutParams();
                if (c1135q != null) {
                    c1135q.f5137c = true;
                }
            }
        }

        /* JADX INFO: renamed from: u */
        public void m6001u() {
            int size = this.f5147c.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC1122d0 abstractC1122d0 = this.f5147c.get(i10);
                if (abstractC1122d0 != null) {
                    abstractC1122d0.addFlags(6);
                    abstractC1122d0.addChangePayload(null);
                }
            }
            AbstractC1126h abstractC1126h = RecyclerView.this.mAdapter;
            if (abstractC1126h == null || !abstractC1126h.hasStableIds()) {
                m5967A();
            }
        }

        /* JADX INFO: renamed from: v */
        public void m6002v(int i10, int i11) {
            int size = this.f5147c.size();
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC1122d0 abstractC1122d0 = this.f5147c.get(i12);
                if (abstractC1122d0 != null && abstractC1122d0.mPosition >= i10) {
                    abstractC1122d0.offsetPosition(i11, false);
                }
            }
        }

        /* JADX INFO: renamed from: w */
        public void m6003w(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f5147c.size();
            for (int i16 = 0; i16 < size; i16++) {
                AbstractC1122d0 abstractC1122d0 = this.f5147c.get(i16);
                if (abstractC1122d0 != null && (i15 = abstractC1122d0.mPosition) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        abstractC1122d0.offsetPosition(i11 - i10, false);
                    } else {
                        abstractC1122d0.offsetPosition(i12, false);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: x */
        public void m6004x(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f5147c.size() - 1; size >= 0; size--) {
                AbstractC1122d0 abstractC1122d0 = this.f5147c.get(size);
                if (abstractC1122d0 != null) {
                    int i13 = abstractC1122d0.mPosition;
                    if (i13 >= i12) {
                        abstractC1122d0.offsetPosition(-i11, z10);
                    } else if (i13 >= i10) {
                        abstractC1122d0.addFlags(8);
                        m5968B(size);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: y */
        public void m6005y(AbstractC1126h abstractC1126h, AbstractC1126h abstractC1126h2, boolean z10) {
            m5984d();
            m5990j().m5962h(abstractC1126h, abstractC1126h2, z10);
        }

        /* JADX INFO: renamed from: z */
        public void m6006z(View view) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.mScrapContainer = null;
            childViewHolderInt.mInChangeScrap = false;
            childViewHolderInt.clearReturnedFromScrapFlag();
            m5970D(childViewHolderInt);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$x */
    public interface InterfaceC1142x {
        /* JADX INFO: renamed from: a */
        void m6007a(AbstractC1122d0 abstractC1122d0);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y */
    public class C1143y extends AbstractC1128j {
        public C1143y() {
        }

        /* JADX INFO: renamed from: a */
        public void m6008a() {
            if (RecyclerView.POST_UPDATES_ON_ANIMATION) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.mHasFixedSize && recyclerView.mIsAttached) {
                    C0762c1.m4003g0(recyclerView, recyclerView.mUpdateChildViewsRunnable);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.mAdapterUpdateDuringMeasure = true;
            recyclerView2.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onChanged() {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.mState.f5091g = true;
            recyclerView.processDataSetCompletelyChanged(true);
            if (RecyclerView.this.mAdapterHelper.m6128p()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m6130r(i10, i11, obj)) {
                m6008a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeInserted(int i10, int i11) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m6131s(i10, i11)) {
                m6008a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeMoved(int i10, int i11, int i12) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m6132t(i10, i11, i12)) {
                m6008a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeRemoved(int i10, int i11) {
            RecyclerView.this.assertNotInLayoutOrScroll(null);
            if (RecyclerView.this.mAdapterHelper.m6133u(i10, i11)) {
                m6008a();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onStateRestorationPolicyChanged() {
            AbstractC1126h abstractC1126h;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.mPendingSavedState == null || (abstractC1126h = recyclerView.mAdapter) == null || !abstractC1126h.canRestoreState()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }
    }

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new InterpolatorC1119c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mObserver = new C1143y();
        this.mRecycler = new C1141w();
        this.mViewInfoStore = new C1160e0();
        this.mUpdateChildViewsRunnable = new RunnableC1115a();
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new C1130l();
        this.mItemAnimator = new C1162g();
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new RunnableC1120c0();
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new RunnableC1166k.b() : null;
        this.mState = new C1116a0();
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new C1132n();
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new RunnableC1117b();
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new C1121d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = C0776f1.m4159e(viewConfiguration, context);
        this.mScaledVerticalScrollFactor = C0776f1.m4162h(viewConfiguration, context);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.m5935w(this.mItemAnimatorListener);
        initAdapterManager();
        initChildrenHelper();
        initAutofill();
        if (C0762c1.m4038y(this) == 0) {
            C0762c1.m4037x0(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C1180y(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i10, 0);
        C0762c1.m4015m0(this, context, R$styleable.RecyclerView, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        }
        this.mClipToPadding = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_android_clipToPadding, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = z10;
        if (z10) {
            initFastScroller((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        createLayoutManager(context, string, attributeSet, i10, 0);
        int[] iArr = NESTED_SCROLLING_ATTRS;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        C0762c1.m4015m0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
    }

    private void addAnimatingView(AbstractC1122d0 abstractC1122d0) {
        View view = abstractC1122d0.itemView;
        boolean z10 = view.getParent() == this;
        this.mRecycler.m5977K(getChildViewHolder(view));
        if (abstractC1122d0.isTmpDetached()) {
            this.mChildHelper.m6218c(view, -1, view.getLayoutParams(), true);
            return;
        }
        C1161f c1161f = this.mChildHelper;
        if (z10) {
            c1161f.m6226k(view);
        } else {
            c1161f.m6217b(view, true);
        }
    }

    private void animateChange(AbstractC1122d0 abstractC1122d0, AbstractC1122d0 abstractC1122d1, AbstractC1131m.c cVar, AbstractC1131m.c cVar2, boolean z10, boolean z11) {
        abstractC1122d0.setIsRecyclable(false);
        if (z10) {
            addAnimatingView(abstractC1122d0);
        }
        if (abstractC1122d0 != abstractC1122d1) {
            if (z11) {
                addAnimatingView(abstractC1122d1);
            }
            abstractC1122d0.mShadowedHolder = abstractC1122d1;
            addAnimatingView(abstractC1122d0);
            this.mRecycler.m5977K(abstractC1122d0);
            abstractC1122d1.setIsRecyclable(false);
            abstractC1122d1.mShadowingHolder = abstractC1122d0;
        }
        if (this.mItemAnimator.mo5915b(abstractC1122d0, abstractC1122d1, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
    }

    public static void clearNestedRecyclerViewIfNotNested(AbstractC1122d0 abstractC1122d0) {
        WeakReference<RecyclerView> weakReference = abstractC1122d0.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC1122d0.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC1122d0.mNestedRecyclerView = null;
        }
    }

    private void createLayoutManager(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String fullClassName = getFullClassName(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(fullClassName, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC1134p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + fullClassName, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC1134p) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                C1179x.m6393a(attributeSet.getPositionDescription(), ": Class is not a LayoutManager ", fullClassName, e12);
            } catch (ClassNotFoundException e13) {
                C1179x.m6393a(attributeSet.getPositionDescription(), ": Unable to find LayoutManager ", fullClassName, e13);
            } catch (IllegalAccessException e14) {
                C1179x.m6393a(attributeSet.getPositionDescription(), ": Cannot access non-public constructor ", fullClassName, e14);
            } catch (InstantiationException e15) {
                C1179x.m6393a(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", fullClassName, e15);
            } catch (InvocationTargetException e16) {
                C1179x.m6393a(attributeSet.getPositionDescription(), ": Could not instantiate the LayoutManager: ", fullClassName, e16);
            }
        }
    }

    private boolean didChildRangeChange(int i10, int i11) {
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        int[] iArr = this.mMinMaxLayoutPositions;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    private void dispatchContentChangedIfNecessary() {
        int i10 = this.mEatenAccessibilityChangeFlags;
        this.mEatenAccessibilityChangeFlags = 0;
        if (i10 == 0 || !isAccessibilityEnabled()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        C18921b.m91916b(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    private void dispatchLayoutStep1() {
        this.mState.m5867a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f5094j = false;
        startInterceptRequestLayout();
        this.mViewInfoStore.m6201f();
        onEnterLayoutOrScroll();
        processAdapterUpdatesAndSetAnimationFlags();
        saveFocusInfo();
        C1116a0 c1116a0 = this.mState;
        c1116a0.f5093i = c1116a0.f5095k && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        c1116a0.f5092h = c1116a0.f5096l;
        c1116a0.f5090f = this.mAdapter.getItemCount();
        findMinMaxChildLayoutPositions(this.mMinMaxLayoutPositions);
        if (this.mState.f5095k) {
            int iM6222g = this.mChildHelper.m6222g();
            for (int i10 = 0; i10 < iM6222g; i10++) {
                AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6221f(i10));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    this.mViewInfoStore.m6200e(childViewHolderInt, this.mItemAnimator.m5933u(this.mState, childViewHolderInt, AbstractC1131m.m5913e(childViewHolderInt), childViewHolderInt.getUnmodifiedPayloads()));
                    if (this.mState.f5093i && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.m6198c(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f5096l) {
            saveOldPositions();
            C1116a0 c1116a1 = this.mState;
            boolean z10 = c1116a1.f5091g;
            c1116a1.f5091g = false;
            this.mLayout.onLayoutChildren(this.mRecycler, c1116a1);
            this.mState.f5091g = z10;
            for (int i11 = 0; i11 < this.mChildHelper.m6222g(); i11++) {
                AbstractC1122d0 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.m6221f(i11));
                if (!childViewHolderInt2.shouldIgnore() && !this.mViewInfoStore.m6204i(childViewHolderInt2)) {
                    int iM5913e = AbstractC1131m.m5913e(childViewHolderInt2);
                    boolean zHasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    if (!zHasAnyOfTheFlags) {
                        iM5913e |= 4096;
                    }
                    AbstractC1131m.c cVarM5933u = this.mItemAnimator.m5933u(this.mState, childViewHolderInt2, iM5913e, childViewHolderInt2.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, cVarM5933u);
                    } else {
                        this.mViewInfoStore.m6196a(childViewHolderInt2, cVarM5933u);
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f5089e = 2;
    }

    private void dispatchLayoutStep2() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.m5867a(6);
        this.mAdapterHelper.m6122j();
        this.mState.f5090f = this.mAdapter.getItemCount();
        this.mState.f5088d = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.mLayoutState;
            if (parcelable != null) {
                this.mLayout.onRestoreInstanceState(parcelable);
            }
            this.mPendingSavedState = null;
        }
        C1116a0 c1116a0 = this.mState;
        c1116a0.f5092h = false;
        this.mLayout.onLayoutChildren(this.mRecycler, c1116a0);
        C1116a0 c1116a1 = this.mState;
        c1116a1.f5091g = false;
        c1116a1.f5095k = c1116a1.f5095k && this.mItemAnimator != null;
        c1116a1.f5089e = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    private void dispatchLayoutStep3() {
        RecyclerView recyclerView;
        this.mState.m5867a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C1116a0 c1116a0 = this.mState;
        c1116a0.f5089e = 1;
        if (c1116a0.f5095k) {
            for (int iM6222g = this.mChildHelper.m6222g() - 1; iM6222g >= 0; iM6222g--) {
                AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6221f(iM6222g));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    AbstractC1131m.c cVarM5932t = this.mItemAnimator.m5932t(this.mState, childViewHolderInt);
                    AbstractC1122d0 abstractC1122d0M6202g = this.mViewInfoStore.m6202g(changedHolderKey);
                    if (abstractC1122d0M6202g == null || abstractC1122d0M6202g.shouldIgnore()) {
                        this.mViewInfoStore.m6199d(childViewHolderInt, cVarM5932t);
                    } else {
                        boolean zM6203h = this.mViewInfoStore.m6203h(abstractC1122d0M6202g);
                        boolean zM6203h2 = this.mViewInfoStore.m6203h(childViewHolderInt);
                        if (zM6203h && abstractC1122d0M6202g == childViewHolderInt) {
                            this.mViewInfoStore.m6199d(childViewHolderInt, cVarM5932t);
                        } else {
                            AbstractC1131m.c cVarM6209n = this.mViewInfoStore.m6209n(abstractC1122d0M6202g);
                            this.mViewInfoStore.m6199d(childViewHolderInt, cVarM5932t);
                            AbstractC1131m.c cVarM6208m = this.mViewInfoStore.m6208m(childViewHolderInt);
                            if (cVarM6209n == null) {
                                handleMissingPreInfoForChangeError(changedHolderKey, childViewHolderInt, abstractC1122d0M6202g);
                            } else {
                                animateChange(abstractC1122d0M6202g, childViewHolderInt, cVarM6209n, cVarM6208m, zM6203h, zM6203h2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.mViewInfoStore.m6210o(recyclerView.mViewInfoProcessCallback);
        } else {
            recyclerView = this;
        }
        recyclerView.mLayout.removeAndRecycleScrapInt(recyclerView.mRecycler);
        C1116a0 c1116a1 = recyclerView.mState;
        c1116a1.f5087c = c1116a1.f5090f;
        recyclerView.mDataSetHasChangedAfterLayout = false;
        recyclerView.mDispatchItemsChangedEvent = false;
        c1116a1.f5095k = false;
        c1116a1.f5096l = false;
        recyclerView.mLayout.mRequestedSimpleAnimations = false;
        ArrayList<AbstractC1122d0> arrayList = recyclerView.mRecycler.f5146b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC1134p abstractC1134p = recyclerView.mLayout;
        if (abstractC1134p.mPrefetchMaxObservedInInitialPrefetch) {
            abstractC1134p.mPrefetchMaxCountObserved = 0;
            abstractC1134p.mPrefetchMaxObservedInInitialPrefetch = false;
            recyclerView.mRecycler.m5978L();
        }
        recyclerView.mLayout.onLayoutCompleted(recyclerView.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        recyclerView.mViewInfoStore.m6201f();
        int[] iArr = recyclerView.mMinMaxLayoutPositions;
        if (didChildRangeChange(iArr[0], iArr[1])) {
            dispatchOnScrolled(0, 0);
        }
        recoverFocusFromState();
        resetFocusInfo();
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        InterfaceC1138t interfaceC1138t = this.mInterceptingOnItemTouchListener;
        if (interfaceC1138t == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        interfaceC1138t.onTouchEvent(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.mInterceptingOnItemTouchListener = null;
        }
        return true;
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC1138t interfaceC1138t = this.mOnItemTouchListeners.get(i10);
            if (interfaceC1138t.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = interfaceC1138t;
                return true;
            }
        }
        return false;
    }

    private void findMinMaxChildLayoutPositions(int[] iArr) {
        int iM6222g = this.mChildHelper.m6222g();
        if (iM6222g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iM6222g; i12++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6221f(i12));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i10) {
                    i10 = layoutPosition;
                }
                if (layoutPosition > i11) {
                    i11 = layoutPosition;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i10));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    private View findNextViewToFocus() {
        AbstractC1122d0 abstractC1122d0FindViewHolderForAdapterPosition;
        C1116a0 c1116a0 = this.mState;
        int i10 = c1116a0.f5097m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iM5868b = c1116a0.m5868b();
        for (int i11 = i10; i11 < iM5868b; i11++) {
            AbstractC1122d0 abstractC1122d0FindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i11);
            if (abstractC1122d0FindViewHolderForAdapterPosition2 == null) {
                break;
            }
            if (abstractC1122d0FindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                return abstractC1122d0FindViewHolderForAdapterPosition2.itemView;
            }
        }
        int iMin = Math.min(iM5868b, i10);
        do {
            iMin--;
            if (iMin < 0 || (abstractC1122d0FindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin)) == null) {
                return null;
            }
        } while (!abstractC1122d0FindViewHolderForAdapterPosition.itemView.hasFocusable());
        return abstractC1122d0FindViewHolderForAdapterPosition.itemView;
    }

    public static AbstractC1122d0 getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((C1135q) view.getLayoutParams()).f5135a;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        C1135q c1135q = (C1135q) view.getLayoutParams();
        Rect rect2 = c1135q.f5136b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c1135q).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c1135q).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin);
    }

    private int getDeepestFocusedViewWithId(View view) {
        int id2 = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id2 = view.getId();
            }
        }
        return id2;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    private C0775f0 getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new C0775f0(this);
        }
        return this.mScrollingChildHelper;
    }

    private void handleMissingPreInfoForChangeError(long j10, AbstractC1122d0 abstractC1122d0, AbstractC1122d0 abstractC1122d1) {
        int iM6222g = this.mChildHelper.m6222g();
        for (int i10 = 0; i10 < iM6222g; i10++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6221f(i10));
            if (childViewHolderInt != abstractC1122d0 && getChangedHolderKey(childViewHolderInt) == j10) {
                AbstractC1126h abstractC1126h = this.mAdapter;
                if (abstractC1126h == null || !abstractC1126h.hasStableIds()) {
                    StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                    sb2.append(childViewHolderInt);
                    sb2.append(" \n View Holder 2:");
                    sb2.append(abstractC1122d0);
                    C1177v.m6391a(sb2, exceptionLabel());
                    return;
                }
                StringBuilder sb3 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                sb3.append(childViewHolderInt);
                sb3.append(" \n View Holder 2:");
                sb3.append(abstractC1122d0);
                C1177v.m6391a(sb3, exceptionLabel());
                return;
            }
        }
        Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC1122d1 + " cannot be found but it is necessary for " + abstractC1122d0 + exceptionLabel());
    }

    private boolean hasUpdatedView() {
        int iM6222g = this.mChildHelper.m6222g();
        for (int i10 = 0; i10 < iM6222g; i10++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6221f(i10));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    @SuppressLint({"InlinedApi"})
    private void initAutofill() {
        if (C0762c1.m4040z(this) == 0) {
            C0762c1.m4041z0(this, 8);
        }
    }

    private void initChildrenHelper() {
        this.mChildHelper = new C1161f(new C1123e());
    }

    private boolean isPreferredNextFocus(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || findContainingItemView(view2) == null) {
            return false;
        }
        if (view == null || findContainingItemView(view) == null) {
            return true;
        }
        this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
        this.mTempRect2.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.mTempRect);
        offsetDescendantRectToMyCoords(view2, this.mTempRect2);
        byte b10 = -1;
        int i12 = this.mLayout.getLayoutDirection() == 1 ? -1 : 1;
        Rect rect = this.mTempRect;
        int i13 = rect.left;
        Rect rect2 = this.mTempRect2;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        C2896l.m12728a("Invalid direction: ", i10, exceptionLabel());
        return false;
    }

    private void nestedScrollByInternal(int i10, int i11, MotionEvent motionEvent, int i12) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zCanScrollHorizontally = abstractC1134p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        startNestedScroll(zCanScrollVertically ? (zCanScrollHorizontally ? 1 : 0) | 2 : zCanScrollHorizontally ? 1 : 0, i12);
        if (dispatchNestedPreScroll(zCanScrollHorizontally ? i10 : 0, zCanScrollVertically ? i11 : 0, this.mReusableIntPair, this.mScrollOffset, i12)) {
            int[] iArr2 = this.mReusableIntPair;
            i10 -= iArr2[0];
            i11 -= iArr2[1];
        }
        scrollByInternal(zCanScrollHorizontally ? i10 : 0, zCanScrollVertically ? i11 : 0, motionEvent, i12);
        RunnableC1166k runnableC1166k = this.mGapWorker;
        if (runnableC1166k != null && (i10 != 0 || i11 != 0)) {
            runnableC1166k.m6307f(this, i10, i11);
        }
        stopNestedScroll(i12);
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.mLastTouchX = x10;
            this.mInitialTouchX = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.mLastTouchY = y10;
            this.mInitialTouchY = y10;
        }
    }

    private boolean predictiveItemAnimationsEnabled() {
        return this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations();
    }

    private void processAdapterUpdatesAndSetAnimationFlags() {
        boolean z10;
        if (this.mDataSetHasChangedAfterLayout) {
            this.mAdapterHelper.m6137y();
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        boolean zPredictiveItemAnimationsEnabled = predictiveItemAnimationsEnabled();
        C1151a c1151a = this.mAdapterHelper;
        if (zPredictiveItemAnimationsEnabled) {
            c1151a.m6135w();
        } else {
            c1151a.m6122j();
        }
        boolean z11 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.f5095k = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z10 = this.mDataSetHasChangedAfterLayout) || z11 || this.mLayout.mRequestedSimpleAnimations) && (!z10 || this.mAdapter.hasStableIds());
        C1116a0 c1116a0 = this.mState;
        c1116a0.f5096l = c1116a0.f5095k && z11 && !this.mDataSetHasChangedAfterLayout && predictiveItemAnimationsEnabled();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    private void pullGlows(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= LlmConfig.TEMPERATURE_MIN) {
            if (f11 > LlmConfig.TEMPERATURE_MIN) {
                ensureRightGlow();
                C0867d.m4393c(this.mRightGlow, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < LlmConfig.TEMPERATURE_MIN) {
                ensureTopGlow();
                C0867d.m4393c(this.mTopGlow, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > LlmConfig.TEMPERATURE_MIN) {
                ensureBottomGlow();
                C0867d.m4393c(this.mBottomGlow, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == LlmConfig.TEMPERATURE_MIN && f13 == LlmConfig.TEMPERATURE_MIN) {
                return;
            }
            C0762c1.m4001f0(this);
        }
        ensureLeftGlow();
        C0867d.m4393c(this.mLeftGlow, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < LlmConfig.TEMPERATURE_MIN) {
            ensureTopGlow();
            C0867d.m4393c(this.mTopGlow, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > LlmConfig.TEMPERATURE_MIN) {
            ensureBottomGlow();
            C0867d.m4393c(this.mBottomGlow, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        C0762c1.m4001f0(this);
    }

    private void recoverFocusFromState() {
        View viewFindViewById;
        if (!this.mPreserveFocusAfterLayout || this.mAdapter == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.mChildHelper.m6229n(focusedChild)) {
                    return;
                }
            } else if (this.mChildHelper.m6222g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewFindNextViewToFocus = null;
        AbstractC1122d0 abstractC1122d0FindViewHolderForItemId = (this.mState.f5098n == -1 || !this.mAdapter.hasStableIds()) ? null : findViewHolderForItemId(this.mState.f5098n);
        if (abstractC1122d0FindViewHolderForItemId != null && !this.mChildHelper.m6229n(abstractC1122d0FindViewHolderForItemId.itemView) && abstractC1122d0FindViewHolderForItemId.itemView.hasFocusable()) {
            viewFindNextViewToFocus = abstractC1122d0FindViewHolderForItemId.itemView;
        } else if (this.mChildHelper.m6222g() > 0) {
            viewFindNextViewToFocus = findNextViewToFocus();
        }
        if (viewFindNextViewToFocus != null) {
            int i10 = this.mState.f5099o;
            if (i10 != -1 && (viewFindViewById = viewFindNextViewToFocus.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewFindNextViewToFocus = viewFindViewById;
            }
            viewFindNextViewToFocus.requestFocus();
        }
    }

    private void releaseGlows() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            C0762c1.m4001f0(this);
        }
    }

    private void requestChildOnScreen(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C1135q) {
            C1135q c1135q = (C1135q) layoutParams;
            if (!c1135q.f5137c) {
                Rect rect = c1135q.f5136b;
                Rect rect2 = this.mTempRect;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    private void resetFocusInfo() {
        C1116a0 c1116a0 = this.mState;
        c1116a0.f5098n = -1L;
        c1116a0.f5097m = -1;
        c1116a0.f5099o = -1;
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        releaseGlows();
    }

    private void saveFocusInfo() {
        int absoluteAdapterPosition;
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        AbstractC1122d0 abstractC1122d0FindContainingViewHolder = focusedChild != null ? findContainingViewHolder(focusedChild) : null;
        if (abstractC1122d0FindContainingViewHolder == null) {
            resetFocusInfo();
            return;
        }
        this.mState.f5098n = this.mAdapter.hasStableIds() ? abstractC1122d0FindContainingViewHolder.getItemId() : -1L;
        C1116a0 c1116a0 = this.mState;
        if (this.mDataSetHasChangedAfterLayout) {
            absoluteAdapterPosition = -1;
        } else {
            absoluteAdapterPosition = abstractC1122d0FindContainingViewHolder.isRemoved() ? abstractC1122d0FindContainingViewHolder.mOldPosition : abstractC1122d0FindContainingViewHolder.getAbsoluteAdapterPosition();
        }
        c1116a0.f5097m = absoluteAdapterPosition;
        this.mState.f5099o = getDeepestFocusedViewWithId(abstractC1122d0FindContainingViewHolder.itemView);
    }

    private void setAdapterInternal(AbstractC1126h abstractC1126h, boolean z10, boolean z11) {
        AbstractC1126h abstractC1126h2 = this.mAdapter;
        if (abstractC1126h2 != null) {
            abstractC1126h2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            removeAndRecycleViews();
        }
        this.mAdapterHelper.m6137y();
        AbstractC1126h abstractC1126h3 = this.mAdapter;
        this.mAdapter = abstractC1126h;
        if (abstractC1126h != null) {
            abstractC1126h.registerAdapterDataObserver(this.mObserver);
            abstractC1126h.onAttachedToRecyclerView(this);
        }
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.onAdapterChanged(abstractC1126h3, this.mAdapter);
        }
        this.mRecycler.m6005y(abstractC1126h3, this.mAdapter, z10);
        this.mState.f5091g = true;
    }

    private void stopScrollersInternal() {
        this.mViewFlinger.m5879f();
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.stopSmoothScroller();
        }
    }

    public void absorbGlows(int i10, int i11) {
        if (i10 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        C0762c1.m4001f0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null || !abstractC1134p.onAddFocusables(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    public void addItemDecoration(AbstractC1133o abstractC1133o, int i10) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        ArrayList<AbstractC1133o> arrayList = this.mItemDecorations;
        if (i10 < 0) {
            arrayList.add(abstractC1133o);
        } else {
            arrayList.add(i10, abstractC1133o);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(InterfaceC1136r interfaceC1136r) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(interfaceC1136r);
    }

    public void addOnItemTouchListener(InterfaceC1138t interfaceC1138t) {
        this.mOnItemTouchListeners.add(interfaceC1138t);
    }

    public void addOnScrollListener(AbstractC1139u abstractC1139u) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(abstractC1139u);
    }

    public void addRecyclerListener(InterfaceC1142x interfaceC1142x) {
        C18595i.m90002b(interfaceC1142x != null, "'listener' arg cannot be null.");
        this.mRecyclerListeners.add(interfaceC1142x);
    }

    public void animateAppearance(AbstractC1122d0 abstractC1122d0, AbstractC1131m.c cVar, AbstractC1131m.c cVar2) {
        abstractC1122d0.setIsRecyclable(false);
        if (this.mItemAnimator.mo5914a(abstractC1122d0, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(AbstractC1122d0 abstractC1122d0, AbstractC1131m.c cVar, AbstractC1131m.c cVar2) {
        addAnimatingView(abstractC1122d0);
        abstractC1122d0.setIsRecyclable(false);
        if (this.mItemAnimator.mo5916c(abstractC1122d0, cVar, cVar2)) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str == null) {
            C1207l0.m6522a("Cannot call this method unless RecyclerView is computing a layout or scrolling", exceptionLabel());
        } else {
            C17175a.m84766a(str, exceptionLabel());
        }
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str == null) {
                C1207l0.m6522a("Cannot call this method while RecyclerView is computing a layout or scrolling", exceptionLabel());
                return;
            } else {
                C18248r0.m88772a(str);
                return;
            }
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + exceptionLabel()));
        }
    }

    public boolean canReuseUpdatedViewHolder(AbstractC1122d0 abstractC1122d0) {
        AbstractC1131m abstractC1131m = this.mItemAnimator;
        return abstractC1131m == null || abstractC1131m.mo5919g(abstractC1122d0, abstractC1122d0.getUnmodifiedPayloads());
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1135q) && this.mLayout.checkLayoutParams((C1135q) layoutParams);
    }

    public void clearOldPositions() {
        int iM6225j = this.mChildHelper.m6225j();
        for (int i10 = 0; i10 < iM6225j; i10++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i10));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        this.mRecycler.m5985e();
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<InterfaceC1136r> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<AbstractC1139u> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null && abstractC1134p.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null && abstractC1134p.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null && abstractC1134p.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null && abstractC1134p.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null && abstractC1134p.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null && abstractC1134p.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.mRightGlow.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.mTopGlow.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.mBottomGlow.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            C0762c1.m4001f0(this);
        }
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            C17547q.m85597a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            C17547q.m85598b();
            return;
        }
        if (this.mAdapterHelper.m6128p()) {
            if (!this.mAdapterHelper.m6127o(4) || this.mAdapterHelper.m6127o(11)) {
                if (this.mAdapterHelper.m6128p()) {
                    C17547q.m85597a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    C17547q.m85598b();
                    return;
                }
                return;
            }
            C17547q.m85597a(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.m6135w();
            if (!this.mLayoutWasDefered) {
                if (hasUpdatedView()) {
                    dispatchLayout();
                } else {
                    this.mAdapterHelper.m6121i();
                }
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            C17547q.m85598b();
        }
    }

    public void defaultOnMeasure(int i10, int i11) {
        setMeasuredDimension(AbstractC1134p.chooseSize(i10, getPaddingLeft() + getPaddingRight(), C0762c1.m3956C(this)), AbstractC1134p.chooseSize(i11, getPaddingTop() + getPaddingBottom(), C0762c1.m3954B(this)));
    }

    public void dispatchChildAttached(View view) {
        AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        AbstractC1126h abstractC1126h = this.mAdapter;
        if (abstractC1126h != null && childViewHolderInt != null) {
            abstractC1126h.onViewAttachedToWindow(childViewHolderInt);
        }
        List<InterfaceC1136r> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).mo5953b(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        AbstractC1126h abstractC1126h = this.mAdapter;
        if (abstractC1126h != null && childViewHolderInt != null) {
            abstractC1126h.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<InterfaceC1136r> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).mo5952a(view);
            }
        }
    }

    public void dispatchLayout() {
        if (this.mAdapter == null) {
            Log.w(TAG, "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
            return;
        }
        this.mState.f5094j = false;
        boolean z10 = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.f5089e == 1) {
            dispatchLayoutStep1();
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else if (this.mAdapterHelper.m6129q() || z10 || this.mLayout.getWidth() != getWidth() || this.mLayout.getHeight() != getHeight()) {
            this.mLayout.setExactMeasureSpecsFrom(this);
            dispatchLayoutStep2();
        } else {
            this.mLayout.setExactMeasureSpecsFrom(this);
        }
        dispatchLayoutStep3();
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().m4136a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().m4137b(f10, f11);
    }

    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().m4139d(i10, i11, iArr, iArr2, i12);
    }

    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14) {
        return getScrollingChildHelper().m4142g(i10, i11, i12, i13, iArr, i14);
    }

    public void dispatchOnScrollStateChanged(int i10) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.onScrollStateChanged(i10);
        }
        onScrollStateChanged(i10);
        AbstractC1139u abstractC1139u = this.mScrollListener;
        if (abstractC1139u != null) {
            abstractC1139u.onScrollStateChanged(this, i10);
        }
        List<AbstractC1139u> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i10);
            }
        }
    }

    public void dispatchOnScrolled(int i10, int i11) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        onScrolled(i10, i11);
        AbstractC1139u abstractC1139u = this.mScrollListener;
        if (abstractC1139u != null) {
            abstractC1139u.onScrolled(this, i10, i11);
        }
        List<AbstractC1139u> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i10, i11);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i10;
        int size = this.mPendingAccessibilityImportanceChange.size();
        while (true) {
            size--;
            List<AbstractC1122d0> list = this.mPendingAccessibilityImportanceChange;
            if (size < 0) {
                list.clear();
                return;
            }
            AbstractC1122d0 abstractC1122d0 = list.get(size);
            if (abstractC1122d0.itemView.getParent() == this && !abstractC1122d0.shouldIgnore() && (i10 = abstractC1122d0.mPendingAccessibilityState) != -1) {
                C0762c1.m4037x0(abstractC1122d0.itemView, i10);
                abstractC1122d0.mPendingAccessibilityState = -1;
            }
        }
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            this.mItemDecorations.get(i10).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, LlmConfig.TEMPERATURE_MIN);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.mo5928p()) ? z10 : true) {
            C0762c1.m4001f0(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        EdgeEffect edgeEffectM5912a = this.mEdgeEffectFactory.m5912a(this, 3);
        this.mBottomGlow = edgeEffectM5912a;
        if (this.mClipToPadding) {
            edgeEffectM5912a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM5912a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        EdgeEffect edgeEffectM5912a = this.mEdgeEffectFactory.m5912a(this, 0);
        this.mLeftGlow = edgeEffectM5912a;
        if (this.mClipToPadding) {
            edgeEffectM5912a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM5912a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        EdgeEffect edgeEffectM5912a = this.mEdgeEffectFactory.m5912a(this, 2);
        this.mRightGlow = edgeEffectM5912a;
        if (this.mClipToPadding) {
            edgeEffectM5912a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM5912a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        EdgeEffect edgeEffectM5912a = this.mEdgeEffectFactory.m5912a(this, 1);
        this.mTopGlow = edgeEffectM5912a;
        if (this.mClipToPadding) {
            edgeEffectM5912a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM5912a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void fillRemainingScrollValues(C1116a0 c1116a0) {
        if (getScrollState() != 2) {
            c1116a0.f5100p = 0;
            c1116a0.f5101q = 0;
        } else {
            OverScroller overScroller = this.mViewFlinger.f5105c;
            c1116a0.f5100p = overScroller.getFinalX() - overScroller.getCurrX();
            c1116a0.f5101q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    public View findChildViewUnder(float f10, float f11) {
        for (int iM6222g = this.mChildHelper.m6222g() - 1; iM6222g >= 0; iM6222g--) {
            View viewM6221f = this.mChildHelper.m6221f(iM6222g);
            float translationX = viewM6221f.getTranslationX();
            float translationY = viewM6221f.getTranslationY();
            if (f10 >= viewM6221f.getLeft() + translationX && f10 <= viewM6221f.getRight() + translationX && f11 >= viewM6221f.getTop() + translationY && f11 <= viewM6221f.getBottom() + translationY) {
                return viewM6221f;
            }
        }
        return null;
    }

    public View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public AbstractC1122d0 findContainingViewHolder(View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public AbstractC1122d0 findViewHolderForAdapterPosition(int i10) {
        AbstractC1122d0 abstractC1122d0 = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iM6225j = this.mChildHelper.m6225j();
        for (int i11 = 0; i11 < iM6225j; i11++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i11));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i10) {
                if (!this.mChildHelper.m6229n(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                abstractC1122d0 = childViewHolderInt;
            }
        }
        return abstractC1122d0;
    }

    public AbstractC1122d0 findViewHolderForItemId(long j10) {
        AbstractC1126h abstractC1126h = this.mAdapter;
        AbstractC1122d0 abstractC1122d0 = null;
        if (abstractC1126h != null && abstractC1126h.hasStableIds()) {
            int iM6225j = this.mChildHelper.m6225j();
            for (int i10 = 0; i10 < iM6225j; i10++) {
                AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i10));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j10) {
                    if (!this.mChildHelper.m6229n(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    abstractC1122d0 = childViewHolderInt;
                }
            }
        }
        return abstractC1122d0;
    }

    public AbstractC1122d0 findViewHolderForLayoutPosition(int i10) {
        return findViewHolderForPosition(i10, false);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    public AbstractC1122d0 findViewHolderForPosition(int i10, boolean z10) {
        int iM6225j = this.mChildHelper.m6225j();
        AbstractC1122d0 abstractC1122d0 = null;
        for (int i11 = 0; i11 < iM6225j; i11++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i11));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z10) {
                    if (childViewHolderInt.mPosition != i10) {
                        continue;
                    } else {
                        if (this.mChildHelper.m6229n(childViewHolderInt.itemView)) {
                            return childViewHolderInt;
                        }
                        abstractC1122d0 = childViewHolderInt;
                    }
                } else if (childViewHolderInt.getLayoutPosition() != i10) {
                    continue;
                } else {
                    if (this.mChildHelper.m6229n(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    abstractC1122d0 = childViewHolderInt;
                }
            }
        }
        return abstractC1122d0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public boolean fling(int i10, int i11) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.mLayoutSuppressed) {
            return false;
        }
        int iCanScrollHorizontally = abstractC1134p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (iCanScrollHorizontally == 0 || Math.abs(i10) < this.mMinFlingVelocity) {
            i10 = 0;
        }
        if (!zCanScrollVertically || Math.abs(i11) < this.mMinFlingVelocity) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        float f10 = i10;
        float f11 = i11;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iCanScrollHorizontally != 0 || zCanScrollVertically;
            dispatchNestedFling(f10, f11, z10);
            AbstractC1137s abstractC1137s = this.mOnFlingListener;
            if (abstractC1137s != null && abstractC1137s.mo5954a(i10, i11)) {
                return true;
            }
            if (z10) {
                if (zCanScrollVertically) {
                    iCanScrollHorizontally = (iCanScrollHorizontally == true ? 1 : 0) | 2;
                }
                startNestedScroll(iCanScrollHorizontally, 1);
                int i12 = this.mMaxFlingVelocity;
                int iMax = Math.max(-i12, Math.min(i10, i12));
                int i13 = this.mMaxFlingVelocity;
                this.mViewFlinger.m5875b(iMax, Math.max(-i13, Math.min(i11, i13)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewOnFocusSearchFailed;
        boolean z10;
        View viewOnInterceptFocusSearch = this.mLayout.onInterceptFocusSearch(view, i10);
        if (viewOnInterceptFocusSearch != null) {
            return viewOnInterceptFocusSearch;
        }
        boolean z11 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.mLayout.canScrollVertically()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.mLayout.canScrollHorizontally()) {
                int i12 = (this.mLayout.getLayoutDirection() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.onFocusSearchFailed(view, i10, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            viewOnFocusSearchFailed = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                viewOnFocusSearchFailed = this.mLayout.onFocusSearchFailed(view, i10, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                viewOnFocusSearchFailed = viewFindNextFocus;
            }
        }
        if (viewOnFocusSearchFailed == null || viewOnFocusSearchFailed.hasFocusable()) {
            return isPreferredNextFocus(view, viewOnFocusSearchFailed, i10) ? viewOnFocusSearchFailed : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        requestChildOnScreen(viewOnFocusSearchFailed, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            return abstractC1134p.generateDefaultLayoutParams();
        }
        C1207l0.m6522a("RecyclerView has no LayoutManager", exceptionLabel());
        return null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            return abstractC1134p.generateLayoutParams(getContext(), attributeSet);
        }
        C1207l0.m6522a("RecyclerView has no LayoutManager", exceptionLabel());
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC1126h getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(AbstractC1122d0 abstractC1122d0) {
        if (abstractC1122d0.hasAnyOfTheFlags(524) || !abstractC1122d0.isBound()) {
            return -1;
        }
        return this.mAdapterHelper.m6117e(abstractC1122d0.mPosition);
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC1134p abstractC1134p = this.mLayout;
        return abstractC1134p != null ? abstractC1134p.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(AbstractC1122d0 abstractC1122d0) {
        return this.mAdapter.hasStableIds() ? abstractC1122d0.getItemId() : abstractC1122d0.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    public long getChildItemId(View view) {
        AbstractC1122d0 childViewHolderInt;
        AbstractC1126h abstractC1126h = this.mAdapter;
        if (abstractC1126h == null || !abstractC1126h.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public AbstractC1122d0 getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        C18113c0.m88308a("View ", view, " is not a direct child of ", this);
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public C1180y getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public C1130l getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public AbstractC1131m getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        C1135q c1135q = (C1135q) view.getLayoutParams();
        if (!c1135q.f5137c) {
            return c1135q.f5136b;
        }
        if (this.mState.m5871e() && (c1135q.m5949d() || c1135q.m5951f())) {
            return c1135q.f5136b;
        }
        Rect rect = c1135q.f5136b;
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i10).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i11 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c1135q.f5137c = false;
        return rect;
    }

    public AbstractC1133o getItemDecorationAt(int i10) {
        int itemDecorationCount = getItemDecorationCount();
        if (i10 >= 0 && i10 < itemDecorationCount) {
            return this.mItemDecorations.get(i10);
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public AbstractC1134p getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC1137s getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public C1140v getRecycledViewPool() {
        return this.mRecycler.m5990j();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m4146k();
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.m6128p();
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new C1151a(new C1124f());
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            C18229i.m88596a("Trying to set fast scroller without both required drawables.", exceptionLabel());
        } else {
            Resources resources = getContext().getResources();
            new C1165j(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R$dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R$dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R$dimen.fastscroll_margin));
        }
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        AbstractC1131m abstractC1131m = this.mItemAnimator;
        return abstractC1131m != null && abstractC1131m.mo5928p();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m4148m();
    }

    public void jumpToPositionForSmoothScroller(int i10) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.scrollToPosition(i10);
        awakenScrollBars();
    }

    public void markItemDecorInsetsDirty() {
        int iM6225j = this.mChildHelper.m6225j();
        for (int i10 = 0; i10 < iM6225j; i10++) {
            ((C1135q) this.mChildHelper.m6224i(i10).getLayoutParams()).f5137c = true;
        }
        this.mRecycler.m6000t();
    }

    public void markKnownViewsInvalid() {
        int iM6225j = this.mChildHelper.m6225j();
        for (int i10 = 0; i10 < iM6225j; i10++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i10));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        this.mRecycler.m6001u();
    }

    public void nestedScrollBy(int i10, int i11) {
        nestedScrollByInternal(i10, i11, null, 1);
    }

    public void offsetChildrenHorizontal(int i10) {
        int iM6222g = this.mChildHelper.m6222g();
        for (int i11 = 0; i11 < iM6222g; i11++) {
            this.mChildHelper.m6221f(i11).offsetLeftAndRight(i10);
        }
    }

    public void offsetChildrenVertical(int i10) {
        int iM6222g = this.mChildHelper.m6222g();
        for (int i11 = 0; i11 < iM6222g; i11++) {
            this.mChildHelper.m6221f(i11).offsetTopAndBottom(i10);
        }
    }

    public void offsetPositionRecordsForInsert(int i10, int i11) {
        int iM6225j = this.mChildHelper.m6225j();
        for (int i12 = 0; i12 < iM6225j; i12++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i12));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i10) {
                childViewHolderInt.offsetPosition(i11, false);
                this.mState.f5091g = true;
            }
        }
        this.mRecycler.m6002v(i10, i11);
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iM6225j = this.mChildHelper.m6225j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iM6225j; i16++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i16));
            if (childViewHolderInt != null && (i15 = childViewHolderInt.mPosition) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    childViewHolderInt.offsetPosition(i11 - i10, false);
                } else {
                    childViewHolderInt.offsetPosition(i14, false);
                }
                this.mState.f5091g = true;
            }
        }
        this.mRecycler.m6003w(i10, i11);
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iM6225j = this.mChildHelper.m6225j();
        for (int i13 = 0; i13 < iM6225j; i13++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i13));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i14 = childViewHolderInt.mPosition;
                if (i14 >= i12) {
                    childViewHolderInt.offsetPosition(-i11, z10);
                    this.mState.f5091g = true;
                } else if (i14 >= i10) {
                    childViewHolderInt.flagRemovedAndOffsetPosition(i10 - 1, -i11, z10);
                    this.mState.f5091g = true;
                }
            }
        }
        this.mRecycler.m6004x(i10, i11, z10);
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        this.mFirstLayoutComplete = this.mFirstLayoutComplete && !isLayoutRequested();
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.dispatchAttachedToWindow(this);
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            ThreadLocal<RunnableC1166k> threadLocal = RunnableC1166k.f5390e;
            RunnableC1166k runnableC1166k = threadLocal.get();
            this.mGapWorker = runnableC1166k;
            if (runnableC1166k == null) {
                this.mGapWorker = new RunnableC1166k();
                Display displayM4030u = C0762c1.m4030u(this);
                if (isInEditMode() || displayM4030u == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayM4030u.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                RunnableC1166k runnableC1166k2 = this.mGapWorker;
                runnableC1166k2.f5394c = (long) (1.0E9f / refreshRate);
                threadLocal.set(runnableC1166k2);
            }
            this.mGapWorker.m6303a(this);
        }
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        RunnableC1166k runnableC1166k;
        super.onDetachedFromWindow();
        AbstractC1131m abstractC1131m = this.mItemAnimator;
        if (abstractC1131m != null) {
            abstractC1131m.mo5923k();
        }
        stopScroll();
        this.mIsAttached = false;
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.m6205j();
        if (!ALLOW_THREAD_GAP_WORK || (runnableC1166k = this.mGapWorker) == null) {
            return;
        }
        runnableC1166k.m6311j(this);
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mItemDecorations.get(i10).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll(boolean z10) {
        int i10 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i10;
        if (i10 < 1) {
            this.mLayoutOrScrollCounter = 0;
            if (z10) {
                dispatchContentChangedIfNecessary();
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.mLayout.canScrollHorizontally() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & BmLocated.ALIGN_LEFT) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.mLayout.canScrollVertically()) {
                    f10 = -axisValue2;
                } else if (this.mLayout.canScrollHorizontally()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != LlmConfig.TEMPERATURE_MIN || axisValue != LlmConfig.TEMPERATURE_MIN) {
                nestedScrollByInternal((int) (axisValue * this.mScaledHorizontalScrollFactor), (int) (f10 * this.mScaledVerticalScrollFactor), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (findInterceptingOnItemTouchListener(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            return false;
        }
        boolean zCanScrollHorizontally = abstractC1134p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.mIgnoreMotionEventTillDown) {
                this.mIgnoreMotionEventTillDown = false;
            }
            this.mScrollPointerId = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x10;
            this.mInitialTouchX = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y10;
            this.mInitialTouchY = y10;
            if (this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zCanScrollHorizontally;
            if (zCanScrollVertically) {
                i10 = (zCanScrollHorizontally ? 1 : 0) | 2;
            }
            startNestedScroll(i10, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i11 = x11 - this.mInitialTouchX;
                int i12 = y11 - this.mInitialTouchY;
                if (!zCanScrollHorizontally || Math.abs(i11) <= this.mTouchSlop) {
                    z10 = false;
                } else {
                    this.mLastTouchX = x11;
                    z10 = true;
                }
                if (zCanScrollVertically && Math.abs(i12) > this.mTouchSlop) {
                    this.mLastTouchY = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            cancelScroll();
        } else if (actionMasked == 5) {
            this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x12;
            this.mInitialTouchX = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y12;
            this.mInitialTouchY = y12;
        } else if (actionMasked == 6) {
            onPointerUp(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        C17547q.m85597a(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        C17547q.m85598b();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            defaultOnMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        if (abstractC1134p.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z10;
            if (z10 || this.mAdapter == null) {
                return;
            }
            if (this.mState.f5089e == 1) {
                dispatchLayoutStep1();
            }
            this.mLayout.setMeasureSpecs(i10, i11);
            this.mState.f5094j = true;
            dispatchLayoutStep2();
            this.mLayout.setMeasuredDimensionFromChildren(i10, i11);
            if (this.mLayout.shouldMeasureTwice()) {
                this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), MemoryConstants.f12967GB));
                this.mState.f5094j = true;
                dispatchLayoutStep2();
                this.mLayout.setMeasuredDimensionFromChildren(i10, i11);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i10, i11);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            processAdapterUpdatesAndSetAnimationFlags();
            onExitLayoutOrScroll();
            C1116a0 c1116a0 = this.mState;
            if (c1116a0.f5096l) {
                c1116a0.f5092h = true;
            } else {
                this.mAdapterHelper.m6122j();
                this.mState.f5092h = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.f5096l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC1126h abstractC1126h = this.mAdapter;
        C1116a0 c1116a1 = this.mState;
        if (abstractC1126h != null) {
            c1116a1.f5090f = abstractC1126h.getItemCount();
        } else {
            c1116a1.f5090f = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.onMeasure(this.mRecycler, this.mState, i10, i11);
        stopInterceptRequestLayout(false);
        this.mState.f5092h = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.getSuperState());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.mPendingSavedState;
        if (savedState2 != null) {
            savedState.copyFrom(savedState2);
            return savedState;
        }
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            savedState.mLayoutState = abstractC1134p.onSaveInstanceState();
            return savedState;
        }
        savedState.mLayoutState = null;
        return savedState;
    }

    public void onScrollStateChanged(int i10) {
    }

    public void onScrolled(int i10, int i11) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00da A[PHI: r1
      0x00da: PHI (r1v45 int) = (r1v26 int), (r1v49 int) binds: [B:41:0x00c5, B:46:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        if (dispatchToOnItemTouchListeners(motionEvent)) {
            cancelScroll();
            return true;
        }
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            return false;
        }
        boolean zCanScrollHorizontally = abstractC1134p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.mNestedOffsets;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.mVelocityTracker.addMovement(motionEventObtain);
                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
                float f10 = zCanScrollHorizontally ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                float f11 = zCanScrollVertically ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                if ((f10 == LlmConfig.TEMPERATURE_MIN && f11 == LlmConfig.TEMPERATURE_MIN) || !fling((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                resetScroll();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (iFindPointerIndex < 0) {
                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.mLastTouchX - x10;
                int iMax2 = this.mLastTouchY - y10;
                if (this.mScrollState != 1) {
                    if (zCanScrollHorizontally) {
                        int i10 = this.mTouchSlop;
                        iMax = iMax > 0 ? Math.max(0, iMax - i10) : Math.min(0, iMax + i10);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zCanScrollVertically) {
                        int i11 = this.mTouchSlop;
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - i11) : Math.min(0, iMax2 + i11);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                int i12 = iMax;
                int i13 = iMax2;
                if (this.mScrollState == 1) {
                    int[] iArr3 = this.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    if (dispatchNestedPreScroll(zCanScrollHorizontally ? i12 : 0, zCanScrollVertically ? i13 : 0, iArr3, this.mScrollOffset, 0)) {
                        int[] iArr4 = this.mReusableIntPair;
                        i12 -= iArr4[0];
                        i13 -= iArr4[1];
                        int[] iArr5 = this.mNestedOffsets;
                        int i14 = iArr5[0];
                        int[] iArr6 = this.mScrollOffset;
                        iArr5[0] = i14 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.mScrollOffset;
                    this.mLastTouchX = x10 - iArr7[0];
                    this.mLastTouchY = y10 - iArr7[1];
                    if (scrollByInternal(zCanScrollHorizontally ? i12 : 0, zCanScrollVertically ? i13 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    RunnableC1166k runnableC1166k = this.mGapWorker;
                    if (runnableC1166k != null && (i12 != 0 || i13 != 0)) {
                        runnableC1166k.m6307f(this, i12, i13);
                    }
                }
            } else if (actionMasked == 3) {
                cancelScroll();
            } else if (actionMasked == 5) {
                this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.mLastTouchX = x11;
                this.mInitialTouchX = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.mLastTouchY = y11;
                this.mInitialTouchY = y11;
            } else if (actionMasked == 6) {
                onPointerUp(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.mScrollPointerId = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.mLastTouchX = x12;
        this.mInitialTouchX = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.mLastTouchY = y12;
        this.mInitialTouchY = y12;
        int i15 = zCanScrollHorizontally;
        if (zCanScrollVertically) {
            i15 = (zCanScrollHorizontally ? 1 : 0) | 2;
        }
        startNestedScroll(i15, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        C0762c1.m4003g0(this, this.mItemAnimatorRunner);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z10) {
        this.mDispatchItemsChangedEvent = z10 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(AbstractC1122d0 abstractC1122d0, AbstractC1131m.c cVar) {
        abstractC1122d0.setFlags(0, 8192);
        if (this.mState.f5093i && abstractC1122d0.isUpdated() && !abstractC1122d0.isRemoved() && !abstractC1122d0.shouldIgnore()) {
            this.mViewInfoStore.m6198c(getChangedHolderKey(abstractC1122d0), abstractC1122d0);
        }
        this.mViewInfoStore.m6200e(abstractC1122d0, cVar);
    }

    public void removeAndRecycleViews() {
        AbstractC1131m abstractC1131m = this.mItemAnimator;
        if (abstractC1131m != null) {
            abstractC1131m.mo5923k();
        }
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        this.mRecycler.m5984d();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        boolean zM6233r = this.mChildHelper.m6233r(view);
        if (zM6233r) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.m5977K(childViewHolderInt);
            this.mRecycler.m5970D(childViewHolderInt);
        }
        stopInterceptRequestLayout(!zM6233r);
        return zM6233r;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z10) {
        AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(childViewHolderInt);
                C1178w.m6392a(sb2, exceptionLabel());
                return;
            }
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z10);
    }

    public void removeItemDecoration(AbstractC1133o abstractC1133o) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            abstractC1134p.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(abstractC1133o);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i10) {
        int itemDecorationCount = getItemDecorationCount();
        if (i10 >= 0 && i10 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i10));
            return;
        }
        throw new IndexOutOfBoundsException(i10 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(InterfaceC1136r interfaceC1136r) {
        List<InterfaceC1136r> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(interfaceC1136r);
    }

    public void removeOnItemTouchListener(InterfaceC1138t interfaceC1138t) {
        this.mOnItemTouchListeners.remove(interfaceC1138t);
        if (this.mInterceptingOnItemTouchListener == interfaceC1138t) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(AbstractC1139u abstractC1139u) {
        List<AbstractC1139u> list = this.mScrollListeners;
        if (list != null) {
            list.remove(abstractC1139u);
        }
    }

    public void removeRecyclerListener(InterfaceC1142x interfaceC1142x) {
        this.mRecyclerListeners.remove(interfaceC1142x);
    }

    public void repositionShadowingViews() {
        AbstractC1122d0 abstractC1122d0;
        int iM6222g = this.mChildHelper.m6222g();
        for (int i10 = 0; i10 < iM6222g; i10++) {
            View viewM6221f = this.mChildHelper.m6221f(i10);
            AbstractC1122d0 childViewHolder = getChildViewHolder(viewM6221f);
            if (childViewHolder != null && (abstractC1122d0 = childViewHolder.mShadowingHolder) != null) {
                View view = abstractC1122d0.itemView;
                int left = viewM6221f.getLeft();
                int top = viewM6221f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            requestChildOnScreen(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.mOnItemTouchListeners.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.mOnItemTouchListeners.get(i10).onRequestDisallowInterceptTouchEvent(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int iM6225j = this.mChildHelper.m6225j();
        for (int i10 = 0; i10 < iM6225j; i10++) {
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.m6224i(i10));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zCanScrollHorizontally = abstractC1134p.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i10 = 0;
            }
            if (!zCanScrollVertically) {
                i11 = 0;
            }
            scrollByInternal(i10, i11, null, 0);
        }
    }

    public boolean scrollByInternal(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i10, i11, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i13, i14, i15, i16, this.mScrollOffset, i12, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i24 = iArr5[0];
        this.mLastTouchX = i23 - i24;
        int i25 = this.mLastTouchY;
        int i26 = iArr5[1];
        this.mLastTouchY = i25 - i26;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !C0766d0.m4130a(motionEvent, 8194)) {
                pullGlows(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            considerReleasingGlowsOnScroll(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            dispatchOnScrolled(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    public void scrollStep(int i10, int i11, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        C17547q.m85597a(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iScrollHorizontallyBy = i10 != 0 ? this.mLayout.scrollHorizontallyBy(i10, this.mRecycler, this.mState) : 0;
        int iScrollVerticallyBy = i11 != 0 ? this.mLayout.scrollVerticallyBy(i11, this.mRecycler, this.mState) : 0;
        C17547q.m85598b();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iScrollHorizontallyBy;
            iArr[1] = iScrollVerticallyBy;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i10) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1134p.scrollToPosition(i10);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C1180y c1180y) {
        this.mAccessibilityDelegate = c1180y;
        C0762c1.m4019o0(this, c1180y);
    }

    public void setAdapter(AbstractC1126h abstractC1126h) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC1126h, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC1129k interfaceC1129k) {
        if (interfaceC1129k == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    public boolean setChildImportantForAccessibilityInternal(AbstractC1122d0 abstractC1122d0, int i10) {
        if (!isComputingLayout()) {
            C0762c1.m4037x0(abstractC1122d0.itemView, i10);
            return true;
        }
        abstractC1122d0.mPendingAccessibilityState = i10;
        this.mPendingAccessibilityImportanceChange.add(abstractC1122d0);
        return false;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z10;
        super.setClipToPadding(z10);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C1130l c1130l) {
        C18595i.m90007g(c1130l);
        this.mEdgeEffectFactory = c1130l;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z10) {
        this.mHasFixedSize = z10;
    }

    public void setItemAnimator(AbstractC1131m abstractC1131m) {
        AbstractC1131m abstractC1131m2 = this.mItemAnimator;
        if (abstractC1131m2 != null) {
            abstractC1131m2.mo5923k();
            this.mItemAnimator.m5935w(null);
        }
        this.mItemAnimator = abstractC1131m;
        if (abstractC1131m != null) {
            abstractC1131m.m5935w(this.mItemAnimatorListener);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.mRecycler.m5974H(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(AbstractC1134p abstractC1134p) {
        if (abstractC1134p == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            AbstractC1131m abstractC1131m = this.mItemAnimator;
            if (abstractC1131m != null) {
                abstractC1131m.mo5923k();
            }
            this.mLayout.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
            this.mRecycler.m5984d();
            if (this.mIsAttached) {
                this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
            }
            this.mLayout.setRecyclerView(null);
            this.mLayout = null;
        } else {
            this.mRecycler.m5984d();
        }
        this.mChildHelper.m6230o();
        this.mLayout = abstractC1134p;
        if (abstractC1134p != null) {
            if (abstractC1134p.mRecyclerView != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(abstractC1134p);
                C18111b0.m88302a(sb2, " is already attached to a RecyclerView:", abstractC1134p.mRecyclerView.exceptionLabel());
                return;
            } else {
                abstractC1134p.setRecyclerView(this);
                if (this.mIsAttached) {
                    this.mLayout.dispatchAttachedToWindow(this);
                }
            }
        }
        this.mRecycler.m5978L();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
        } else {
            C16412h0.m82600a("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m4149n(z10);
    }

    public void setOnFlingListener(AbstractC1137s abstractC1137s) {
        this.mOnFlingListener = abstractC1137s;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC1139u abstractC1139u) {
        this.mScrollListener = abstractC1139u;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.mPreserveFocusAfterLayout = z10;
    }

    public void setRecycledViewPool(C1140v c1140v) {
        this.mRecycler.m5972F(c1140v);
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC1142x interfaceC1142x) {
        this.mRecyclerListener = interfaceC1142x;
    }

    public void setScrollState(int i10) {
        if (i10 == this.mScrollState) {
            return;
        }
        this.mScrollState = i10;
        if (i10 != 2) {
            stopScrollersInternal();
        }
        dispatchOnScrollStateChanged(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC1118b0 abstractC1118b0) {
        this.mRecycler.m5973G(abstractC1118b0);
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int iM91915a = accessibilityEvent != null ? C18921b.m91915a(accessibilityEvent) : 0;
        this.mEatenAccessibilityChangeFlags |= iM91915a != 0 ? iM91915a : 0;
        return true;
    }

    public void smoothScrollBy(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!abstractC1134p.canScrollHorizontally()) {
            i10 = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            startNestedScroll(i13, 1);
        }
        this.mViewFlinger.m5878e(i10, i11, i12, interpolator);
    }

    public void smoothScrollToPosition(int i10) {
        if (this.mLayoutSuppressed) {
            return;
        }
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC1134p.smoothScrollToPosition(this, this.mState, i10);
        }
    }

    public void startInterceptRequestLayout() {
        int i10 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i10;
        if (i10 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().m4151p(i10);
    }

    public void stopInterceptRequestLayout(boolean z10) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z10 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z10 && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m4153r();
    }

    public void stopScroll() {
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(AbstractC1126h abstractC1126h, boolean z10) {
        setLayoutFrozen(false);
        setAdapterInternal(abstractC1126h, true, z10);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i10, int i11, Object obj) {
        int i12;
        int iM6225j = this.mChildHelper.m6225j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iM6225j; i14++) {
            View viewM6224i = this.mChildHelper.m6224i(i14);
            AbstractC1122d0 childViewHolderInt = getChildViewHolderInt(viewM6224i);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i12 = childViewHolderInt.mPosition) >= i10 && i12 < i13) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((C1135q) viewM6224i.getLayoutParams()).f5137c = true;
            }
        }
        this.mRecycler.m5980N(i10, i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$j */
    public static abstract class AbstractC1128j {
        public void onChanged() {
        }

        public void onItemRangeChanged(int i10, int i11, Object obj) {
            onItemRangeChanged(i10, i11);
        }

        public void onItemRangeInserted(int i10, int i11) {
        }

        public void onItemRangeMoved(int i10, int i11, int i12) {
        }

        public void onItemRangeRemoved(int i10, int i11) {
        }

        public void onStateRestorationPolicyChanged() {
        }

        public void onItemRangeChanged(int i10, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$o */
    public static abstract class AbstractC1133o {
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, C1116a0 c1116a0) {
            getItemOffsets(rect, ((C1135q) view.getLayoutParams()).m5947b(), recyclerView);
        }

        public void onDraw(Canvas canvas, RecyclerView recyclerView, C1116a0 c1116a0) {
            onDraw(canvas, recyclerView);
        }

        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, C1116a0 c1116a0) {
            onDrawOver(canvas, recyclerView);
        }

        @Deprecated
        public void onDraw(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView) {
        }

        @Deprecated
        public void getItemOffsets(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p */
    public static abstract class AbstractC1134p {
        boolean mAutoMeasure;
        C1161f mChildHelper;
        private int mHeight;
        private int mHeightMode;
        C1158d0 mHorizontalBoundCheck;
        private final C1158d0.b mHorizontalBoundCheckCallback;
        boolean mIsAttachedToWindow;
        private boolean mItemPrefetchEnabled;
        private boolean mMeasurementCacheEnabled;
        int mPrefetchMaxCountObserved;
        boolean mPrefetchMaxObservedInInitialPrefetch;
        RecyclerView mRecyclerView;
        boolean mRequestedSimpleAnimations;
        AbstractC1144z mSmoothScroller;
        C1158d0 mVerticalBoundCheck;
        private final C1158d0.b mVerticalBoundCheckCallback;
        private int mWidth;
        private int mWidthMode;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$a */
        public class a implements C1158d0.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: a */
            public View mo5940a(int i10) {
                return AbstractC1134p.this.getChildAt(i10);
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: b */
            public int mo5941b(View view) {
                return AbstractC1134p.this.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((C1135q) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: c */
            public int mo5942c() {
                return AbstractC1134p.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: d */
            public int mo5943d() {
                return AbstractC1134p.this.getWidth() - AbstractC1134p.this.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: e */
            public int mo5944e(View view) {
                return AbstractC1134p.this.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((C1135q) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$b */
        public class b implements C1158d0.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: a */
            public View mo5940a(int i10) {
                return AbstractC1134p.this.getChildAt(i10);
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: b */
            public int mo5941b(View view) {
                return AbstractC1134p.this.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((C1135q) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: c */
            public int mo5942c() {
                return AbstractC1134p.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: d */
            public int mo5943d() {
                return AbstractC1134p.this.getHeight() - AbstractC1134p.this.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.C1158d0.b
            /* JADX INFO: renamed from: e */
            public int mo5944e(View view) {
                return AbstractC1134p.this.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((C1135q) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$c */
        public interface c {
            /* JADX INFO: renamed from: a */
            void mo5945a(int i10, int i11);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$d */
        public static class d {

            /* JADX INFO: renamed from: a */
            public int f5131a;

            /* JADX INFO: renamed from: b */
            public int f5132b;

            /* JADX INFO: renamed from: c */
            public boolean f5133c;

            /* JADX INFO: renamed from: d */
            public boolean f5134d;
        }

        public AbstractC1134p() {
            a aVar = new a();
            this.mHorizontalBoundCheckCallback = aVar;
            b bVar = new b();
            this.mVerticalBoundCheckCallback = bVar;
            this.mHorizontalBoundCheck = new C1158d0(aVar);
            this.mVerticalBoundCheck = new C1158d0(bVar);
            this.mRequestedSimpleAnimations = false;
            this.mIsAttachedToWindow = false;
            this.mAutoMeasure = false;
            this.mMeasurementCacheEnabled = true;
            this.mItemPrefetchEnabled = true;
        }

        private void addViewInt(View view, int i10, boolean z10) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (z10 || childViewHolderInt.isRemoved()) {
                this.mRecyclerView.mViewInfoStore.m6197b(childViewHolderInt);
            } else {
                this.mRecyclerView.mViewInfoStore.m6211p(childViewHolderInt);
            }
            C1135q c1135q = (C1135q) view.getLayoutParams();
            if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
                if (childViewHolderInt.isScrap()) {
                    childViewHolderInt.unScrap();
                } else {
                    childViewHolderInt.clearReturnedFromScrapFlag();
                }
                this.mChildHelper.m6218c(view, i10, view.getLayoutParams(), false);
            } else {
                ViewParent parent = view.getParent();
                RecyclerView recyclerView = this.mRecyclerView;
                C1161f c1161f = this.mChildHelper;
                if (parent == recyclerView) {
                    int iM6228m = c1161f.m6228m(view);
                    if (i10 == -1) {
                        i10 = this.mChildHelper.m6222g();
                    }
                    if (iM6228m == -1) {
                        C20340s0.m95970a("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:", this.mRecyclerView.indexOfChild(view), this.mRecyclerView.exceptionLabel());
                        return;
                    } else if (iM6228m != i10) {
                        this.mRecyclerView.mLayout.moveView(iM6228m, i10);
                    }
                } else {
                    c1161f.m6216a(view, i10, false);
                    c1135q.f5137c = true;
                    AbstractC1144z abstractC1144z = this.mSmoothScroller;
                    if (abstractC1144z != null && abstractC1144z.isRunning()) {
                        this.mSmoothScroller.onChildAttachedToWindow(view);
                    }
                }
            }
            if (c1135q.f5138d) {
                childViewHolderInt.itemView.invalidate();
                c1135q.f5138d = false;
            }
        }

        public static int chooseSize(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        private void detachViewInternal(int i10, View view) {
            this.mChildHelper.m6219d(i10);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        public static int getChildMeasureSpec(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        private int[] getChildRectangleOnScreenScrollAmount(View view, Rect rect) {
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - paddingLeft;
            int iMin = Math.min(0, i10);
            int i11 = top - paddingTop;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - width;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - height);
            if (getLayoutDirection() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        public static d getProperties(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.RecyclerView, i10, i11);
            dVar.f5131a = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_orientation, 1);
            dVar.f5132b = typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_spanCount, 1);
            dVar.f5133c = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_reverseLayout, false);
            dVar.f5134d = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        private boolean isFocusedChildVisibleAfterScrolling(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int width = getWidth() - getPaddingRight();
            int height = getHeight() - getPaddingBottom();
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(focusedChild, rect);
            return rect.left - i10 < width && rect.right - i10 > paddingLeft && rect.top - i11 < height && rect.bottom - i11 > paddingTop;
        }

        private static boolean isMeasurementUpToDate(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        private void scrapOrRecycleView(C1141w c1141w, int i10, View view) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt.shouldIgnore()) {
                return;
            }
            if (childViewHolderInt.isInvalid() && !childViewHolderInt.isRemoved() && !this.mRecyclerView.mAdapter.hasStableIds()) {
                removeViewAt(i10);
                c1141w.m5970D(childViewHolderInt);
            } else {
                detachViewAt(i10);
                c1141w.m5971E(view);
                this.mRecyclerView.mViewInfoStore.m6206k(childViewHolderInt);
            }
        }

        public void addDisappearingView(View view) {
            addDisappearingView(view, -1);
        }

        public void addView(View view) {
            addView(view, -1);
        }

        public void assertInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertInLayoutOrScroll(str);
            }
        }

        public void assertNotInLayoutOrScroll(String str) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.assertNotInLayoutOrScroll(str);
            }
        }

        public void attachView(View view, int i10, C1135q c1135q) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            boolean zIsRemoved = childViewHolderInt.isRemoved();
            RecyclerView recyclerView = this.mRecyclerView;
            if (zIsRemoved) {
                recyclerView.mViewInfoStore.m6197b(childViewHolderInt);
            } else {
                recyclerView.mViewInfoStore.m6211p(childViewHolderInt);
            }
            this.mChildHelper.m6218c(view, i10, c1135q, childViewHolderInt.isRemoved());
        }

        public void calculateItemDecorationsForChild(View view, Rect rect) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.getItemDecorInsetsForChild(view));
            }
        }

        public boolean canScrollHorizontally() {
            return false;
        }

        public boolean canScrollVertically() {
            return false;
        }

        public boolean checkLayoutParams(C1135q c1135q) {
            return c1135q != null;
        }

        public void collectAdjacentPrefetchPositions(int i10, int i11, C1116a0 c1116a0, c cVar) {
        }

        public void collectInitialPrefetchPositions(int i10, c cVar) {
        }

        public int computeHorizontalScrollExtent(C1116a0 c1116a0) {
            return 0;
        }

        public int computeHorizontalScrollOffset(C1116a0 c1116a0) {
            return 0;
        }

        public int computeHorizontalScrollRange(C1116a0 c1116a0) {
            return 0;
        }

        public int computeVerticalScrollExtent(C1116a0 c1116a0) {
            return 0;
        }

        public int computeVerticalScrollOffset(C1116a0 c1116a0) {
            return 0;
        }

        public int computeVerticalScrollRange(C1116a0 c1116a0) {
            return 0;
        }

        public void detachAndScrapAttachedViews(C1141w c1141w) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                scrapOrRecycleView(c1141w, childCount, getChildAt(childCount));
            }
        }

        public void detachAndScrapView(View view, C1141w c1141w) {
            scrapOrRecycleView(c1141w, this.mChildHelper.m6228m(view), view);
        }

        public void detachAndScrapViewAt(int i10, C1141w c1141w) {
            scrapOrRecycleView(c1141w, i10, getChildAt(i10));
        }

        public void detachView(View view) {
            int iM6228m = this.mChildHelper.m6228m(view);
            if (iM6228m >= 0) {
                detachViewInternal(iM6228m, view);
            }
        }

        public void detachViewAt(int i10) {
            detachViewInternal(i10, getChildAt(i10));
        }

        public void dispatchAttachedToWindow(RecyclerView recyclerView) {
            this.mIsAttachedToWindow = true;
            onAttachedToWindow(recyclerView);
        }

        public void dispatchDetachedFromWindow(RecyclerView recyclerView, C1141w c1141w) {
            this.mIsAttachedToWindow = false;
            onDetachedFromWindow(recyclerView, c1141w);
        }

        public void endAnimation(View view) {
            AbstractC1131m abstractC1131m = this.mRecyclerView.mItemAnimator;
            if (abstractC1131m != null) {
                abstractC1131m.mo5922j(RecyclerView.getChildViewHolderInt(view));
            }
        }

        public View findContainingItemView(View view) {
            View viewFindContainingItemView;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (viewFindContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.m6229n(viewFindContainingItemView)) {
                return null;
            }
            return viewFindContainingItemView;
        }

        public View findViewByPosition(int i10) {
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
                if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i10 && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.m5871e() || !childViewHolderInt.isRemoved())) {
                    return childAt;
                }
            }
            return null;
        }

        public abstract C1135q generateDefaultLayoutParams();

        public C1135q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C1135q) {
                return new C1135q((C1135q) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1135q((ViewGroup.MarginLayoutParams) layoutParams) : new C1135q(layoutParams);
        }

        public int getBaseline() {
            return -1;
        }

        public int getBottomDecorationHeight(View view) {
            return ((C1135q) view.getLayoutParams()).f5136b.bottom;
        }

        public View getChildAt(int i10) {
            C1161f c1161f = this.mChildHelper;
            if (c1161f != null) {
                return c1161f.m6221f(i10);
            }
            return null;
        }

        public int getChildCount() {
            C1161f c1161f = this.mChildHelper;
            if (c1161f != null) {
                return c1161f.m6222g();
            }
            return 0;
        }

        public boolean getClipToPadding() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.mClipToPadding;
        }

        public int getColumnCountForAccessibility(C1141w c1141w, C1116a0 c1116a0) {
            return -1;
        }

        public int getDecoratedBottom(View view) {
            return view.getBottom() + getBottomDecorationHeight(view);
        }

        public void getDecoratedBoundsWithMargins(View view, Rect rect) {
            RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
        }

        public int getDecoratedLeft(View view) {
            return view.getLeft() - getLeftDecorationWidth(view);
        }

        public int getDecoratedMeasuredHeight(View view) {
            Rect rect = ((C1135q) view.getLayoutParams()).f5136b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        public int getDecoratedMeasuredWidth(View view) {
            Rect rect = ((C1135q) view.getLayoutParams()).f5136b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        public int getDecoratedRight(View view) {
            return view.getRight() + getRightDecorationWidth(view);
        }

        public int getDecoratedTop(View view) {
            return view.getTop() - getTopDecorationHeight(view);
        }

        public View getFocusedChild() {
            View focusedChild;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.m6229n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        public int getHeight() {
            return this.mHeight;
        }

        public int getHeightMode() {
            return this.mHeightMode;
        }

        public int getItemCount() {
            RecyclerView recyclerView = this.mRecyclerView;
            AbstractC1126h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        public int getItemViewType(View view) {
            return RecyclerView.getChildViewHolderInt(view).getItemViewType();
        }

        public int getLayoutDirection() {
            return C0762c1.m3952A(this.mRecyclerView);
        }

        public int getLeftDecorationWidth(View view) {
            return ((C1135q) view.getLayoutParams()).f5136b.left;
        }

        public int getMinimumHeight() {
            return C0762c1.m3954B(this.mRecyclerView);
        }

        public int getMinimumWidth() {
            return C0762c1.m3956C(this.mRecyclerView);
        }

        public int getPaddingBottom() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public int getPaddingEnd() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return C0762c1.m3960E(recyclerView);
            }
            return 0;
        }

        public int getPaddingLeft() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public int getPaddingRight() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public int getPaddingStart() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return C0762c1.m3962F(recyclerView);
            }
            return 0;
        }

        public int getPaddingTop() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        public int getPosition(View view) {
            return ((C1135q) view.getLayoutParams()).m5947b();
        }

        public int getRightDecorationWidth(View view) {
            return ((C1135q) view.getLayoutParams()).f5136b.right;
        }

        public int getRowCountForAccessibility(C1141w c1141w, C1116a0 c1116a0) {
            return -1;
        }

        public int getSelectionModeForAccessibility(C1141w c1141w, C1116a0 c1116a0) {
            return 0;
        }

        public int getTopDecorationHeight(View view) {
            return ((C1135q) view.getLayoutParams()).f5136b.top;
        }

        public void getTransformedBoundingBox(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((C1135q) view.getLayoutParams()).f5136b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.mRecyclerView != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.mRecyclerView.mTempRectF;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public int getWidth() {
            return this.mWidth;
        }

        public int getWidthMode() {
            return this.mWidthMode;
        }

        public boolean hasFlexibleChildInBothOrientations() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                ViewGroup.LayoutParams layoutParams = getChildAt(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        public boolean hasFocus() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.hasFocus();
        }

        public void ignoreView(View view) {
            ViewParent parent = view.getParent();
            RecyclerView recyclerView = this.mRecyclerView;
            if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
                C18229i.m88596a("View should be fully attached to be ignored", this.mRecyclerView.exceptionLabel());
                return;
            }
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.addFlags(128);
            this.mRecyclerView.mViewInfoStore.m6212q(childViewHolderInt);
        }

        public boolean isAttachedToWindow() {
            return this.mIsAttachedToWindow;
        }

        public boolean isAutoMeasureEnabled() {
            return this.mAutoMeasure;
        }

        public boolean isFocused() {
            RecyclerView recyclerView = this.mRecyclerView;
            return recyclerView != null && recyclerView.isFocused();
        }

        public final boolean isItemPrefetchEnabled() {
            return this.mItemPrefetchEnabled;
        }

        public boolean isLayoutHierarchical(C1141w c1141w, C1116a0 c1116a0) {
            return false;
        }

        public boolean isMeasurementCacheEnabled() {
            return this.mMeasurementCacheEnabled;
        }

        public boolean isSmoothScrolling() {
            AbstractC1144z abstractC1144z = this.mSmoothScroller;
            return abstractC1144z != null && abstractC1144z.isRunning();
        }

        public boolean isViewPartiallyVisible(View view, boolean z10, boolean z11) {
            boolean z12 = this.mHorizontalBoundCheck.m6189b(view, 24579) && this.mVerticalBoundCheck.m6189b(view, 24579);
            return z10 ? z12 : !z12;
        }

        public void layoutDecorated(View view, int i10, int i11, int i12, int i13) {
            Rect rect = ((C1135q) view.getLayoutParams()).f5136b;
            view.layout(i10 + rect.left, i11 + rect.top, i12 - rect.right, i13 - rect.bottom);
        }

        public void layoutDecoratedWithMargins(View view, int i10, int i11, int i12, int i13) {
            C1135q c1135q = (C1135q) view.getLayoutParams();
            Rect rect = c1135q.f5136b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) c1135q).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) c1135q).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) c1135q).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin);
        }

        public void measureChild(View view, int i10, int i11) {
            C1135q c1135q = (C1135q) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i12 = i10 + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i13 = i11 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + i12, ((ViewGroup.MarginLayoutParams) c1135q).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + i13, ((ViewGroup.MarginLayoutParams) c1135q).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c1135q)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void measureChildWithMargins(View view, int i10, int i11) {
            C1135q c1135q = (C1135q) view.getLayoutParams();
            Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
            int i12 = i10 + itemDecorInsetsForChild.left + itemDecorInsetsForChild.right;
            int i13 = i11 + itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom;
            int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c1135q).leftMargin + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin + i12, ((ViewGroup.MarginLayoutParams) c1135q).width, canScrollHorizontally());
            int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) c1135q).height, canScrollVertically());
            if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, c1135q)) {
                view.measure(childMeasureSpec, childMeasureSpec2);
            }
        }

        public void moveView(int i10, int i11) {
            View childAt = getChildAt(i10);
            if (childAt != null) {
                detachViewAt(i10);
                attachView(childAt, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.mRecyclerView.toString());
            }
        }

        public void offsetChildrenHorizontal(int i10) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenHorizontal(i10);
            }
        }

        public void offsetChildrenVertical(int i10) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.offsetChildrenVertical(i10);
            }
        }

        public void onAdapterChanged(AbstractC1126h abstractC1126h, AbstractC1126h abstractC1126h2) {
        }

        public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i10, int i11) {
            return false;
        }

        public void onAttachedToWindow(RecyclerView recyclerView) {
        }

        public void onDetachedFromWindow(RecyclerView recyclerView, C1141w c1141w) {
            onDetachedFromWindow(recyclerView);
        }

        public View onFocusSearchFailed(View view, int i10, C1141w c1141w, C1116a0 c1116a0) {
            return null;
        }

        public void onInitializeAccessibilityEvent(C1141w c1141w, C1116a0 c1116a0, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            AbstractC1126h abstractC1126h = this.mRecyclerView.mAdapter;
            if (abstractC1126h != null) {
                accessibilityEvent.setItemCount(abstractC1126h.getItemCount());
            }
        }

        public void onInitializeAccessibilityNodeInfo(C1141w c1141w, C1116a0 c1116a0, C18939t c18939t) {
            if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
                c18939t.m91973a(8192);
                c18939t.m92022z0(true);
            }
            if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
                c18939t.m91973a(4096);
                c18939t.m92022z0(true);
            }
            c18939t.m91989i0(C18939t.e.m92036b(getRowCountForAccessibility(c1141w, c1116a0), getColumnCountForAccessibility(c1141w, c1116a0), isLayoutHierarchical(c1141w, c1116a0), getSelectionModeForAccessibility(c1141w, c1116a0)));
        }

        public void onInitializeAccessibilityNodeInfoForItem(View view, C18939t c18939t) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt == null || childViewHolderInt.isRemoved() || this.mChildHelper.m6229n(childViewHolderInt.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, c18939t);
        }

        public View onInterceptFocusSearch(View view, int i10) {
            return null;
        }

        public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        }

        public void onItemsChanged(RecyclerView recyclerView) {
        }

        public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
            onItemsUpdated(recyclerView, i10, i11);
        }

        public void onLayoutChildren(C1141w c1141w, C1116a0 c1116a0) {
            Log.e(RecyclerView.TAG, "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public void onLayoutCompleted(C1116a0 c1116a0) {
        }

        public void onMeasure(C1141w c1141w, C1116a0 c1116a0, int i10, int i11) {
            this.mRecyclerView.defaultOnMeasure(i10, i11);
        }

        @Deprecated
        public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
            return isSmoothScrolling() || recyclerView.isComputingLayout();
        }

        public void onRestoreInstanceState(Parcelable parcelable) {
        }

        public Parcelable onSaveInstanceState() {
            return null;
        }

        public void onScrollStateChanged(int i10) {
        }

        public void onSmoothScrollerStopped(AbstractC1144z abstractC1144z) {
            if (this.mSmoothScroller == abstractC1144z) {
                this.mSmoothScroller = null;
            }
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0044 A[PHI: r8
          0x0044: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:24:0x0063, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        public boolean performAccessibilityAction(C1141w c1141w, C1116a0 c1116a0, int i10, Bundle bundle) {
            int height;
            int width;
            int i11;
            int i12;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView == null) {
                return false;
            }
            if (i10 == 4096) {
                height = recyclerView.canScrollVertically(1) ? (getHeight() - getPaddingTop()) - getPaddingBottom() : 0;
                if (this.mRecyclerView.canScrollHorizontally(1)) {
                    width = (getWidth() - getPaddingLeft()) - getPaddingRight();
                    i11 = height;
                    i12 = width;
                } else {
                    i11 = height;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                height = recyclerView.canScrollVertically(-1) ? -((getHeight() - getPaddingTop()) - getPaddingBottom()) : 0;
                if (this.mRecyclerView.canScrollHorizontally(-1)) {
                    width = -((getWidth() - getPaddingLeft()) - getPaddingRight());
                    i11 = height;
                    i12 = width;
                } else {
                    i11 = height;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.mRecyclerView.smoothScrollBy(i12, i11, null, Integer.MIN_VALUE, true);
            return true;
        }

        public boolean performAccessibilityActionForItem(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityActionForItem(recyclerView.mRecycler, recyclerView.mState, view, i10, bundle);
        }

        public void postOnAnimation(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                C0762c1.m4003g0(recyclerView, runnable);
            }
        }

        public void removeAllViews() {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                this.mChildHelper.m6232q(childCount);
            }
        }

        public void removeAndRecycleAllViews(C1141w c1141w) {
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                    removeAndRecycleViewAt(childCount, c1141w);
                }
            }
        }

        public void removeAndRecycleScrapInt(C1141w c1141w) {
            int iM5991k = c1141w.m5991k();
            for (int i10 = iM5991k - 1; i10 >= 0; i10--) {
                View viewM5995o = c1141w.m5995o(i10);
                AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(viewM5995o);
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.setIsRecyclable(false);
                    if (childViewHolderInt.isTmpDetached()) {
                        this.mRecyclerView.removeDetachedView(viewM5995o, false);
                    }
                    AbstractC1131m abstractC1131m = this.mRecyclerView.mItemAnimator;
                    if (abstractC1131m != null) {
                        abstractC1131m.mo5922j(childViewHolderInt);
                    }
                    childViewHolderInt.setIsRecyclable(true);
                    c1141w.m6006z(viewM5995o);
                }
            }
            c1141w.m5986f();
            if (iM5991k > 0) {
                this.mRecyclerView.invalidate();
            }
        }

        public void removeAndRecycleView(View view, C1141w c1141w) {
            removeView(view);
            c1141w.m5969C(view);
        }

        public void removeAndRecycleViewAt(int i10, C1141w c1141w) {
            View childAt = getChildAt(i10);
            removeViewAt(i10);
            c1141w.m5969C(childAt);
        }

        public boolean removeCallbacks(Runnable runnable) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        public void removeDetachedView(View view) {
            this.mRecyclerView.removeDetachedView(view, false);
        }

        public void removeView(View view) {
            this.mChildHelper.m6231p(view);
        }

        public void removeViewAt(int i10) {
            if (getChildAt(i10) != null) {
                this.mChildHelper.m6232q(i10);
            }
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] childRectangleOnScreenScrollAmount = getChildRectangleOnScreenScrollAmount(view, rect);
            int i10 = childRectangleOnScreenScrollAmount[0];
            int i11 = childRectangleOnScreenScrollAmount[1];
            if ((z11 && !isFocusedChildVisibleAfterScrolling(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.smoothScrollBy(i10, i11);
            }
            return true;
        }

        public void requestLayout() {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void requestSimpleAnimationsInNextLayout() {
            this.mRequestedSimpleAnimations = true;
        }

        public int scrollHorizontallyBy(int i10, C1141w c1141w, C1116a0 c1116a0) {
            return 0;
        }

        public void scrollToPosition(int i10) {
        }

        public int scrollVerticallyBy(int i10, C1141w c1141w, C1116a0 c1116a0) {
            return 0;
        }

        @Deprecated
        public void setAutoMeasureEnabled(boolean z10) {
            this.mAutoMeasure = z10;
        }

        public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
            setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), MemoryConstants.f12967GB));
        }

        public final void setItemPrefetchEnabled(boolean z10) {
            if (z10 != this.mItemPrefetchEnabled) {
                this.mItemPrefetchEnabled = z10;
                this.mPrefetchMaxCountObserved = 0;
                RecyclerView recyclerView = this.mRecyclerView;
                if (recyclerView != null) {
                    recyclerView.mRecycler.m5978L();
                }
            }
        }

        public void setMeasureSpecs(int i10, int i11) {
            this.mWidth = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.mWidthMode = mode;
            if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                this.mWidth = 0;
            }
            this.mHeight = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.mHeightMode = mode2;
            if (mode2 != 0 || RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
                return;
            }
            this.mHeight = 0;
        }

        public void setMeasuredDimension(Rect rect, int i10, int i11) {
            setMeasuredDimension(chooseSize(i10, rect.width() + getPaddingLeft() + getPaddingRight(), getMinimumWidth()), chooseSize(i11, rect.height() + getPaddingTop() + getPaddingBottom(), getMinimumHeight()));
        }

        public void setMeasuredDimensionFromChildren(int i10, int i11) {
            int childCount = getChildCount();
            if (childCount == 0) {
                this.mRecyclerView.defaultOnMeasure(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = getChildAt(i16);
                Rect rect = this.mRecyclerView.mTempRect;
                getDecoratedBoundsWithMargins(childAt, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.mRecyclerView.mTempRect.set(i15, i13, i12, i14);
            setMeasuredDimension(this.mRecyclerView.mTempRect, i10, i11);
        }

        public void setMeasurementCacheEnabled(boolean z10) {
            this.mMeasurementCacheEnabled = z10;
        }

        public void setRecyclerView(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.mRecyclerView = null;
                this.mChildHelper = null;
                this.mWidth = 0;
                this.mHeight = 0;
            } else {
                this.mRecyclerView = recyclerView;
                this.mChildHelper = recyclerView.mChildHelper;
                this.mWidth = recyclerView.getWidth();
                this.mHeight = recyclerView.getHeight();
            }
            this.mWidthMode = MemoryConstants.f12967GB;
            this.mHeightMode = MemoryConstants.f12967GB;
        }

        public boolean shouldMeasureChild(View view, int i10, int i11, C1135q c1135q) {
            return (!view.isLayoutRequested() && this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) c1135q).width) && isMeasurementUpToDate(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) c1135q).height)) ? false : true;
        }

        public boolean shouldMeasureTwice() {
            return false;
        }

        public boolean shouldReMeasureChild(View view, int i10, int i11, C1135q c1135q) {
            return (this.mMeasurementCacheEnabled && isMeasurementUpToDate(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) c1135q).width) && isMeasurementUpToDate(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) c1135q).height)) ? false : true;
        }

        public void smoothScrollToPosition(RecyclerView recyclerView, C1116a0 c1116a0, int i10) {
            Log.e(RecyclerView.TAG, "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public void startSmoothScroll(AbstractC1144z abstractC1144z) {
            AbstractC1144z abstractC1144z2 = this.mSmoothScroller;
            if (abstractC1144z2 != null && abstractC1144z != abstractC1144z2 && abstractC1144z2.isRunning()) {
                this.mSmoothScroller.stop();
            }
            this.mSmoothScroller = abstractC1144z;
            abstractC1144z.start(this.mRecyclerView, this);
        }

        public void stopIgnoringView(View view) {
            AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            childViewHolderInt.stopIgnoring();
            childViewHolderInt.resetInternal();
            childViewHolderInt.addFlags(4);
        }

        public void stopSmoothScroller() {
            AbstractC1144z abstractC1144z = this.mSmoothScroller;
            if (abstractC1144z != null) {
                abstractC1144z.stop();
            }
        }

        public boolean supportsPredictiveItemAnimations() {
            return false;
        }

        @Deprecated
        public void onDetachedFromWindow(RecyclerView recyclerView) {
        }

        public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11) {
        }

        public void addDisappearingView(View view, int i10) {
            addViewInt(view, i10, true);
        }

        public void addView(View view, int i10) {
            addViewInt(view, i10, false);
        }

        public boolean performAccessibilityActionForItem(C1141w c1141w, C1116a0 c1116a0, View view, int i10, Bundle bundle) {
            return false;
        }

        public boolean onRequestChildFocus(RecyclerView recyclerView, C1116a0 c1116a0, View view, View view2) {
            return onRequestChildFocus(recyclerView, view, view2);
        }

        public C1135q generateLayoutParams(Context context, AttributeSet attributeSet) {
            return new C1135q(context, attributeSet);
        }

        public void onInitializeAccessibilityNodeInfoForItem(C1141w c1141w, C1116a0 c1116a0, View view, C18939t c18939t) {
        }

        public void attachView(View view, int i10) {
            attachView(view, i10, (C1135q) view.getLayoutParams());
        }

        public void attachView(View view) {
            attachView(view, -1);
        }

        public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return requestChildRectangleOnScreen(recyclerView, view, rect, z10, false);
        }

        public void setMeasuredDimension(int i10, int i11) {
            this.mRecyclerView.setMeasuredDimension(i10, i11);
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000c A[PHI: r3
          0x000c: PHI (r3v5 int) = (r3v0 int), (r3v2 int), (r3v0 int) binds: [B:7:0x0010, B:11:0x0016, B:4:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:6:0x000e  */
        @Deprecated
        public static int getChildMeasureSpec(int i10, int i11, int i12, boolean z10) {
            int i13 = i10 - i11;
            int i14 = 0;
            int iMax = Math.max(0, i13);
            if (z10) {
                if (i12 >= 0) {
                    i14 = 1073741824;
                } else {
                    i12 = 0;
                }
            } else if (i12 >= 0) {
                i14 = 1073741824;
            } else if (i12 == -1) {
                i12 = iMax;
                i14 = 1073741824;
            } else if (i12 == -2) {
                i14 = Integer.MIN_VALUE;
                i12 = iMax;
            } else {
                i12 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i12, i14);
        }

        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityEvent(recyclerView.mRecycler, recyclerView.mState, accessibilityEvent);
        }

        public void onInitializeAccessibilityNodeInfo(C18939t c18939t) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfo(recyclerView.mRecycler, recyclerView.mState, c18939t);
        }

        public boolean performAccessibilityAction(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.mRecyclerView;
            return performAccessibilityAction(recyclerView.mRecycler, recyclerView.mState, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h */
    public static abstract class AbstractC1126h<VH extends AbstractC1122d0> {
        private final C1127i mObservable = new C1127i();
        private boolean mHasStableIds = false;
        private a mStateRestorationPolicy = a.ALLOW;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h$a */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void bindViewHolder(VH vh2, int i10) {
            boolean z10 = vh2.mBindingAdapter == null;
            if (z10) {
                vh2.mPosition = i10;
                if (hasStableIds()) {
                    vh2.mItemId = getItemId(i10);
                }
                vh2.setFlags(1, 519);
                C17547q.m85597a(RecyclerView.TRACE_BIND_VIEW_TAG);
            }
            vh2.mBindingAdapter = this;
            onBindViewHolder(vh2, i10, vh2.getUnmodifiedPayloads());
            if (z10) {
                vh2.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh2.itemView.getLayoutParams();
                if (layoutParams instanceof C1135q) {
                    ((C1135q) layoutParams).f5137c = true;
                }
                C17547q.m85598b();
            }
        }

        public boolean canRestoreState() {
            int i10 = C1125g.f5113a[this.mStateRestorationPolicy.ordinal()];
            return i10 != 1 && (i10 != 2 || getItemCount() > 0);
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i10) {
            try {
                C17547q.m85597a(RecyclerView.TRACE_CREATE_VIEW_TAG);
                VH vh2 = (VH) onCreateViewHolder(viewGroup, i10);
                if (vh2.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh2.mItemViewType = i10;
                C17547q.m85598b();
                return vh2;
            } catch (Throwable th2) {
                C17547q.m85598b();
                throw th2;
            }
        }

        public int findRelativeAdapterPositionIn(AbstractC1126h<? extends AbstractC1122d0> abstractC1126h, AbstractC1122d0 abstractC1122d0, int i10) {
            if (abstractC1126h == this) {
                return i10;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i10) {
            return -1L;
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        public final a getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.m5904a();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m5905b();
        }

        public final void notifyItemChanged(int i10) {
            this.mObservable.m5907d(i10, 1);
        }

        public final void notifyItemInserted(int i10) {
            this.mObservable.m5909f(i10, 1);
        }

        public final void notifyItemMoved(int i10, int i11) {
            this.mObservable.m5906c(i10, i11);
        }

        public final void notifyItemRangeChanged(int i10, int i11) {
            this.mObservable.m5907d(i10, i11);
        }

        public final void notifyItemRangeInserted(int i10, int i11) {
            this.mObservable.m5909f(i10, i11);
        }

        public final void notifyItemRangeRemoved(int i10, int i11) {
            this.mObservable.m5910g(i10, i11);
        }

        public final void notifyItemRemoved(int i10) {
            this.mObservable.m5910g(i10, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(VH vh2, int i10);

        public void onBindViewHolder(VH vh2, int i10, List<Object> list) {
            onBindViewHolder(vh2, i10);
        }

        public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i10);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(VH vh2) {
            return false;
        }

        public void onViewAttachedToWindow(VH vh2) {
        }

        public void onViewDetachedFromWindow(VH vh2) {
        }

        public void onViewRecycled(VH vh2) {
        }

        public void registerAdapterDataObserver(AbstractC1128j abstractC1128j) {
            this.mObservable.registerObserver(abstractC1128j);
        }

        public void setHasStableIds(boolean z10) {
            if (hasObservers()) {
                C18248r0.m88772a("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            } else {
                this.mHasStableIds = z10;
            }
        }

        public void setStateRestorationPolicy(a aVar) {
            this.mStateRestorationPolicy = aVar;
            this.mObservable.m5911h();
        }

        public void unregisterAdapterDataObserver(AbstractC1128j abstractC1128j) {
            this.mObservable.unregisterObserver(abstractC1128j);
        }

        public final void notifyItemRangeChanged(int i10, int i11, Object obj) {
            this.mObservable.m5908e(i10, i11, obj);
        }

        public final void notifyItemChanged(int i10, Object obj) {
            this.mObservable.m5908e(i10, 1, obj);
        }
    }

    public void stopNestedScroll(int i10) {
        getScrollingChildHelper().m4154s(i10);
    }

    public boolean hasNestedScrollingParent(int i10) {
        return getScrollingChildHelper().m4147l(i10);
    }

    public boolean startNestedScroll(int i10, int i11) {
        return getScrollingChildHelper().m4152q(i10, i11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m4138c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().m4141f(i10, i11, i12, i13, iArr);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q */
    public static class C1135q extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        public AbstractC1122d0 f5135a;

        /* JADX INFO: renamed from: b */
        public final Rect f5136b;

        /* JADX INFO: renamed from: c */
        public boolean f5137c;

        /* JADX INFO: renamed from: d */
        public boolean f5138d;

        public C1135q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5136b = new Rect();
            this.f5137c = true;
            this.f5138d = false;
        }

        @Deprecated
        /* JADX INFO: renamed from: a */
        public int m5946a() {
            return this.f5135a.getBindingAdapterPosition();
        }

        /* JADX INFO: renamed from: b */
        public int m5947b() {
            return this.f5135a.getLayoutPosition();
        }

        @Deprecated
        /* JADX INFO: renamed from: c */
        public int m5948c() {
            return this.f5135a.getPosition();
        }

        /* JADX INFO: renamed from: d */
        public boolean m5949d() {
            return this.f5135a.isUpdated();
        }

        /* JADX INFO: renamed from: e */
        public boolean m5950e() {
            return this.f5135a.isRemoved();
        }

        /* JADX INFO: renamed from: f */
        public boolean m5951f() {
            return this.f5135a.isInvalid();
        }

        public C1135q(int i10, int i11) {
            super(i10, i11);
            this.f5136b = new Rect();
            this.f5137c = true;
            this.f5138d = false;
        }

        public C1135q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5136b = new Rect();
            this.f5137c = true;
            this.f5138d = false;
        }

        public C1135q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5136b = new Rect();
            this.f5137c = true;
            this.f5138d = false;
        }

        public C1135q(C1135q c1135q) {
            super((ViewGroup.LayoutParams) c1135q);
            this.f5136b = new Rect();
            this.f5137c = true;
            this.f5138d = false;
        }
    }

    public final void dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().m4140e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1114a();
        Parcelable mLayoutState;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$SavedState$a */
        public class C1114a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.mLayoutState = parcel.readParcelable(classLoader == null ? AbstractC1134p.class.getClassLoader() : classLoader);
        }

        public void copyFrom(SavedState savedState) {
            this.mLayoutState = savedState.mLayoutState;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.mLayoutState, 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z */
    public static abstract class AbstractC1144z {
        private AbstractC1134p mLayoutManager;
        private boolean mPendingInitialRun;
        private RecyclerView mRecyclerView;
        private boolean mRunning;
        private boolean mStarted;
        private View mTargetView;
        private int mTargetPosition = -1;
        private final a mRecyclingAction = new a(0, 0);

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z$b */
        public interface b {
            PointF computeScrollVectorForPosition(int i10);
        }

        public PointF computeScrollVectorForPosition(int i10) {
            Object layoutManager = getLayoutManager();
            if (layoutManager instanceof b) {
                return ((b) layoutManager).computeScrollVectorForPosition(i10);
            }
            Log.w(RecyclerView.TAG, "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public View findViewByPosition(int i10) {
            return this.mRecyclerView.mLayout.findViewByPosition(i10);
        }

        public int getChildCount() {
            return this.mRecyclerView.mLayout.getChildCount();
        }

        public int getChildPosition(View view) {
            return this.mRecyclerView.getChildLayoutPosition(view);
        }

        public AbstractC1134p getLayoutManager() {
            return this.mLayoutManager;
        }

        public int getTargetPosition() {
            return this.mTargetPosition;
        }

        @Deprecated
        public void instantScrollToPosition(int i10) {
            this.mRecyclerView.scrollToPosition(i10);
        }

        public boolean isPendingInitialRun() {
            return this.mPendingInitialRun;
        }

        public boolean isRunning() {
            return this.mRunning;
        }

        public void normalize(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        public void onAnimation(int i10, int i11) {
            PointF pointFComputeScrollVectorForPosition;
            RecyclerView recyclerView = this.mRecyclerView;
            if (this.mTargetPosition == -1 || recyclerView == null) {
                stop();
            }
            if (this.mPendingInitialRun && this.mTargetView == null && this.mLayoutManager != null && (pointFComputeScrollVectorForPosition = computeScrollVectorForPosition(this.mTargetPosition)) != null) {
                float f10 = pointFComputeScrollVectorForPosition.x;
                if (f10 != LlmConfig.TEMPERATURE_MIN || pointFComputeScrollVectorForPosition.y != LlmConfig.TEMPERATURE_MIN) {
                    recyclerView.scrollStep((int) Math.signum(f10), (int) Math.signum(pointFComputeScrollVectorForPosition.y), null);
                }
            }
            this.mPendingInitialRun = false;
            View view = this.mTargetView;
            if (view != null) {
                if (getChildPosition(view) == this.mTargetPosition) {
                    onTargetFound(this.mTargetView, recyclerView.mState, this.mRecyclingAction);
                    this.mRecyclingAction.m6011c(recyclerView);
                    stop();
                } else {
                    Log.e(RecyclerView.TAG, "Passed over target position while smooth scrolling.");
                    this.mTargetView = null;
                }
            }
            if (this.mRunning) {
                onSeekTargetStep(i10, i11, recyclerView.mState, this.mRecyclingAction);
                boolean zM6009a = this.mRecyclingAction.m6009a();
                this.mRecyclingAction.m6011c(recyclerView);
                if (zM6009a && this.mRunning) {
                    this.mPendingInitialRun = true;
                    recyclerView.mViewFlinger.m5877d();
                }
            }
        }

        public void onChildAttachedToWindow(View view) {
            if (getChildPosition(view) == getTargetPosition()) {
                this.mTargetView = view;
            }
        }

        public abstract void onSeekTargetStep(int i10, int i11, C1116a0 c1116a0, a aVar);

        public abstract void onStart();

        public abstract void onStop();

        public abstract void onTargetFound(View view, C1116a0 c1116a0, a aVar);

        public void setTargetPosition(int i10) {
            this.mTargetPosition = i10;
        }

        public void start(RecyclerView recyclerView, AbstractC1134p abstractC1134p) {
            recyclerView.mViewFlinger.m5879f();
            if (this.mStarted) {
                Log.w(RecyclerView.TAG, "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.mRecyclerView = recyclerView;
            this.mLayoutManager = abstractC1134p;
            int i10 = this.mTargetPosition;
            if (i10 == -1) {
                C16412h0.m82600a("Invalid target position");
                return;
            }
            recyclerView.mState.f5085a = i10;
            this.mRunning = true;
            this.mPendingInitialRun = true;
            this.mTargetView = findViewByPosition(getTargetPosition());
            onStart();
            this.mRecyclerView.mViewFlinger.m5877d();
            this.mStarted = true;
        }

        public final void stop() {
            if (this.mRunning) {
                this.mRunning = false;
                onStop();
                this.mRecyclerView.mState.f5085a = -1;
                this.mTargetView = null;
                this.mTargetPosition = -1;
                this.mPendingInitialRun = false;
                this.mLayoutManager.onSmoothScrollerStopped(this);
                this.mLayoutManager = null;
                this.mRecyclerView = null;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public int f5154a;

            /* JADX INFO: renamed from: b */
            public int f5155b;

            /* JADX INFO: renamed from: c */
            public int f5156c;

            /* JADX INFO: renamed from: d */
            public int f5157d;

            /* JADX INFO: renamed from: e */
            public Interpolator f5158e;

            /* JADX INFO: renamed from: f */
            public boolean f5159f;

            /* JADX INFO: renamed from: g */
            public int f5160g;

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f5157d = -1;
                this.f5159f = false;
                this.f5160g = 0;
                this.f5154a = i10;
                this.f5155b = i11;
                this.f5156c = i12;
                this.f5158e = interpolator;
            }

            /* JADX INFO: renamed from: a */
            public boolean m6009a() {
                return this.f5157d >= 0;
            }

            /* JADX INFO: renamed from: b */
            public void m6010b(int i10) {
                this.f5157d = i10;
            }

            /* JADX INFO: renamed from: c */
            public void m6011c(RecyclerView recyclerView) {
                int i10 = this.f5157d;
                if (i10 >= 0) {
                    this.f5157d = -1;
                    recyclerView.jumpToPositionForSmoothScroller(i10);
                    this.f5159f = false;
                } else {
                    if (!this.f5159f) {
                        this.f5160g = 0;
                        return;
                    }
                    m6013e();
                    recyclerView.mViewFlinger.m5878e(this.f5154a, this.f5155b, this.f5156c, this.f5158e);
                    int i11 = this.f5160g + 1;
                    this.f5160g = i11;
                    if (i11 > 10) {
                        Log.e(RecyclerView.TAG, "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f5159f = false;
                }
            }

            /* JADX INFO: renamed from: d */
            public void m6012d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f5154a = i10;
                this.f5155b = i11;
                this.f5156c = i12;
                this.f5158e = interpolator;
                this.f5159f = true;
            }

            /* JADX INFO: renamed from: e */
            public final void m6013e() {
                if (this.f5158e != null && this.f5156c < 1) {
                    C18248r0.m88772a("If you provide an interpolator, you must set a positive duration");
                } else {
                    if (this.f5156c >= 1) {
                        return;
                    }
                    C18248r0.m88772a("Scroll duration must be a positive number");
                }
            }

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }
        }
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC1134p abstractC1134p = this.mLayout;
        if (abstractC1134p != null) {
            return abstractC1134p.generateLayoutParams(layoutParams);
        }
        C1207l0.m6522a("RecyclerView has no LayoutManager", exceptionLabel());
        return null;
    }

    public void addItemDecoration(AbstractC1133o abstractC1133o) {
        addItemDecoration(abstractC1133o, -1);
    }

    @Deprecated
    public AbstractC1122d0 findViewHolderForPosition(int i10) {
        return findViewHolderForPosition(i10, false);
    }

    public void smoothScrollBy(int i10, int i11, Interpolator interpolator) {
        smoothScrollBy(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    public void smoothScrollBy(int i10, int i11, Interpolator interpolator, int i12) {
        smoothScrollBy(i10, i11, interpolator, i12, false);
    }

    public void smoothScrollBy(int i10, int i11) {
        smoothScrollBy(i10, i11, null);
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.recyclerViewStyle);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }
}
