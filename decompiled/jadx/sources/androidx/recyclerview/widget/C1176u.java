package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: androidx.recyclerview.widget.u */
/* JADX INFO: loaded from: classes.dex */
public class C1176u extends AbstractC1156c0 {

    /* JADX INFO: renamed from: d */
    public AbstractC1175t f5476d;

    /* JADX INFO: renamed from: e */
    public AbstractC1175t f5477e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.u$a */
    public class a extends C1171p {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C1171p
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C1171p
        public int calculateTimeForScrolling(int i10) {
            return Math.min(100, super.calculateTimeForScrolling(i10));
        }

        @Override // androidx.recyclerview.widget.C1171p, androidx.recyclerview.widget.RecyclerView.AbstractC1144z
        public void onTargetFound(View view, RecyclerView.C1116a0 c1116a0, RecyclerView.AbstractC1144z.a aVar) {
            C1176u c1176u = C1176u.this;
            int[] iArrMo6173c = c1176u.mo6173c(c1176u.f5229a.getLayoutManager(), view);
            int i10 = iArrMo6173c[0];
            int i11 = iArrMo6173c[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iCalculateTimeForDeceleration > 0) {
                aVar.m6012d(i10, i11, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1156c0
    /* JADX INFO: renamed from: c */
    public int[] mo6173c(RecyclerView.AbstractC1134p abstractC1134p, View view) {
        int[] iArr = new int[2];
        if (abstractC1134p.canScrollHorizontally()) {
            iArr[0] = m6384k(view, m6386m(abstractC1134p));
        } else {
            iArr[0] = 0;
        }
        if (abstractC1134p.canScrollVertically()) {
            iArr[1] = m6384k(view, m6388o(abstractC1134p));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC1156c0
    /* JADX INFO: renamed from: d */
    public RecyclerView.AbstractC1144z mo6174d(RecyclerView.AbstractC1134p abstractC1134p) {
        if (abstractC1134p instanceof RecyclerView.AbstractC1144z.b) {
            return new a(this.f5229a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1156c0
    /* JADX INFO: renamed from: f */
    public View mo6176f(RecyclerView.AbstractC1134p abstractC1134p) {
        if (abstractC1134p.canScrollVertically()) {
            return m6385l(abstractC1134p, m6388o(abstractC1134p));
        }
        if (abstractC1134p.canScrollHorizontally()) {
            return m6385l(abstractC1134p, m6386m(abstractC1134p));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC1156c0
    /* JADX INFO: renamed from: g */
    public int mo6177g(RecyclerView.AbstractC1134p abstractC1134p, int i10, int i11) {
        AbstractC1175t abstractC1175tM6387n;
        int itemCount = abstractC1134p.getItemCount();
        if (itemCount == 0 || (abstractC1175tM6387n = m6387n(abstractC1134p)) == null) {
            return -1;
        }
        int childCount = abstractC1134p.getChildCount();
        View view = null;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = abstractC1134p.getChildAt(i14);
            if (childAt != null) {
                int iM6384k = m6384k(childAt, abstractC1175tM6387n);
                if (iM6384k <= 0 && iM6384k > i13) {
                    view2 = childAt;
                    i13 = iM6384k;
                }
                if (iM6384k >= 0 && iM6384k < i12) {
                    view = childAt;
                    i12 = iM6384k;
                }
            }
        }
        boolean zM6389p = m6389p(abstractC1134p, i10, i11);
        if (zM6389p && view != null) {
            return abstractC1134p.getPosition(view);
        }
        if (!zM6389p && view2 != null) {
            return abstractC1134p.getPosition(view2);
        }
        if (zM6389p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = abstractC1134p.getPosition(view) + (m6390q(abstractC1134p) == zM6389p ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    /* JADX INFO: renamed from: k */
    public final int m6384k(View view, AbstractC1175t abstractC1175t) {
        return (abstractC1175t.mo6371g(view) + (abstractC1175t.mo6369e(view) / 2)) - (abstractC1175t.mo6377m() + (abstractC1175t.mo6378n() / 2));
    }

    /* JADX INFO: renamed from: l */
    public final View m6385l(RecyclerView.AbstractC1134p abstractC1134p, AbstractC1175t abstractC1175t) {
        int childCount = abstractC1134p.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int iMo6377m = abstractC1175t.mo6377m() + (abstractC1175t.mo6378n() / 2);
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = abstractC1134p.getChildAt(i11);
            int iAbs = Math.abs((abstractC1175t.mo6371g(childAt) + (abstractC1175t.mo6369e(childAt) / 2)) - iMo6377m);
            if (iAbs < i10) {
                view = childAt;
                i10 = iAbs;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: m */
    public final AbstractC1175t m6386m(RecyclerView.AbstractC1134p abstractC1134p) {
        AbstractC1175t abstractC1175t = this.f5477e;
        if (abstractC1175t == null || abstractC1175t.f5473a != abstractC1134p) {
            this.f5477e = AbstractC1175t.m6365a(abstractC1134p);
        }
        return this.f5477e;
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC1175t m6387n(RecyclerView.AbstractC1134p abstractC1134p) {
        if (abstractC1134p.canScrollVertically()) {
            return m6388o(abstractC1134p);
        }
        if (abstractC1134p.canScrollHorizontally()) {
            return m6386m(abstractC1134p);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC1175t m6388o(RecyclerView.AbstractC1134p abstractC1134p) {
        AbstractC1175t abstractC1175t = this.f5476d;
        if (abstractC1175t == null || abstractC1175t.f5473a != abstractC1134p) {
            this.f5476d = AbstractC1175t.m6367c(abstractC1134p);
        }
        return this.f5476d;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m6389p(RecyclerView.AbstractC1134p abstractC1134p, int i10, int i11) {
        if (abstractC1134p.canScrollHorizontally()) {
            return i10 > 0;
        }
        return i11 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public final boolean m6390q(RecyclerView.AbstractC1134p abstractC1134p) {
        PointF pointFComputeScrollVectorForPosition;
        int itemCount = abstractC1134p.getItemCount();
        if (!(abstractC1134p instanceof RecyclerView.AbstractC1144z.b) || (pointFComputeScrollVectorForPosition = ((RecyclerView.AbstractC1144z.b) abstractC1134p).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return pointFComputeScrollVectorForPosition.x < LlmConfig.TEMPERATURE_MIN || pointFComputeScrollVectorForPosition.y < LlmConfig.TEMPERATURE_MIN;
    }
}
