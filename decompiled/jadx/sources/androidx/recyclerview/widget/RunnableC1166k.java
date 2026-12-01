package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p490n6.C16412h0;
import p566q1.C17547q;

/* JADX INFO: renamed from: androidx.recyclerview.widget.k */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1166k implements Runnable {

    /* JADX INFO: renamed from: e */
    public static final ThreadLocal<RunnableC1166k> f5390e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f */
    public static Comparator<c> f5391f = new a();

    /* JADX INFO: renamed from: b */
    public long f5393b;

    /* JADX INFO: renamed from: c */
    public long f5394c;

    /* JADX INFO: renamed from: a */
    public ArrayList<RecyclerView> f5392a = new ArrayList<>();

    /* JADX INFO: renamed from: d */
    public ArrayList<c> f5395d = new ArrayList<>();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.k$a */
    public class a implements Comparator<c> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f5403d;
            if ((recyclerView == null) != (cVar2.f5403d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f5400a;
            if (z10 != cVar2.f5400a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f5401b - cVar.f5401b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f5402c - cVar2.f5402c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.k$b */
    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.AbstractC1134p.c {

        /* JADX INFO: renamed from: a */
        public int f5396a;

        /* JADX INFO: renamed from: b */
        public int f5397b;

        /* JADX INFO: renamed from: c */
        public int[] f5398c;

        /* JADX INFO: renamed from: d */
        public int f5399d;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p.c
        /* JADX INFO: renamed from: a */
        public void mo5945a(int i10, int i11) {
            if (i10 < 0) {
                C16412h0.m82600a("Layout positions must be non-negative");
                return;
            }
            if (i11 < 0) {
                C16412h0.m82600a("Pixel distance must be non-negative");
                return;
            }
            int i12 = this.f5399d;
            int i13 = i12 * 2;
            int[] iArr = this.f5398c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f5398c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f5398c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f5398c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f5399d++;
        }

        /* JADX INFO: renamed from: b */
        public void m6313b() {
            int[] iArr = this.f5398c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5399d = 0;
        }

        /* JADX INFO: renamed from: c */
        public void m6314c(RecyclerView recyclerView, boolean z10) {
            this.f5399d = 0;
            int[] iArr = this.f5398c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC1134p abstractC1134p = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || abstractC1134p == null || !abstractC1134p.isItemPrefetchEnabled()) {
                return;
            }
            if (z10) {
                if (!recyclerView.mAdapterHelper.m6128p()) {
                    abstractC1134p.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                abstractC1134p.collectAdjacentPrefetchPositions(this.f5396a, this.f5397b, recyclerView.mState, this);
            }
            int i10 = this.f5399d;
            if (i10 > abstractC1134p.mPrefetchMaxCountObserved) {
                abstractC1134p.mPrefetchMaxCountObserved = i10;
                abstractC1134p.mPrefetchMaxObservedInInitialPrefetch = z10;
                recyclerView.mRecycler.m5978L();
            }
        }

        /* JADX INFO: renamed from: d */
        public boolean m6315d(int i10) {
            if (this.f5398c != null) {
                int i11 = this.f5399d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f5398c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m6316e(int i10, int i11) {
            this.f5396a = i10;
            this.f5397b = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.k$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public boolean f5400a;

        /* JADX INFO: renamed from: b */
        public int f5401b;

        /* JADX INFO: renamed from: c */
        public int f5402c;

        /* JADX INFO: renamed from: d */
        public RecyclerView f5403d;

        /* JADX INFO: renamed from: e */
        public int f5404e;

        /* JADX INFO: renamed from: a */
        public void m6317a() {
            this.f5400a = false;
            this.f5401b = 0;
            this.f5402c = 0;
            this.f5403d = null;
            this.f5404e = 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m6302e(RecyclerView recyclerView, int i10) {
        int iM6225j = recyclerView.mChildHelper.m6225j();
        for (int i11 = 0; i11 < iM6225j; i11++) {
            RecyclerView.AbstractC1122d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.m6224i(i11));
            if (childViewHolderInt.mPosition == i10 && !childViewHolderInt.isInvalid()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m6303a(RecyclerView recyclerView) {
        this.f5392a.add(recyclerView);
    }

    /* JADX INFO: renamed from: b */
    public final void m6304b() {
        c cVar;
        int size = this.f5392a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = this.f5392a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.mPrefetchRegistry.m6314c(recyclerView, false);
                i10 += recyclerView.mPrefetchRegistry.f5399d;
            }
        }
        this.f5395d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = this.f5392a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.mPrefetchRegistry;
                int iAbs = Math.abs(bVar.f5396a) + Math.abs(bVar.f5397b);
                for (int i14 = 0; i14 < bVar.f5399d * 2; i14 += 2) {
                    if (i12 >= this.f5395d.size()) {
                        cVar = new c();
                        this.f5395d.add(cVar);
                    } else {
                        cVar = this.f5395d.get(i12);
                    }
                    int[] iArr = bVar.f5398c;
                    int i15 = iArr[i14 + 1];
                    cVar.f5400a = i15 <= iAbs;
                    cVar.f5401b = iAbs;
                    cVar.f5402c = i15;
                    cVar.f5403d = recyclerView2;
                    cVar.f5404e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f5395d, f5391f);
    }

    /* JADX INFO: renamed from: c */
    public final void m6305c(c cVar, long j10) {
        RecyclerView.AbstractC1122d0 abstractC1122d0M6310i = m6310i(cVar.f5403d, cVar.f5404e, cVar.f5400a ? Long.MAX_VALUE : j10);
        if (abstractC1122d0M6310i == null || abstractC1122d0M6310i.mNestedRecyclerView == null || !abstractC1122d0M6310i.isBound() || abstractC1122d0M6310i.isInvalid()) {
            return;
        }
        m6309h(abstractC1122d0M6310i.mNestedRecyclerView.get(), j10);
    }

    /* JADX INFO: renamed from: d */
    public final void m6306d(long j10) {
        for (int i10 = 0; i10 < this.f5395d.size(); i10++) {
            c cVar = this.f5395d.get(i10);
            if (cVar.f5403d == null) {
                return;
            }
            m6305c(cVar, j10);
            cVar.m6317a();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m6307f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f5393b == 0) {
            this.f5393b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.mPrefetchRegistry.m6316e(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    public void m6308g(long j10) {
        m6304b();
        m6306d(j10);
    }

    /* JADX INFO: renamed from: h */
    public final void m6309h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.mDataSetHasChangedAfterLayout && recyclerView.mChildHelper.m6225j() != 0) {
            recyclerView.removeAndRecycleViews();
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.m6314c(recyclerView, true);
        if (bVar.f5399d != 0) {
            try {
                C17547q.m85597a("RV Nested Prefetch");
                recyclerView.mState.m5872f(recyclerView.mAdapter);
                for (int i10 = 0; i10 < bVar.f5399d * 2; i10 += 2) {
                    m6310i(recyclerView, bVar.f5398c[i10], j10);
                }
                C17547q.m85598b();
            } catch (Throwable th2) {
                C17547q.m85598b();
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final RecyclerView.AbstractC1122d0 m6310i(RecyclerView recyclerView, int i10, long j10) {
        if (m6302e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.C1141w c1141w = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.AbstractC1122d0 abstractC1122d0M5976J = c1141w.m5976J(i10, false, j10);
            if (abstractC1122d0M5976J != null) {
                if (!abstractC1122d0M5976J.isBound() || abstractC1122d0M5976J.isInvalid()) {
                    c1141w.m5981a(abstractC1122d0M5976J, false);
                } else {
                    c1141w.m5969C(abstractC1122d0M5976J.itemView);
                }
            }
            return abstractC1122d0M5976J;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m6311j(RecyclerView recyclerView) {
        this.f5392a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C17547q.m85597a("RV Prefetch");
            if (!this.f5392a.isEmpty()) {
                int size = this.f5392a.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = this.f5392a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m6308g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f5394c);
                }
            }
        } finally {
            this.f5393b = 0L;
            C17547q.m85598b();
        }
    }
}
