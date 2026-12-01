package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.artillery.ctc.uitls.MemoryConstants;
import com.baidu.p055ar.C3091e0;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;
import p614rp.C18237m;
import p646u1.C18939t;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: b */
    public boolean f5051b;

    /* JADX INFO: renamed from: c */
    public int f5052c;

    /* JADX INFO: renamed from: d */
    public int[] f5053d;

    /* JADX INFO: renamed from: e */
    public View[] f5054e;

    /* JADX INFO: renamed from: f */
    public final SparseIntArray f5055f;

    /* JADX INFO: renamed from: g */
    public final SparseIntArray f5056g;

    /* JADX INFO: renamed from: h */
    public AbstractC1109c f5057h;

    /* JADX INFO: renamed from: i */
    public final Rect f5058i;

    /* JADX INFO: renamed from: j */
    public boolean f5059j;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    public static final class C1107a extends AbstractC1109c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC1109c
        public int getSpanIndex(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC1109c
        public int getSpanSize(int i10) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    public static abstract class AbstractC1109c {
        final SparseIntArray mSpanIndexCache = new SparseIntArray();
        final SparseIntArray mSpanGroupIndexCache = new SparseIntArray();
        private boolean mCacheSpanIndices = false;
        private boolean mCacheSpanGroupIndices = false;

        public static int findFirstKeyLessThan(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        public int getCachedSpanGroupIndex(int i10, int i11) {
            if (!this.mCacheSpanGroupIndices) {
                return getSpanGroupIndex(i10, i11);
            }
            int i12 = this.mSpanGroupIndexCache.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int spanGroupIndex = getSpanGroupIndex(i10, i11);
            this.mSpanGroupIndexCache.put(i10, spanGroupIndex);
            return spanGroupIndex;
        }

        public int getCachedSpanIndex(int i10, int i11) {
            if (!this.mCacheSpanIndices) {
                return getSpanIndex(i10, i11);
            }
            int i12 = this.mSpanIndexCache.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int spanIndex = getSpanIndex(i10, i11);
            this.mSpanIndexCache.put(i10, spanIndex);
            return spanIndex;
        }

        public int getSpanGroupIndex(int i10, int i11) {
            int i12;
            int i13;
            int cachedSpanIndex;
            int iFindFirstKeyLessThan;
            if (!this.mCacheSpanGroupIndices || (iFindFirstKeyLessThan = findFirstKeyLessThan(this.mSpanGroupIndexCache, i10)) == -1) {
                i12 = 0;
                i13 = 0;
                cachedSpanIndex = 0;
            } else {
                i12 = this.mSpanGroupIndexCache.get(iFindFirstKeyLessThan);
                i13 = iFindFirstKeyLessThan + 1;
                cachedSpanIndex = getCachedSpanIndex(iFindFirstKeyLessThan, i11) + getSpanSize(iFindFirstKeyLessThan);
                if (cachedSpanIndex == i11) {
                    i12++;
                    cachedSpanIndex = 0;
                }
            }
            int spanSize = getSpanSize(i10);
            while (i13 < i10) {
                int spanSize2 = getSpanSize(i13);
                cachedSpanIndex += spanSize2;
                if (cachedSpanIndex == i11) {
                    i12++;
                    cachedSpanIndex = 0;
                } else if (cachedSpanIndex > i11) {
                    i12++;
                    cachedSpanIndex = spanSize2;
                }
                i13++;
            }
            return cachedSpanIndex + spanSize > i11 ? i12 + 1 : i12;
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0024  */
        /* JADX WARN: Code duplicated, block: B:14:0x002b  */
        /* JADX WARN: Code duplicated, block: B:15:0x002d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x002f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public int getSpanIndex(int r6, int r7) {
            /*
                r5 = this;
                int r0 = r5.getSpanSize(r6)
                r1 = 0
                if (r0 != r7) goto L8
                return r1
            L8:
                boolean r2 = r5.mCacheSpanIndices
                if (r2 == 0) goto L20
                android.util.SparseIntArray r2 = r5.mSpanIndexCache
                int r2 = findFirstKeyLessThan(r2, r6)
                if (r2 < 0) goto L20
                android.util.SparseIntArray r3 = r5.mSpanIndexCache
                int r3 = r3.get(r2)
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                goto L30
            L20:
                r2 = r1
                r3 = r2
            L22:
                if (r2 >= r6) goto L33
                int r4 = r5.getSpanSize(r2)
                int r3 = r3 + r4
                if (r3 != r7) goto L2d
                r3 = r1
                goto L30
            L2d:
                if (r3 <= r7) goto L30
                r3 = r4
            L30:
                int r2 = r2 + 1
                goto L22
            L33:
                int r0 = r0 + r3
                if (r0 > r7) goto L37
                return r3
            L37:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.AbstractC1109c.getSpanIndex(int, int):int");
        }

        public abstract int getSpanSize(int i10);

        public void invalidateSpanGroupIndexCache() {
            this.mSpanGroupIndexCache.clear();
        }

        public void invalidateSpanIndexCache() {
            this.mSpanIndexCache.clear();
        }

        public boolean isSpanGroupIndexCacheEnabled() {
            return this.mCacheSpanGroupIndices;
        }

        public boolean isSpanIndexCacheEnabled() {
            return this.mCacheSpanIndices;
        }

        public void setSpanGroupIndexCacheEnabled(boolean z10) {
            if (!z10) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanGroupIndices = z10;
        }

        public void setSpanIndexCacheEnabled(boolean z10) {
            if (!z10) {
                this.mSpanGroupIndexCache.clear();
            }
            this.mCacheSpanIndices = z10;
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f5051b = false;
        this.f5052c = -1;
        this.f5055f = new SparseIntArray();
        this.f5056g = new SparseIntArray();
        this.f5057h = new C1107a();
        this.f5058i = new Rect();
        m5845w(RecyclerView.AbstractC1134p.getProperties(context, attributeSet, i10, i11).f5132b);
    }

    /* JADX INFO: renamed from: h */
    public static int[] m5827h(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean checkLayoutParams(RecyclerView.C1135q c1135q) {
        return c1135q instanceof C1108b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void collectPrefetchPositionsForLayoutState(RecyclerView.C1116a0 c1116a0, LinearLayoutManager.C1113c c1113c, RecyclerView.AbstractC1134p.c cVar) {
        int spanSize = this.f5052c;
        for (int i10 = 0; i10 < this.f5052c && c1113c.m5860c(c1116a0) && spanSize > 0; i10++) {
            int i11 = c1113c.f5074d;
            cVar.mo5945a(i11, Math.max(0, c1113c.f5077g));
            spanSize -= this.f5057h.getSpanSize(i11);
            c1113c.f5074d += c1113c.f5075e;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        return this.f5059j ? m5832j(c1116a0) : super.computeHorizontalScrollOffset(c1116a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeHorizontalScrollRange(RecyclerView.C1116a0 c1116a0) {
        return this.f5059j ? m5833k(c1116a0) : super.computeHorizontalScrollRange(c1116a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollOffset(RecyclerView.C1116a0 c1116a0) {
        return this.f5059j ? m5832j(c1116a0) : super.computeVerticalScrollOffset(c1116a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int computeVerticalScrollRange(RecyclerView.C1116a0 c1116a0) {
        return this.f5059j ? m5833k(c1116a0) : super.computeVerticalScrollRange(c1116a0);
    }

    /* JADX INFO: renamed from: e */
    public final void m5828e(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.f5054e[i11];
            C1108b c1108b = (C1108b) view.getLayoutParams();
            int iM5840r = m5840r(c1141w, c1116a0, getPosition(view));
            c1108b.f5061f = iM5840r;
            c1108b.f5060e = i14;
            i14 += iM5840r;
            i11 += i13;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5829f() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            C1108b c1108b = (C1108b) getChildAt(i10).getLayoutParams();
            int iM5947b = c1108b.m5947b();
            this.f5055f.put(iM5947b, c1108b.m5849h());
            this.f5056g.put(iM5947b, c1108b.m5848g());
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View findReferenceChild(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, boolean z10, boolean z11) {
        int i10;
        int childCount;
        int childCount2 = getChildCount();
        int i11 = 1;
        if (z11) {
            childCount = getChildCount() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = childCount2;
            childCount = 0;
        }
        int iM5868b = c1116a0.m5868b();
        ensureLayoutState();
        int iMo6377m = this.mOrientationHelper.mo6377m();
        int iMo6373i = this.mOrientationHelper.mo6373i();
        View view = null;
        View view2 = null;
        while (childCount != i10) {
            View childAt = getChildAt(childCount);
            int position = getPosition(childAt);
            if (position >= 0 && position < iM5868b && m5839q(c1141w, c1116a0, position) == 0) {
                if (((RecyclerView.C1135q) childAt.getLayoutParams()).m5950e()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else {
                    if (this.mOrientationHelper.mo6371g(childAt) < iMo6373i && this.mOrientationHelper.mo6368d(childAt) >= iMo6377m) {
                        return childAt;
                    }
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            childCount += i11;
        }
        return view != null ? view : view2;
    }

    /* JADX INFO: renamed from: g */
    public final void m5830g(int i10) {
        this.f5053d = m5827h(this.f5053d, this.f5052c, i10);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new C1108b(-2, -1) : new C1108b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1108b((ViewGroup.MarginLayoutParams) layoutParams) : new C1108b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int getColumnCountForAccessibility(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (this.mOrientation == 1) {
            return this.f5052c;
        }
        if (c1116a0.m5868b() < 1) {
            return 0;
        }
        return m5838p(c1141w, c1116a0, c1116a0.m5868b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int getRowCountForAccessibility(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (this.mOrientation == 0) {
            return this.f5052c;
        }
        if (c1116a0.m5868b() < 1) {
            return 0;
        }
        return m5838p(c1141w, c1116a0, c1116a0.m5868b() - 1) + 1;
    }

    /* JADX INFO: renamed from: i */
    public final void m5831i() {
        this.f5055f.clear();
        this.f5056g.clear();
    }

    /* JADX INFO: renamed from: j */
    public final int m5832j(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() != 0 && c1116a0.m5868b() != 0) {
            ensureLayoutState();
            boolean zIsSmoothScrollbarEnabled = isSmoothScrollbarEnabled();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!zIsSmoothScrollbarEnabled, true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!zIsSmoothScrollbarEnabled, true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                int cachedSpanGroupIndex = this.f5057h.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.f5052c);
                int cachedSpanGroupIndex2 = this.f5057h.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f5052c);
                int iMax = this.mShouldReverseLayout ? Math.max(0, ((this.f5057h.getCachedSpanGroupIndex(c1116a0.m5868b() - 1, this.f5052c) + 1) - Math.max(cachedSpanGroupIndex, cachedSpanGroupIndex2)) - 1) : Math.max(0, Math.min(cachedSpanGroupIndex, cachedSpanGroupIndex2));
                if (zIsSmoothScrollbarEnabled) {
                    return Math.round((iMax * (Math.abs(this.mOrientationHelper.mo6368d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo6371g(viewFindFirstVisibleChildClosestToStart)) / ((this.f5057h.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f5052c) - this.f5057h.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.f5052c)) + 1))) + (this.mOrientationHelper.mo6377m() - this.mOrientationHelper.mo6371g(viewFindFirstVisibleChildClosestToStart)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m5833k(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() != 0 && c1116a0.m5868b() != 0) {
            ensureLayoutState();
            View viewFindFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!isSmoothScrollbarEnabled(), true);
            View viewFindFirstVisibleChildClosestToEnd = findFirstVisibleChildClosestToEnd(!isSmoothScrollbarEnabled(), true);
            if (viewFindFirstVisibleChildClosestToStart != null && viewFindFirstVisibleChildClosestToEnd != null) {
                if (!isSmoothScrollbarEnabled()) {
                    return this.f5057h.getCachedSpanGroupIndex(c1116a0.m5868b() - 1, this.f5052c) + 1;
                }
                return (int) (((this.mOrientationHelper.mo6368d(viewFindFirstVisibleChildClosestToEnd) - this.mOrientationHelper.mo6371g(viewFindFirstVisibleChildClosestToStart)) / ((this.f5057h.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToEnd), this.f5052c) - this.f5057h.getCachedSpanGroupIndex(getPosition(viewFindFirstVisibleChildClosestToStart), this.f5052c)) + 1)) * (this.f5057h.getCachedSpanGroupIndex(c1116a0.m5868b() - 1, this.f5052c) + 1));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m5834l(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, LinearLayoutManager.C1111a c1111a, int i10) {
        boolean z10 = i10 == 1;
        int iM5839q = m5839q(c1141w, c1116a0, c1111a.f5063b);
        if (z10) {
            while (iM5839q > 0) {
                int i11 = c1111a.f5063b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                c1111a.f5063b = i12;
                iM5839q = m5839q(c1141w, c1116a0, i12);
            }
            return;
        }
        int iM5868b = c1116a0.m5868b() - 1;
        int i13 = c1111a.f5063b;
        while (i13 < iM5868b) {
            int i14 = i13 + 1;
            int iM5839q2 = m5839q(c1141w, c1116a0, i14);
            if (iM5839q2 <= iM5839q) {
                break;
            }
            i13 = i14;
            iM5839q = iM5839q2;
        }
        c1111a.f5063b = i13;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void layoutChunk(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, LinearLayoutManager.C1113c c1113c, LinearLayoutManager.C1112b c1112b) {
        int i10;
        int i11;
        int paddingTop;
        int iMo6370f;
        int childMeasureSpec;
        int childMeasureSpec2;
        View viewM5861d;
        GridLayoutManager gridLayoutManager = this;
        int iMo6376l = gridLayoutManager.mOrientationHelper.mo6376l();
        int paddingLeft = 0;
        boolean z10 = iMo6376l != 1073741824;
        int i12 = gridLayoutManager.getChildCount() > 0 ? gridLayoutManager.f5053d[gridLayoutManager.f5052c] : 0;
        if (z10) {
            gridLayoutManager.m5847y();
        }
        boolean z11 = c1113c.f5075e == 1;
        int iM5839q = gridLayoutManager.f5052c;
        if (!z11) {
            iM5839q = gridLayoutManager.m5839q(c1141w, c1116a0, c1113c.f5074d) + gridLayoutManager.m5840r(c1141w, c1116a0, c1113c.f5074d);
        }
        int i13 = 0;
        while (i13 < gridLayoutManager.f5052c && c1113c.m5860c(c1116a0) && iM5839q > 0) {
            int i14 = c1113c.f5074d;
            int iM5840r = gridLayoutManager.m5840r(c1141w, c1116a0, i14);
            if (iM5840r > gridLayoutManager.f5052c) {
                throw new IllegalArgumentException("Item at position " + i14 + " requires " + iM5840r + " spans but GridLayoutManager has only " + gridLayoutManager.f5052c + " spans.");
            }
            iM5839q -= iM5840r;
            if (iM5839q < 0 || (viewM5861d = c1113c.m5861d(c1141w)) == null) {
                break;
            }
            gridLayoutManager.f5054e[i13] = viewM5861d;
            i13++;
        }
        if (i13 == 0) {
            c1112b.f5068b = true;
            return;
        }
        gridLayoutManager.m5828e(c1141w, c1116a0, i13, z11);
        float f10 = LlmConfig.TEMPERATURE_MIN;
        int i15 = 0;
        for (int i16 = 0; i16 < i13; i16++) {
            View view = gridLayoutManager.f5054e[i16];
            if (c1113c.f5082l == null) {
                if (z11) {
                    gridLayoutManager.addView(view);
                } else {
                    gridLayoutManager.addView(view, 0);
                }
            } else if (z11) {
                gridLayoutManager.addDisappearingView(view);
            } else {
                gridLayoutManager.addDisappearingView(view, 0);
            }
            gridLayoutManager.calculateItemDecorationsForChild(view, gridLayoutManager.f5058i);
            gridLayoutManager.m5843u(view, iMo6376l, false);
            int iMo6369e = gridLayoutManager.mOrientationHelper.mo6369e(view);
            if (iMo6369e > i15) {
                i15 = iMo6369e;
            }
            float fMo6370f = (gridLayoutManager.mOrientationHelper.mo6370f(view) * 1.0f) / ((C1108b) view.getLayoutParams()).f5061f;
            if (fMo6370f > f10) {
                f10 = fMo6370f;
            }
        }
        if (z10) {
            gridLayoutManager.m5842t(f10, i12);
            i15 = 0;
            for (int i17 = 0; i17 < i13; i17++) {
                View view2 = gridLayoutManager.f5054e[i17];
                gridLayoutManager.m5843u(view2, MemoryConstants.f12967GB, true);
                int iMo6369e2 = gridLayoutManager.mOrientationHelper.mo6369e(view2);
                if (iMo6369e2 > i15) {
                    i15 = iMo6369e2;
                }
            }
        }
        for (int i18 = 0; i18 < i13; i18++) {
            View view3 = gridLayoutManager.f5054e[i18];
            if (gridLayoutManager.mOrientationHelper.mo6369e(view3) != i15) {
                C1108b c1108b = (C1108b) view3.getLayoutParams();
                Rect rect = c1108b.f5136b;
                int i19 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c1108b).topMargin + ((ViewGroup.MarginLayoutParams) c1108b).bottomMargin;
                int i20 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c1108b).leftMargin + ((ViewGroup.MarginLayoutParams) c1108b).rightMargin;
                int iM5836n = gridLayoutManager.m5836n(c1108b.f5060e, c1108b.f5061f);
                if (gridLayoutManager.mOrientation == 1) {
                    childMeasureSpec2 = RecyclerView.AbstractC1134p.getChildMeasureSpec(iM5836n, MemoryConstants.f12967GB, i20, ((ViewGroup.MarginLayoutParams) c1108b).width, false);
                    childMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15 - i19, MemoryConstants.f12967GB);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15 - i20, MemoryConstants.f12967GB);
                    childMeasureSpec = RecyclerView.AbstractC1134p.getChildMeasureSpec(iM5836n, MemoryConstants.f12967GB, i19, ((ViewGroup.MarginLayoutParams) c1108b).height, false);
                    childMeasureSpec2 = iMakeMeasureSpec;
                }
                gridLayoutManager.m5844v(view3, childMeasureSpec2, childMeasureSpec, true);
            }
        }
        c1112b.f5067a = i15;
        int i21 = gridLayoutManager.mOrientation;
        int i22 = c1113c.f5076f;
        if (i21 == 1) {
            i11 = c1113c.f5072b;
            if (i22 == -1) {
                paddingTop = i11 - i15;
            } else {
                paddingTop = i11;
                i11 = i15 + i11;
            }
            i10 = paddingLeft;
        } else {
            int i23 = c1113c.f5072b;
            if (i22 == -1) {
                paddingLeft = i23 - i15;
                i10 = i23;
            } else {
                i10 = i15 + i23;
                paddingLeft = i23;
            }
            i11 = 0;
            paddingTop = 0;
        }
        int iMo6370f2 = i10;
        int i24 = 0;
        while (true) {
            View[] viewArr = gridLayoutManager.f5054e;
            if (i24 >= i13) {
                Arrays.fill(viewArr, (Object) null);
                return;
            }
            int i25 = i11;
            View view4 = viewArr[i24];
            C1108b c1108b2 = (C1108b) view4.getLayoutParams();
            if (gridLayoutManager.mOrientation == 1) {
                if (gridLayoutManager.isLayoutRTL()) {
                    iMo6370f2 = gridLayoutManager.f5053d[gridLayoutManager.f5052c - c1108b2.f5060e] + gridLayoutManager.getPaddingLeft();
                    paddingLeft = iMo6370f2 - gridLayoutManager.mOrientationHelper.mo6370f(view4);
                } else {
                    paddingLeft = gridLayoutManager.getPaddingLeft() + gridLayoutManager.f5053d[c1108b2.f5060e];
                    iMo6370f2 = gridLayoutManager.mOrientationHelper.mo6370f(view4) + paddingLeft;
                }
                iMo6370f = i25;
            } else {
                paddingTop = gridLayoutManager.getPaddingTop() + gridLayoutManager.f5053d[c1108b2.f5060e];
                iMo6370f = gridLayoutManager.mOrientationHelper.mo6370f(view4) + paddingTop;
            }
            gridLayoutManager.layoutDecoratedWithMargins(view4, paddingLeft, paddingTop, iMo6370f2, iMo6370f);
            i11 = iMo6370f;
            if (c1108b2.m5950e() || c1108b2.m5949d()) {
                c1112b.f5069c = true;
            }
            c1112b.f5070d = view4.hasFocusable() | c1112b.f5070d;
            i24++;
            gridLayoutManager = this;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m5835m() {
        View[] viewArr = this.f5054e;
        if (viewArr == null || viewArr.length != this.f5052c) {
            this.f5054e = new View[this.f5052c];
        }
    }

    /* JADX INFO: renamed from: n */
    public int m5836n(int i10, int i11) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f5053d;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f5053d;
        int i12 = this.f5052c;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    /* JADX INFO: renamed from: o */
    public int m5837o() {
        return this.f5052c;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void onAnchorReady(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, LinearLayoutManager.C1111a c1111a, int i10) {
        super.onAnchorReady(c1141w, c1116a0, c1111a, i10);
        m5847y();
        if (c1116a0.m5868b() > 0 && !c1116a0.m5871e()) {
            m5834l(c1141w, c1116a0, c1111a, i10);
        }
        m5835m();
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:73:0x0110  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onFocusSearchFailed(View view, int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        int childCount;
        int i11;
        int childCount2;
        View view2;
        View view3;
        View view4;
        int i12;
        int i13;
        int i14;
        boolean zHasFocusable;
        int i15;
        RecyclerView.C1141w c1141w2 = c1141w;
        RecyclerView.C1116a0 c1116a1 = c1116a0;
        View viewFindContainingItemView = findContainingItemView(view);
        View view5 = null;
        if (viewFindContainingItemView == null) {
            return null;
        }
        C1108b c1108b = (C1108b) viewFindContainingItemView.getLayoutParams();
        int i16 = c1108b.f5060e;
        int i17 = c1108b.f5061f + i16;
        if (super.onFocusSearchFailed(view, i10, c1141w, c1116a0) == null) {
            return null;
        }
        if ((convertFocusDirectionToLayoutDirection(i10) == 1) != this.mShouldReverseLayout) {
            childCount2 = getChildCount() - 1;
            childCount = -1;
            i11 = -1;
        } else {
            childCount = getChildCount();
            i11 = 1;
            childCount2 = 0;
        }
        boolean z10 = this.mOrientation == 1 && isLayoutRTL();
        int iM5838p = m5838p(c1141w2, c1116a1, childCount2);
        int i18 = -1;
        int i19 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i20 = childCount2;
        View view6 = null;
        while (i20 != childCount) {
            int iM5838p2 = m5838p(c1141w2, c1116a1, i20);
            View childAt = getChildAt(i20);
            if (childAt == viewFindContainingItemView) {
                break;
            }
            if (!childAt.hasFocusable() || iM5838p2 == iM5838p) {
                C1108b c1108b2 = (C1108b) childAt.getLayoutParams();
                int i21 = c1108b2.f5060e;
                view2 = viewFindContainingItemView;
                int i22 = c1108b2.f5061f + i21;
                if (childAt.hasFocusable() && i21 == i16 && i22 == i17) {
                    return childAt;
                }
                if (!(childAt.hasFocusable() && view5 == null) && (childAt.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i22, i17) - Math.max(i21, i16);
                    if (!childAt.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i12 = iMin;
                            if (isViewPartiallyVisible(childAt, false, true)) {
                                i13 = iMin2;
                                if (iMin3 > i13) {
                                    i14 = i19;
                                } else if (iMin3 == i13) {
                                    i14 = i19;
                                    if (z10 == (i21 > i14)) {
                                    }
                                    iMin = i12;
                                    view5 = view3;
                                    i20 += i11;
                                    c1141w2 = c1141w;
                                    c1116a1 = c1116a0;
                                    viewFindContainingItemView = view2;
                                } else {
                                    i14 = i19;
                                }
                                zHasFocusable = childAt.hasFocusable();
                                i15 = c1108b2.f5060e;
                                if (zHasFocusable) {
                                    iMin = Math.min(i22, i17) - Math.max(i21, i16);
                                    i19 = i14;
                                    iMin2 = i13;
                                    i18 = i15;
                                    view6 = view4;
                                    view5 = childAt;
                                } else {
                                    iMin2 = Math.min(i22, i17) - Math.max(i21, i16);
                                    view6 = childAt;
                                    i19 = i15;
                                    iMin = i12;
                                    view5 = view3;
                                }
                                i20 += i11;
                                c1141w2 = c1141w;
                                c1116a1 = c1116a0;
                                viewFindContainingItemView = view2;
                            }
                            i19 = i14;
                            iMin2 = i13;
                            view6 = view4;
                            iMin = i12;
                            view5 = view3;
                            i20 += i11;
                            c1141w2 = c1141w;
                            c1116a1 = c1116a0;
                            viewFindContainingItemView = view2;
                        }
                        i14 = i19;
                        i13 = iMin2;
                        i19 = i14;
                        iMin2 = i13;
                        view6 = view4;
                        iMin = i12;
                        view5 = view3;
                        i20 += i11;
                        c1141w2 = c1141w;
                        c1116a1 = c1116a0;
                        viewFindContainingItemView = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i12 = iMin;
                i14 = i19;
                i13 = iMin2;
                zHasFocusable = childAt.hasFocusable();
                i15 = c1108b2.f5060e;
                if (zHasFocusable) {
                    iMin = Math.min(i22, i17) - Math.max(i21, i16);
                    i19 = i14;
                    iMin2 = i13;
                    i18 = i15;
                    view6 = view4;
                    view5 = childAt;
                } else {
                    iMin2 = Math.min(i22, i17) - Math.max(i21, i16);
                    view6 = childAt;
                    i19 = i15;
                    iMin = i12;
                    view5 = view3;
                }
                i20 += i11;
                c1141w2 = c1141w;
                c1116a1 = c1116a0;
                viewFindContainingItemView = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewFindContainingItemView;
                view3 = view5;
            }
            view4 = view6;
            i12 = iMin;
            i14 = i19;
            i13 = iMin2;
            i19 = i14;
            iMin2 = i13;
            view6 = view4;
            iMin = i12;
            view5 = view3;
            i20 += i11;
            c1141w2 = c1141w;
            c1116a1 = c1116a0;
            viewFindContainingItemView = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onInitializeAccessibilityNodeInfoForItem(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, View view, C18939t c18939t) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C1108b)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, c18939t);
            return;
        }
        C1108b c1108b = (C1108b) layoutParams;
        int iM5838p = m5838p(c1141w, c1116a0, c1108b.m5947b());
        if (this.mOrientation == 0) {
            c18939t.m91991j0(C18939t.f.m92037a(c1108b.m5848g(), c1108b.m5849h(), iM5838p, 1, false, false));
        } else {
            c18939t.m91991j0(C18939t.f.m92037a(iM5838p, 1, c1108b.m5848g(), c1108b.m5849h(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        this.f5057h.invalidateSpanIndexCache();
        this.f5057h.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f5057h.invalidateSpanIndexCache();
        this.f5057h.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f5057h.invalidateSpanIndexCache();
        this.f5057h.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        this.f5057h.invalidateSpanIndexCache();
        this.f5057h.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f5057h.invalidateSpanIndexCache();
        this.f5057h.invalidateSpanGroupIndexCache();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (c1116a0.m5871e()) {
            m5829f();
        }
        super.onLayoutChildren(c1141w, c1116a0);
        m5831i();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutCompleted(RecyclerView.C1116a0 c1116a0) {
        super.onLayoutCompleted(c1116a0);
        this.f5051b = false;
    }

    /* JADX INFO: renamed from: p */
    public final int m5838p(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, int i10) {
        if (!c1116a0.m5871e()) {
            return this.f5057h.getCachedSpanGroupIndex(i10, this.f5052c);
        }
        int iM5987g = c1141w.m5987g(i10);
        if (iM5987g != -1) {
            return this.f5057h.getCachedSpanGroupIndex(iM5987g, this.f5052c);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public final int m5839q(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, int i10) {
        if (!c1116a0.m5871e()) {
            return this.f5057h.getCachedSpanIndex(i10, this.f5052c);
        }
        int i11 = this.f5056g.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM5987g = c1141w.m5987g(i10);
        if (iM5987g != -1) {
            return this.f5057h.getCachedSpanIndex(iM5987g, this.f5052c);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public final int m5840r(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, int i10) {
        if (!c1116a0.m5871e()) {
            return this.f5057h.getSpanSize(i10);
        }
        int i11 = this.f5055f.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM5987g = c1141w.m5987g(i10);
        if (iM5987g != -1) {
            return this.f5057h.getSpanSize(iM5987g);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC1109c m5841s() {
        return this.f5057h;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollHorizontallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m5847y();
        m5835m();
        return super.scrollHorizontallyBy(i10, c1141w, c1116a0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m5847y();
        m5835m();
        return super.scrollVerticallyBy(i10, c1141w, c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int iChooseSize;
        int iChooseSize2;
        if (this.f5053d == null) {
            super.setMeasuredDimension(rect, i10, i11);
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.mOrientation == 1) {
            iChooseSize2 = RecyclerView.AbstractC1134p.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            int[] iArr = this.f5053d;
            iChooseSize = RecyclerView.AbstractC1134p.chooseSize(i10, iArr[iArr.length - 1] + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.AbstractC1134p.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            int[] iArr2 = this.f5053d;
            iChooseSize2 = RecyclerView.AbstractC1134p.chooseSize(i11, iArr2[iArr2.length - 1] + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void setStackFromEnd(boolean z10) {
        if (z10) {
            C18237m.m88688a("GridLayoutManager does not support stack from end. Consider using reverse layout");
        } else {
            super.setStackFromEnd(false);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f5051b;
    }

    /* JADX INFO: renamed from: t */
    public final void m5842t(float f10, int i10) {
        m5830g(Math.max(Math.round(f10 * this.f5052c), i10));
    }

    /* JADX INFO: renamed from: u */
    public final void m5843u(View view, int i10, boolean z10) {
        int childMeasureSpec;
        int childMeasureSpec2;
        C1108b c1108b = (C1108b) view.getLayoutParams();
        Rect rect = c1108b.f5136b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c1108b).topMargin + ((ViewGroup.MarginLayoutParams) c1108b).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c1108b).leftMargin + ((ViewGroup.MarginLayoutParams) c1108b).rightMargin;
        int iM5836n = m5836n(c1108b.f5060e, c1108b.f5061f);
        if (this.mOrientation == 1) {
            childMeasureSpec2 = RecyclerView.AbstractC1134p.getChildMeasureSpec(iM5836n, i10, i12, ((ViewGroup.MarginLayoutParams) c1108b).width, false);
            childMeasureSpec = RecyclerView.AbstractC1134p.getChildMeasureSpec(this.mOrientationHelper.mo6378n(), getHeightMode(), i11, ((ViewGroup.MarginLayoutParams) c1108b).height, true);
        } else {
            int childMeasureSpec3 = RecyclerView.AbstractC1134p.getChildMeasureSpec(iM5836n, i10, i11, ((ViewGroup.MarginLayoutParams) c1108b).height, false);
            int childMeasureSpec4 = RecyclerView.AbstractC1134p.getChildMeasureSpec(this.mOrientationHelper.mo6378n(), getWidthMode(), i12, ((ViewGroup.MarginLayoutParams) c1108b).width, true);
            childMeasureSpec = childMeasureSpec3;
            childMeasureSpec2 = childMeasureSpec4;
        }
        m5844v(view, childMeasureSpec2, childMeasureSpec, z10);
    }

    /* JADX INFO: renamed from: v */
    public final void m5844v(View view, int i10, int i11, boolean z10) {
        RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
        if (z10 ? shouldReMeasureChild(view, i10, i11, c1135q) : shouldMeasureChild(view, i10, i11, c1135q)) {
            view.measure(i10, i11);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m5845w(int i10) {
        if (i10 == this.f5052c) {
            return;
        }
        this.f5051b = true;
        if (i10 < 1) {
            C3091e0.m13616a("Span count should be at least 1. Provided ", i10);
            return;
        }
        this.f5052c = i10;
        this.f5057h.invalidateSpanIndexCache();
        requestLayout();
    }

    /* JADX INFO: renamed from: x */
    public void m5846x(AbstractC1109c abstractC1109c) {
        this.f5057h = abstractC1109c;
    }

    /* JADX INFO: renamed from: y */
    public final void m5847y() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        m5830g(height - paddingTop);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    public static class C1108b extends RecyclerView.C1135q {

        /* JADX INFO: renamed from: e */
        public int f5060e;

        /* JADX INFO: renamed from: f */
        public int f5061f;

        public C1108b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5060e = -1;
            this.f5061f = 0;
        }

        /* JADX INFO: renamed from: g */
        public int m5848g() {
            return this.f5060e;
        }

        /* JADX INFO: renamed from: h */
        public int m5849h() {
            return this.f5061f;
        }

        public C1108b(int i10, int i11) {
            super(i10, i11);
            this.f5060e = -1;
            this.f5061f = 0;
        }

        public C1108b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5060e = -1;
            this.f5061f = 0;
        }

        public C1108b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5060e = -1;
            this.f5061f = 0;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C1108b(context, attributeSet);
    }

    public GridLayoutManager(Context context, int i10) {
        super(context);
        this.f5051b = false;
        this.f5052c = -1;
        this.f5055f = new SparseIntArray();
        this.f5056g = new SparseIntArray();
        this.f5057h = new C1107a();
        this.f5058i = new Rect();
        m5845w(i10);
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f5051b = false;
        this.f5052c = -1;
        this.f5055f = new SparseIntArray();
        this.f5056g = new SparseIntArray();
        this.f5057h = new C1107a();
        this.f5058i = new Rect();
        m5845w(i10);
    }
}
