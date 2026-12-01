package com.drake.brv.layoutmanager;

import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.List;
import p678v9.C19275e;
import p778z9.C21120h;

/* JADX INFO: loaded from: classes3.dex */
public class HoverLinearLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: b */
    public C19275e f39998b;

    /* JADX INFO: renamed from: c */
    public float f39999c;

    /* JADX INFO: renamed from: d */
    public float f40000d;

    /* JADX INFO: renamed from: e */
    public List<Integer> f40001e;

    /* JADX INFO: renamed from: f */
    public RecyclerView.AbstractC1128j f40002f;

    /* JADX INFO: renamed from: g */
    public View f40003g;

    /* JADX INFO: renamed from: h */
    public int f40004h;

    /* JADX INFO: renamed from: i */
    public int f40005i;

    /* JADX INFO: renamed from: j */
    public int f40006j;

    /* JADX INFO: renamed from: k */
    public boolean f40007k;

    /* JADX INFO: renamed from: l */
    public int f40008l;

    /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverLinearLayoutManager$a */
    public class ViewTreeObserverOnGlobalLayoutListenerC8256a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewTreeObserver f40009a;

        public ViewTreeObserverOnGlobalLayoutListenerC8256a(ViewTreeObserver viewTreeObserver) {
            this.f40009a = viewTreeObserver;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f40009a.removeOnGlobalLayoutListener(this);
            if (HoverLinearLayoutManager.this.f40005i != -1) {
                HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
                hoverLinearLayoutManager.scrollToPositionWithOffset(hoverLinearLayoutManager.f40005i, HoverLinearLayoutManager.this.f40006j);
                HoverLinearLayoutManager.this.m43828D(-1, Integer.MIN_VALUE);
            }
        }
    }

    public HoverLinearLayoutManager(Context context, int i10, boolean z10) {
        super(context, i10, z10);
        this.f40001e = new ArrayList(0);
        this.f40002f = new C8257b(this, null);
        this.f40004h = -1;
        this.f40005i = -1;
        this.f40006j = 0;
        this.f40007k = true;
        this.f40008l = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public void m43825A(RecyclerView.C1141w c1141w) {
        View view = this.f40003g;
        this.f40003g = null;
        this.f40004h = -1;
        view.setTranslationX(LlmConfig.TEMPERATURE_MIN);
        view.setTranslationY(LlmConfig.TEMPERATURE_MIN);
        this.f39998b.m93045G();
        stopIgnoringView(view);
        removeView(view);
        if (c1141w != null) {
            c1141w.m5969C(view);
        }
    }

    /* JADX INFO: renamed from: B */
    private void m43826B(int i10, int i11, boolean z10) {
        m43828D(-1, Integer.MIN_VALUE);
        if (!z10) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int iM43845t = m43845t(i10);
        if (iM43845t == -1 || m43844s(i10) != -1) {
            super.scrollToPositionWithOffset(i10, i11);
            return;
        }
        int i12 = i10 - 1;
        if (m43844s(i12) != -1) {
            super.scrollToPositionWithOffset(i12, i11);
            return;
        }
        if (this.f40003g == null || iM43845t != m43844s(this.f40004h)) {
            m43828D(i10, i11);
            super.scrollToPositionWithOffset(i10, i11);
        } else {
            if (i11 == Integer.MIN_VALUE) {
                i11 = 0;
            }
            super.scrollToPositionWithOffset(i10, i11 + this.f40003g.getHeight());
        }
    }

    /* JADX INFO: renamed from: C */
    private void m43827C(RecyclerView.AbstractC1126h abstractC1126h) {
        C19275e c19275e = this.f39998b;
        if (c19275e != null) {
            c19275e.unregisterAdapterDataObserver(this.f40002f);
        }
        if (!(abstractC1126h instanceof C19275e)) {
            this.f39998b = null;
            this.f40001e.clear();
        } else {
            C19275e c19275e2 = (C19275e) abstractC1126h;
            this.f39998b = c19275e2;
            c19275e2.registerAdapterDataObserver(this.f40002f);
            this.f40002f.onChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m43828D(int i10, int i11) {
        this.f40005i = i10;
        this.f40006j = i11;
    }

    /* JADX INFO: renamed from: F */
    private void m43829F(RecyclerView.C1141w c1141w, boolean z10) {
        View view;
        View childAt;
        int iM5946a;
        View childAt2;
        int size = this.f40001e.size();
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
                    if (m43850y(childAt, c1135q)) {
                        iM5946a = c1135q.m5946a();
                        break;
                    }
                    i10++;
                }
            }
            if (childAt != null && iM5946a != -1) {
                int iM43845t = m43845t(iM5946a);
                int iIntValue = iM43845t != -1 ? this.f40001e.get(iM43845t).intValue() : -1;
                int i11 = iM43845t + 1;
                int iIntValue2 = size > i11 ? this.f40001e.get(i11).intValue() : -1;
                if (iIntValue != -1 && ((iIntValue != iM5946a || m43849x(childAt)) && iIntValue2 != iIntValue + 1)) {
                    View view2 = this.f40003g;
                    if (view2 != null && getItemViewType(view2) != this.f39998b.getItemViewType(iIntValue)) {
                        m43825A(c1141w);
                    }
                    if (this.f40003g == null) {
                        m43842q(c1141w, iIntValue);
                    }
                    if (z10 || getPosition(this.f40003g) != iIntValue) {
                        m43841p(c1141w, iIntValue);
                    }
                    if (iIntValue2 != -1 && (childAt2 = getChildAt(i10 + (iIntValue2 - iM5946a))) != this.f40003g) {
                        view = childAt2;
                    }
                    View view3 = this.f40003g;
                    view3.setTranslationX(m43847v(view3, view));
                    View view4 = this.f40003g;
                    view4.setTranslationY(m43848w(view4, view));
                    return;
                }
            }
        }
        if (this.f40003g != null) {
            m43825A(c1141w);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m43840o() {
        View view;
        int i10 = this.f40008l + 1;
        this.f40008l = i10;
        if (i10 != 1 || (view = this.f40003g) == null) {
            return;
        }
        attachView(view);
    }

    /* JADX INFO: renamed from: p */
    private void m43841p(RecyclerView.C1141w c1141w, int i10) {
        c1141w.m5983c(this.f40003g, i10);
        this.f40004h = i10;
        m43851z(this.f40003g);
        if (this.f40005i != -1) {
            ViewTreeObserver viewTreeObserver = this.f40003g.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC8256a(viewTreeObserver));
        }
    }

    /* JADX INFO: renamed from: q */
    private void m43842q(RecyclerView.C1141w c1141w, int i10) {
        View viewM5996p = c1141w.m5996p(i10);
        this.f39998b.m93045G();
        addView(viewM5996p);
        m43851z(viewM5996p);
        ignoreView(viewM5996p);
        this.f40003g = viewM5996p;
        this.f40004h = i10;
        this.f40008l = 1;
    }

    /* JADX INFO: renamed from: r */
    private void m43843r() {
        View view;
        int i10 = this.f40008l - 1;
        this.f40008l = i10;
        if (i10 != 0 || (view = this.f40003g) == null) {
            return;
        }
        detachView(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public int m43844s(int i10) {
        int size = this.f40001e.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f40001e.get(i12).intValue() > i10) {
                size = i12 - 1;
            } else {
                if (this.f40001e.get(i12).intValue() >= i10) {
                    return i12;
                }
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    private int m43845t(int i10) {
        int size = this.f40001e.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (this.f40001e.get(i12).intValue() <= i10) {
                if (i12 < this.f40001e.size() - 1) {
                    int i13 = i12 + 1;
                    if (this.f40001e.get(i13).intValue() <= i10) {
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
    /* JADX INFO: renamed from: u */
    public int m43846u(int i10) {
        int size = this.f40001e.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) / 2;
            if (i12 > 0) {
                int i13 = i12 - 1;
                if (this.f40001e.get(i13).intValue() >= i10) {
                    size = i13;
                }
            }
            if (this.f40001e.get(i12).intValue() >= i10) {
                return i12;
            }
            i11 = i12 + 1;
        }
        return -1;
    }

    /* JADX INFO: renamed from: v */
    private float m43847v(View view, View view2) {
        int orientation = getOrientation();
        float width = this.f39999c;
        if (orientation != 1) {
            if (getReverseLayout()) {
                width += getWidth() - view.getWidth();
            }
            if (view2 != null) {
                if (getReverseLayout()) {
                    return Math.max(view2.getRight() + (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).rightMargin : 0), width);
                }
                return Math.min((view2.getLeft() - (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).leftMargin : 0)) - view.getWidth(), width);
            }
        }
        return width;
    }

    /* JADX INFO: renamed from: w */
    private float m43848w(View view, View view2) {
        int orientation = getOrientation();
        float height = this.f40000d;
        if (orientation == 1) {
            if (getReverseLayout()) {
                height += getHeight() - view.getHeight();
            }
            if (view2 != null) {
                if (getReverseLayout()) {
                    return Math.max(view2.getBottom() + (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).bottomMargin : 0), height);
                }
                return Math.min((view2.getTop() - (view2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).topMargin : 0)) - view.getHeight(), height);
            }
        }
        return height;
    }

    /* JADX INFO: renamed from: x */
    private boolean m43849x(View view) {
        if (getOrientation() == 1) {
            if (getReverseLayout()) {
                return ((float) view.getBottom()) - view.getTranslationY() > ((float) getHeight()) + this.f40000d;
            }
            return ((float) view.getTop()) + view.getTranslationY() < this.f40000d;
        }
        if (getReverseLayout()) {
            return ((float) view.getRight()) - view.getTranslationX() > ((float) getWidth()) + this.f39999c;
        }
        return ((float) view.getLeft()) + view.getTranslationX() < this.f39999c;
    }

    /* JADX INFO: renamed from: y */
    private boolean m43850y(View view, RecyclerView.C1135q c1135q) {
        if (!c1135q.m5950e() && !c1135q.m5951f()) {
            if (getOrientation() == 1) {
                if (getReverseLayout()) {
                    return ((float) view.getTop()) + view.getTranslationY() <= ((float) getHeight()) + this.f40000d;
                }
                return ((float) view.getBottom()) - view.getTranslationY() >= this.f40000d;
            }
            if (getReverseLayout()) {
                return ((float) view.getLeft()) + view.getTranslationX() <= ((float) getWidth()) + this.f39999c;
            }
            if (view.getRight() - view.getTranslationX() >= this.f39999c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    private void m43851z(View view) {
        measureChildWithMargins(view, 0, 0);
        if (getOrientation() == 1) {
            view.layout(getPaddingLeft(), 0, getWidth() - getPaddingRight(), view.getMeasuredHeight());
        } else {
            view.layout(0, getPaddingTop(), view.getMeasuredWidth(), getHeight() - getPaddingBottom());
        }
    }

    /* JADX INFO: renamed from: E */
    public HoverLinearLayoutManager m43852E(boolean z10) {
        this.f40007k = z10;
        return this;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollHorizontally() {
        return super.canScrollHorizontally() && this.f40007k;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollVertically() {
        return super.canScrollVertically() && this.f40007k;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iComputeHorizontalScrollExtent = super.computeHorizontalScrollExtent(c1116a0);
        m43840o();
        return iComputeHorizontalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iComputeHorizontalScrollOffset = super.computeHorizontalScrollOffset(c1116a0);
        m43840o();
        return iComputeHorizontalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollRange(RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iComputeHorizontalScrollRange = super.computeHorizontalScrollRange(c1116a0);
        m43840o();
        return iComputeHorizontalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1144z.b
    public PointF computeScrollVectorForPosition(int i10) {
        m43843r();
        PointF pointFComputeScrollVectorForPosition = super.computeScrollVectorForPosition(i10);
        m43840o();
        return pointFComputeScrollVectorForPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollExtent(RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iComputeVerticalScrollExtent = super.computeVerticalScrollExtent(c1116a0);
        m43840o();
        return iComputeVerticalScrollExtent;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iComputeVerticalScrollOffset = super.computeVerticalScrollOffset(c1116a0);
        m43840o();
        return iComputeVerticalScrollOffset;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollRange(RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iComputeVerticalScrollRange = super.computeVerticalScrollRange(c1116a0);
        m43840o();
        return iComputeVerticalScrollRange;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstCompletelyVisibleItemPosition() {
        m43843r();
        int iFindFirstCompletelyVisibleItemPosition = super.findFirstCompletelyVisibleItemPosition();
        m43840o();
        return iFindFirstCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findFirstVisibleItemPosition() {
        m43843r();
        int iFindFirstVisibleItemPosition = super.findFirstVisibleItemPosition();
        m43840o();
        return iFindFirstVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastCompletelyVisibleItemPosition() {
        m43843r();
        int iFindLastCompletelyVisibleItemPosition = super.findLastCompletelyVisibleItemPosition();
        m43840o();
        return iFindLastCompletelyVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public int findLastVisibleItemPosition() {
        m43843r();
        int iFindLastVisibleItemPosition = super.findLastVisibleItemPosition();
        m43840o();
        return iFindLastVisibleItemPosition;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAdapterChanged(RecyclerView.AbstractC1126h abstractC1126h, RecyclerView.AbstractC1126h abstractC1126h2) {
        super.onAdapterChanged(abstractC1126h, abstractC1126h2);
        m43827C(abstractC1126h2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        m43827C(recyclerView.getAdapter());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public View onFocusSearchFailed(View view, int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43843r();
        View viewOnFocusSearchFailed = super.onFocusSearchFailed(view, i10, c1141w, c1116a0);
        m43840o();
        return viewOnFocusSearchFailed;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43843r();
        super.onLayoutChildren(c1141w, c1116a0);
        m43840o();
        if (c1116a0.m5871e()) {
            return;
        }
        m43829F(c1141w, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f40005i = savedState.pendingScrollPosition;
            this.f40006j = savedState.pendingScrollOffset;
            parcelable = savedState.superState;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.superState = super.onSaveInstanceState();
        savedState.pendingScrollPosition = this.f40005i;
        savedState.pendingScrollOffset = this.f40006j;
        return savedState;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollHorizontallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iScrollHorizontallyBy = super.scrollHorizontallyBy(i10, c1141w, c1116a0);
        m43840o();
        if (iScrollHorizontallyBy != 0) {
            m43829F(c1141w, false);
        }
        return iScrollHorizontallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void scrollToPosition(int i10) {
        scrollToPositionWithOffset(i10, Integer.MIN_VALUE);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void scrollToPositionWithOffset(int i10, int i11) {
        m43826B(i10, i11, true);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m43843r();
        int iScrollVerticallyBy = super.scrollVerticallyBy(i10, c1141w, c1116a0);
        m43840o();
        if (iScrollVerticallyBy != 0) {
            m43829F(c1141w, false);
        }
        return iScrollVerticallyBy;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0, int i10) {
        C21120h c21120h = new C21120h(recyclerView.getContext());
        c21120h.setTargetPosition(i10);
        startSmoothScroll(c21120h);
    }

    /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverLinearLayoutManager$b */
    public class C8257b extends RecyclerView.AbstractC1128j {
        public C8257b() {
        }

        /* JADX INFO: renamed from: a */
        private void m43855a(int i10) {
            Integer num = (Integer) HoverLinearLayoutManager.this.f40001e.remove(i10);
            int iM43846u = HoverLinearLayoutManager.this.m43846u(num.intValue());
            HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
            if (iM43846u != -1) {
                hoverLinearLayoutManager.f40001e.add(iM43846u, num);
            } else {
                hoverLinearLayoutManager.f40001e.add(num);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onChanged() {
            HoverLinearLayoutManager hoverLinearLayoutManager;
            HoverLinearLayoutManager.this.f40001e.clear();
            int itemCount = HoverLinearLayoutManager.this.f39998b.getItemCount();
            int i10 = 0;
            while (true) {
                hoverLinearLayoutManager = HoverLinearLayoutManager.this;
                if (i10 >= itemCount) {
                    break;
                }
                if (hoverLinearLayoutManager.f39998b.m93050L(i10)) {
                    HoverLinearLayoutManager.this.f40001e.add(Integer.valueOf(i10));
                }
                i10++;
            }
            if (hoverLinearLayoutManager.f40003g == null || HoverLinearLayoutManager.this.f40001e.contains(Integer.valueOf(HoverLinearLayoutManager.this.f40004h))) {
                return;
            }
            HoverLinearLayoutManager.this.m43825A(null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeInserted(int i10, int i11) {
            int size = HoverLinearLayoutManager.this.f40001e.size();
            if (size > 0) {
                for (int iM43846u = HoverLinearLayoutManager.this.m43846u(i10); iM43846u != -1 && iM43846u < size; iM43846u++) {
                    HoverLinearLayoutManager.this.f40001e.set(iM43846u, Integer.valueOf(((Integer) HoverLinearLayoutManager.this.f40001e.get(iM43846u)).intValue() + i11));
                }
            }
            for (int i12 = i10; i12 < i10 + i11; i12++) {
                if (HoverLinearLayoutManager.this.f39998b.m93050L(i12)) {
                    int iM43846u2 = HoverLinearLayoutManager.this.m43846u(i12);
                    HoverLinearLayoutManager hoverLinearLayoutManager = HoverLinearLayoutManager.this;
                    if (iM43846u2 != -1) {
                        hoverLinearLayoutManager.f40001e.add(iM43846u2, Integer.valueOf(i12));
                    } else {
                        hoverLinearLayoutManager.f40001e.add(Integer.valueOf(i12));
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeMoved(int i10, int i11, int i12) {
            int i13;
            int size = HoverLinearLayoutManager.this.f40001e.size();
            if (size > 0) {
                for (int iM43846u = HoverLinearLayoutManager.this.m43846u(Math.min(i10, i11)); iM43846u != -1 && iM43846u < size; iM43846u++) {
                    int iIntValue = ((Integer) HoverLinearLayoutManager.this.f40001e.get(iM43846u)).intValue();
                    if (iIntValue >= i10 && iIntValue < i10 + i12) {
                        i13 = (i11 - i10) + iIntValue;
                    } else if (i10 < i11 && iIntValue >= i10 + i12 && iIntValue <= i11) {
                        i13 = iIntValue - i12;
                    } else if (i10 <= i11 || iIntValue < i11 || iIntValue > i10) {
                        return;
                    } else {
                        i13 = iIntValue + i12;
                    }
                    if (i13 == iIntValue) {
                        return;
                    }
                    HoverLinearLayoutManager.this.f40001e.set(iM43846u, Integer.valueOf(i13));
                    m43855a(iM43846u);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1128j
        public void onItemRangeRemoved(int i10, int i11) {
            HoverLinearLayoutManager hoverLinearLayoutManager;
            int size = HoverLinearLayoutManager.this.f40001e.size();
            if (size > 0) {
                int i12 = i10 + i11;
                int i13 = i12 - 1;
                while (true) {
                    hoverLinearLayoutManager = HoverLinearLayoutManager.this;
                    if (i13 < i10) {
                        break;
                    }
                    int iM43844s = hoverLinearLayoutManager.m43844s(i13);
                    if (iM43844s != -1) {
                        HoverLinearLayoutManager.this.f40001e.remove(iM43844s);
                        size--;
                    }
                    i13--;
                }
                if (hoverLinearLayoutManager.f40003g != null && !HoverLinearLayoutManager.this.f40001e.contains(Integer.valueOf(HoverLinearLayoutManager.this.f40004h))) {
                    HoverLinearLayoutManager.this.m43825A(null);
                }
                for (int iM43846u = HoverLinearLayoutManager.this.m43846u(i12); iM43846u != -1 && iM43846u < size; iM43846u++) {
                    HoverLinearLayoutManager.this.f40001e.set(iM43846u, Integer.valueOf(((Integer) HoverLinearLayoutManager.this.f40001e.get(iM43846u)).intValue() - i11));
                }
            }
        }

        public /* synthetic */ C8257b(HoverLinearLayoutManager hoverLinearLayoutManager, ViewTreeObserverOnGlobalLayoutListenerC8256a viewTreeObserverOnGlobalLayoutListenerC8256a) {
            this();
        }
    }

    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C8255a();
        private int pendingScrollOffset;
        private int pendingScrollPosition;
        private Parcelable superState;

        /* JADX INFO: renamed from: com.drake.brv.layoutmanager.HoverLinearLayoutManager$SavedState$a */
        public class C8255a implements Parcelable.Creator<SavedState> {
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

    public HoverLinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f40001e = new ArrayList(0);
        this.f40002f = new C8257b(this, null);
        this.f40004h = -1;
        this.f40005i = -1;
        this.f40006j = 0;
        this.f40007k = true;
        this.f40008l = 0;
    }
}
