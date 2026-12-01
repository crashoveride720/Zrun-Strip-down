package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.view.C0750a;
import androidx.core.view.C0758b2;
import androidx.core.view.C0762c1;
import androidx.core.view.InterfaceC0795k0;
import androidx.customview.view.AbsSavedState;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.navisdk.comapi.routeguide.RouteGuideParams;
import com.zijun.voicelib.llm.LlmConfig;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p402j1.C14715a;
import p614rp.C18248r0;
import p646u1.C18939t;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    private static final int CLOSE_ENOUGH = 2;
    private static final boolean DEBUG = false;
    private static final int DEFAULT_GUTTER_SIZE = 16;
    private static final int DEFAULT_OFFSCREEN_PAGES = 1;
    private static final int DRAW_ORDER_DEFAULT = 0;
    private static final int DRAW_ORDER_FORWARD = 1;
    private static final int DRAW_ORDER_REVERSE = 2;
    private static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    private static final int MIN_DISTANCE_FOR_FLING = 25;
    private static final int MIN_FLING_VELOCITY = 400;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    private static final String TAG = "ViewPager";
    private static final boolean USE_CACHE = false;
    private int mActivePointerId;
    AbstractC1259a mAdapter;
    private List<InterfaceC1253i> mAdapterChangeListeners;
    private int mBottomPageBounds;
    private boolean mCalledSuper;
    private int mChildHeightMeasureSpec;
    private int mChildWidthMeasureSpec;
    private int mCloseEnough;
    int mCurItem;
    private int mDecorChildCount;
    private int mDefaultGutterSize;
    private int mDrawingOrder;
    private ArrayList<View> mDrawingOrderedChildren;
    private final Runnable mEndScrollRunnable;
    private int mExpectedAdapterCount;
    private long mFakeDragBeginTime;
    private boolean mFakeDragging;
    private boolean mFirstLayout;
    private float mFirstOffset;
    private int mFlingDistance;
    private int mGutterSize;
    private boolean mInLayout;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private InterfaceC1254j mInternalPageChangeListener;
    private boolean mIsBeingDragged;
    private boolean mIsScrollStarted;
    private boolean mIsUnableToDrag;
    private final ArrayList<C1250f> mItems;
    private float mLastMotionX;
    private float mLastMotionY;
    private float mLastOffset;
    private EdgeEffect mLeftEdge;
    private Drawable mMarginDrawable;
    private int mMaximumVelocity;
    private int mMinimumVelocity;
    private boolean mNeedCalculatePageOffsets;
    private C1256l mObserver;
    private int mOffscreenPageLimit;
    private InterfaceC1254j mOnPageChangeListener;
    private List<InterfaceC1254j> mOnPageChangeListeners;
    private int mPageMargin;
    private InterfaceC1255k mPageTransformer;
    private int mPageTransformerLayerType;
    private boolean mPopulatePending;
    private Parcelable mRestoredAdapterState;
    private ClassLoader mRestoredClassLoader;
    private int mRestoredCurItem;
    private EdgeEffect mRightEdge;
    private int mScrollState;
    private Scroller mScroller;
    private boolean mScrollingCacheEnabled;
    private final C1250f mTempItem;
    private final Rect mTempRect;
    private int mTopPageBounds;
    private int mTouchSlop;
    private VelocityTracker mVelocityTracker;
    static final int[] LAYOUT_ATTRS = {R.attr.layout_gravity};
    private static final Comparator<C1250f> COMPARATOR = new C1245a();
    private static final Interpolator sInterpolator = new InterpolatorC1246b();
    private static final C1258n sPositionComparator = new C1258n();

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$a */
    public static class C1245a implements Comparator<C1250f> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1250f c1250f, C1250f c1250f2) {
            return c1250f.f5897b - c1250f2.f5897b;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$b */
    public static class InterpolatorC1246b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$c */
    public class RunnableC1247c implements Runnable {
        public RunnableC1247c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewPager.this.setScrollState(0);
            ViewPager.this.populate();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$d */
    public class C1248d implements InterfaceC0795k0 {

        /* JADX INFO: renamed from: a */
        public final Rect f5894a = new Rect();

        public C1248d() {
        }

        @Override // androidx.core.view.InterfaceC0795k0
        public C0758b2 onApplyWindowInsets(View view, C0758b2 c0758b2) {
            C0758b2 c0758b2M3991a0 = C0762c1.m3991a0(view, c0758b2);
            if (c0758b2M3991a0.m3875p()) {
                return c0758b2M3991a0;
            }
            Rect rect = this.f5894a;
            rect.left = c0758b2M3991a0.m3870j();
            rect.top = c0758b2M3991a0.m3872l();
            rect.right = c0758b2M3991a0.m3871k();
            rect.bottom = c0758b2M3991a0.m3869i();
            int childCount = ViewPager.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                C0758b2 c0758b2M4004h = C0762c1.m4004h(ViewPager.this.getChildAt(i10), c0758b2M3991a0);
                rect.left = Math.min(c0758b2M4004h.m3870j(), rect.left);
                rect.top = Math.min(c0758b2M4004h.m3872l(), rect.top);
                rect.right = Math.min(c0758b2M4004h.m3871k(), rect.right);
                rect.bottom = Math.min(c0758b2M4004h.m3869i(), rect.bottom);
            }
            return c0758b2M3991a0.m3877r(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$e */
    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC1249e {
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$f */
    public static class C1250f {

        /* JADX INFO: renamed from: a */
        public Object f5896a;

        /* JADX INFO: renamed from: b */
        public int f5897b;

        /* JADX INFO: renamed from: c */
        public boolean f5898c;

        /* JADX INFO: renamed from: d */
        public float f5899d;

        /* JADX INFO: renamed from: e */
        public float f5900e;
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$h */
    public class C1252h extends C0750a {
        public C1252h() {
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: f */
        public void mo3808f(View view, AccessibilityEvent accessibilityEvent) {
            AbstractC1259a abstractC1259a;
            super.mo3808f(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m6718n());
            if (accessibilityEvent.getEventType() != 4096 || (abstractC1259a = ViewPager.this.mAdapter) == null) {
                return;
            }
            accessibilityEvent.setItemCount(abstractC1259a.getCount());
            accessibilityEvent.setFromIndex(ViewPager.this.mCurItem);
            accessibilityEvent.setToIndex(ViewPager.this.mCurItem);
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: g */
        public void mo3809g(View view, C18939t c18939t) {
            super.mo3809g(view, c18939t);
            c18939t.m91986g0(ViewPager.class.getName());
            c18939t.m92022z0(m6718n());
            if (ViewPager.this.canScrollHorizontally(1)) {
                c18939t.m91973a(4096);
            }
            if (ViewPager.this.canScrollHorizontally(-1)) {
                c18939t.m91973a(8192);
            }
        }

        @Override // androidx.core.view.C0750a
        /* JADX INFO: renamed from: j */
        public boolean mo3812j(View view, int i10, Bundle bundle) {
            if (super.mo3812j(view, i10, bundle)) {
                return true;
            }
            if (i10 == 4096) {
                if (!ViewPager.this.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = ViewPager.this;
                viewPager.setCurrentItem(viewPager.mCurItem + 1);
                return true;
            }
            if (i10 != 8192 || !ViewPager.this.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = ViewPager.this;
            viewPager2.setCurrentItem(viewPager2.mCurItem - 1);
            return true;
        }

        /* JADX INFO: renamed from: n */
        public final boolean m6718n() {
            AbstractC1259a abstractC1259a = ViewPager.this.mAdapter;
            return abstractC1259a != null && abstractC1259a.getCount() > 1;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$i */
    public interface InterfaceC1253i {
        /* JADX INFO: renamed from: a */
        void mo6719a(ViewPager viewPager, AbstractC1259a abstractC1259a, AbstractC1259a abstractC1259a2);
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$j */
    public interface InterfaceC1254j {
        void onPageScrollStateChanged(int i10);

        void onPageScrolled(int i10, float f10, int i11);

        void onPageSelected(int i10);
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$k */
    public interface InterfaceC1255k {
        void transformPage(View view, float f10);
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$l */
    public class C1256l extends DataSetObserver {
        public C1256l() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.dataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.dataSetChanged();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$m */
    public static class C1257m implements InterfaceC1254j {
        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageScrollStateChanged(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.InterfaceC1254j
        public void onPageSelected(int i10) {
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$n */
    public static class C1258n implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            C1251g c1251g = (C1251g) view.getLayoutParams();
            C1251g c1251g2 = (C1251g) view2.getLayoutParams();
            boolean z10 = c1251g.f5901a;
            if (z10 != c1251g2.f5901a) {
                return z10 ? 1 : -1;
            }
            return c1251g.f5905e - c1251g2.f5905e;
        }
    }

    public ViewPager(Context context) {
        super(context);
        this.mItems = new ArrayList<>();
        this.mTempItem = new C1250f();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new RunnableC1247c();
        this.mScrollState = 0;
        initViewPager();
    }

    private void calculatePageOffsets(C1250f c1250f, int i10, C1250f c1250f2) {
        int i11;
        int i12;
        C1250f c1250f3;
        C1250f c1250f4;
        int count = this.mAdapter.getCount();
        int clientWidth = getClientWidth();
        float f10 = clientWidth > 0 ? this.mPageMargin / clientWidth : LlmConfig.TEMPERATURE_MIN;
        if (c1250f2 != null) {
            int i13 = c1250f2.f5897b;
            int i14 = c1250f.f5897b;
            if (i13 < i14) {
                float pageWidth = c1250f2.f5900e + c1250f2.f5899d + f10;
                int i15 = i13 + 1;
                int i16 = 0;
                while (i15 <= c1250f.f5897b && i16 < this.mItems.size()) {
                    C1250f c1250f5 = this.mItems.get(i16);
                    while (true) {
                        c1250f4 = c1250f5;
                        if (i15 <= c1250f4.f5897b || i16 >= this.mItems.size() - 1) {
                            break;
                        }
                        i16++;
                        c1250f5 = this.mItems.get(i16);
                    }
                    while (i15 < c1250f4.f5897b) {
                        pageWidth += this.mAdapter.getPageWidth(i15) + f10;
                        i15++;
                    }
                    c1250f4.f5900e = pageWidth;
                    pageWidth += c1250f4.f5899d + f10;
                    i15++;
                }
            } else if (i13 > i14) {
                int size = this.mItems.size() - 1;
                float pageWidth2 = c1250f2.f5900e;
                while (true) {
                    i13--;
                    if (i13 < c1250f.f5897b || size < 0) {
                        break;
                    }
                    C1250f c1250f6 = this.mItems.get(size);
                    while (true) {
                        c1250f3 = c1250f6;
                        if (i13 >= c1250f3.f5897b || size <= 0) {
                            break;
                        }
                        size--;
                        c1250f6 = this.mItems.get(size);
                    }
                    while (i13 > c1250f3.f5897b) {
                        pageWidth2 -= this.mAdapter.getPageWidth(i13) + f10;
                        i13--;
                    }
                    pageWidth2 -= c1250f3.f5899d + f10;
                    c1250f3.f5900e = pageWidth2;
                }
            }
        }
        int size2 = this.mItems.size();
        float pageWidth3 = c1250f.f5900e;
        int i17 = c1250f.f5897b;
        int i18 = i17 - 1;
        this.mFirstOffset = i17 == 0 ? pageWidth3 : -3.4028235E38f;
        int i19 = count - 1;
        this.mLastOffset = i17 == i19 ? (c1250f.f5899d + pageWidth3) - 1.0f : Float.MAX_VALUE;
        int i20 = i10 - 1;
        while (i20 >= 0) {
            C1250f c1250f7 = this.mItems.get(i20);
            while (true) {
                i12 = c1250f7.f5897b;
                if (i18 <= i12) {
                    break;
                }
                pageWidth3 -= this.mAdapter.getPageWidth(i18) + f10;
                i18--;
            }
            pageWidth3 -= c1250f7.f5899d + f10;
            c1250f7.f5900e = pageWidth3;
            if (i12 == 0) {
                this.mFirstOffset = pageWidth3;
            }
            i20--;
            i18--;
        }
        float pageWidth4 = c1250f.f5900e + c1250f.f5899d + f10;
        int i21 = c1250f.f5897b + 1;
        int i22 = i10 + 1;
        while (i22 < size2) {
            C1250f c1250f8 = this.mItems.get(i22);
            while (true) {
                i11 = c1250f8.f5897b;
                if (i21 >= i11) {
                    break;
                }
                pageWidth4 += this.mAdapter.getPageWidth(i21) + f10;
                i21++;
            }
            if (i11 == i19) {
                this.mLastOffset = (c1250f8.f5899d + pageWidth4) - 1.0f;
            }
            c1250f8.f5900e = pageWidth4;
            pageWidth4 += c1250f8.f5899d + f10;
            i22++;
            i21++;
        }
        this.mNeedCalculatePageOffsets = false;
    }

    private void completeScroll(boolean z10) {
        boolean z11 = this.mScrollState == 2;
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.mScroller.getCurrX();
                int currY = this.mScroller.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        pageScrolled(currX);
                    }
                }
            }
        }
        this.mPopulatePending = false;
        for (int i10 = 0; i10 < this.mItems.size(); i10++) {
            C1250f c1250f = this.mItems.get(i10);
            if (c1250f.f5898c) {
                c1250f.f5898c = false;
                z11 = true;
            }
        }
        if (z11) {
            Runnable runnable = this.mEndScrollRunnable;
            if (z10) {
                C0762c1.m4003g0(this, runnable);
            } else {
                runnable.run();
            }
        }
    }

    private int determineTargetPage(int i10, float f10, int i11, int i12) {
        if (Math.abs(i12) <= this.mFlingDistance || Math.abs(i11) <= this.mMinimumVelocity) {
            i10 += (int) (f10 + (i10 >= this.mCurItem ? 0.4f : 0.6f));
        } else if (i11 <= 0) {
            i10++;
        }
        if (this.mItems.size() <= 0) {
            return i10;
        }
        C1250f c1250f = this.mItems.get(0);
        ArrayList<C1250f> arrayList = this.mItems;
        return Math.max(c1250f.f5897b, Math.min(i10, arrayList.get(arrayList.size() - 1).f5897b));
    }

    private void dispatchOnPageScrolled(int i10, float f10, int i11) {
        InterfaceC1254j interfaceC1254j = this.mOnPageChangeListener;
        if (interfaceC1254j != null) {
            interfaceC1254j.onPageScrolled(i10, f10, i11);
        }
        List<InterfaceC1254j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                InterfaceC1254j interfaceC1254j2 = this.mOnPageChangeListeners.get(i12);
                if (interfaceC1254j2 != null) {
                    interfaceC1254j2.onPageScrolled(i10, f10, i11);
                }
            }
        }
        InterfaceC1254j interfaceC1254j3 = this.mInternalPageChangeListener;
        if (interfaceC1254j3 != null) {
            interfaceC1254j3.onPageScrolled(i10, f10, i11);
        }
    }

    private void dispatchOnPageSelected(int i10) {
        InterfaceC1254j interfaceC1254j = this.mOnPageChangeListener;
        if (interfaceC1254j != null) {
            interfaceC1254j.onPageSelected(i10);
        }
        List<InterfaceC1254j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC1254j interfaceC1254j2 = this.mOnPageChangeListeners.get(i11);
                if (interfaceC1254j2 != null) {
                    interfaceC1254j2.onPageSelected(i10);
                }
            }
        }
        InterfaceC1254j interfaceC1254j3 = this.mInternalPageChangeListener;
        if (interfaceC1254j3 != null) {
            interfaceC1254j3.onPageSelected(i10);
        }
    }

    private void dispatchOnScrollStateChanged(int i10) {
        InterfaceC1254j interfaceC1254j = this.mOnPageChangeListener;
        if (interfaceC1254j != null) {
            interfaceC1254j.onPageScrollStateChanged(i10);
        }
        List<InterfaceC1254j> list = this.mOnPageChangeListeners;
        if (list != null) {
            int size = list.size();
            for (int i11 = 0; i11 < size; i11++) {
                InterfaceC1254j interfaceC1254j2 = this.mOnPageChangeListeners.get(i11);
                if (interfaceC1254j2 != null) {
                    interfaceC1254j2.onPageScrollStateChanged(i10);
                }
            }
        }
        InterfaceC1254j interfaceC1254j3 = this.mInternalPageChangeListener;
        if (interfaceC1254j3 != null) {
            interfaceC1254j3.onPageScrollStateChanged(i10);
        }
    }

    private void enableLayers(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            getChildAt(i10).setLayerType(z10 ? this.mPageTransformerLayerType : 0, null);
        }
    }

    private void endDrag() {
        this.mIsBeingDragged = false;
        this.mIsUnableToDrag = false;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private Rect getChildRectInPagerCoordinates(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private C1250f infoForCurrentScrollPosition() {
        int i10;
        int clientWidth = getClientWidth();
        float f10 = LlmConfig.TEMPERATURE_MIN;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f11 = clientWidth > 0 ? this.mPageMargin / clientWidth : 0.0f;
        int i11 = 0;
        boolean z10 = true;
        C1250f c1250f = null;
        int i12 = -1;
        float f12 = 0.0f;
        while (i11 < this.mItems.size()) {
            C1250f c1250f2 = this.mItems.get(i11);
            if (!z10 && c1250f2.f5897b != (i10 = i12 + 1)) {
                c1250f2 = this.mTempItem;
                c1250f2.f5900e = f10 + f12 + f11;
                c1250f2.f5897b = i10;
                c1250f2.f5899d = this.mAdapter.getPageWidth(i10);
                i11--;
            }
            C1250f c1250f3 = c1250f2;
            f10 = c1250f3.f5900e;
            float f13 = c1250f3.f5899d + f10 + f11;
            if (!z10 && scrollX < f10) {
                break;
            }
            if (scrollX < f13 || i11 == this.mItems.size() - 1) {
                return c1250f3;
            }
            int i13 = c1250f3.f5897b;
            float f14 = c1250f3.f5899d;
            i11++;
            i12 = i13;
            f12 = f14;
            c1250f = c1250f3;
            z10 = false;
        }
        return c1250f;
    }

    private static boolean isDecorView(View view) {
        return view.getClass().getAnnotation(InterfaceC1249e.class) != null;
    }

    private boolean isGutterDrag(float f10, float f11) {
        if (f10 >= this.mGutterSize || f11 <= LlmConfig.TEMPERATURE_MIN) {
            return f10 > ((float) (getWidth() - this.mGutterSize)) && f11 < LlmConfig.TEMPERATURE_MIN;
        }
        return true;
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mActivePointerId) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.mLastMotionX = motionEvent.getX(i10);
            this.mActivePointerId = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    private boolean pageScrolled(int i10) {
        if (this.mItems.size() == 0) {
            if (this.mFirstLayout) {
                return false;
            }
            this.mCalledSuper = false;
            onPageScrolled(0, LlmConfig.TEMPERATURE_MIN, 0);
            if (this.mCalledSuper) {
                return false;
            }
            C18248r0.m88772a("onPageScrolled did not call superclass implementation");
            return false;
        }
        C1250f c1250fInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
        int clientWidth = getClientWidth();
        int i11 = this.mPageMargin;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = c1250fInfoForCurrentScrollPosition.f5897b;
        float f11 = ((i10 / f10) - c1250fInfoForCurrentScrollPosition.f5900e) / (c1250fInfoForCurrentScrollPosition.f5899d + (i11 / f10));
        this.mCalledSuper = false;
        onPageScrolled(i13, f11, (int) (i12 * f11));
        if (this.mCalledSuper) {
            return true;
        }
        C18248r0.m88772a("onPageScrolled did not call superclass implementation");
        return false;
    }

    private boolean performDrag(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.mLastMotionX - f10;
        this.mLastMotionX = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.mFirstOffset * clientWidth;
        float f13 = this.mLastOffset * clientWidth;
        boolean z12 = false;
        C1250f c1250f = this.mItems.get(0);
        ArrayList<C1250f> arrayList = this.mItems;
        C1250f c1250f2 = arrayList.get(arrayList.size() - 1);
        if (c1250f.f5897b != 0) {
            f12 = c1250f.f5900e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (c1250f2.f5897b != this.mAdapter.getCount() - 1) {
            f13 = c1250f2.f5900e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.mLeftEdge.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.mRightEdge.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.mLastMotionX += scrollX - i10;
        scrollTo(i10, getScrollY());
        pageScrolled(i10);
        return z12;
    }

    private void recomputeScrollPosition(int i10, int i11, int i12, int i13) {
        if (i11 > 0 && !this.mItems.isEmpty()) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
                return;
            }
        }
        C1250f c1250fInfoForPosition = infoForPosition(this.mCurItem);
        int iMin = (int) ((c1250fInfoForPosition != null ? Math.min(c1250fInfoForPosition.f5900e, this.mLastOffset) : LlmConfig.TEMPERATURE_MIN) * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            completeScroll(false);
            scrollTo(iMin, getScrollY());
        }
    }

    private void removeNonDecorViews() {
        int i10 = 0;
        while (i10 < getChildCount()) {
            if (!((C1251g) getChildAt(i10).getLayoutParams()).f5901a) {
                removeViewAt(i10);
                i10--;
            }
            i10++;
        }
    }

    private void requestParentDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z10);
        }
    }

    private boolean resetTouch() {
        this.mActivePointerId = -1;
        endDrag();
        this.mLeftEdge.onRelease();
        this.mRightEdge.onRelease();
        return this.mLeftEdge.isFinished() || this.mRightEdge.isFinished();
    }

    private void scrollToItem(int i10, boolean z10, int i11, boolean z11) {
        C1250f c1250fInfoForPosition = infoForPosition(i10);
        int clientWidth = c1250fInfoForPosition != null ? (int) (getClientWidth() * Math.max(this.mFirstOffset, Math.min(c1250fInfoForPosition.f5900e, this.mLastOffset))) : 0;
        if (z10) {
            smoothScrollTo(clientWidth, 0, i11);
            if (z11) {
                dispatchOnPageSelected(i10);
                return;
            }
            return;
        }
        if (z11) {
            dispatchOnPageSelected(i10);
        }
        completeScroll(false);
        scrollTo(clientWidth, 0);
        pageScrolled(clientWidth);
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.mScrollingCacheEnabled != z10) {
            this.mScrollingCacheEnabled = z10;
        }
    }

    private void sortChildDrawingOrder() {
        if (this.mDrawingOrder != 0) {
            ArrayList<View> arrayList = this.mDrawingOrderedChildren;
            if (arrayList == null) {
                this.mDrawingOrderedChildren = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                this.mDrawingOrderedChildren.add(getChildAt(i10));
            }
            Collections.sort(this.mDrawingOrderedChildren, sPositionComparator);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        C1250f c1250fInfoForChild;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i12 = 0; i12 < getChildCount(); i12++) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() == 0 && (c1250fInfoForChild = infoForChild(childAt)) != null && c1250fInfoForChild.f5897b == this.mCurItem) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    public C1250f addNewItem(int i10, int i11) {
        C1250f c1250f = new C1250f();
        c1250f.f5897b = i10;
        c1250f.f5896a = this.mAdapter.instantiateItem((ViewGroup) this, i10);
        c1250f.f5899d = this.mAdapter.getPageWidth(i10);
        if (i11 < 0 || i11 >= this.mItems.size()) {
            this.mItems.add(c1250f);
            return c1250f;
        }
        this.mItems.add(i11, c1250f);
        return c1250f;
    }

    public void addOnAdapterChangeListener(InterfaceC1253i interfaceC1253i) {
        if (this.mAdapterChangeListeners == null) {
            this.mAdapterChangeListeners = new ArrayList();
        }
        this.mAdapterChangeListeners.add(interfaceC1253i);
    }

    public void addOnPageChangeListener(InterfaceC1254j interfaceC1254j) {
        if (this.mOnPageChangeListeners == null) {
            this.mOnPageChangeListeners = new ArrayList();
        }
        this.mOnPageChangeListeners.add(interfaceC1254j);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        C1250f c1250fInfoForChild;
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (c1250fInfoForChild = infoForChild(childAt)) != null && c1250fInfoForChild.f5897b == this.mCurItem) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C1251g c1251g = (C1251g) layoutParams;
        boolean zIsDecorView = c1251g.f5901a | isDecorView(view);
        c1251g.f5901a = zIsDecorView;
        if (!this.mInLayout) {
            super.addView(view, i10, layoutParams);
        } else if (zIsDecorView) {
            C18248r0.m88772a("Cannot add pager decor view during layout");
        } else {
            c1251g.f5904d = true;
            addViewInLayout(view, i10, layoutParams);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    public boolean arrowScroll(int i10) {
        boolean zPageLeft;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb2.append(" => ");
                        sb2.append(parent2.getClass().getSimpleName());
                    }
                    Log.e(TAG, "arrowScroll tried to find focus based on non-child current focused view ".concat(sb2.toString()));
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i10);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i10 == 17 || i10 == 1) {
                zPageLeft = pageLeft();
            } else if (i10 == 66 || i10 == 2) {
                zPageLeft = pageRight();
            } else {
                zPageLeft = false;
            }
        } else if (i10 == 17) {
            zPageLeft = (viewFindFocus == null || getChildRectInPagerCoordinates(this.mTempRect, viewFindNextFocus).left < getChildRectInPagerCoordinates(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageLeft();
        } else if (i10 == 66) {
            zPageLeft = (viewFindFocus == null || getChildRectInPagerCoordinates(this.mTempRect, viewFindNextFocus).left > getChildRectInPagerCoordinates(this.mTempRect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : pageRight();
        } else {
            zPageLeft = false;
        }
        if (zPageLeft) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
        }
        return zPageLeft;
    }

    public boolean beginFakeDrag() {
        if (this.mIsBeingDragged) {
            return false;
        }
        this.mFakeDragging = true;
        setScrollState(1);
        this.mLastMotionX = LlmConfig.TEMPERATURE_MIN;
        this.mInitialMotionX = LlmConfig.TEMPERATURE_MIN;
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        } else {
            velocityTracker.clear();
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        this.mFakeDragBeginTime = jUptimeMillis;
        return true;
    }

    public boolean canScroll(View view, boolean z10, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && canScroll(childAt, true, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z10 && view.canScrollHorizontally(-i10);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i10) {
        if (this.mAdapter == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.mFirstOffset));
        }
        return i10 > 0 && scrollX < ((int) (((float) clientWidth) * this.mLastOffset));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C1251g) && super.checkLayoutParams(layoutParams);
    }

    public void clearOnPageChangeListeners() {
        List<InterfaceC1254j> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.mIsScrollStarted = true;
        if (this.mScroller.isFinished() || !this.mScroller.computeScrollOffset()) {
            completeScroll(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.mScroller.getCurrX();
        int currY = this.mScroller.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!pageScrolled(currX)) {
                this.mScroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        C0762c1.m4001f0(this);
    }

    public void dataSetChanged() {
        int count = this.mAdapter.getCount();
        this.mExpectedAdapterCount = count;
        boolean z10 = this.mItems.size() < (this.mOffscreenPageLimit * 2) + 1 && this.mItems.size() < count;
        int iMax = this.mCurItem;
        int i10 = 0;
        boolean z11 = false;
        while (i10 < this.mItems.size()) {
            C1250f c1250f = this.mItems.get(i10);
            int itemPosition = this.mAdapter.getItemPosition(c1250f.f5896a);
            if (itemPosition != -1) {
                if (itemPosition == -2) {
                    this.mItems.remove(i10);
                    i10--;
                    if (!z11) {
                        this.mAdapter.startUpdate((ViewGroup) this);
                        z11 = true;
                    }
                    this.mAdapter.destroyItem((ViewGroup) this, c1250f.f5897b, c1250f.f5896a);
                    int i11 = this.mCurItem;
                    if (i11 == c1250f.f5897b) {
                        iMax = Math.max(0, Math.min(i11, count - 1));
                    }
                } else {
                    int i12 = c1250f.f5897b;
                    if (i12 != itemPosition) {
                        if (i12 == this.mCurItem) {
                            iMax = itemPosition;
                        }
                        c1250f.f5897b = itemPosition;
                    }
                }
                z10 = true;
            }
            i10++;
        }
        if (z11) {
            this.mAdapter.finishUpdate((ViewGroup) this);
        }
        Collections.sort(this.mItems, COMPARATOR);
        if (z10) {
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                C1251g c1251g = (C1251g) getChildAt(i13).getLayoutParams();
                if (!c1251g.f5901a) {
                    c1251g.f5903c = LlmConfig.TEMPERATURE_MIN;
                }
            }
            setCurrentItemInternal(iMax, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || executeKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        C1250f c1250fInfoForChild;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 0 && (c1250fInfoForChild = infoForChild(childAt)) != null && c1250fInfoForChild.f5897b == this.mCurItem && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public float distanceInfluenceForSnapDuration(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        AbstractC1259a abstractC1259a;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (abstractC1259a = this.mAdapter) != null && abstractC1259a.getCount() > 1)) {
            if (!this.mLeftEdge.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.mFirstOffset * width);
                this.mLeftEdge.setSize(height, width);
                zDraw = this.mLeftEdge.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.mRightEdge.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.mLastOffset + 1.0f)) * width2);
                this.mRightEdge.setSize(height2, width2);
                zDraw |= this.mRightEdge.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.mLeftEdge.finish();
            this.mRightEdge.finish();
        }
        if (zDraw) {
            C0762c1.m4001f0(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.mMarginDrawable;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    public void endFakeDrag() {
        if (!this.mFakeDragging) {
            C18248r0.m88772a("No fake drag in progress. Call beginFakeDrag first.");
            return;
        }
        if (this.mAdapter != null) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C1250f c1250fInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
            setCurrentItemInternal(determineTargetPage(c1250fInfoForCurrentScrollPosition.f5897b, ((scrollX / clientWidth) - c1250fInfoForCurrentScrollPosition.f5900e) / c1250fInfoForCurrentScrollPosition.f5899d, xVelocity, (int) (this.mLastMotionX - this.mInitialMotionX)), true, true, xVelocity);
        }
        endDrag();
        this.mFakeDragging = false;
    }

    public boolean executeKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? pageLeft() : arrowScroll(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? pageRight() : arrowScroll(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return arrowScroll(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return arrowScroll(1);
        }
        return false;
    }

    public void fakeDragBy(float f10) {
        if (!this.mFakeDragging) {
            C18248r0.m88772a("No fake drag in progress. Call beginFakeDrag first.");
            return;
        }
        if (this.mAdapter == null) {
            return;
        }
        this.mLastMotionX += f10;
        float scrollX = getScrollX() - f10;
        float clientWidth = getClientWidth();
        float f11 = this.mFirstOffset * clientWidth;
        float f12 = this.mLastOffset * clientWidth;
        C1250f c1250f = this.mItems.get(0);
        ArrayList<C1250f> arrayList = this.mItems;
        C1250f c1250f2 = arrayList.get(arrayList.size() - 1);
        if (c1250f.f5897b != 0) {
            f11 = c1250f.f5900e * clientWidth;
        }
        if (c1250f2.f5897b != this.mAdapter.getCount() - 1) {
            f12 = c1250f2.f5900e * clientWidth;
        }
        if (scrollX < f11) {
            scrollX = f11;
        } else if (scrollX > f12) {
            scrollX = f12;
        }
        int i10 = (int) scrollX;
        this.mLastMotionX += scrollX - i10;
        scrollTo(i10, getScrollY());
        pageScrolled(i10);
        MotionEvent motionEventObtain = MotionEvent.obtain(this.mFakeDragBeginTime, SystemClock.uptimeMillis(), 2, this.mLastMotionX, LlmConfig.TEMPERATURE_MIN, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C1251g();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C1251g(getContext(), attributeSet);
    }

    public AbstractC1259a getAdapter() {
        return this.mAdapter;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i10, int i11) {
        if (this.mDrawingOrder == 2) {
            i11 = (i10 - 1) - i11;
        }
        return ((C1251g) this.mDrawingOrderedChildren.get(i11).getLayoutParams()).f5906f;
    }

    public int getCurrentItem() {
        return this.mCurItem;
    }

    public int getOffscreenPageLimit() {
        return this.mOffscreenPageLimit;
    }

    public int getPageMargin() {
        return this.mPageMargin;
    }

    public C1250f infoForAnyChild(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return infoForChild(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    public C1250f infoForChild(View view) {
        for (int i10 = 0; i10 < this.mItems.size(); i10++) {
            C1250f c1250f = this.mItems.get(i10);
            if (this.mAdapter.isViewFromObject(view, c1250f.f5896a)) {
                return c1250f;
            }
        }
        return null;
    }

    public C1250f infoForPosition(int i10) {
        for (int i11 = 0; i11 < this.mItems.size(); i11++) {
            C1250f c1250f = this.mItems.get(i11);
            if (c1250f.f5897b == i10) {
                return c1250f;
            }
        }
        return null;
    }

    public void initViewPager() {
        setWillNotDraw(false);
        setDescendantFocusability(RouteGuideParams.EnlargeMapHideType.HIDE_FRONT);
        setFocusable(true);
        Context context = getContext();
        this.mScroller = new Scroller(context, sInterpolator);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
        this.mMinimumVelocity = (int) (400.0f * f10);
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mLeftEdge = new EdgeEffect(context);
        this.mRightEdge = new EdgeEffect(context);
        this.mFlingDistance = (int) (25.0f * f10);
        this.mCloseEnough = (int) (2.0f * f10);
        this.mDefaultGutterSize = (int) (f10 * 16.0f);
        C0762c1.m4019o0(this, new C1252h());
        if (C0762c1.m4038y(this) == 0) {
            C0762c1.m4037x0(this, 1);
        }
        C0762c1.m3955B0(this, new C1248d());
    }

    public boolean isFakeDragging() {
        return this.mFakeDragging;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mFirstLayout = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.mEndScrollRunnable);
        Scroller scroller = this.mScroller;
        if (scroller != null && !scroller.isFinished()) {
            this.mScroller.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        float f10;
        super.onDraw(canvas);
        if (this.mPageMargin <= 0 || this.mMarginDrawable == null || this.mItems.size() <= 0 || this.mAdapter == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f11 = width;
        float f12 = this.mPageMargin / f11;
        int i11 = 0;
        C1250f c1250f = this.mItems.get(0);
        float f13 = c1250f.f5900e;
        int size = this.mItems.size();
        int i12 = c1250f.f5897b;
        int i13 = this.mItems.get(size - 1).f5897b;
        while (i12 < i13) {
            while (true) {
                i10 = c1250f.f5897b;
                if (i12 <= i10 || i11 >= size) {
                    break;
                }
                i11++;
                c1250f = this.mItems.get(i11);
            }
            if (i12 == i10) {
                float f14 = c1250f.f5900e;
                float f15 = c1250f.f5899d;
                f10 = (f14 + f15) * f11;
                f13 = f14 + f15 + f12;
            } else {
                float pageWidth = this.mAdapter.getPageWidth(i12);
                f10 = (f13 + pageWidth) * f11;
                f13 += pageWidth + f12;
            }
            if (this.mPageMargin + f10 > scrollX) {
                this.mMarginDrawable.setBounds(Math.round(f10), this.mTopPageBounds, Math.round(this.mPageMargin + f10), this.mBottomPageBounds);
                this.mMarginDrawable.draw(canvas);
            }
            if (f10 > scrollX + width) {
                return;
            }
            i12++;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            resetTouch();
            return false;
        }
        if (action != 0) {
            if (this.mIsBeingDragged) {
                return true;
            }
            if (this.mIsUnableToDrag) {
                return false;
            }
        }
        if (action == 0) {
            float x10 = motionEvent.getX();
            this.mInitialMotionX = x10;
            this.mLastMotionX = x10;
            float y10 = motionEvent.getY();
            this.mInitialMotionY = y10;
            this.mLastMotionY = y10;
            this.mActivePointerId = motionEvent.getPointerId(0);
            this.mIsUnableToDrag = false;
            this.mIsScrollStarted = true;
            this.mScroller.computeScrollOffset();
            if (this.mScrollState != 2 || Math.abs(this.mScroller.getFinalX() - this.mScroller.getCurrX()) <= this.mCloseEnough) {
                completeScroll(false);
                this.mIsBeingDragged = false;
            } else {
                this.mScroller.abortAnimation();
                this.mPopulatePending = false;
                populate();
                this.mIsBeingDragged = true;
                requestParentDisallowInterceptTouchEvent(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i10 = this.mActivePointerId;
            if (i10 != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i10);
                float x11 = motionEvent.getX(iFindPointerIndex);
                float f10 = x11 - this.mLastMotionX;
                float fAbs = Math.abs(f10);
                float y11 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y11 - this.mInitialMotionY);
                if (f10 != LlmConfig.TEMPERATURE_MIN && !isGutterDrag(this.mLastMotionX, f10) && canScroll(this, false, (int) f10, (int) x11, (int) y11)) {
                    this.mLastMotionX = x11;
                    this.mLastMotionY = y11;
                    this.mIsUnableToDrag = true;
                    return false;
                }
                int i11 = this.mTouchSlop;
                if (fAbs > i11 && fAbs * 0.5f > fAbs2) {
                    this.mIsBeingDragged = true;
                    requestParentDisallowInterceptTouchEvent(true);
                    setScrollState(1);
                    float f11 = this.mInitialMotionX;
                    float f12 = this.mTouchSlop;
                    this.mLastMotionX = f10 > LlmConfig.TEMPERATURE_MIN ? f11 + f12 : f11 - f12;
                    this.mLastMotionY = y11;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i11) {
                    this.mIsUnableToDrag = true;
                }
                if (this.mIsBeingDragged && performDrag(x11)) {
                    C0762c1.m4001f0(this);
                }
            }
        } else if (action == 6) {
            onSecondaryPointerUp(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        C1250f c1250fInfoForChild;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                C1251g c1251g = (C1251g) childAt.getLayoutParams();
                if (c1251g.f5901a) {
                    int i18 = c1251g.f5902b;
                    int i19 = i18 & 7;
                    int i20 = i18 & 112;
                    if (i19 != 1) {
                        if (i19 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i19 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i14 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i20 != 16) {
                            if (i20 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i20 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i21 = paddingLeft + scrollX;
                            childAt.layout(i21, paddingTop, childAt.getMeasuredWidth() + i21, paddingTop + childAt.getMeasuredHeight());
                            i16++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i22 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i22;
                        int i23 = paddingLeft + scrollX;
                        childAt.layout(i23, paddingTop, childAt.getMeasuredWidth() + i23, paddingTop + childAt.getMeasuredHeight());
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i14 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i24 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i24;
                    if (i20 != 16) {
                        if (i20 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i20 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i15 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i25 = paddingLeft + scrollX;
                        childAt.layout(i25, paddingTop, childAt.getMeasuredWidth() + i25, paddingTop + childAt.getMeasuredHeight());
                        i16++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i15 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i26 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i26;
                    int i27 = paddingLeft + scrollX;
                    childAt.layout(i27, paddingTop, childAt.getMeasuredWidth() + i27, paddingTop + childAt.getMeasuredHeight());
                    i16++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i28 = (i14 - paddingLeft) - paddingRight;
        for (int i29 = 0; i29 < childCount; i29++) {
            View childAt2 = getChildAt(i29);
            if (childAt2.getVisibility() != 8) {
                C1251g c1251g2 = (C1251g) childAt2.getLayoutParams();
                if (!c1251g2.f5901a && (c1250fInfoForChild = infoForChild(childAt2)) != null) {
                    float f10 = i28;
                    int i30 = ((int) (c1250fInfoForChild.f5900e * f10)) + paddingLeft;
                    if (c1251g2.f5904d) {
                        c1251g2.f5904d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * c1251g2.f5903c), MemoryConstants.f12967GB), View.MeasureSpec.makeMeasureSpec((i15 - paddingTop) - paddingBottom, MemoryConstants.f12967GB));
                    }
                    childAt2.layout(i30, paddingTop, childAt2.getMeasuredWidth() + i30, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.mTopPageBounds = paddingTop;
        this.mBottomPageBounds = i15 - paddingBottom;
        this.mDecorChildCount = i16;
        if (this.mFirstLayout) {
            z11 = false;
            scrollToItem(this.mCurItem, false, 0, false);
        } else {
            z11 = false;
        }
        this.mFirstLayout = z11;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        C1251g c1251g;
        C1251g c1251g2;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.mGutterSize = Math.min(measuredWidth / 10, this.mDefaultGutterSize);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z10 = true;
            int i14 = MemoryConstants.f12967GB;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (c1251g2 = (C1251g) childAt.getLayoutParams()) != null && c1251g2.f5901a) {
                int i15 = c1251g2.f5902b;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                boolean z11 = i17 == 48 || i17 == 80;
                if (i16 != 3 && i16 != 5) {
                    z10 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z11) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else {
                    i12 = z10 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) c1251g2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) c1251g2).height;
                if (i20 == -2) {
                    i20 = measuredHeight;
                    i14 = i12;
                } else if (i20 == -1) {
                    i20 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z11) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z10) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        this.mChildWidthMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingLeft, MemoryConstants.f12967GB);
        this.mChildHeightMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, MemoryConstants.f12967GB);
        this.mInLayout = true;
        populate();
        this.mInLayout = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((c1251g = (C1251g) childAt2.getLayoutParams()) == null || !c1251g.f5901a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * c1251g.f5903c), MemoryConstants.f12967GB), this.mChildHeightMeasureSpec);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    public void onPageScrolled(int i10, float f10, int i11) {
        int iMax;
        int width;
        int left;
        if (this.mDecorChildCount > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                C1251g c1251g = (C1251g) childAt.getLayoutParams();
                if (c1251g.f5901a) {
                    int i13 = c1251g.f5902b & 7;
                    if (i13 != 1) {
                        if (i13 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i13 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i14 = iMax;
                    width = paddingLeft;
                    paddingLeft = i14;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        dispatchOnPageScrolled(i10, f10, i11);
        if (this.mPageTransformer != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i15 = 0; i15 < childCount2; i15++) {
                View childAt2 = getChildAt(i15);
                if (!((C1251g) childAt2.getLayoutParams()).f5901a) {
                    this.mPageTransformer.transformPage(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.mCalledSuper = true;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        C1250f c1250fInfoForChild;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (c1250fInfoForChild = infoForChild(childAt)) != null && c1250fInfoForChild.f5897b == this.mCurItem && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        AbstractC1259a abstractC1259a = this.mAdapter;
        if (abstractC1259a != null) {
            abstractC1259a.restoreState(savedState.adapterState, savedState.loader);
            setCurrentItemInternal(savedState.position, false, true);
        } else {
            this.mRestoredCurItem = savedState.position;
            this.mRestoredAdapterState = savedState.adapterState;
            this.mRestoredClassLoader = savedState.loader;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.position = this.mCurItem;
        AbstractC1259a abstractC1259a = this.mAdapter;
        if (abstractC1259a != null) {
            savedState.adapterState = abstractC1259a.saveState();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.mPageMargin;
            recomputeScrollPosition(i10, i12, i14, i14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractC1259a abstractC1259a;
        if (this.mFakeDragging) {
            return true;
        }
        boolean zResetTouch = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (abstractC1259a = this.mAdapter) == null || abstractC1259a.getCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.mScroller.abortAnimation();
            this.mPopulatePending = false;
            populate();
            float x10 = motionEvent.getX();
            this.mInitialMotionX = x10;
            this.mLastMotionX = x10;
            float y10 = motionEvent.getY();
            this.mInitialMotionY = y10;
            this.mLastMotionY = y10;
            this.mActivePointerId = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.mLastMotionX = motionEvent.getX(actionIndex);
                        this.mActivePointerId = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        onSecondaryPointerUp(motionEvent);
                        this.mLastMotionX = motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId));
                    }
                } else if (this.mIsBeingDragged) {
                    scrollToItem(this.mCurItem, true, 0, false);
                    zResetTouch = resetTouch();
                }
            } else if (!this.mIsBeingDragged) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                if (iFindPointerIndex == -1) {
                    zResetTouch = resetTouch();
                } else {
                    float x11 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x11 - this.mLastMotionX);
                    float y11 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y11 - this.mLastMotionY);
                    if (fAbs > this.mTouchSlop && fAbs > fAbs2) {
                        this.mIsBeingDragged = true;
                        requestParentDisallowInterceptTouchEvent(true);
                        float f10 = this.mInitialMotionX;
                        float f11 = x11 - f10;
                        int i10 = this.mTouchSlop;
                        this.mLastMotionX = f11 > LlmConfig.TEMPERATURE_MIN ? f10 + i10 : f10 - i10;
                        this.mLastMotionY = y11;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.mIsBeingDragged) {
                        zResetTouch = performDrag(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
                    }
                }
            } else if (this.mIsBeingDragged) {
                zResetTouch = performDrag(motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)));
            }
        } else if (this.mIsBeingDragged) {
            VelocityTracker velocityTracker = this.mVelocityTracker;
            velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
            int xVelocity = (int) velocityTracker.getXVelocity(this.mActivePointerId);
            this.mPopulatePending = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            C1250f c1250fInfoForCurrentScrollPosition = infoForCurrentScrollPosition();
            float f12 = clientWidth;
            setCurrentItemInternal(determineTargetPage(c1250fInfoForCurrentScrollPosition.f5897b, ((scrollX / f12) - c1250fInfoForCurrentScrollPosition.f5900e) / (c1250fInfoForCurrentScrollPosition.f5899d + (this.mPageMargin / f12)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.mActivePointerId)) - this.mInitialMotionX)), true, true, xVelocity);
            zResetTouch = resetTouch();
        }
        if (zResetTouch) {
            C0762c1.m4001f0(this);
        }
        return true;
    }

    public boolean pageLeft() {
        int i10 = this.mCurItem;
        if (i10 <= 0) {
            return false;
        }
        setCurrentItem(i10 - 1, true);
        return true;
    }

    public boolean pageRight() {
        AbstractC1259a abstractC1259a = this.mAdapter;
        if (abstractC1259a == null || this.mCurItem >= abstractC1259a.getCount() - 1) {
            return false;
        }
        setCurrentItem(this.mCurItem + 1, true);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[PHI: r7 r10 r15
      0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    public void populate(int i10) {
        C1250f c1250fInfoForPosition;
        String hexString;
        C1250f c1250fAddNewItem;
        C1250f c1250fInfoForChild;
        C1250f c1250f;
        int i11 = this.mCurItem;
        if (i11 != i10) {
            c1250fInfoForPosition = infoForPosition(i11);
            this.mCurItem = i10;
        } else {
            c1250fInfoForPosition = null;
        }
        if (this.mAdapter == null) {
            sortChildDrawingOrder();
            return;
        }
        if (this.mPopulatePending) {
            sortChildDrawingOrder();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.mAdapter.startUpdate((ViewGroup) this);
        int i12 = this.mOffscreenPageLimit;
        int iMax = Math.max(0, this.mCurItem - i12);
        int count = this.mAdapter.getCount();
        int iMin = Math.min(count - 1, this.mCurItem + i12);
        if (count != this.mExpectedAdapterCount) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            StringBuilder sb2 = new StringBuilder("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: ");
            sb2.append(this.mExpectedAdapterCount);
            sb2.append(", found: ");
            sb2.append(count);
            sb2.append(" Pager id: ");
            sb2.append(hexString);
            sb2.append(" Pager class: ");
            sb2.append(getClass());
            Class<?> cls = this.mAdapter.getClass();
            sb2.append(" Problematic adapter: ");
            sb2.append(cls);
            throw new IllegalStateException(sb2.toString());
        }
        int i13 = 0;
        while (true) {
            if (i13 < this.mItems.size()) {
                c1250fAddNewItem = this.mItems.get(i13);
                int i14 = c1250fAddNewItem.f5897b;
                int i15 = this.mCurItem;
                if (i14 >= i15) {
                    if (i14 != i15) {
                        break;
                    } else {
                        break;
                    }
                }
                i13++;
            }
            c1250fAddNewItem = null;
            break;
        }
        if (c1250fAddNewItem == null && count > 0) {
            c1250fAddNewItem = addNewItem(this.mCurItem, i13);
        }
        if (c1250fAddNewItem != null) {
            int i16 = i13 - 1;
            C1250f c1250f2 = i16 >= 0 ? this.mItems.get(i16) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - c1250fAddNewItem.f5899d) + (getPaddingLeft() / clientWidth);
            float f10 = 0.0f;
            for (int i17 = this.mCurItem - 1; i17 >= 0; i17--) {
                if (f10 < paddingLeft || i17 >= iMax) {
                    if (c1250f2 == null || i17 != c1250f2.f5897b) {
                        f10 += addNewItem(i17, i16 + 1).f5899d;
                        i13++;
                        if (i16 >= 0) {
                            c1250f = this.mItems.get(i16);
                        } else {
                            c1250f = null;
                        }
                    } else {
                        f10 += c1250f2.f5899d;
                        i16--;
                        if (i16 >= 0) {
                            c1250f = this.mItems.get(i16);
                        } else {
                            c1250f = null;
                        }
                    }
                    c1250f2 = c1250f;
                } else {
                    if (c1250f2 == null) {
                        break;
                    }
                    if (i17 == c1250f2.f5897b && !c1250f2.f5898c) {
                        this.mItems.remove(i16);
                        this.mAdapter.destroyItem((ViewGroup) this, i17, c1250f2.f5896a);
                        i16--;
                        i13--;
                        if (i16 >= 0) {
                            c1250f = this.mItems.get(i16);
                        } else {
                            c1250f = null;
                        }
                        c1250f2 = c1250f;
                    }
                }
            }
            float f11 = c1250fAddNewItem.f5899d;
            int i18 = i13 + 1;
            if (f11 < 2.0f) {
                C1250f c1250f3 = i18 < this.mItems.size() ? this.mItems.get(i18) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i19 = this.mCurItem;
                while (true) {
                    i19++;
                    if (i19 >= count) {
                        break;
                    }
                    if (f11 >= paddingRight && i19 > iMin) {
                        if (c1250f3 == null) {
                            break;
                        }
                        if (i19 == c1250f3.f5897b && !c1250f3.f5898c) {
                            this.mItems.remove(i18);
                            this.mAdapter.destroyItem((ViewGroup) this, i19, c1250f3.f5896a);
                            if (i18 < this.mItems.size()) {
                                c1250f3 = this.mItems.get(i18);
                            }
                        }
                    } else if (c1250f3 == null || i19 != c1250f3.f5897b) {
                        C1250f c1250fAddNewItem2 = addNewItem(i19, i18);
                        i18++;
                        f11 += c1250fAddNewItem2.f5899d;
                        c1250f3 = i18 < this.mItems.size() ? this.mItems.get(i18) : null;
                    } else {
                        f11 += c1250f3.f5899d;
                        i18++;
                        if (i18 < this.mItems.size()) {
                            c1250f3 = this.mItems.get(i18);
                        }
                    }
                }
            }
            calculatePageOffsets(c1250fAddNewItem, i13, c1250fInfoForPosition);
            this.mAdapter.setPrimaryItem((ViewGroup) this, this.mCurItem, c1250fAddNewItem.f5896a);
        }
        this.mAdapter.finishUpdate((ViewGroup) this);
        int childCount = getChildCount();
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            C1251g c1251g = (C1251g) childAt.getLayoutParams();
            c1251g.f5906f = i20;
            if (!c1251g.f5901a && c1251g.f5903c == LlmConfig.TEMPERATURE_MIN && (c1250fInfoForChild = infoForChild(childAt)) != null) {
                c1251g.f5903c = c1250fInfoForChild.f5899d;
                c1251g.f5905e = c1250fInfoForChild.f5897b;
            }
        }
        sortChildDrawingOrder();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            C1250f c1250fInfoForAnyChild = viewFindFocus != null ? infoForAnyChild(viewFindFocus) : null;
            if (c1250fInfoForAnyChild == null || c1250fInfoForAnyChild.f5897b != this.mCurItem) {
                for (int i21 = 0; i21 < getChildCount(); i21++) {
                    View childAt2 = getChildAt(i21);
                    C1250f c1250fInfoForChild2 = infoForChild(childAt2);
                    if (c1250fInfoForChild2 != null && c1250fInfoForChild2.f5897b == this.mCurItem && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    public void removeOnAdapterChangeListener(InterfaceC1253i interfaceC1253i) {
        List<InterfaceC1253i> list = this.mAdapterChangeListeners;
        if (list != null) {
            list.remove(interfaceC1253i);
        }
    }

    public void removeOnPageChangeListener(InterfaceC1254j interfaceC1254j) {
        List<InterfaceC1254j> list = this.mOnPageChangeListeners;
        if (list != null) {
            list.remove(interfaceC1254j);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.mInLayout) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(AbstractC1259a abstractC1259a) {
        AbstractC1259a abstractC1259a2 = this.mAdapter;
        if (abstractC1259a2 != null) {
            abstractC1259a2.setViewPagerObserver(null);
            this.mAdapter.startUpdate((ViewGroup) this);
            for (int i10 = 0; i10 < this.mItems.size(); i10++) {
                C1250f c1250f = this.mItems.get(i10);
                this.mAdapter.destroyItem((ViewGroup) this, c1250f.f5897b, c1250f.f5896a);
            }
            this.mAdapter.finishUpdate((ViewGroup) this);
            this.mItems.clear();
            removeNonDecorViews();
            this.mCurItem = 0;
            scrollTo(0, 0);
        }
        AbstractC1259a abstractC1259a3 = this.mAdapter;
        this.mAdapter = abstractC1259a;
        this.mExpectedAdapterCount = 0;
        if (abstractC1259a != null) {
            if (this.mObserver == null) {
                this.mObserver = new C1256l();
            }
            this.mAdapter.setViewPagerObserver(this.mObserver);
            this.mPopulatePending = false;
            boolean z10 = this.mFirstLayout;
            this.mFirstLayout = true;
            this.mExpectedAdapterCount = this.mAdapter.getCount();
            if (this.mRestoredCurItem >= 0) {
                this.mAdapter.restoreState(this.mRestoredAdapterState, this.mRestoredClassLoader);
                setCurrentItemInternal(this.mRestoredCurItem, false, true);
                this.mRestoredCurItem = -1;
                this.mRestoredAdapterState = null;
                this.mRestoredClassLoader = null;
            } else if (z10) {
                requestLayout();
            } else {
                populate();
            }
        }
        List<InterfaceC1253i> list = this.mAdapterChangeListeners;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.mAdapterChangeListeners.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.mAdapterChangeListeners.get(i11).mo6719a(this, abstractC1259a3, abstractC1259a);
        }
    }

    public void setCurrentItem(int i10) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i10, !this.mFirstLayout, false);
    }

    public void setCurrentItemInternal(int i10, boolean z10, boolean z11, int i11) {
        AbstractC1259a abstractC1259a = this.mAdapter;
        if (abstractC1259a == null || abstractC1259a.getCount() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z11 && this.mCurItem == i10 && this.mItems.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i10 < 0) {
            i10 = 0;
        } else if (i10 >= this.mAdapter.getCount()) {
            i10 = this.mAdapter.getCount() - 1;
        }
        int i12 = this.mOffscreenPageLimit;
        int i13 = this.mCurItem;
        if (i10 > i13 + i12 || i10 < i13 - i12) {
            for (int i14 = 0; i14 < this.mItems.size(); i14++) {
                this.mItems.get(i14).f5898c = true;
            }
        }
        boolean z12 = this.mCurItem != i10;
        if (!this.mFirstLayout) {
            populate(i10);
            scrollToItem(i10, z10, i11, z12);
        } else {
            this.mCurItem = i10;
            if (z12) {
                dispatchOnPageSelected(i10);
            }
            requestLayout();
        }
    }

    public InterfaceC1254j setInternalPageChangeListener(InterfaceC1254j interfaceC1254j) {
        InterfaceC1254j interfaceC1254j2 = this.mInternalPageChangeListener;
        this.mInternalPageChangeListener = interfaceC1254j;
        return interfaceC1254j2;
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w(TAG, "Requested offscreen page limit " + i10 + " too small; defaulting to 1");
            i10 = 1;
        }
        if (i10 != this.mOffscreenPageLimit) {
            this.mOffscreenPageLimit = i10;
            populate();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(InterfaceC1254j interfaceC1254j) {
        this.mOnPageChangeListener = interfaceC1254j;
    }

    public void setPageMargin(int i10) {
        int i11 = this.mPageMargin;
        this.mPageMargin = i10;
        int width = getWidth();
        recomputeScrollPosition(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.mMarginDrawable = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setPageTransformer(boolean z10, InterfaceC1255k interfaceC1255k, int i10) {
        boolean z11 = interfaceC1255k != null;
        boolean z12 = z11 != (this.mPageTransformer != null);
        this.mPageTransformer = interfaceC1255k;
        setChildrenDrawingOrderEnabled(z11);
        if (z11) {
            this.mDrawingOrder = z10 ? 2 : 1;
            this.mPageTransformerLayerType = i10;
        } else {
            this.mDrawingOrder = 0;
        }
        if (z12) {
            populate();
        }
    }

    public void setScrollState(int i10) {
        if (this.mScrollState == i10) {
            return;
        }
        this.mScrollState = i10;
        if (this.mPageTransformer != null) {
            enableLayers(i10 != 0);
        }
        dispatchOnScrollStateChanged(i10);
    }

    public void smoothScrollTo(int i10, int i11, int i12) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.mScroller;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            boolean z10 = this.mIsScrollStarted;
            Scroller scroller2 = this.mScroller;
            scrollX = z10 ? scroller2.getCurrX() : scroller2.getStartX();
            this.mScroller.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i13 = scrollX;
        int scrollY = getScrollY();
        int i14 = i10 - i13;
        int i15 = i11 - scrollY;
        if (i14 == 0 && i15 == 0) {
            completeScroll(false);
            populate();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i16 = clientWidth / 2;
        float f10 = clientWidth;
        float f11 = i16;
        float fDistanceInfluenceForSnapDuration = f11 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10)) * f11);
        int iAbs2 = Math.abs(i12);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i14) / ((f10 * this.mAdapter.getPageWidth(this.mCurItem)) + this.mPageMargin)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, 600);
        this.mIsScrollStarted = false;
        this.mScroller.startScroll(i13, scrollY, i14, i15, iMin);
        C0762c1.m4001f0(this);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mMarginDrawable;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setCurrentItem(int i10, boolean z10) {
        this.mPopulatePending = false;
        setCurrentItemInternal(i10, z10, false);
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(C14715a.m76423d(getContext(), i10));
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$g */
    public static class C1251g extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: a */
        public boolean f5901a;

        /* JADX INFO: renamed from: b */
        public int f5902b;

        /* JADX INFO: renamed from: c */
        public float f5903c;

        /* JADX INFO: renamed from: d */
        public boolean f5904d;

        /* JADX INFO: renamed from: e */
        public int f5905e;

        /* JADX INFO: renamed from: f */
        public int f5906f;

        public C1251g(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5903c = LlmConfig.TEMPERATURE_MIN;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.LAYOUT_ATTRS);
            this.f5902b = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C1251g() {
            super(-1, -1);
            this.f5903c = LlmConfig.TEMPERATURE_MIN;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1244a();
        Parcelable adapterState;
        ClassLoader loader;
        int position;

        /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$SavedState$a */
        public static class C1244a implements Parcelable.ClassLoaderCreator<SavedState> {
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
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.position = parcel.readInt();
            this.adapterState = parcel.readParcelable(classLoader);
            this.loader = classLoader;
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.position + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.position);
            parcel.writeParcelable(this.adapterState, i10);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public void setPageTransformer(boolean z10, InterfaceC1255k interfaceC1255k) {
        setPageTransformer(z10, interfaceC1255k, 2);
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItems = new ArrayList<>();
        this.mTempItem = new C1250f();
        this.mTempRect = new Rect();
        this.mRestoredCurItem = -1;
        this.mRestoredAdapterState = null;
        this.mRestoredClassLoader = null;
        this.mFirstOffset = -3.4028235E38f;
        this.mLastOffset = Float.MAX_VALUE;
        this.mOffscreenPageLimit = 1;
        this.mActivePointerId = -1;
        this.mFirstLayout = true;
        this.mNeedCalculatePageOffsets = false;
        this.mEndScrollRunnable = new RunnableC1247c();
        this.mScrollState = 0;
        initViewPager();
    }

    public void setCurrentItemInternal(int i10, boolean z10, boolean z11) {
        setCurrentItemInternal(i10, z10, z11, 0);
    }

    public void smoothScrollTo(int i10, int i11) {
        smoothScrollTo(i10, i11, 0);
    }

    public void populate() {
        populate(this.mCurItem);
    }
}
