package com.drake.brv.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p678v9.C19275e;

/* JADX INFO: loaded from: classes3.dex */
public class HoverGridLayoutManager extends GridLayoutManager {

    /* JADX INFO: renamed from: k */
    public C19275e f39985k;

    /* JADX INFO: renamed from: l */
    public float f39986l;

    /* JADX INFO: renamed from: m */
    public float f39987m;

    /* JADX INFO: renamed from: n */
    public List<Integer> f39988n;

    /* JADX INFO: renamed from: o */
    public RecyclerView.AbstractC1128j f39989o;

    /* JADX INFO: renamed from: p */
    public View f39990p;

    /* JADX INFO: renamed from: q */
    public int f39991q;

    /* JADX INFO: renamed from: r */
    public int f39992r;

    /* JADX INFO: renamed from: s */
    public int f39993s;

    /* JADX INFO: renamed from: t */
    public boolean f39994t;

    /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverGridLayoutManager$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC8253a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewTreeObserver f39995a;

        public ViewTreeObserverOnGlobalLayoutListenerC8253a(ViewTreeObserver viewTreeObserver) {
            this.f39995a = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f39995a.removeOnGlobalLayoutListener(this);
            if (HoverGridLayoutManager.this.f39992r != -1) {
                HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
                hoverGridLayoutManager.scrollToPositionWithOffset(hoverGridLayoutManager.f39992r, HoverGridLayoutManager.this.f39993s);
                HoverGridLayoutManager.this.m43819Y(-1, Integer.MIN_VALUE);
            }
        }
    }

    public HoverGridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i10, i11, z10);
        this.f39988n = new ArrayList(0);
        this.f39989o = new C8254b(this, null);
        this.f39991q = -1;
        this.f39992r = -1;
        this.f39993s = 0;
        this.f39994t = true;
    }

    /* JADX INFO: renamed from: J */
    public final void m43804J() {
        View view = this.f39990p;
        if (view != null) {
            attachView(view);
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m43805K(RecyclerView.C1141w c1141w, int i10) {
        c1141w.m5983c(this.f39990p, i10);
        this.f39991q = i10;
        m43815U(this.f39990p);
        if (this.f39992r != -1) {
            ViewTreeObserver viewTreeObserver = this.f39990p.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC8253a(viewTreeObserver));
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m43806L(RecyclerView.C1141w c1141w, int i10) {
        View viewM5996p = c1141w.m5996p(i10);
        this.f39985k.m93045G();
        addView(viewM5996p);
        m43815U(viewM5996p);
        ignoreView(viewM5996p);
        this.f39990p = viewM5996p;
        this.f39991q = i10;
    }

    /* JADX INFO: renamed from: M */
    public final void m43807M() {
        View view = this.f39990p;
        if (view != null) {
            detachView(view);
        }
    }

    /* JADX INFO: renamed from: N */
    public final int m43808N(int i10) {
        int size = this.f39988n.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f39988n.get(i12).intValue() > i10) {
                size = i12 - 1;
            } else {
                if (this.f39988n.get(i12).intValue() >= i10) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: O */
    public final int m43809O(int i10) {
        int size = this.f39988n.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f39988n.get(i12).intValue() <= i10) {
                if (i12 < this.f39988n.size() - 1) {
                    int i13 = i12 + 1;
                    if (this.f39988n.get(i13).intValue() <= i10) {
                        i11 = i13;
                    }
                }
                return i12;
            }
            size = i12 - 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: P */
    public final int m43810P(int i10) {
        int size = this.f39988n.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (this.f39988n.get(i13).intValue() >= i10) {
                    size = i13;
                }
            }
            if (this.f39988n.get(i12).intValue() >= i10) {
                return i12;
            }
            i11 = i12 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: Q */
    public final float m43811Q(View view, View view2) {
        int orientation = getOrientation();
        float width = this.f39986l;
        if (orientation != 1) {
            if (getReverseLayout()) {
                width += getWidth() - view.getWidth();
            }
            if (view2 != null) {
                return getReverseLayout() ? Math.max(view2.getRight(), width) : Math.min(view2.getLeft() - view.getWidth(), width);
            }
        }
        return width;
    }

    /* JADX INFO: renamed from: R */
    public final float m43812R(View view, View view2) {
        int orientation = getOrientation();
        float height = this.f39987m;
        if (orientation == 1) {
            if (getReverseLayout()) {
                height += getHeight() - view.getHeight();
            }
            if (view2 != null) {
                return getReverseLayout() ? Math.max(view2.getBottom(), height) : Math.min(view2.getTop() - view.getHeight(), height);
            }
        }
        return height;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m43813S(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                return ((float) view.getBottom()) - view.getTranslationY() > ((float) getHeight()) + this.f39987m;
            }
            return ((float) view.getTop()) + view.getTranslationY() < this.f39987m;
        }
        if (getReverseLayout()) {
            return ((float) view.getRight()) - view.getTranslationX() > ((float) getWidth()) + this.f39986l;
        }
        return ((float) view.getLeft()) + view.getTranslationX() < this.f39986l;
    }

    /* JADX INFO: renamed from: T */
    public final boolean m43814T(View view, RecyclerView.C1135q c1135q) {
        if (!c1135q.m5950e() && !c1135q.m5951f()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    return ((float) view.getTop()) + view.getTranslationY() <= ((float) getHeight()) + this.f39987m;
                }
                return ((float) view.getBottom()) - view.getTranslationY() >= this.f39987m;
            }
            if (getReverseLayout()) {
                return ((float) view.getLeft()) + view.getTranslationX() <= ((float) getWidth()) + this.f39986l;
            }
            if (view.getRight() - view.getTranslationX() >= this.f39986l) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: U */
    public final void m43815U(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m43816V(RecyclerView.C1141w c1141w) {
        View view = this.f39990p;
        this.f39990p = null;
        this.f39991q = -1;
        view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
        view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
        this.f39985k.m93045G();
        stopIgnoringView(view);
        removeView(view);
        if (c1141w != null) {
            c1141w.m5969C(view);
        }
    }

    /* JADX INFO: renamed from: W */
    public final void m43817W(int i10, int i11, boolean z10) {
        m43819Y(-1, Integer.MIN_VALUE);
        if (!z10) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int iM43809O = m43809O(i10);
        if (iM43809O == -1 || m43808N(i10) != -1) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int i12 = i10 - 1;
        if (m43808N(i12) != -1) {
            super.scrollToPositionWithOffset(i12, i11);
            return;
        }
        if (this.f39990p == null || iM43809O != m43808N(this.f39991q)) {
            m43819Y(i10, i11);
            super.scrollToPositionWithOffset(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            super.scrollToPositionWithOffset(i10, i11 + this.f39990p.getHeight());
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m43818X(RecyclerView.AbstractC1126h abstractC1126h) {
        C19275e c19275e = this.f39985k;
        if (c19275e != null) {
            c19275e.unregisterAdapterDataObserver(this.f39989o);
        }
        if (!(abstractC1126h instanceof C19275e)) {
            this.f39985k = null;
            this.f39988n.clear();
        } else {
            C19275e c19275e2 = (C19275e) abstractC1126h;
            this.f39985k = c19275e2;
            c19275e2.registerAdapterDataObserver(this.f39989o);
            this.f39989o.onChanged();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m43819Y(int i10, int i11) {
        this.f39992r = i10;
        this.f39993s = i11;
    }

    /* JADX INFO: renamed from: Z */
    public HoverGridLayoutManager m43820Z(boolean z10) {
        this.f39994t = z10;
        return this;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m43821a0(RecyclerView.C1141w c1141w, boolean z10) {
        View view;
        View childAt;
        int iM5946a;
        View childAt2;
        int size = this.f39988n.size();
        int childCount = getChildCount();
        if (size > 0 && childCount > 0) {
            int i10 = 0;
            while (true) {
                view = null;
                if (i10 >= childCount) {
                    childAt = null;
                    iM5946a = -1;
                    i10 = -1;
                    break;
                } else {
                    childAt = getChildAt(i10);
                    RecyclerView.C1135q c1135q = (RecyclerView.C1135q) childAt.getLayoutParams();
                    if (m43814T(childAt, c1135q)) {
                        iM5946a = c1135q.m5946a();
                        break;
                    }
                    i10++;
                }
            }
            if (childAt != null && iM5946a != -1) {
                int iM43809O = m43809O(iM5946a);
                int iIntValue = iM43809O != -1 ? this.f39988n.get(iM43809O).intValue() : -1;
                int i11 = iM43809O + 1;
                int iIntValue2 = size > i11 ? this.f39988n.get(i11).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != iM5946a || m43813S(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.f39990p;
                    if (view2 != null && getItemViewType(view2) != this.f39985k.getItemViewType(iIntValue)) {
                        m43816V(c1141w);
                    }
                    if (this.f39990p == null) {
                        m43806L(c1141w, iIntValue);
                    }
                    if (z10 || getPosition(this.f39990p) != iIntValue) {
                        m43805K(c1141w, iIntValue);
                    }
                    if (iIntValue2 != -1 && (childAt2 = getChildAt(i10 + (iIntValue2 - iM5946a))) != this.f39990p) {
                        view = childAt2;
                    }
                    View view3 = this.f39990p;
                    view3.setTranslationX(m43811Q(view3, view));
                    View view4 = this.f39990p;
                    view4.setTranslationY(m43812R(view4, view));
                    return;
                }
            }
        }
        if (this.f39990p != null) {
            m43816V(c1141w);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f39994t;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollVertically() {
        return super.canScrollVertically() && this.f39994t;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(c1116a0);
        m43804J();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(c1116a0);
        m43804J();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollRange(RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(c1116a0);
        m43804J();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1144z.b
    public PointF computeScrollVectorForPosition(int i10) {
        m43807M();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i10);
        m43804J();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(c1116a0);
        m43804J();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(c1116a0);
        m43804J();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollRange(RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(c1116a0);
        m43804J();
        return iComputeVerticalScrollRange;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAdapterChanged(RecyclerView.AbstractC1126h abstractC1126h, RecyclerView.AbstractC1126h abstractC1126h2) {
        super.onAdapterChanged(abstractC1126h, abstractC1126h2);
        m43818X(abstractC1126h2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        m43818X(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public View onFocusSearchFailed(View view, int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43807M();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i10, c1141w, c1116a0);
        m43804J();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43807M();
        super.onLayoutChildren(c1141w, c1116a0);
        m43804J();
        if (c1116a0.m5871e()) {
            return;
        }
        m43821a0(c1141w, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f39992r = savedState.pendingScrollPosition;
            this.f39993s = savedState.pendingScrollOffset;
            parcelable = savedState.superState;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.superState = super.onSaveInstanceState();
        savedState.pendingScrollPosition = this.f39992r;
        savedState.pendingScrollOffset = this.f39993s;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollHorizontallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i10, c1141w, c1116a0);
        m43804J();
        if (iScrollHorizontallyBy != 0) {
            m43821a0(c1141w, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void scrollToPosition(int i10) {
        scrollToPositionWithOffset(i10, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i10, int i11) {
        m43817W(i10, i11, true);
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43807M();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i10, c1141w, c1116a0);
        m43804J();
        if (iScrollVerticallyBy != 0) {
            m43821a0(c1141w, false);
        }
        return iScrollVerticallyBy;
    }

    /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverGridLayoutManager$b */
    public class C8254b extends RecyclerView.AbstractC1128j {
        public C8254b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m43824a(int i10) {
            Integer num = (Integer) HoverGridLayoutManager.this.f39988n.remove(i10);
            int iM43810P = HoverGridLayoutManager.this.m43810P(num.intValue());
            HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
            if (iM43810P != -1) {
                hoverGridLayoutManager.f39988n.add(iM43810P, num);
            } else {
                hoverGridLayoutManager.f39988n.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onChanged() {
            HoverGridLayoutManager hoverGridLayoutManager;
            HoverGridLayoutManager.this.f39988n.clear();
            int itemCount = HoverGridLayoutManager.this.f39985k.getItemCount();
            int i10 = 0;
            while (true) {
                hoverGridLayoutManager = HoverGridLayoutManager.this;
                if (i10 >= itemCount) {
                    break;
                }
                if (hoverGridLayoutManager.f39985k.m93050L(i10)) {
                    HoverGridLayoutManager.this.f39988n.add(Integer.valueOf(i10));
                }
                i10++;
            }
            if (hoverGridLayoutManager.f39990p == null || HoverGridLayoutManager.this.f39988n.contains(Integer.valueOf(HoverGridLayoutManager.this.f39991q))) {
                return;
            }
            HoverGridLayoutManager.this.m43816V(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeInserted(int i10, int i11) {
            int size = HoverGridLayoutManager.this.f39988n.size();
            if (size > 0) {
                for (int iM43810P = HoverGridLayoutManager.this.m43810P(i10); iM43810P != -1 && iM43810P < size; iM43810P++) {
                    HoverGridLayoutManager.this.f39988n.set(iM43810P, Integer.valueOf(((Integer) HoverGridLayoutManager.this.f39988n.get(iM43810P)).intValue() + i11));
                }
            }
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                if (HoverGridLayoutManager.this.f39985k.m93050L(i12)) {
                    int iM43810P2 = HoverGridLayoutManager.this.m43810P(i12);
                    HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
                    if (iM43810P2 != -1) {
                        hoverGridLayoutManager.f39988n.add(iM43810P2, Integer.valueOf(i12));
                    } else {
                        hoverGridLayoutManager.f39988n.add(Integer.valueOf(i12));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeMoved(int i10, int i11, int i12) {
            int size = HoverGridLayoutManager.this.f39988n.size();
            if (size > 0) {
                HoverGridLayoutManager hoverGridLayoutManager = HoverGridLayoutManager.this;
                if (i10 < i11) {
                    for (int iM43810P = hoverGridLayoutManager.m43810P(i10); iM43810P != -1 && iM43810P < size; iM43810P++) {
                        int iIntValue = ((Integer) HoverGridLayoutManager.this.f39988n.get(iM43810P)).intValue();
                        if (iIntValue >= i10 && iIntValue < i10 + i12) {
                            HoverGridLayoutManager.this.f39988n.set(iM43810P, Integer.valueOf(iIntValue - (i11 - i10)));
                            m43824a(iM43810P);
                        } else {
                            if (iIntValue < i10 + i12 || iIntValue > i11) {
                                return;
                            }
                            HoverGridLayoutManager.this.f39988n.set(iM43810P, Integer.valueOf(iIntValue - i12));
                            m43824a(iM43810P);
                        }
                    }
                    return;
                }
                for (int iM43810P2 = hoverGridLayoutManager.m43810P(i11); iM43810P2 != -1 && iM43810P2 < size; iM43810P2++) {
                    int iIntValue2 = ((Integer) HoverGridLayoutManager.this.f39988n.get(iM43810P2)).intValue();
                    if (iIntValue2 >= i10 && iIntValue2 < i10 + i12) {
                        HoverGridLayoutManager.this.f39988n.set(iM43810P2, Integer.valueOf(iIntValue2 + (i11 - i10)));
                        m43824a(iM43810P2);
                    } else {
                        if (iIntValue2 < i11 || iIntValue2 > i10) {
                            return;
                        }
                        HoverGridLayoutManager.this.f39988n.set(iM43810P2, Integer.valueOf(iIntValue2 + i12));
                        m43824a(iM43810P2);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeRemoved(int i10, int i11) {
            HoverGridLayoutManager hoverGridLayoutManager;
            int size = HoverGridLayoutManager.this.f39988n.size();
            if (size > 0) {
                int i12 = i10 + i11;
                int i13 = i12 - 1;
                while (true) {
                    hoverGridLayoutManager = HoverGridLayoutManager.this;
                    if (i13 < i10) {
                        break;
                    }
                    int iM43808N = hoverGridLayoutManager.m43808N(i13);
                    if (iM43808N != -1) {
                        HoverGridLayoutManager.this.f39988n.remove(iM43808N);
                        size--;
                    }
                    i13--;
                }
                if (hoverGridLayoutManager.f39990p != null && !HoverGridLayoutManager.this.f39988n.contains(Integer.valueOf(HoverGridLayoutManager.this.f39991q))) {
                    HoverGridLayoutManager.this.m43816V(null);
                }
                for (int iM43810P = HoverGridLayoutManager.this.m43810P(i12); iM43810P != -1 && iM43810P < size; iM43810P++) {
                    HoverGridLayoutManager.this.f39988n.set(iM43810P, Integer.valueOf(((Integer) HoverGridLayoutManager.this.f39988n.get(iM43810P)).intValue() - i11));
                }
            }
        }

        public /* synthetic */ C8254b(HoverGridLayoutManager hoverGridLayoutManager, ViewTreeObserverOnGlobalLayoutListenerC8253a viewTreeObserverOnGlobalLayoutListenerC8253a) {
            this();
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C8252a();
        private int pendingScrollOffset;
        private int pendingScrollPosition;
        private Parcelable superState;

        /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverGridLayoutManager$SavedState$a */
        public class C8252a implements Parcelable.Creator<SavedState> {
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
            this.superState = parcel.readParcelable(SavedState.class.getClassLoader());
            this.pendingScrollPosition = parcel.readInt();
            this.pendingScrollOffset = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.superState, i10);
            parcel.writeInt(this.pendingScrollPosition);
            parcel.writeInt(this.pendingScrollOffset);
        }

        public SavedState() {
        }
    }

    public HoverGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f39988n = new ArrayList(0);
        this.f39989o = new C8254b(this, null);
        this.f39991q = -1;
        this.f39992r = -1;
        this.f39993s = 0;
        this.f39994t = true;
    }
}
