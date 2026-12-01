package com.drake.brv.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p678v9.C19275e;

/* JADX INFO: loaded from: classes3.dex */
public class HoverStaggeredGridLayoutManager extends StaggeredGridLayoutManager {

    /* JADX INFO: renamed from: A */
    public float f40012A;

    /* JADX INFO: renamed from: B */
    public float f40013B;

    /* JADX INFO: renamed from: C */
    public List<Integer> f40014C;

    /* JADX INFO: renamed from: D */
    public RecyclerView.AbstractC1128j f40015D;

    /* JADX INFO: renamed from: E */
    public View f40016E;

    /* JADX INFO: renamed from: F */
    public int f40017F;

    /* JADX INFO: renamed from: G */
    public int f40018G;

    /* JADX INFO: renamed from: H */
    public int f40019H;

    /* JADX INFO: renamed from: I */
    public boolean f40020I;

    /* JADX INFO: renamed from: z */
    public C19275e f40021z;

    /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverStaggeredGridLayoutManager$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC8259a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewTreeObserver f40022a;

        public ViewTreeObserverOnGlobalLayoutListenerC8259a(ViewTreeObserver viewTreeObserver) {
            this.f40022a = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f40022a.removeOnGlobalLayoutListener(this);
            if (HoverStaggeredGridLayoutManager.this.f40018G != -1) {
                HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
                hoverStaggeredGridLayoutManager.scrollToPositionWithOffset(hoverStaggeredGridLayoutManager.f40018G, HoverStaggeredGridLayoutManager.this.f40019H);
                HoverStaggeredGridLayoutManager.this.m43857B0(-1, Integer.MIN_VALUE);
            }
        }
    }

    public HoverStaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f40014C = new ArrayList(0);
        this.f40015D = new C8260b(this, null);
        this.f40017F = -1;
        this.f40018G = -1;
        this.f40019H = 0;
        this.f40020I = true;
    }

    /* JADX INFO: renamed from: A0 */
    private void m43856A0(RecyclerView.AbstractC1126h abstractC1126h) {
        C19275e c19275e = this.f40021z;
        if (c19275e != null) {
            c19275e.unregisterAdapterDataObserver(this.f40015D);
        }
        if (!(abstractC1126h instanceof C19275e)) {
            this.f40021z = null;
            this.f40014C.clear();
        } else {
            C19275e c19275e2 = (C19275e) abstractC1126h;
            this.f40021z = c19275e2;
            c19275e2.registerAdapterDataObserver(this.f40015D);
            this.f40015D.onChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public void m43857B0(int i10, int i11) {
        this.f40018G = i10;
        this.f40019H = i11;
    }

    /* JADX INFO: renamed from: C0 */
    private void m43858C0(RecyclerView.C1141w c1141w, boolean z10) {
        View view;
        View childAt;
        int iM5946a;
        View childAt2;
        int size = this.f40014C.size();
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
                    if (m43879w0(childAt, c1135q)) {
                        iM5946a = c1135q.m5946a();
                        break;
                    }
                    i10++;
                }
            }
            if (childAt != null && iM5946a != -1) {
                int iM43874r0 = m43874r0(iM5946a);
                int iIntValue = iM43874r0 != -1 ? this.f40014C.get(iM43874r0).intValue() : -1;
                int i11 = iM43874r0 + 1;
                int iIntValue2 = size > i11 ? this.f40014C.get(i11).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != iM5946a || m43878v0(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.f40016E;
                    if (view2 != null && getItemViewType(view2) != this.f40021z.getItemViewType(iIntValue)) {
                        m43881y0(c1141w);
                    }
                    if (this.f40016E == null) {
                        m43871o0(c1141w, iIntValue);
                    }
                    if (z10 || getPosition(this.f40016E) != iIntValue) {
                        m43870n0(c1141w, iIntValue);
                    }
                    if (iIntValue2 != -1 && (childAt2 = getChildAt(i10 + (iIntValue2 - iM5946a))) != this.f40016E) {
                        view = childAt2;
                    }
                    View view3 = this.f40016E;
                    view3.setTranslationX(m43876t0(view3, view));
                    View view4 = this.f40016E;
                    view4.setTranslationY(m43877u0(view4, view));
                    return;
                }
            }
        }
        if (this.f40016E != null) {
            m43881y0(c1141w);
        }
    }

    /* JADX INFO: renamed from: m0 */
    private void m43869m0() {
        View view = this.f40016E;
        if (view != null) {
            attachView(view);
        }
    }

    /* JADX INFO: renamed from: n0 */
    private void m43870n0(RecyclerView.C1141w c1141w, int i10) {
        c1141w.m5983c(this.f40016E, i10);
        this.f40017F = i10;
        m43880x0(this.f40016E);
        if (this.f40018G != -1) {
            ViewTreeObserver viewTreeObserver = this.f40016E.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC8259a(viewTreeObserver));
        }
    }

    /* JADX INFO: renamed from: o0 */
    private void m43871o0(RecyclerView.C1141w c1141w, int i10) {
        View viewM5996p = c1141w.m5996p(i10);
        this.f40021z.m93045G();
        addView(viewM5996p);
        m43880x0(viewM5996p);
        ignoreView(viewM5996p);
        this.f40016E = viewM5996p;
        this.f40017F = i10;
    }

    /* JADX INFO: renamed from: p0 */
    private void m43872p0() {
        View view = this.f40016E;
        if (view != null) {
            detachView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public int m43873q0(int i10) {
        int size = this.f40014C.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f40014C.get(i12).intValue() > i10) {
                size = i12 - 1;
            } else {
                if (this.f40014C.get(i12).intValue() >= i10) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: r0 */
    private int m43874r0(int i10) {
        int size = this.f40014C.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f40014C.get(i12).intValue() <= i10) {
                if (i12 < this.f40014C.size() - 1) {
                    int i13 = i12 + 1;
                    if (this.f40014C.get(i13).intValue() <= i10) {
                        i11 = i13;
                    }
                }
                return i12;
            }
            size = i12 - 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public int m43875s0(int i10) {
        int size = this.f40014C.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (this.f40014C.get(i13).intValue() >= i10) {
                    size = i13;
                }
            }
            if (this.f40014C.get(i12).intValue() >= i10) {
                return i12;
            }
            i11 = i12 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: t0 */
    private float m43876t0(View view, View view2) {
        int orientation = getOrientation();
        float width = this.f40012A;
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

    /* JADX INFO: renamed from: u0 */
    private float m43877u0(View view, View view2) {
        int orientation = getOrientation();
        float height = this.f40013B;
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

    /* JADX INFO: renamed from: v0 */
    private boolean m43878v0(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                return ((float) view.getBottom()) - view.getTranslationY() > ((float) getHeight()) + this.f40013B;
            }
            return ((float) view.getTop()) + view.getTranslationY() < this.f40013B;
        }
        if (getReverseLayout()) {
            return ((float) view.getRight()) - view.getTranslationX() > ((float) getWidth()) + this.f40012A;
        }
        return ((float) view.getLeft()) + view.getTranslationX() < this.f40012A;
    }

    /* JADX INFO: renamed from: w0 */
    private boolean m43879w0(View view, RecyclerView.C1135q c1135q) {
        if (!c1135q.m5950e() && !c1135q.m5951f()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    return ((float) view.getTop()) + view.getTranslationY() <= ((float) getHeight()) + this.f40013B;
                }
                return ((float) view.getBottom()) - view.getTranslationY() >= this.f40013B;
            }
            if (getReverseLayout()) {
                return ((float) view.getLeft()) + view.getTranslationX() <= ((float) getWidth()) + this.f40012A;
            }
            if (view.getRight() - view.getTranslationX() >= this.f40012A) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x0 */
    private void m43880x0(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public void m43881y0(RecyclerView.C1141w c1141w) {
        View view = this.f40016E;
        this.f40016E = null;
        this.f40017F = -1;
        view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
        view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
        this.f40021z.m93045G();
        stopIgnoringView(view);
        removeView(view);
        if (c1141w != null) {
            c1141w.m5969C(view);
        }
    }

    /* JADX INFO: renamed from: z0 */
    private void m43882z0(int i10, int i11, boolean z10) {
        m43857B0(-1, Integer.MIN_VALUE);
        if (!z10) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int iM43874r0 = m43874r0(i10);
        if (iM43874r0 == -1 || m43873q0(i10) != -1) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int i12 = i10 - 1;
        if (m43873q0(i12) != -1) {
            super.scrollToPositionWithOffset(i12, i11);
            return;
        }
        if (this.f40016E == null || iM43874r0 != m43873q0(this.f40017F)) {
            m43857B0(i10, i11);
            super.scrollToPositionWithOffset(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            super.scrollToPositionWithOffset(i10, i11 + this.f40016E.getHeight());
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f40020I;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollVertically() {
        return super.canScrollVertically() && this.f40020I;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(c1116a0);
        m43869m0();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(c1116a0);
        m43869m0();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollRange(RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(c1116a0);
        m43869m0();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1144z.b
    public PointF computeScrollVectorForPosition(int i10) {
        m43872p0();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i10);
        m43869m0();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(c1116a0);
        m43869m0();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(c1116a0);
        m43869m0();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollRange(RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(c1116a0);
        m43869m0();
        return iComputeVerticalScrollRange;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAdapterChanged(RecyclerView.AbstractC1126h abstractC1126h, RecyclerView.AbstractC1126h abstractC1126h2) {
        super.onAdapterChanged(abstractC1126h, abstractC1126h2);
        m43856A0(abstractC1126h2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        m43856A0(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public View onFocusSearchFailed(View view, int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i10, c1141w, c1116a0);
        m43869m0();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        super.onLayoutChildren(c1141w, c1116a0);
        m43869m0();
        if (c1116a0.m5871e()) {
            return;
        }
        m43858C0(c1141w, true);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f40018G = savedState.pendingScrollPosition;
            this.f40019H = savedState.pendingScrollOffset;
            parcelable = savedState.superState;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.superState = super.onSaveInstanceState();
        savedState.pendingScrollPosition = this.f40018G;
        savedState.pendingScrollOffset = this.f40019H;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollHorizontallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i10, c1141w, c1116a0);
        m43869m0();
        if (iScrollHorizontallyBy != 0) {
            m43858C0(c1141w, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void scrollToPosition(int i10) {
        scrollToPositionWithOffset(i10, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    public void scrollToPositionWithOffset(int i10, int i11) {
        m43882z0(i10, i11, true);
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43872p0();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i10, c1141w, c1116a0);
        m43869m0();
        if (iScrollVerticallyBy != 0) {
            m43858C0(c1141w, false);
        }
        return iScrollVerticallyBy;
    }

    /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverStaggeredGridLayoutManager$b */
    public class C8260b extends RecyclerView.AbstractC1128j {
        public C8260b() {
        }

        /* JADX INFO: renamed from: a */
        private void m43885a(int i10) {
            Integer num = (Integer) HoverStaggeredGridLayoutManager.this.f40014C.remove(i10);
            int iM43875s0 = HoverStaggeredGridLayoutManager.this.m43875s0(num.intValue());
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
            if (iM43875s0 != -1) {
                hoverStaggeredGridLayoutManager.f40014C.add(iM43875s0, num);
            } else {
                hoverStaggeredGridLayoutManager.f40014C.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onChanged() {
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager;
            HoverStaggeredGridLayoutManager.this.f40014C.clear();
            int itemCount = HoverStaggeredGridLayoutManager.this.f40021z.getItemCount();
            int i10 = 0;
            while (true) {
                hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
                if (i10 >= itemCount) {
                    break;
                }
                if (hoverStaggeredGridLayoutManager.f40021z.m93050L(i10)) {
                    HoverStaggeredGridLayoutManager.this.f40014C.add(Integer.valueOf(i10));
                }
                i10++;
            }
            if (hoverStaggeredGridLayoutManager.f40016E == null || HoverStaggeredGridLayoutManager.this.f40014C.contains(Integer.valueOf(HoverStaggeredGridLayoutManager.this.f40017F))) {
                return;
            }
            HoverStaggeredGridLayoutManager.this.m43881y0(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeInserted(int i10, int i11) {
            int size = HoverStaggeredGridLayoutManager.this.f40014C.size();
            if (size > 0) {
                for (int iM43875s0 = HoverStaggeredGridLayoutManager.this.m43875s0(i10); iM43875s0 != -1 && iM43875s0 < size; iM43875s0++) {
                    HoverStaggeredGridLayoutManager.this.f40014C.set(iM43875s0, Integer.valueOf(((Integer) HoverStaggeredGridLayoutManager.this.f40014C.get(iM43875s0)).intValue() + i11));
                }
            }
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                if (HoverStaggeredGridLayoutManager.this.f40021z.m93050L(i12)) {
                    int iM43875s1 = HoverStaggeredGridLayoutManager.this.m43875s0(i12);
                    HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
                    if (iM43875s1 != -1) {
                        hoverStaggeredGridLayoutManager.f40014C.add(iM43875s1, Integer.valueOf(i12));
                    } else {
                        hoverStaggeredGridLayoutManager.f40014C.add(Integer.valueOf(i12));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeMoved(int i10, int i11, int i12) {
            int size = HoverStaggeredGridLayoutManager.this.f40014C.size();
            if (size > 0) {
                HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
                if (i10 < i11) {
                    for (int iM43875s0 = hoverStaggeredGridLayoutManager.m43875s0(i10); iM43875s0 != -1 && iM43875s0 < size; iM43875s0++) {
                        int iIntValue = ((Integer) HoverStaggeredGridLayoutManager.this.f40014C.get(iM43875s0)).intValue();
                        if (iIntValue >= i10 && iIntValue < i10 + i12) {
                            HoverStaggeredGridLayoutManager.this.f40014C.set(iM43875s0, Integer.valueOf(iIntValue - (i11 - i10)));
                            m43885a(iM43875s0);
                        } else {
                            if (iIntValue < i10 + i12 || iIntValue > i11) {
                                return;
                            }
                            HoverStaggeredGridLayoutManager.this.f40014C.set(iM43875s0, Integer.valueOf(iIntValue - i12));
                            m43885a(iM43875s0);
                        }
                    }
                    return;
                }
                for (int iM43875s1 = hoverStaggeredGridLayoutManager.m43875s0(i11); iM43875s1 != -1 && iM43875s1 < size; iM43875s1++) {
                    int iIntValue2 = ((Integer) HoverStaggeredGridLayoutManager.this.f40014C.get(iM43875s1)).intValue();
                    if (iIntValue2 >= i10 && iIntValue2 < i10 + i12) {
                        HoverStaggeredGridLayoutManager.this.f40014C.set(iM43875s1, Integer.valueOf(iIntValue2 + (i11 - i10)));
                        m43885a(iM43875s1);
                    } else {
                        if (iIntValue2 < i11 || iIntValue2 > i10) {
                            return;
                        }
                        HoverStaggeredGridLayoutManager.this.f40014C.set(iM43875s1, Integer.valueOf(iIntValue2 + i12));
                        m43885a(iM43875s1);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeRemoved(int i10, int i11) {
            HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager;
            int size = HoverStaggeredGridLayoutManager.this.f40014C.size();
            if (size > 0) {
                int i12 = i10 + i11;
                int i13 = i12 - 1;
                while (true) {
                    hoverStaggeredGridLayoutManager = HoverStaggeredGridLayoutManager.this;
                    if (i13 < i10) {
                        break;
                    }
                    int iM43873q0 = hoverStaggeredGridLayoutManager.m43873q0(i13);
                    if (iM43873q0 != -1) {
                        HoverStaggeredGridLayoutManager.this.f40014C.remove(iM43873q0);
                        size--;
                    }
                    i13--;
                }
                if (hoverStaggeredGridLayoutManager.f40016E != null && !HoverStaggeredGridLayoutManager.this.f40014C.contains(Integer.valueOf(HoverStaggeredGridLayoutManager.this.f40017F))) {
                    HoverStaggeredGridLayoutManager.this.m43881y0(null);
                }
                for (int iM43875s0 = HoverStaggeredGridLayoutManager.this.m43875s0(i12); iM43875s0 != -1 && iM43875s0 < size; iM43875s0++) {
                    HoverStaggeredGridLayoutManager.this.f40014C.set(iM43875s0, Integer.valueOf(((Integer) HoverStaggeredGridLayoutManager.this.f40014C.get(iM43875s0)).intValue() - i11));
                }
            }
        }

        public /* synthetic */ C8260b(HoverStaggeredGridLayoutManager hoverStaggeredGridLayoutManager, ViewTreeObserverOnGlobalLayoutListenerC8259a viewTreeObserverOnGlobalLayoutListenerC8259a) {
            this();
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C8258a();
        private int pendingScrollOffset;
        private int pendingScrollPosition;
        private Parcelable superState;

        /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverStaggeredGridLayoutManager$SavedState$a */
        public class C8258a implements Parcelable.Creator<SavedState> {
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
}
