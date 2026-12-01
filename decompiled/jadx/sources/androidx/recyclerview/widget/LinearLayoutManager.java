package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.baidu.p055ar.C3091e0;
import com.baidu.p057b.p060c.p061a.C3552j;
import com.jieli.jl_rcsp.constant.WatchError;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.AbstractC1134p implements C1167l.h, RecyclerView.AbstractC1144z.b {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C1111a mAnchorInfo;
    private int mInitialPrefetchItemCount;
    private boolean mLastStackFromEnd;
    private final C1112b mLayoutChunkResult;
    private C1113c mLayoutState;
    int mOrientation;
    AbstractC1175t mOrientationHelper;
    SavedState mPendingSavedState;
    int mPendingScrollPosition;
    int mPendingScrollPositionOffset;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair;
    private boolean mReverseLayout;
    boolean mShouldReverseLayout;
    private boolean mSmoothScrollbarEnabled;
    private boolean mStackFromEnd;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$a */
    public static class C1111a {

        /* JADX INFO: renamed from: a */
        public AbstractC1175t f5062a;

        /* JADX INFO: renamed from: b */
        public int f5063b;

        /* JADX INFO: renamed from: c */
        public int f5064c;

        /* JADX INFO: renamed from: d */
        public boolean f5065d;

        /* JADX INFO: renamed from: e */
        public boolean f5066e;

        public C1111a() {
            m5856e();
        }

        /* JADX INFO: renamed from: a */
        public void m5852a() {
            boolean z10 = this.f5065d;
            AbstractC1175t abstractC1175t = this.f5062a;
            this.f5064c = z10 ? abstractC1175t.mo6373i() : abstractC1175t.mo6377m();
        }

        /* JADX INFO: renamed from: b */
        public void m5853b(View view, int i10) {
            boolean z10 = this.f5065d;
            AbstractC1175t abstractC1175t = this.f5062a;
            if (z10) {
                this.f5064c = abstractC1175t.mo6368d(view) + this.f5062a.m6379o();
            } else {
                this.f5064c = abstractC1175t.mo6371g(view);
            }
            this.f5063b = i10;
        }

        /* JADX INFO: renamed from: c */
        public void m5854c(View view, int i10) {
            int iM6379o = this.f5062a.m6379o();
            if (iM6379o >= 0) {
                m5853b(view, i10);
                return;
            }
            this.f5063b = i10;
            boolean z10 = this.f5065d;
            AbstractC1175t abstractC1175t = this.f5062a;
            if (z10) {
                int iMo6373i = (abstractC1175t.mo6373i() - iM6379o) - this.f5062a.mo6368d(view);
                this.f5064c = this.f5062a.mo6373i() - iMo6373i;
                if (iMo6373i > 0) {
                    int iMo6369e = this.f5064c - this.f5062a.mo6369e(view);
                    int iMo6377m = this.f5062a.mo6377m();
                    int iMin = iMo6369e - (iMo6377m + Math.min(this.f5062a.mo6371g(view) - iMo6377m, 0));
                    if (iMin < 0) {
                        this.f5064c += Math.min(iMo6373i, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iMo6371g = abstractC1175t.mo6371g(view);
            int iMo6377m2 = iMo6371g - this.f5062a.mo6377m();
            this.f5064c = iMo6371g;
            if (iMo6377m2 > 0) {
                int iMo6373i2 = (this.f5062a.mo6373i() - Math.min(0, (this.f5062a.mo6373i() - iM6379o) - this.f5062a.mo6368d(view))) - (iMo6371g + this.f5062a.mo6369e(view));
                if (iMo6373i2 < 0) {
                    this.f5064c -= Math.min(iMo6377m2, -iMo6373i2);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public boolean m5855d(View view, RecyclerView.C1116a0 c1116a0) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            return !c1135q.m5950e() && c1135q.m5947b() >= 0 && c1135q.m5947b() < c1116a0.m5868b();
        }

        /* JADX INFO: renamed from: e */
        public void m5856e() {
            this.f5063b = -1;
            this.f5064c = Integer.MIN_VALUE;
            this.f5065d = false;
            this.f5066e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f5063b + ", mCoordinate=" + this.f5064c + ", mLayoutFromEnd=" + this.f5065d + ", mValid=" + this.f5066e + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$b */
    public static class C1112b {

        /* JADX INFO: renamed from: a */
        public int f5067a;

        /* JADX INFO: renamed from: b */
        public boolean f5068b;

        /* JADX INFO: renamed from: c */
        public boolean f5069c;

        /* JADX INFO: renamed from: d */
        public boolean f5070d;

        /* JADX INFO: renamed from: a */
        public void m5857a() {
            this.f5067a = 0;
            this.f5068b = false;
            this.f5069c = false;
            this.f5070d = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$c */
    public static class C1113c {

        /* JADX INFO: renamed from: b */
        public int f5072b;

        /* JADX INFO: renamed from: c */
        public int f5073c;

        /* JADX INFO: renamed from: d */
        public int f5074d;

        /* JADX INFO: renamed from: e */
        public int f5075e;

        /* JADX INFO: renamed from: f */
        public int f5076f;

        /* JADX INFO: renamed from: g */
        public int f5077g;

        /* JADX INFO: renamed from: k */
        public int f5081k;

        /* JADX INFO: renamed from: m */
        public boolean f5083m;

        /* JADX INFO: renamed from: a */
        public boolean f5071a = true;

        /* JADX INFO: renamed from: h */
        public int f5078h = 0;

        /* JADX INFO: renamed from: i */
        public int f5079i = 0;

        /* JADX INFO: renamed from: j */
        public boolean f5080j = false;

        /* JADX INFO: renamed from: l */
        public List<RecyclerView.AbstractC1122d0> f5082l = null;

        /* JADX INFO: renamed from: a */
        public void m5858a() {
            m5859b(null);
        }

        /* JADX INFO: renamed from: b */
        public void m5859b(View view) {
            View viewM5863f = m5863f(view);
            if (viewM5863f == null) {
                this.f5074d = -1;
            } else {
                this.f5074d = ((RecyclerView.C1135q) viewM5863f.getLayoutParams()).m5947b();
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m5860c(RecyclerView.C1116a0 c1116a0) {
            int i10 = this.f5074d;
            return i10 >= 0 && i10 < c1116a0.m5868b();
        }

        /* JADX INFO: renamed from: d */
        public View m5861d(RecyclerView.C1141w c1141w) {
            if (this.f5082l != null) {
                return m5862e();
            }
            View viewM5996p = c1141w.m5996p(this.f5074d);
            this.f5074d += this.f5075e;
            return viewM5996p;
        }

        /* JADX INFO: renamed from: e */
        public final View m5862e() {
            int size = this.f5082l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = this.f5082l.get(i10).itemView;
                RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
                if (!c1135q.m5950e() && this.f5074d == c1135q.m5947b()) {
                    m5859b(view);
                    return view;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public View m5863f(View view) {
            int iM5947b;
            int size = this.f5082l.size();
            View view2 = null;
            int i10 = Integer.MAX_VALUE;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f5082l.get(i11).itemView;
                RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view3.getLayoutParams();
                if (view3 != view && !c1135q.m5950e() && (iM5947b = (c1135q.m5947b() - this.f5074d) * this.f5075e) >= 0 && iM5947b < i10) {
                    if (iM5947b == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iM5947b;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C1111a();
        this.mLayoutChunkResult = new C1112b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        RecyclerView.AbstractC1134p.d properties = RecyclerView.AbstractC1134p.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.f5131a);
        setReverseLayout(properties.f5133c);
        setStackFromEnd(properties.f5134d);
    }

    private int computeScrollExtent(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C1152a0.m6140a(c1116a0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private int computeScrollOffset(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C1152a0.m6141b(c1116a0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    private int computeScrollRange(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        return C1152a0.m6142c(c1116a0, this.mOrientationHelper, findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true), findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    private View findFirstPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
    }

    private View findLastPartiallyOrCompletelyInvisibleChild() {
        return findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToEnd() {
        return this.mShouldReverseLayout ? findFirstPartiallyOrCompletelyInvisibleChild() : findLastPartiallyOrCompletelyInvisibleChild();
    }

    private View findPartiallyOrCompletelyInvisibleChildClosestToStart() {
        return this.mShouldReverseLayout ? findLastPartiallyOrCompletelyInvisibleChild() : findFirstPartiallyOrCompletelyInvisibleChild();
    }

    private int fixLayoutEndGap(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, boolean z10) {
        int iMo6373i;
        int iMo6373i2 = this.mOrientationHelper.mo6373i() - i10;
        if (iMo6373i2 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(-iMo6373i2, c1141w, c1116a0);
        int i12 = i10 + i11;
        if (!z10 || (iMo6373i = this.mOrientationHelper.mo6373i() - i12) <= 0) {
            return i11;
        }
        this.mOrientationHelper.mo6382r(iMo6373i);
        return iMo6373i + i11;
    }

    private int fixLayoutStartGap(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, boolean z10) {
        int iMo6377m;
        int iMo6377m2 = i10 - this.mOrientationHelper.mo6377m();
        if (iMo6377m2 <= 0) {
            return 0;
        }
        int i11 = -scrollBy(iMo6377m2, c1141w, c1116a0);
        int i12 = i10 + i11;
        if (!z10 || (iMo6377m = i12 - this.mOrientationHelper.mo6377m()) <= 0) {
            return i11;
        }
        this.mOrientationHelper.mo6382r(-iMo6377m);
        return i11 - iMo6377m;
    }

    private View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    private View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    private void layoutForPredictiveAnimations(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, int i10, int i11) {
        if (!c1116a0.m5873g() || getChildCount() == 0 || c1116a0.m5871e() || !supportsPredictiveItemAnimations()) {
            return;
        }
        List<RecyclerView.AbstractC1122d0> listM5992l = c1141w.m5992l();
        int size = listM5992l.size();
        int position = getPosition(getChildAt(0));
        int iMo6369e = 0;
        int iMo6369e2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.AbstractC1122d0 abstractC1122d0 = listM5992l.get(i12);
            if (!abstractC1122d0.isRemoved()) {
                boolean z10 = abstractC1122d0.getLayoutPosition() < position;
                boolean z11 = this.mShouldReverseLayout;
                AbstractC1175t abstractC1175t = this.mOrientationHelper;
                if (z10 != z11) {
                    iMo6369e += abstractC1175t.mo6369e(abstractC1122d0.itemView);
                } else {
                    iMo6369e2 += abstractC1175t.mo6369e(abstractC1122d0.itemView);
                }
            }
        }
        this.mLayoutState.f5082l = listM5992l;
        if (iMo6369e > 0) {
            updateLayoutStateToFillStart(getPosition(getChildClosestToStart()), i10);
            C1113c c1113c = this.mLayoutState;
            c1113c.f5078h = iMo6369e;
            c1113c.f5073c = 0;
            c1113c.m5858a();
            fill(c1141w, this.mLayoutState, c1116a0, false);
        }
        if (iMo6369e2 > 0) {
            updateLayoutStateToFillEnd(getPosition(getChildClosestToEnd()), i11);
            C1113c c1113c2 = this.mLayoutState;
            c1113c2.f5078h = iMo6369e2;
            c1113c2.f5073c = 0;
            c1113c2.m5858a();
            fill(c1141w, this.mLayoutState, c1116a0, false);
        }
        this.mLayoutState.f5082l = null;
    }

    private void logChildren() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.mo6371g(childAt));
        }
        Log.d(TAG, "==============");
    }

    private void recycleByLayoutState(RecyclerView.C1141w c1141w, C1113c c1113c) {
        if (!c1113c.f5071a || c1113c.f5083m) {
            return;
        }
        int i10 = c1113c.f5077g;
        int i11 = c1113c.f5079i;
        if (c1113c.f5076f == -1) {
            recycleViewsFromEnd(c1141w, i10, i11);
        } else {
            recycleViewsFromStart(c1141w, i10, i11);
        }
    }

    private void recycleChildren(RecyclerView.C1141w c1141w, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                removeAndRecycleViewAt(i10, c1141w);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                removeAndRecycleViewAt(i12, c1141w);
            }
        }
    }

    private void recycleViewsFromEnd(RecyclerView.C1141w c1141w, int i10, int i11) {
        int childCount = getChildCount();
        if (i10 < 0) {
            return;
        }
        int iMo6372h = (this.mOrientationHelper.mo6372h() - i10) + i11;
        if (this.mShouldReverseLayout) {
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                if (this.mOrientationHelper.mo6371g(childAt) < iMo6372h || this.mOrientationHelper.mo6381q(childAt) < iMo6372h) {
                    recycleChildren(c1141w, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = childCount - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View childAt2 = getChildAt(i14);
            if (this.mOrientationHelper.mo6371g(childAt2) < iMo6372h || this.mOrientationHelper.mo6381q(childAt2) < iMo6372h) {
                recycleChildren(c1141w, i13, i14);
                return;
            }
        }
    }

    private void recycleViewsFromStart(RecyclerView.C1141w c1141w, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int childCount = getChildCount();
        if (!this.mShouldReverseLayout) {
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (this.mOrientationHelper.mo6368d(childAt) > i12 || this.mOrientationHelper.mo6380p(childAt) > i12) {
                    recycleChildren(c1141w, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = childCount - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View childAt2 = getChildAt(i15);
            if (this.mOrientationHelper.mo6368d(childAt2) > i12 || this.mOrientationHelper.mo6380p(childAt2) > i12) {
                recycleChildren(c1141w, i14, i15);
                return;
            }
        }
    }

    private void resolveShouldLayoutReverse() {
        if (this.mOrientation == 1 || !isLayoutRTL()) {
            this.mShouldReverseLayout = this.mReverseLayout;
        } else {
            this.mShouldReverseLayout = !this.mReverseLayout;
        }
    }

    private boolean updateAnchorFromChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, C1111a c1111a) {
        View viewFindReferenceChild;
        boolean z10 = false;
        if (getChildCount() == 0) {
            return false;
        }
        View focusedChild = getFocusedChild();
        if (focusedChild != null && c1111a.m5855d(focusedChild, c1116a0)) {
            c1111a.m5854c(focusedChild, getPosition(focusedChild));
            return true;
        }
        boolean z11 = this.mLastStackFromEnd;
        boolean z12 = this.mStackFromEnd;
        if (z11 != z12 || (viewFindReferenceChild = findReferenceChild(c1141w, c1116a0, c1111a.f5065d, z12)) == null) {
            return false;
        }
        c1111a.m5853b(viewFindReferenceChild, getPosition(viewFindReferenceChild));
        if (!c1116a0.m5871e() && supportsPredictiveItemAnimations()) {
            int iMo6371g = this.mOrientationHelper.mo6371g(viewFindReferenceChild);
            int iMo6368d = this.mOrientationHelper.mo6368d(viewFindReferenceChild);
            int iMo6377m = this.mOrientationHelper.mo6377m();
            int iMo6373i = this.mOrientationHelper.mo6373i();
            boolean z13 = iMo6368d <= iMo6377m && iMo6371g < iMo6377m;
            if (iMo6371g >= iMo6373i && iMo6368d > iMo6373i) {
                z10 = true;
            }
            if (z13 || z10) {
                if (c1111a.f5065d) {
                    iMo6377m = iMo6373i;
                }
                c1111a.f5064c = iMo6377m;
            }
        }
        return true;
    }

    private boolean updateAnchorFromPendingData(RecyclerView.C1116a0 c1116a0, C1111a c1111a) {
        int i10;
        if (!c1116a0.m5871e() && (i10 = this.mPendingScrollPosition) != -1) {
            if (i10 >= 0 && i10 < c1116a0.m5868b()) {
                c1111a.f5063b = this.mPendingScrollPosition;
                SavedState savedState = this.mPendingSavedState;
                if (savedState != null && savedState.hasValidAnchor()) {
                    boolean z10 = this.mPendingSavedState.mAnchorLayoutFromEnd;
                    c1111a.f5065d = z10;
                    AbstractC1175t abstractC1175t = this.mOrientationHelper;
                    if (z10) {
                        c1111a.f5064c = abstractC1175t.mo6373i() - this.mPendingSavedState.mAnchorOffset;
                    } else {
                        c1111a.f5064c = abstractC1175t.mo6377m() + this.mPendingSavedState.mAnchorOffset;
                    }
                    return true;
                }
                if (this.mPendingScrollPositionOffset != Integer.MIN_VALUE) {
                    boolean z11 = this.mShouldReverseLayout;
                    c1111a.f5065d = z11;
                    AbstractC1175t abstractC1175t2 = this.mOrientationHelper;
                    if (z11) {
                        c1111a.f5064c = abstractC1175t2.mo6373i() - this.mPendingScrollPositionOffset;
                    } else {
                        c1111a.f5064c = abstractC1175t2.mo6377m() + this.mPendingScrollPositionOffset;
                    }
                    return true;
                }
                View viewFindViewByPosition = findViewByPosition(this.mPendingScrollPosition);
                if (viewFindViewByPosition == null) {
                    if (getChildCount() > 0) {
                        c1111a.f5065d = (this.mPendingScrollPosition < getPosition(getChildAt(0))) == this.mShouldReverseLayout;
                    }
                    c1111a.m5852a();
                } else {
                    if (this.mOrientationHelper.mo6369e(viewFindViewByPosition) > this.mOrientationHelper.mo6378n()) {
                        c1111a.m5852a();
                        return true;
                    }
                    int iMo6371g = this.mOrientationHelper.mo6371g(viewFindViewByPosition) - this.mOrientationHelper.mo6377m();
                    AbstractC1175t abstractC1175t3 = this.mOrientationHelper;
                    if (iMo6371g < 0) {
                        c1111a.f5064c = abstractC1175t3.mo6377m();
                        c1111a.f5065d = false;
                        return true;
                    }
                    if (abstractC1175t3.mo6373i() - this.mOrientationHelper.mo6368d(viewFindViewByPosition) < 0) {
                        c1111a.f5064c = this.mOrientationHelper.mo6373i();
                        c1111a.f5065d = true;
                        return true;
                    }
                    boolean z12 = c1111a.f5065d;
                    AbstractC1175t abstractC1175t4 = this.mOrientationHelper;
                    c1111a.f5064c = z12 ? abstractC1175t4.mo6368d(viewFindViewByPosition) + this.mOrientationHelper.m6379o() : abstractC1175t4.mo6371g(viewFindViewByPosition);
                }
                return true;
            }
            this.mPendingScrollPosition = -1;
            this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        }
        return false;
    }

    private void updateAnchorInfoForLayout(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, C1111a c1111a) {
        if (updateAnchorFromPendingData(c1116a0, c1111a) || updateAnchorFromChildren(c1141w, c1116a0, c1111a)) {
            return;
        }
        c1111a.m5852a();
        c1111a.f5063b = this.mStackFromEnd ? c1116a0.m5868b() - 1 : 0;
    }

    private void updateLayoutState(int i10, int i11, boolean z10, RecyclerView.C1116a0 c1116a0) {
        int iMo6377m;
        this.mLayoutState.f5083m = resolveIsInfinite();
        this.mLayoutState.f5076f = i10;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c1116a0, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]);
        int iMax2 = Math.max(0, this.mReusableIntPair[1]);
        boolean z11 = i10 == 1;
        C1113c c1113c = this.mLayoutState;
        int i12 = z11 ? iMax2 : iMax;
        c1113c.f5078h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        c1113c.f5079i = iMax;
        if (z11) {
            c1113c.f5078h = i12 + this.mOrientationHelper.mo6374j();
            View childClosestToEnd = getChildClosestToEnd();
            C1113c c1113c2 = this.mLayoutState;
            c1113c2.f5075e = this.mShouldReverseLayout ? -1 : 1;
            int position = getPosition(childClosestToEnd);
            C1113c c1113c3 = this.mLayoutState;
            c1113c2.f5074d = position + c1113c3.f5075e;
            c1113c3.f5072b = this.mOrientationHelper.mo6368d(childClosestToEnd);
            iMo6377m = this.mOrientationHelper.mo6368d(childClosestToEnd) - this.mOrientationHelper.mo6373i();
        } else {
            View childClosestToStart = getChildClosestToStart();
            this.mLayoutState.f5078h += this.mOrientationHelper.mo6377m();
            C1113c c1113c4 = this.mLayoutState;
            c1113c4.f5075e = this.mShouldReverseLayout ? 1 : -1;
            int position2 = getPosition(childClosestToStart);
            C1113c c1113c5 = this.mLayoutState;
            c1113c4.f5074d = position2 + c1113c5.f5075e;
            c1113c5.f5072b = this.mOrientationHelper.mo6371g(childClosestToStart);
            iMo6377m = (-this.mOrientationHelper.mo6371g(childClosestToStart)) + this.mOrientationHelper.mo6377m();
        }
        C1113c c1113c6 = this.mLayoutState;
        c1113c6.f5073c = i11;
        if (z10) {
            c1113c6.f5073c = i11 - iMo6377m;
        }
        c1113c6.f5077g = iMo6377m;
    }

    private void updateLayoutStateToFillEnd(int i10, int i11) {
        this.mLayoutState.f5073c = this.mOrientationHelper.mo6373i() - i11;
        C1113c c1113c = this.mLayoutState;
        c1113c.f5075e = this.mShouldReverseLayout ? -1 : 1;
        c1113c.f5074d = i10;
        c1113c.f5076f = 1;
        c1113c.f5072b = i11;
        c1113c.f5077g = Integer.MIN_VALUE;
    }

    private void updateLayoutStateToFillStart(int i10, int i11) {
        this.mLayoutState.f5073c = i11 - this.mOrientationHelper.mo6377m();
        C1113c c1113c = this.mLayoutState;
        c1113c.f5074d = i10;
        c1113c.f5075e = this.mShouldReverseLayout ? 1 : -1;
        c1113c.f5076f = -1;
        c1113c.f5072b = i11;
        c1113c.f5077g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(RecyclerView.C1116a0 c1116a0, int[] iArr) {
        int i10;
        int extraLayoutSpace = getExtraLayoutSpace(c1116a0);
        if (this.mLayoutState.f5076f == -1) {
            i10 = 0;
        } else {
            i10 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.C1116a0 c1116a0, RecyclerView.AbstractC1134p.c cVar) {
        if (this.mOrientation != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        ensureLayoutState();
        updateLayoutState(i10 > 0 ? 1 : -1, Math.abs(i10), true, c1116a0);
        collectPrefetchPositionsForLayoutState(c1116a0, this.mLayoutState, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void collectInitialPrefetchPositions(int i10, RecyclerView.AbstractC1134p.c cVar) {
        boolean z10;
        int i11;
        SavedState savedState = this.mPendingSavedState;
        if (savedState == null || !savedState.hasValidAnchor()) {
            resolveShouldLayoutReverse();
            z10 = this.mShouldReverseLayout;
            i11 = this.mPendingScrollPosition;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.mPendingSavedState;
            z10 = savedState2.mAnchorLayoutFromEnd;
            i11 = savedState2.mAnchorPosition;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.mInitialPrefetchItemCount && i11 >= 0 && i11 < i10; i13++) {
            cVar.mo5945a(i11, 0);
            i11 += i12;
        }
    }

    public void collectPrefetchPositionsForLayoutState(RecyclerView.C1116a0 c1116a0, C1113c c1113c, RecyclerView.AbstractC1134p.c cVar) {
        int i10 = c1113c.f5074d;
        if (i10 < 0 || i10 >= c1116a0.m5868b()) {
            return;
        }
        cVar.mo5945a(i10, Math.max(0, c1113c.f5077g));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        return computeScrollExtent(c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        return computeScrollOffset(c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollRange(RecyclerView.C1116a0 c1116a0) {
        return computeScrollRange(c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1144z.b
    public PointF computeScrollVectorForPosition(int i10) {
        if (getChildCount() == 0) {
            return null;
        }
        int i11 = (i10 < getPosition(getChildAt(0))) != this.mShouldReverseLayout ? -1 : 1;
        return this.mOrientation == 0 ? new PointF(i11, LlmConfig.TEMPERATURE_MIN) : new PointF(LlmConfig.TEMPERATURE_MIN, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        return computeScrollExtent(c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        return computeScrollOffset(c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollRange(RecyclerView.C1116a0 c1116a0) {
        return computeScrollRange(c1116a0);
    }

    public int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.mOrientation == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
    }

    public C1113c createLayoutState() {
        return new C1113c();
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public int fill(RecyclerView.C1141w c1141w, C1113c c1113c, RecyclerView.C1116a0 c1116a0, boolean z10) {
        int i10 = c1113c.f5073c;
        int i11 = c1113c.f5077g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                c1113c.f5077g = i11 + i10;
            }
            recycleByLayoutState(c1141w, c1113c);
        }
        int i12 = c1113c.f5073c + c1113c.f5078h;
        C1112b c1112b = this.mLayoutChunkResult;
        while (true) {
            if ((!c1113c.f5083m && i12 <= 0) || !c1113c.m5860c(c1116a0)) {
                break;
            }
            c1112b.m5857a();
            layoutChunk(c1141w, c1116a0, c1113c, c1112b);
            if (!c1112b.f5068b) {
                c1113c.f5072b += c1112b.f5067a * c1113c.f5076f;
                if (!c1112b.f5069c || c1113c.f5082l != null || !c1116a0.m5871e()) {
                    int i13 = c1113c.f5073c;
                    int i14 = c1112b.f5067a;
                    c1113c.f5073c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = c1113c.f5077g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + c1112b.f5067a;
                    c1113c.f5077g = i16;
                    int i17 = c1113c.f5073c;
                    if (i17 < 0) {
                        c1113c.f5077g = i16 + i17;
                    }
                    recycleByLayoutState(c1141w, c1113c);
                }
                if (z10 && c1112b.f5070d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - c1113c.f5073c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z10, boolean z11) {
        return this.mShouldReverseLayout ? findOneVisibleChild(0, getChildCount(), z10, z11) : findOneVisibleChild(getChildCount() - 1, -1, z10, z11);
    }

    public View findFirstVisibleChildClosestToStart(boolean z10, boolean z11) {
        return this.mShouldReverseLayout ? findOneVisibleChild(getChildCount() - 1, -1, z10, z11) : findOneVisibleChild(0, getChildCount(), z10, z11);
    }

    public int findFirstVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View viewFindOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (viewFindOneVisibleChild == null) {
            return -1;
        }
        return getPosition(viewFindOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i10, int i11) {
        int i12;
        int i13;
        ensureLayoutState();
        if (i11 <= i10 && i11 >= i10) {
            return getChildAt(i10);
        }
        if (this.mOrientationHelper.mo6371g(getChildAt(i10)) < this.mOrientationHelper.mo6377m()) {
            i12 = WatchError.ERR_FAT_NO_FILE;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m6188a(i10, i11, i12, i13) : this.mVerticalBoundCheck.m6188a(i10, i11, i12, i13);
    }

    public View findOneVisibleChild(int i10, int i11, boolean z10, boolean z11) {
        ensureLayoutState();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.mOrientation == 0 ? this.mHorizontalBoundCheck.m6188a(i10, i11, i12, i13) : this.mVerticalBoundCheck.m6188a(i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    public View findReferenceChild(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, boolean z10, boolean z11) {
        int i10;
        int childCount;
        int i11;
        ensureLayoutState();
        int childCount2 = getChildCount();
        if (z11) {
            childCount = getChildCount() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = childCount2;
            childCount = 0;
            i11 = 1;
        }
        int iM5868b = c1116a0.m5868b();
        int iMo6377m = this.mOrientationHelper.mo6377m();
        int iMo6373i = this.mOrientationHelper.mo6373i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (childCount != i10) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            int iMo6371g = this.mOrientationHelper.mo6371g(childAt);
            int iMo6368d = this.mOrientationHelper.mo6368d(childAt);
            if (position >= 0 && position < iM5868b) {
                if (!((RecyclerView.C1135q) childAt.getLayoutParams()).m5950e()) {
                    boolean z12 = iMo6368d <= iMo6377m && iMo6371g < iMo6377m;
                    boolean z13 = iMo6371g >= iMo6373i && iMo6368d > iMo6373i;
                    if (!z12 && !z13) {
                        return childAt;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = childAt;
                        } else if (view == null) {
                            view = childAt;
                        }
                    } else if (z12) {
                        view2 = childAt;
                    } else if (view == null) {
                        view = childAt;
                    }
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            childCount += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public View findViewByPosition(int i10) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i10 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i10) {
                return childAt;
            }
        }
        return super.findViewByPosition(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateDefaultLayoutParams() {
        return new RecyclerView.C1135q(-2, -2);
    }

    @Deprecated
    public int getExtraLayoutSpace(RecyclerView.C1116a0 c1116a0) {
        if (c1116a0.m5870d()) {
            return this.mOrientationHelper.mo6378n();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
    public void layoutChunk(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, C1113c c1113c, C1112b c1112b) {
        int iMo6370f;
        int i10;
        int paddingLeft;
        int i11;
        int iMo6370f2;
        View viewM5861d = c1113c.m5861d(c1141w);
        if (viewM5861d == null) {
            c1112b.f5068b = true;
            return;
        }
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) viewM5861d.getLayoutParams();
        List<RecyclerView.AbstractC1122d0> list = c1113c.f5082l;
        boolean z10 = this.mShouldReverseLayout;
        if (list == null) {
            if (z10 == (c1113c.f5076f == -1)) {
                addView(viewM5861d);
            } else {
                addView(viewM5861d, 0);
            }
        } else {
            if (z10 == (c1113c.f5076f == -1)) {
                addDisappearingView(viewM5861d);
            } else {
                addDisappearingView(viewM5861d, 0);
            }
        }
        measureChildWithMargins(viewM5861d, 0, 0);
        c1112b.f5067a = this.mOrientationHelper.mo6369e(viewM5861d);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                iMo6370f2 = getWidth() - getPaddingRight();
                paddingLeft = iMo6370f2 - this.mOrientationHelper.mo6370f(viewM5861d);
            } else {
                paddingLeft = getPaddingLeft();
                iMo6370f2 = this.mOrientationHelper.mo6370f(viewM5861d) + paddingLeft;
            }
            int i12 = c1113c.f5076f;
            int i13 = c1113c.f5072b;
            if (i12 == -1) {
                i11 = i13 - c1112b.f5067a;
                iMo6370f = i13;
                i10 = iMo6370f2;
            } else {
                i10 = iMo6370f2;
                iMo6370f = c1112b.f5067a + i13;
                i11 = i13;
            }
            layoutDecoratedWithMargins(viewM5861d, paddingLeft, i11, i10, iMo6370f);
            if (c1135q.m5950e() || c1135q.m5949d()) {
                c1112b.f5069c = true;
            }
            c1112b.f5070d = viewM5861d.hasFocusable();
        }
        int paddingTop = getPaddingTop();
        iMo6370f = this.mOrientationHelper.mo6370f(viewM5861d) + paddingTop;
        int i14 = c1113c.f5076f;
        int i15 = c1113c.f5072b;
        if (i14 == -1) {
            i10 = i15;
            paddingLeft = i15 - c1112b.f5067a;
        } else {
            i10 = c1112b.f5067a + i15;
            paddingLeft = i15;
        }
        i11 = paddingTop;
        layoutDecoratedWithMargins(viewM5861d, paddingLeft, i11, i10, iMo6370f);
        if (c1135q.m5950e()) {
            c1112b.f5069c = true;
        } else {
            c1112b.f5069c = true;
        }
        c1112b.f5070d = viewM5861d.hasFocusable();
    }

    public void onAnchorReady(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, C1111a c1111a, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C1141w c1141w) {
        super.onDetachedFromWindow(recyclerView, c1141w);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(c1141w);
            c1141w.m5984d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public View onFocusSearchFailed(View view, int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        int iConvertFocusDirectionToLayoutDirection;
        resolveShouldLayoutReverse();
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        updateLayoutState(iConvertFocusDirectionToLayoutDirection, (int) (this.mOrientationHelper.mo6378n() * MAX_SCROLL_FACTOR), false, c1116a0);
        C1113c c1113c = this.mLayoutState;
        c1113c.f5077g = Integer.MIN_VALUE;
        c1113c.f5071a = false;
        fill(c1141w, c1113c, c1116a0, true);
        View viewFindPartiallyOrCompletelyInvisibleChildClosestToStart = iConvertFocusDirectionToLayoutDirection == -1 ? findPartiallyOrCompletelyInvisibleChildClosestToStart() : findPartiallyOrCompletelyInvisibleChildClosestToEnd();
        View childClosestToStart = iConvertFocusDirectionToLayoutDirection == -1 ? getChildClosestToStart() : getChildClosestToEnd();
        if (!childClosestToStart.hasFocusable()) {
            return viewFindPartiallyOrCompletelyInvisibleChildClosestToStart;
        }
        if (viewFindPartiallyOrCompletelyInvisibleChildClosestToStart == null) {
            return null;
        }
        return childClosestToStart;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iFixLayoutEndGap;
        int i14;
        View viewFindViewByPosition;
        int iMo6371g;
        int iMo6373i;
        int i15 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && c1116a0.m5868b() == 0) {
            removeAndRecycleAllViews(c1141w);
            return;
        }
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null && savedState.hasValidAnchor()) {
            this.mPendingScrollPosition = this.mPendingSavedState.mAnchorPosition;
        }
        ensureLayoutState();
        this.mLayoutState.f5071a = false;
        resolveShouldLayoutReverse();
        View focusedChild = getFocusedChild();
        C1111a c1111a = this.mAnchorInfo;
        if (!c1111a.f5066e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            c1111a.m5856e();
            C1111a c1111a2 = this.mAnchorInfo;
            c1111a2.f5065d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            updateAnchorInfoForLayout(c1141w, c1116a0, c1111a2);
            this.mAnchorInfo.f5066e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.mo6371g(focusedChild) >= this.mOrientationHelper.mo6373i() || this.mOrientationHelper.mo6368d(focusedChild) <= this.mOrientationHelper.mo6377m())) {
            this.mAnchorInfo.m5854c(focusedChild, getPosition(focusedChild));
        }
        C1113c c1113c = this.mLayoutState;
        c1113c.f5076f = c1113c.f5081k >= 0 ? 1 : -1;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(c1116a0, iArr);
        int iMax = Math.max(0, this.mReusableIntPair[0]) + this.mOrientationHelper.mo6377m();
        int iMax2 = Math.max(0, this.mReusableIntPair[1]) + this.mOrientationHelper.mo6374j();
        if (c1116a0.m5871e() && (i14 = this.mPendingScrollPosition) != -1 && this.mPendingScrollPositionOffset != Integer.MIN_VALUE && (viewFindViewByPosition = findViewByPosition(i14)) != null) {
            boolean z10 = this.mShouldReverseLayout;
            AbstractC1175t abstractC1175t = this.mOrientationHelper;
            if (z10) {
                iMo6373i = abstractC1175t.mo6373i() - this.mOrientationHelper.mo6368d(viewFindViewByPosition);
                iMo6371g = this.mPendingScrollPositionOffset;
            } else {
                iMo6371g = abstractC1175t.mo6371g(viewFindViewByPosition) - this.mOrientationHelper.mo6377m();
                iMo6373i = this.mPendingScrollPositionOffset;
            }
            int i16 = iMo6373i - iMo6371g;
            if (i16 > 0) {
                iMax += i16;
            } else {
                iMax2 -= i16;
            }
        }
        C1111a c1111a3 = this.mAnchorInfo;
        boolean z11 = c1111a3.f5065d;
        boolean z12 = this.mShouldReverseLayout;
        if (!z11 ? !z12 : z12) {
            i15 = 1;
        }
        onAnchorReady(c1141w, c1116a0, c1111a3, i15);
        detachAndScrapAttachedViews(c1141w);
        this.mLayoutState.f5083m = resolveIsInfinite();
        this.mLayoutState.f5080j = c1116a0.m5871e();
        this.mLayoutState.f5079i = 0;
        C1111a c1111a4 = this.mAnchorInfo;
        if (c1111a4.f5065d) {
            updateLayoutStateToFillStart(c1111a4);
            C1113c c1113c2 = this.mLayoutState;
            c1113c2.f5078h = iMax;
            fill(c1141w, c1113c2, c1116a0, false);
            C1113c c1113c3 = this.mLayoutState;
            i11 = c1113c3.f5072b;
            int i17 = c1113c3.f5074d;
            int i18 = c1113c3.f5073c;
            if (i18 > 0) {
                iMax2 += i18;
            }
            updateLayoutStateToFillEnd(this.mAnchorInfo);
            C1113c c1113c4 = this.mLayoutState;
            c1113c4.f5078h = iMax2;
            c1113c4.f5074d += c1113c4.f5075e;
            fill(c1141w, c1113c4, c1116a0, false);
            C1113c c1113c5 = this.mLayoutState;
            i10 = c1113c5.f5072b;
            int i19 = c1113c5.f5073c;
            if (i19 > 0) {
                updateLayoutStateToFillStart(i17, i11);
                C1113c c1113c6 = this.mLayoutState;
                c1113c6.f5078h = i19;
                fill(c1141w, c1113c6, c1116a0, false);
                i11 = this.mLayoutState.f5072b;
            }
        } else {
            updateLayoutStateToFillEnd(c1111a4);
            C1113c c1113c7 = this.mLayoutState;
            c1113c7.f5078h = iMax2;
            fill(c1141w, c1113c7, c1116a0, false);
            C1113c c1113c8 = this.mLayoutState;
            i10 = c1113c8.f5072b;
            int i20 = c1113c8.f5074d;
            int i21 = c1113c8.f5073c;
            if (i21 > 0) {
                iMax += i21;
            }
            updateLayoutStateToFillStart(this.mAnchorInfo);
            C1113c c1113c9 = this.mLayoutState;
            c1113c9.f5078h = iMax;
            c1113c9.f5074d += c1113c9.f5075e;
            fill(c1141w, c1113c9, c1116a0, false);
            C1113c c1113c10 = this.mLayoutState;
            i11 = c1113c10.f5072b;
            int i22 = c1113c10.f5073c;
            if (i22 > 0) {
                updateLayoutStateToFillEnd(i20, i10);
                C1113c c1113c11 = this.mLayoutState;
                c1113c11.f5078h = i22;
                fill(c1141w, c1113c11, c1116a0, false);
                i10 = this.mLayoutState.f5072b;
            }
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int iFixLayoutEndGap2 = fixLayoutEndGap(i10, c1141w, c1116a0, true);
                i12 = i11 + iFixLayoutEndGap2;
                i13 = i10 + iFixLayoutEndGap2;
                iFixLayoutEndGap = fixLayoutStartGap(i12, c1141w, c1116a0, false);
            } else {
                int iFixLayoutStartGap = fixLayoutStartGap(i11, c1141w, c1116a0, true);
                i12 = i11 + iFixLayoutStartGap;
                i13 = i10 + iFixLayoutStartGap;
                iFixLayoutEndGap = fixLayoutEndGap(i13, c1141w, c1116a0, false);
            }
            i11 = i12 + iFixLayoutEndGap;
            i10 = i13 + iFixLayoutEndGap;
        }
        layoutForPredictiveAnimations(c1141w, c1116a0, i11, i10);
        if (c1116a0.m5871e()) {
            this.mAnchorInfo.m5856e();
        } else {
            this.mOrientationHelper.m6383s();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutCompleted(RecyclerView.C1116a0 c1116a0) {
        super.onLayoutCompleted(c1116a0);
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.m5856e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.mPendingSavedState = savedState;
            if (this.mPendingScrollPosition != -1) {
                savedState.invalidateAnchor();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public Parcelable onSaveInstanceState() {
        if (this.mPendingSavedState != null) {
            return new SavedState(this.mPendingSavedState);
        }
        SavedState savedState = new SavedState();
        if (getChildCount() <= 0) {
            savedState.invalidateAnchor();
            return savedState;
        }
        ensureLayoutState();
        boolean z10 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
        savedState.mAnchorLayoutFromEnd = z10;
        if (z10) {
            View childClosestToEnd = getChildClosestToEnd();
            savedState.mAnchorOffset = this.mOrientationHelper.mo6373i() - this.mOrientationHelper.mo6368d(childClosestToEnd);
            savedState.mAnchorPosition = getPosition(childClosestToEnd);
            return savedState;
        }
        View childClosestToStart = getChildClosestToStart();
        savedState.mAnchorPosition = getPosition(childClosestToStart);
        savedState.mAnchorOffset = this.mOrientationHelper.mo6371g(childClosestToStart) - this.mOrientationHelper.mo6377m();
        return savedState;
    }

    @Override // androidx.recyclerview.widget.C1167l.h
    public void prepareForDrop(View view, View view2, int i10, int i11) {
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        resolveShouldLayoutReverse();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        byte b10 = position < position2 ? (byte) 1 : (byte) -1;
        if (this.mShouldReverseLayout) {
            AbstractC1175t abstractC1175t = this.mOrientationHelper;
            if (b10 == 1) {
                scrollToPositionWithOffset(position2, abstractC1175t.mo6373i() - (this.mOrientationHelper.mo6371g(view2) + this.mOrientationHelper.mo6369e(view)));
                return;
            } else {
                scrollToPositionWithOffset(position2, abstractC1175t.mo6373i() - this.mOrientationHelper.mo6368d(view2));
                return;
            }
        }
        AbstractC1175t abstractC1175t2 = this.mOrientationHelper;
        if (b10 == -1) {
            scrollToPositionWithOffset(position2, abstractC1175t2.mo6371g(view2));
        } else {
            scrollToPositionWithOffset(position2, abstractC1175t2.mo6368d(view2) - this.mOrientationHelper.mo6369e(view));
        }
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.mo6375k() == 0 && this.mOrientationHelper.mo6372h() == 0;
    }

    public int scrollBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f5071a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        updateLayoutState(i11, iAbs, true, c1116a0);
        C1113c c1113c = this.mLayoutState;
        int iFill = c1113c.f5077g + fill(c1141w, c1113c, c1116a0, false);
        if (iFill < 0) {
            return 0;
        }
        if (iAbs > iFill) {
            i10 = i11 * iFill;
        }
        this.mOrientationHelper.mo6382r(-i10);
        this.mLayoutState.f5081k = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollHorizontallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i10, c1141w, c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void scrollToPosition(int i10) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.invalidateAnchor();
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        this.mPendingScrollPosition = i10;
        this.mPendingScrollPositionOffset = i11;
        SavedState savedState = this.mPendingSavedState;
        if (savedState != null) {
            savedState.invalidateAnchor();
        }
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i10, c1141w, c1116a0);
    }

    public void setInitialPrefetchItemCount(int i10) {
        this.mInitialPrefetchItemCount = i10;
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            C3091e0.m13616a("invalid orientation:", i10);
            return;
        }
        assertNotInLayoutOrScroll(null);
        if (i10 != this.mOrientation || this.mOrientationHelper == null) {
            AbstractC1175t abstractC1175tM6366b = AbstractC1175t.m6366b(this, i10);
            this.mOrientationHelper = abstractC1175tM6366b;
            this.mAnchorInfo.f5062a = abstractC1175tM6366b;
            this.mOrientation = i10;
            requestLayout();
        }
    }

    public void setRecycleChildrenOnDetach(boolean z10) {
        this.mRecycleChildrenOnDetach = z10;
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll(null);
        if (z10 == this.mReverseLayout) {
            return;
        }
        this.mReverseLayout = z10;
        requestLayout();
    }

    public void setSmoothScrollbarEnabled(boolean z10) {
        this.mSmoothScrollbarEnabled = z10;
    }

    public void setStackFromEnd(boolean z10) {
        assertNotInLayoutOrScroll(null);
        if (this.mStackFromEnd == z10) {
            return;
        }
        this.mStackFromEnd = z10;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0, int i10) {
        C1171p c1171p = new C1171p(recyclerView.getContext());
        c1171p.setTargetPosition(i10);
        startSmoothScroll(c1171p);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        if (getChildCount() < 1) {
            return;
        }
        int position = getPosition(getChildAt(0));
        int iMo6371g = this.mOrientationHelper.mo6371g(getChildAt(0));
        if (this.mShouldReverseLayout) {
            for (int i10 = 1; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                int position2 = getPosition(childAt);
                int iMo6371g2 = this.mOrientationHelper.mo6371g(childAt);
                if (position2 < position) {
                    logChildren();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    sb2.append(iMo6371g2 < iMo6371g);
                    throw new RuntimeException(sb2.toString());
                }
                if (iMo6371g2 > iMo6371g) {
                    logChildren();
                    C3552j.m15396a("detected invalid location");
                    return;
                }
            }
            return;
        }
        for (int i11 = 1; i11 < getChildCount(); i11++) {
            View childAt2 = getChildAt(i11);
            int position3 = getPosition(childAt2);
            int iMo6371g3 = this.mOrientationHelper.mo6371g(childAt2);
            if (position3 < position) {
                logChildren();
                StringBuilder sb3 = new StringBuilder("detected invalid position. loc invalid? ");
                sb3.append(iMo6371g3 < iMo6371g);
                throw new RuntimeException(sb3.toString());
            }
            if (iMo6371g3 < iMo6371g) {
                logChildren();
                C3552j.m15396a("detected invalid location");
                return;
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1110a();
        boolean mAnchorLayoutFromEnd;
        int mAnchorOffset;
        int mAnchorPosition;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.LinearLayoutManager$SavedState$a */
        public class C1110a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        public SavedState(Parcel parcel) {
            this.mAnchorPosition = parcel.readInt();
            this.mAnchorOffset = parcel.readInt();
            this.mAnchorLayoutFromEnd = parcel.readInt() == 1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean hasValidAnchor() {
            return this.mAnchorPosition >= 0;
        }

        public void invalidateAnchor() {
            this.mAnchorPosition = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mAnchorOffset);
            parcel.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
        }

        public SavedState() {
        }

        public SavedState(SavedState savedState) {
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mAnchorOffset = savedState.mAnchorOffset;
            this.mAnchorLayoutFromEnd = savedState.mAnchorLayoutFromEnd;
        }
    }

    private void updateLayoutStateToFillEnd(C1111a c1111a) {
        updateLayoutStateToFillEnd(c1111a.f5063b, c1111a.f5064c);
    }

    private void updateLayoutStateToFillStart(C1111a c1111a) {
        updateLayoutStateToFillStart(c1111a.f5063b, c1111a.f5064c);
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.mOrientation = 1;
        this.mReverseLayout = false;
        this.mShouldReverseLayout = false;
        this.mStackFromEnd = false;
        this.mSmoothScrollbarEnabled = true;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mPendingSavedState = null;
        this.mAnchorInfo = new C1111a();
        this.mLayoutChunkResult = new C1112b();
        this.mInitialPrefetchItemCount = 2;
        this.mReusableIntPair = new int[2];
        setOrientation(i10);
        setReverseLayout(z10);
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }
}
