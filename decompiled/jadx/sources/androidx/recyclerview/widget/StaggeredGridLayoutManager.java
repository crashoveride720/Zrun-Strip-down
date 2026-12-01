package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import p490n6.C16412h0;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.AbstractC1134p implements RecyclerView.AbstractC1144z.b {

    /* JADX INFO: renamed from: c */
    public C1150d[] f5162c;

    /* JADX INFO: renamed from: d */
    public AbstractC1175t f5163d;

    /* JADX INFO: renamed from: e */
    public AbstractC1175t f5164e;

    /* JADX INFO: renamed from: f */
    public int f5165f;

    /* JADX INFO: renamed from: g */
    public int f5166g;

    /* JADX INFO: renamed from: h */
    public final C1170o f5167h;

    /* JADX INFO: renamed from: k */
    public BitSet f5170k;

    /* JADX INFO: renamed from: p */
    public boolean f5175p;

    /* JADX INFO: renamed from: q */
    public boolean f5176q;

    /* JADX INFO: renamed from: r */
    public SavedState f5177r;

    /* JADX INFO: renamed from: s */
    public int f5178s;

    /* JADX INFO: renamed from: x */
    public int[] f5183x;

    /* JADX INFO: renamed from: b */
    public int f5161b = -1;

    /* JADX INFO: renamed from: i */
    public boolean f5168i = false;

    /* JADX INFO: renamed from: j */
    public boolean f5169j = false;

    /* JADX INFO: renamed from: l */
    public int f5171l = -1;

    /* JADX INFO: renamed from: m */
    public int f5172m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: n */
    public LazySpanLookup f5173n = new LazySpanLookup();

    /* JADX INFO: renamed from: o */
    public int f5174o = 2;

    /* JADX INFO: renamed from: t */
    public final Rect f5179t = new Rect();

    /* JADX INFO: renamed from: u */
    public final C1148b f5180u = new C1148b();

    /* JADX INFO: renamed from: v */
    public boolean f5181v = false;

    /* JADX INFO: renamed from: w */
    public boolean f5182w = true;

    /* JADX INFO: renamed from: y */
    public final Runnable f5184y = new RunnableC1147a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$a */
    public class RunnableC1147a implements Runnable {
        public RunnableC1147a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.m6048k();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$b */
    public class C1148b {

        /* JADX INFO: renamed from: a */
        public int f5192a;

        /* JADX INFO: renamed from: b */
        public int f5193b;

        /* JADX INFO: renamed from: c */
        public boolean f5194c;

        /* JADX INFO: renamed from: d */
        public boolean f5195d;

        /* JADX INFO: renamed from: e */
        public boolean f5196e;

        /* JADX INFO: renamed from: f */
        public int[] f5197f;

        public C1148b() {
            m6086c();
        }

        /* JADX INFO: renamed from: a */
        public void m6084a() {
            boolean z10 = this.f5194c;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            this.f5193b = z10 ? staggeredGridLayoutManager.f5163d.mo6373i() : staggeredGridLayoutManager.f5163d.mo6377m();
        }

        /* JADX INFO: renamed from: b */
        public void m6085b(int i10) {
            boolean z10 = this.f5194c;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            if (z10) {
                this.f5193b = staggeredGridLayoutManager.f5163d.mo6373i() - i10;
            } else {
                this.f5193b = staggeredGridLayoutManager.f5163d.mo6377m() + i10;
            }
        }

        /* JADX INFO: renamed from: c */
        public void m6086c() {
            this.f5192a = -1;
            this.f5193b = Integer.MIN_VALUE;
            this.f5194c = false;
            this.f5195d = false;
            this.f5196e = false;
            int[] iArr = this.f5197f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m6087d(C1150d[] c1150dArr) {
            int length = c1150dArr.length;
            int[] iArr = this.f5197f;
            if (iArr == null || iArr.length < length) {
                this.f5197f = new int[StaggeredGridLayoutManager.this.f5162c.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f5197f[i10] = c1150dArr[i10].m6106p(Integer.MIN_VALUE);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d */
    public class C1150d {

        /* JADX INFO: renamed from: a */
        public ArrayList<View> f5201a = new ArrayList<>();

        /* JADX INFO: renamed from: b */
        public int f5202b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c */
        public int f5203c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d */
        public int f5204d = 0;

        /* JADX INFO: renamed from: e */
        public final int f5205e;

        public C1150d(int i10) {
            this.f5205e = i10;
        }

        /* JADX INFO: renamed from: a */
        public void m6091a(View view) {
            C1149c c1149cM6104n = m6104n(view);
            c1149cM6104n.f5199e = this;
            this.f5201a.add(view);
            this.f5203c = Integer.MIN_VALUE;
            if (this.f5201a.size() == 1) {
                this.f5202b = Integer.MIN_VALUE;
            }
            if (c1149cM6104n.m5950e() || c1149cM6104n.m5949d()) {
                this.f5204d += StaggeredGridLayoutManager.this.f5163d.mo6369e(view);
            }
        }

        /* JADX INFO: renamed from: b */
        public void m6092b(boolean z10, int i10) {
            int iM6102l = z10 ? m6102l(Integer.MIN_VALUE) : m6106p(Integer.MIN_VALUE);
            m6095e();
            if (iM6102l == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iM6102l >= StaggeredGridLayoutManager.this.f5163d.mo6373i()) {
                if (z10 || iM6102l <= StaggeredGridLayoutManager.this.f5163d.mo6377m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iM6102l += i10;
                    }
                    this.f5203c = iM6102l;
                    this.f5202b = iM6102l;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m6093c() {
            LazySpanLookup.FullSpanItem fullSpanItemM6069f;
            ArrayList<View> arrayList = this.f5201a;
            View view = arrayList.get(arrayList.size() - 1);
            C1149c c1149cM6104n = m6104n(view);
            this.f5203c = StaggeredGridLayoutManager.this.f5163d.mo6368d(view);
            if (c1149cM6104n.f5200f && (fullSpanItemM6069f = StaggeredGridLayoutManager.this.f5173n.m6069f(c1149cM6104n.m5947b())) != null && fullSpanItemM6069f.f5188b == 1) {
                this.f5203c += fullSpanItemM6069f.m6079a(this.f5205e);
            }
        }

        /* JADX INFO: renamed from: d */
        public void m6094d() {
            LazySpanLookup.FullSpanItem fullSpanItemM6069f;
            View view = this.f5201a.get(0);
            C1149c c1149cM6104n = m6104n(view);
            this.f5202b = StaggeredGridLayoutManager.this.f5163d.mo6371g(view);
            if (c1149cM6104n.f5200f && (fullSpanItemM6069f = StaggeredGridLayoutManager.this.f5173n.m6069f(c1149cM6104n.m5947b())) != null && fullSpanItemM6069f.f5188b == -1) {
                this.f5202b -= fullSpanItemM6069f.m6079a(this.f5205e);
            }
        }

        /* JADX INFO: renamed from: e */
        public void m6095e() {
            this.f5201a.clear();
            m6107q();
            this.f5204d = 0;
        }

        /* JADX INFO: renamed from: f */
        public int m6096f() {
            boolean z10 = StaggeredGridLayoutManager.this.f5168i;
            ArrayList<View> arrayList = this.f5201a;
            return z10 ? m6099i(arrayList.size() - 1, -1, true) : m6099i(0, arrayList.size(), true);
        }

        /* JADX INFO: renamed from: g */
        public int m6097g() {
            boolean z10 = StaggeredGridLayoutManager.this.f5168i;
            ArrayList<View> arrayList = this.f5201a;
            return z10 ? m6099i(0, arrayList.size(), true) : m6099i(arrayList.size() - 1, -1, true);
        }

        /* JADX INFO: renamed from: h */
        public int m6098h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iMo6377m = StaggeredGridLayoutManager.this.f5163d.mo6377m();
            int iMo6373i = StaggeredGridLayoutManager.this.f5163d.mo6373i();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f5201a.get(i10);
                int iMo6371g = StaggeredGridLayoutManager.this.f5163d.mo6371g(view);
                int iMo6368d = StaggeredGridLayoutManager.this.f5163d.mo6368d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iMo6371g >= iMo6373i : iMo6371g > iMo6373i;
                if (!z12 ? iMo6368d > iMo6377m : iMo6368d >= iMo6377m) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iMo6371g >= iMo6377m && iMo6368d <= iMo6373i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                        if (iMo6371g < iMo6377m || iMo6368d > iMo6373i) {
                            return StaggeredGridLayoutManager.this.getPosition(view);
                        }
                    }
                }
                i10 += i12;
            }
            return -1;
        }

        /* JADX INFO: renamed from: i */
        public int m6099i(int i10, int i11, boolean z10) {
            return m6098h(i10, i11, false, false, z10);
        }

        /* JADX INFO: renamed from: j */
        public int m6100j() {
            return this.f5204d;
        }

        /* JADX INFO: renamed from: k */
        public int m6101k() {
            int i10 = this.f5203c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            m6093c();
            return this.f5203c;
        }

        /* JADX INFO: renamed from: l */
        public int m6102l(int i10) {
            int i11 = this.f5203c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f5201a.size() == 0) {
                return i10;
            }
            m6093c();
            return this.f5203c;
        }

        /* JADX INFO: renamed from: m */
        public View m6103m(int i10, int i11) {
            ArrayList<View> arrayList = this.f5201a;
            View view = null;
            if (i11 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = this.f5201a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f5168i && staggeredGridLayoutManager.getPosition(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f5168i && staggeredGridLayoutManager2.getPosition(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = arrayList.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = this.f5201a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f5168i && staggeredGridLayoutManager3.getPosition(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f5168i && staggeredGridLayoutManager4.getPosition(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        /* JADX INFO: renamed from: n */
        public C1149c m6104n(View view) {
            return (C1149c) view.getLayoutParams();
        }

        /* JADX INFO: renamed from: o */
        public int m6105o() {
            int i10 = this.f5202b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            m6094d();
            return this.f5202b;
        }

        /* JADX INFO: renamed from: p */
        public int m6106p(int i10) {
            int i11 = this.f5202b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f5201a.size() == 0) {
                return i10;
            }
            m6094d();
            return this.f5202b;
        }

        /* JADX INFO: renamed from: q */
        public void m6107q() {
            this.f5202b = Integer.MIN_VALUE;
            this.f5203c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: r */
        public void m6108r(int i10) {
            int i11 = this.f5202b;
            if (i11 != Integer.MIN_VALUE) {
                this.f5202b = i11 + i10;
            }
            int i12 = this.f5203c;
            if (i12 != Integer.MIN_VALUE) {
                this.f5203c = i12 + i10;
            }
        }

        /* JADX INFO: renamed from: s */
        public void m6109s() {
            int size = this.f5201a.size();
            View viewRemove = this.f5201a.remove(size - 1);
            C1149c c1149cM6104n = m6104n(viewRemove);
            c1149cM6104n.f5199e = null;
            if (c1149cM6104n.m5950e() || c1149cM6104n.m5949d()) {
                this.f5204d -= StaggeredGridLayoutManager.this.f5163d.mo6369e(viewRemove);
            }
            if (size == 1) {
                this.f5202b = Integer.MIN_VALUE;
            }
            this.f5203c = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: t */
        public void m6110t() {
            View viewRemove = this.f5201a.remove(0);
            C1149c c1149cM6104n = m6104n(viewRemove);
            c1149cM6104n.f5199e = null;
            if (this.f5201a.size() == 0) {
                this.f5203c = Integer.MIN_VALUE;
            }
            if (c1149cM6104n.m5950e() || c1149cM6104n.m5949d()) {
                this.f5204d -= StaggeredGridLayoutManager.this.f5163d.mo6369e(viewRemove);
            }
            this.f5202b = Integer.MIN_VALUE;
        }

        /* JADX INFO: renamed from: u */
        public void m6111u(View view) {
            C1149c c1149cM6104n = m6104n(view);
            c1149cM6104n.f5199e = this;
            this.f5201a.add(0, view);
            this.f5202b = Integer.MIN_VALUE;
            if (this.f5201a.size() == 1) {
                this.f5203c = Integer.MIN_VALUE;
            }
            if (c1149cM6104n.m5950e() || c1149cM6104n.m5949d()) {
                this.f5204d += StaggeredGridLayoutManager.this.f5163d.mo6369e(view);
            }
        }

        /* JADX INFO: renamed from: v */
        public void m6112v(int i10) {
            this.f5202b = i10;
            this.f5203c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.AbstractC1134p.d properties = RecyclerView.AbstractC1134p.getProperties(context, attributeSet, i10, i11);
        setOrientation(properties.f5131a);
        m6033T(properties.f5132b);
        setReverseLayout(properties.f5133c);
        this.f5167h = new C1170o();
        m6052o();
    }

    /* JADX INFO: renamed from: I */
    private void m6014I(View view, int i10, int i11, boolean z10) {
        calculateItemDecorationsForChild(view, this.f5179t);
        C1149c c1149c = (C1149c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) c1149c).leftMargin;
        Rect rect = this.f5179t;
        int iM6041b0 = m6041b0(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) c1149c).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) c1149c).topMargin;
        Rect rect2 = this.f5179t;
        int iM6041b1 = m6041b0(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) c1149c).bottomMargin + rect2.bottom);
        if (z10 ? shouldReMeasureChild(view, iM6041b0, iM6041b1, c1149c) : shouldMeasureChild(view, iM6041b0, iM6041b1, c1149c)) {
            view.measure(iM6041b0, iM6041b1);
        }
    }

    private int convertFocusDirectionToLayoutDirection(int i10) {
        if (i10 == 1) {
            return (this.f5165f != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f5165f != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i10 == 17) {
            return this.f5165f == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 == 33) {
            return this.f5165f == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i10 != 66) {
            return (i10 == 130 && this.f5165f == 1) ? 1 : Integer.MIN_VALUE;
        }
        return this.f5165f == 0 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX INFO: renamed from: A */
    public final int m6015A(int i10) {
        int iM6106p = this.f5162c[0].m6106p(i10);
        for (int i11 = 1; i11 < this.f5161b; i11++) {
            int iM6106p2 = this.f5162c[i11].m6106p(i10);
            if (iM6106p2 > iM6106p) {
                iM6106p = iM6106p2;
            }
        }
        return iM6106p;
    }

    /* JADX INFO: renamed from: B */
    public final int m6016B(int i10) {
        int iM6102l = this.f5162c[0].m6102l(i10);
        for (int i11 = 1; i11 < this.f5161b; i11++) {
            int iM6102l2 = this.f5162c[i11].m6102l(i10);
            if (iM6102l2 < iM6102l) {
                iM6102l = iM6102l2;
            }
        }
        return iM6102l;
    }

    /* JADX INFO: renamed from: C */
    public final int m6017C(int i10) {
        int iM6106p = this.f5162c[0].m6106p(i10);
        for (int i11 = 1; i11 < this.f5161b; i11++) {
            int iM6106p2 = this.f5162c[i11].m6106p(i10);
            if (iM6106p2 < iM6106p) {
                iM6106p = iM6106p2;
            }
        }
        return iM6106p;
    }

    /* JADX INFO: renamed from: D */
    public final C1150d m6018D(C1170o c1170o) {
        int i10;
        int i11;
        int i12;
        boolean zM6025L = m6025L(c1170o.f5464e);
        int i13 = this.f5161b;
        if (zM6025L) {
            i11 = i13 - 1;
            i12 = -1;
            i10 = -1;
        } else {
            i10 = i13;
            i11 = 0;
            i12 = 1;
        }
        int i14 = c1170o.f5464e;
        AbstractC1175t abstractC1175t = this.f5163d;
        C1150d c1150d = null;
        if (i14 == 1) {
            int iMo6377m = abstractC1175t.mo6377m();
            int i15 = Integer.MAX_VALUE;
            while (i11 != i10) {
                C1150d c1150d2 = this.f5162c[i11];
                int iM6102l = c1150d2.m6102l(iMo6377m);
                if (iM6102l < i15) {
                    c1150d = c1150d2;
                    i15 = iM6102l;
                }
                i11 += i12;
            }
            return c1150d;
        }
        int iMo6373i = abstractC1175t.mo6373i();
        int i16 = Integer.MIN_VALUE;
        while (i11 != i10) {
            C1150d c1150d3 = this.f5162c[i11];
            int iM6106p = c1150d3.m6106p(iMo6373i);
            if (iM6106p > i16) {
                c1150d = c1150d3;
                i16 = iM6106p;
            }
            i11 += i12;
        }
        return c1150d;
    }

    /* JADX INFO: renamed from: E */
    public int m6019E() {
        return this.f5161b;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: F */
    public final void m6020F(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iM6062y;
        int iM6062y2 = this.f5169j ? m6062y() : m6061x();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.f5173n.m6071h(i14);
            if (i12 != 1) {
                this.f5173n.m6073j(i10, i11);
            } else if (i12 != 2) {
                this.f5173n.m6074k(i10, i11);
            } else if (i12 == 8) {
                this.f5173n.m6074k(i10, 1);
                this.f5173n.m6073j(i11, 1);
            }
            if (i13 <= iM6062y2) {
                return;
            }
            if (this.f5169j) {
                iM6062y = m6061x();
            } else {
                iM6062y = m6062y();
            }
            if (i14 <= iM6062y) {
                requestLayout();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.f5173n.m6071h(i14);
        if (i12 != 1) {
            this.f5173n.m6073j(i10, i11);
        } else if (i12 != 2) {
            this.f5173n.m6074k(i10, i11);
        } else if (i12 == 8) {
            this.f5173n.m6074k(i10, 1);
            this.f5173n.m6073j(i11, 1);
        }
        if (i13 <= iM6062y2) {
            return;
        }
        if (this.f5169j) {
            iM6062y = m6061x();
        } else {
            iM6062y = m6062y();
        }
        if (i14 <= iM6062y) {
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x0097  */
    /* JADX WARN: Code duplicated, block: B:42:0x009a  */
    /* JADX WARN: Code duplicated, block: B:43:0x009c  */
    /* JADX WARN: Code duplicated, block: B:51:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: G */
    public View m6021G() {
        int i10;
        View childAt;
        boolean z10;
        AbstractC1175t abstractC1175t;
        int iMo6371g;
        int iMo6371g2;
        boolean z11;
        boolean z12;
        int iMo6368d;
        int iMo6368d2;
        int childCount = getChildCount();
        int i11 = childCount - 1;
        BitSet bitSet = new BitSet(this.f5161b);
        bitSet.set(0, this.f5161b, true);
        byte b10 = (this.f5165f == 1 && isLayoutRTL()) ? (byte) 1 : (byte) -1;
        if (this.f5169j) {
            childCount = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < childCount ? 1 : -1;
        while (i11 != childCount) {
            View childAt2 = getChildAt(i11);
            C1149c c1149c = (C1149c) childAt2.getLayoutParams();
            if (!bitSet.get(c1149c.f5199e.f5205e)) {
                if (!c1149c.f5200f && (i10 = i11 + i12) != childCount) {
                    childAt = getChildAt(i10);
                    z10 = this.f5169j;
                    abstractC1175t = this.f5163d;
                    if (z10) {
                        iMo6368d = abstractC1175t.mo6368d(childAt2);
                        iMo6368d2 = this.f5163d.mo6368d(childAt);
                        if (iMo6368d >= iMo6368d2) {
                            if (iMo6368d == iMo6368d2) {
                                if (c1149c.f5199e.f5205e - ((C1149c) childAt.getLayoutParams()).f5199e.f5205e < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (b10 < 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z11 != z12) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo6371g = abstractC1175t.mo6371g(childAt2);
                        iMo6371g2 = this.f5163d.mo6371g(childAt);
                        if (iMo6371g <= iMo6371g2) {
                            if (iMo6371g == iMo6371g2) {
                                if (c1149c.f5199e.f5205e - ((C1149c) childAt.getLayoutParams()).f5199e.f5205e < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (b10 < 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z11 != z12) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!m6049l(c1149c.f5199e)) {
                bitSet.clear(c1149c.f5199e.f5205e);
                if (!c1149c.f5200f) {
                    childAt = getChildAt(i10);
                    z10 = this.f5169j;
                    abstractC1175t = this.f5163d;
                    if (z10) {
                        iMo6368d = abstractC1175t.mo6368d(childAt2);
                        iMo6368d2 = this.f5163d.mo6368d(childAt);
                        if (iMo6368d >= iMo6368d2) {
                            if (iMo6368d == iMo6368d2) {
                                if (c1149c.f5199e.f5205e - ((C1149c) childAt.getLayoutParams()).f5199e.f5205e < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (b10 < 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z11 != z12) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iMo6371g = abstractC1175t.mo6371g(childAt2);
                        iMo6371g2 = this.f5163d.mo6371g(childAt);
                        if (iMo6371g <= iMo6371g2) {
                            if (iMo6371g == iMo6371g2) {
                                if (c1149c.f5199e.f5205e - ((C1149c) childAt.getLayoutParams()).f5199e.f5205e < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (b10 < 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z11 != z12) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return childAt2;
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    public void m6022H() {
        this.f5173n.m6065b();
        requestLayout();
    }

    /* JADX INFO: renamed from: J */
    public final void m6023J(View view, C1149c c1149c, boolean z10) {
        boolean z11 = c1149c.f5200f;
        int i10 = this.f5165f;
        if (z11) {
            if (i10 == 1) {
                m6014I(view, this.f5178s, RecyclerView.AbstractC1134p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c1149c).height, true), z10);
                return;
            } else {
                m6014I(view, RecyclerView.AbstractC1134p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c1149c).width, true), this.f5178s, z10);
                return;
            }
        }
        if (i10 == 1) {
            m6014I(view, RecyclerView.AbstractC1134p.getChildMeasureSpec(this.f5166g, getWidthMode(), 0, ((ViewGroup.MarginLayoutParams) c1149c).width, false), RecyclerView.AbstractC1134p.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom(), ((ViewGroup.MarginLayoutParams) c1149c).height, true), z10);
        } else {
            m6014I(view, RecyclerView.AbstractC1134p.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight(), ((ViewGroup.MarginLayoutParams) c1149c).width, true), RecyclerView.AbstractC1134p.getChildMeasureSpec(this.f5166g, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) c1149c).height, false), z10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    /* JADX INFO: renamed from: K */
    public final void m6024K(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, boolean z10) {
        boolean z11;
        SavedState savedState;
        C1148b c1148b = this.f5180u;
        if (!(this.f5177r == null && this.f5171l == -1) && c1116a0.m5868b() == 0) {
            removeAndRecycleAllViews(c1141w);
            c1148b.m6086c();
            return;
        }
        boolean z12 = (c1148b.f5196e && this.f5171l == -1 && this.f5177r == null) ? false : true;
        if (z12) {
            c1148b.m6086c();
            if (this.f5177r != null) {
                m6043f(c1148b);
            } else {
                resolveShouldLayoutReverse();
                c1148b.f5194c = this.f5169j;
            }
            m6037X(c1116a0, c1148b);
            c1148b.f5196e = true;
        }
        if (this.f5177r == null && this.f5171l == -1 && (c1148b.f5194c != this.f5175p || isLayoutRTL() != this.f5176q)) {
            this.f5173n.m6065b();
            c1148b.f5195d = true;
        }
        if (getChildCount() > 0 && ((savedState = this.f5177r) == null || savedState.mSpanOffsetsSize < 1)) {
            if (c1148b.f5195d) {
                for (int i10 = 0; i10 < this.f5161b; i10++) {
                    this.f5162c[i10].m6095e();
                    int i11 = c1148b.f5193b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f5162c[i10].m6112v(i11);
                    }
                }
            } else if (z12 || this.f5180u.f5197f == null) {
                for (int i12 = 0; i12 < this.f5161b; i12++) {
                    this.f5162c[i12].m6092b(this.f5169j, c1148b.f5193b);
                }
                this.f5180u.m6087d(this.f5162c);
            } else {
                for (int i13 = 0; i13 < this.f5161b; i13++) {
                    C1150d c1150d = this.f5162c[i13];
                    c1150d.m6095e();
                    c1150d.m6112v(this.f5180u.f5197f[i13]);
                }
            }
        }
        detachAndScrapAttachedViews(c1141w);
        this.f5167h.f5460a = false;
        this.f5181v = false;
        m6039Z(this.f5164e.mo6378n());
        m6038Y(c1148b.f5192a, c1116a0);
        if (c1148b.f5194c) {
            m6032S(-1);
            m6053p(c1141w, this.f5167h, c1116a0);
            m6032S(1);
            C1170o c1170o = this.f5167h;
            c1170o.f5462c = c1148b.f5192a + c1170o.f5463d;
            m6053p(c1141w, c1170o, c1116a0);
        } else {
            m6032S(1);
            m6053p(c1141w, this.f5167h, c1116a0);
            m6032S(-1);
            C1170o c1170o2 = this.f5167h;
            c1170o2.f5462c = c1148b.f5192a + c1170o2.f5463d;
            m6053p(c1141w, c1170o2, c1116a0);
        }
        m6031R();
        if (getChildCount() > 0) {
            if (this.f5169j) {
                m6059v(c1141w, c1116a0, true);
                m6060w(c1141w, c1116a0, false);
            } else {
                m6060w(c1141w, c1116a0, true);
                m6059v(c1141w, c1116a0, false);
            }
        }
        if (z10 && !c1116a0.m5871e() && this.f5174o != 0 && getChildCount() > 0 && (this.f5181v || m6021G() != null)) {
            removeCallbacks(this.f5184y);
            z11 = m6048k();
        }
        if (c1116a0.m5871e()) {
            this.f5180u.m6086c();
        }
        this.f5175p = c1148b.f5194c;
        this.f5176q = isLayoutRTL();
        if (z11) {
            this.f5180u.m6086c();
            m6024K(c1141w, c1116a0, false);
        }
    }

    /* JADX INFO: renamed from: L */
    public final boolean m6025L(int i10) {
        if (this.f5165f == 0) {
            return (i10 == -1) != this.f5169j;
        }
        return ((i10 == -1) == this.f5169j) == isLayoutRTL();
    }

    /* JADX INFO: renamed from: M */
    public void m6026M(int i10, RecyclerView.C1116a0 c1116a0) {
        int iM6061x;
        int i11;
        if (i10 > 0) {
            iM6061x = m6062y();
            i11 = 1;
        } else {
            iM6061x = m6061x();
            i11 = -1;
        }
        this.f5167h.f5460a = true;
        m6038Y(iM6061x, c1116a0);
        m6032S(i11);
        C1170o c1170o = this.f5167h;
        c1170o.f5462c = iM6061x + c1170o.f5463d;
        c1170o.f5461b = Math.abs(i10);
    }

    /* JADX INFO: renamed from: N */
    public final void m6027N(View view) {
        for (int i10 = this.f5161b - 1; i10 >= 0; i10--) {
            this.f5162c[i10].m6111u(view);
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m6028O(RecyclerView.C1141w c1141w, C1170o c1170o) {
        if (!c1170o.f5460a || c1170o.f5468i) {
            return;
        }
        int i10 = c1170o.f5461b;
        int i11 = c1170o.f5464e;
        if (i10 == 0) {
            if (i11 == -1) {
                m6029P(c1141w, c1170o.f5466g);
                return;
            } else {
                m6030Q(c1141w, c1170o.f5465f);
                return;
            }
        }
        if (i11 != -1) {
            int iM6016B = m6016B(c1170o.f5466g) - c1170o.f5466g;
            int iMin = c1170o.f5465f;
            if (iM6016B >= 0) {
                iMin += Math.min(iM6016B, c1170o.f5461b);
            }
            m6030Q(c1141w, iMin);
            return;
        }
        int i12 = c1170o.f5465f;
        int iM6015A = i12 - m6015A(i12);
        int iMin2 = c1170o.f5466g;
        if (iM6015A >= 0) {
            iMin2 -= Math.min(iM6015A, c1170o.f5461b);
        }
        m6029P(c1141w, iMin2);
    }

    /* JADX INFO: renamed from: P */
    public final void m6029P(RecyclerView.C1141w c1141w, int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f5163d.mo6371g(childAt) < i10 || this.f5163d.mo6381q(childAt) < i10) {
                return;
            }
            C1149c c1149c = (C1149c) childAt.getLayoutParams();
            if (c1149c.f5200f) {
                for (int i11 = 0; i11 < this.f5161b; i11++) {
                    if (this.f5162c[i11].f5201a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f5161b; i12++) {
                    this.f5162c[i12].m6109s();
                }
            } else if (c1149c.f5199e.f5201a.size() == 1) {
                return;
            } else {
                c1149c.f5199e.m6109s();
            }
            removeAndRecycleView(childAt, c1141w);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m6030Q(RecyclerView.C1141w c1141w, int i10) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f5163d.mo6368d(childAt) > i10 || this.f5163d.mo6380p(childAt) > i10) {
                return;
            }
            C1149c c1149c = (C1149c) childAt.getLayoutParams();
            if (c1149c.f5200f) {
                for (int i11 = 0; i11 < this.f5161b; i11++) {
                    if (this.f5162c[i11].f5201a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f5161b; i12++) {
                    this.f5162c[i12].m6110t();
                }
            } else if (c1149c.f5199e.f5201a.size() == 1) {
                return;
            } else {
                c1149c.f5199e.m6110t();
            }
            removeAndRecycleView(childAt, c1141w);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m6031R() {
        if (this.f5164e.mo6375k() == 1073741824) {
            return;
        }
        int childCount = getChildCount();
        float fMax = LlmConfig.TEMPERATURE_MIN;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            float fMo6369e = this.f5164e.mo6369e(childAt);
            if (fMo6369e >= fMax) {
                if (((C1149c) childAt.getLayoutParams()).m6089h()) {
                    fMo6369e = (fMo6369e * 1.0f) / this.f5161b;
                }
                fMax = Math.max(fMax, fMo6369e);
            }
        }
        int i11 = this.f5166g;
        int iRound = Math.round(fMax * this.f5161b);
        if (this.f5164e.mo6375k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f5164e.mo6378n());
        }
        m6039Z(iRound);
        if (this.f5166g == i11) {
            return;
        }
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt2 = getChildAt(i12);
            C1149c c1149c = (C1149c) childAt2.getLayoutParams();
            if (!c1149c.f5200f) {
                if (isLayoutRTL() && this.f5165f == 1) {
                    int i13 = this.f5161b;
                    int i14 = c1149c.f5199e.f5205e;
                    childAt2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f5166g) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = c1149c.f5199e.f5205e;
                    int i16 = this.f5166g * i15;
                    int i17 = i15 * i11;
                    if (this.f5165f == 1) {
                        childAt2.offsetLeftAndRight(i16 - i17);
                    } else {
                        childAt2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m6032S(int i10) {
        C1170o c1170o = this.f5167h;
        c1170o.f5464e = i10;
        c1170o.f5463d = this.f5169j != (i10 == -1) ? -1 : 1;
    }

    /* JADX INFO: renamed from: T */
    public void m6033T(int i10) {
        assertNotInLayoutOrScroll(null);
        if (i10 != this.f5161b) {
            m6022H();
            this.f5161b = i10;
            this.f5170k = new BitSet(this.f5161b);
            this.f5162c = new C1150d[this.f5161b];
            for (int i11 = 0; i11 < this.f5161b; i11++) {
                this.f5162c[i11] = new C1150d(i11);
            }
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: U */
    public final void m6034U(int i10, int i11) {
        for (int i12 = 0; i12 < this.f5161b; i12++) {
            if (!this.f5162c[i12].f5201a.isEmpty()) {
                m6040a0(this.f5162c[i12], i10, i11);
            }
        }
    }

    /* JADX INFO: renamed from: V */
    public final boolean m6035V(RecyclerView.C1116a0 c1116a0, C1148b c1148b) {
        c1148b.f5192a = this.f5175p ? m6058u(c1116a0.m5868b()) : m6054q(c1116a0.m5868b());
        c1148b.f5193b = Integer.MIN_VALUE;
        return true;
    }

    /* JADX INFO: renamed from: W */
    public boolean m6036W(RecyclerView.C1116a0 c1116a0, C1148b c1148b) {
        int i10;
        if (!c1116a0.m5871e() && (i10 = this.f5171l) != -1) {
            if (i10 >= 0 && i10 < c1116a0.m5868b()) {
                SavedState savedState = this.f5177r;
                if (savedState == null || savedState.mAnchorPosition == -1 || savedState.mSpanOffsetsSize < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.f5171l);
                    if (viewFindViewByPosition != null) {
                        c1148b.f5192a = this.f5169j ? m6062y() : m6061x();
                        if (this.f5172m != Integer.MIN_VALUE) {
                            boolean z10 = c1148b.f5194c;
                            AbstractC1175t abstractC1175t = this.f5163d;
                            if (z10) {
                                c1148b.f5193b = (abstractC1175t.mo6373i() - this.f5172m) - this.f5163d.mo6368d(viewFindViewByPosition);
                            } else {
                                c1148b.f5193b = (abstractC1175t.mo6377m() + this.f5172m) - this.f5163d.mo6371g(viewFindViewByPosition);
                            }
                            return true;
                        }
                        if (this.f5163d.mo6369e(viewFindViewByPosition) > this.f5163d.mo6378n()) {
                            boolean z11 = c1148b.f5194c;
                            AbstractC1175t abstractC1175t2 = this.f5163d;
                            c1148b.f5193b = z11 ? abstractC1175t2.mo6373i() : abstractC1175t2.mo6377m();
                            return true;
                        }
                        int iMo6371g = this.f5163d.mo6371g(viewFindViewByPosition) - this.f5163d.mo6377m();
                        if (iMo6371g < 0) {
                            c1148b.f5193b = -iMo6371g;
                            return true;
                        }
                        int iMo6373i = this.f5163d.mo6373i() - this.f5163d.mo6368d(viewFindViewByPosition);
                        if (iMo6373i < 0) {
                            c1148b.f5193b = iMo6373i;
                            return true;
                        }
                        c1148b.f5193b = Integer.MIN_VALUE;
                    } else {
                        int i11 = this.f5171l;
                        c1148b.f5192a = i11;
                        int i12 = this.f5172m;
                        if (i12 == Integer.MIN_VALUE) {
                            c1148b.f5194c = m6047j(i11) == 1;
                            c1148b.m6084a();
                        } else {
                            c1148b.m6085b(i12);
                        }
                        c1148b.f5195d = true;
                    }
                } else {
                    c1148b.f5193b = Integer.MIN_VALUE;
                    c1148b.f5192a = this.f5171l;
                }
                return true;
            }
            this.f5171l = -1;
            this.f5172m = Integer.MIN_VALUE;
        }
        return false;
    }

    /* JADX INFO: renamed from: X */
    public void m6037X(RecyclerView.C1116a0 c1116a0, C1148b c1148b) {
        if (m6036W(c1116a0, c1148b) || m6035V(c1116a0, c1148b)) {
            return;
        }
        c1148b.m6084a();
        c1148b.f5192a = 0;
    }

    /* JADX INFO: renamed from: Y */
    public final void m6038Y(int i10, RecyclerView.C1116a0 c1116a0) {
        int iMo6378n;
        int iMo6378n2;
        int iM5869c;
        C1170o c1170o = this.f5167h;
        boolean z10 = false;
        c1170o.f5461b = 0;
        c1170o.f5462c = i10;
        if (!isSmoothScrolling() || (iM5869c = c1116a0.m5869c()) == -1) {
            iMo6378n = 0;
            iMo6378n2 = 0;
        } else {
            boolean z11 = this.f5169j;
            boolean z12 = iM5869c < i10;
            AbstractC1175t abstractC1175t = this.f5163d;
            if (z11 == z12) {
                iMo6378n = abstractC1175t.mo6378n();
                iMo6378n2 = 0;
            } else {
                iMo6378n2 = abstractC1175t.mo6378n();
                iMo6378n = 0;
            }
        }
        boolean clipToPadding = getClipToPadding();
        C1170o c1170o2 = this.f5167h;
        if (clipToPadding) {
            c1170o2.f5465f = this.f5163d.mo6377m() - iMo6378n2;
            this.f5167h.f5466g = this.f5163d.mo6373i() + iMo6378n;
        } else {
            c1170o2.f5466g = this.f5163d.mo6372h() + iMo6378n;
            this.f5167h.f5465f = -iMo6378n2;
        }
        C1170o c1170o3 = this.f5167h;
        c1170o3.f5467h = false;
        c1170o3.f5460a = true;
        if (this.f5163d.mo6375k() == 0 && this.f5163d.mo6372h() == 0) {
            z10 = true;
        }
        c1170o3.f5468i = z10;
    }

    /* JADX INFO: renamed from: Z */
    public void m6039Z(int i10) {
        this.f5166g = i10 / this.f5161b;
        this.f5178s = View.MeasureSpec.makeMeasureSpec(i10, this.f5164e.mo6375k());
    }

    /* JADX INFO: renamed from: a0 */
    public final void m6040a0(C1150d c1150d, int i10, int i11) {
        int iM6100j = c1150d.m6100j();
        if (i10 == -1) {
            if (c1150d.m6105o() + iM6100j <= i11) {
                this.f5170k.set(c1150d.f5205e, false);
            }
        } else if (c1150d.m6101k() - iM6100j >= i11) {
            this.f5170k.set(c1150d.f5205e, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void assertNotInLayoutOrScroll(String str) {
        if (this.f5177r == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final int m6041b0(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollHorizontally() {
        return this.f5165f == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean canScrollVertically() {
        return this.f5165f == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean checkLayoutParams(RecyclerView.C1135q c1135q) {
        return c1135q instanceof C1149c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.C1116a0 c1116a0, RecyclerView.AbstractC1134p.c cVar) {
        int iM6102l;
        int iM6106p;
        if (this.f5165f != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        m6026M(i10, c1116a0);
        int[] iArr = this.f5183x;
        if (iArr == null || iArr.length < this.f5161b) {
            this.f5183x = new int[this.f5161b];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f5161b; i13++) {
            C1170o c1170o = this.f5167h;
            if (c1170o.f5463d == -1) {
                iM6102l = c1170o.f5465f;
                iM6106p = this.f5162c[i13].m6106p(iM6102l);
            } else {
                iM6102l = this.f5162c[i13].m6102l(c1170o.f5466g);
                iM6106p = this.f5167h.f5466g;
            }
            int i14 = iM6102l - iM6106p;
            if (i14 >= 0) {
                this.f5183x[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f5183x, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f5167h.m6355a(c1116a0); i15++) {
            cVar.mo5945a(this.f5167h.f5462c, this.f5183x[i15]);
            C1170o c1170o2 = this.f5167h;
            c1170o2.f5462c += c1170o2.f5463d;
        }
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

    public final int computeScrollExtent(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C1152a0.m6140a(c1116a0, this.f5163d, m6056s(!this.f5182w), m6055r(!this.f5182w), this, this.f5182w);
    }

    public final int computeScrollOffset(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C1152a0.m6141b(c1116a0, this.f5163d, m6056s(!this.f5182w), m6055r(!this.f5182w), this, this.f5182w, this.f5169j);
    }

    public final int computeScrollRange(RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0) {
            return 0;
        }
        return C1152a0.m6142c(c1116a0, this.f5163d, m6056s(!this.f5182w), m6055r(!this.f5182w), this, this.f5182w);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1144z.b
    public PointF computeScrollVectorForPosition(int i10) {
        int iM6047j = m6047j(i10);
        PointF pointF = new PointF();
        if (iM6047j == 0) {
            return null;
        }
        if (this.f5165f == 0) {
            pointF.x = iM6047j;
            pointF.y = LlmConfig.TEMPERATURE_MIN;
            return pointF;
        }
        pointF.x = LlmConfig.TEMPERATURE_MIN;
        pointF.y = iM6047j;
        return pointF;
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

    /* JADX INFO: renamed from: e */
    public final void m6042e(View view) {
        for (int i10 = this.f5161b - 1; i10 >= 0; i10--) {
            this.f5162c[i10].m6091a(view);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6043f(C1148b c1148b) {
        SavedState savedState = this.f5177r;
        int i10 = savedState.mSpanOffsetsSize;
        if (i10 > 0) {
            if (i10 == this.f5161b) {
                for (int i11 = 0; i11 < this.f5161b; i11++) {
                    this.f5162c[i11].m6095e();
                    SavedState savedState2 = this.f5177r;
                    int iMo6373i = savedState2.mSpanOffsets[i11];
                    if (iMo6373i != Integer.MIN_VALUE) {
                        boolean z10 = savedState2.mAnchorLayoutFromEnd;
                        AbstractC1175t abstractC1175t = this.f5163d;
                        iMo6373i += z10 ? abstractC1175t.mo6373i() : abstractC1175t.mo6377m();
                    }
                    this.f5162c[i11].m6112v(iMo6373i);
                }
            } else {
                savedState.invalidateSpanInfo();
                SavedState savedState3 = this.f5177r;
                savedState3.mAnchorPosition = savedState3.mVisibleAnchorPosition;
            }
        }
        SavedState savedState4 = this.f5177r;
        this.f5176q = savedState4.mLastLayoutRTL;
        setReverseLayout(savedState4.mReverseLayout);
        resolveShouldLayoutReverse();
        SavedState savedState5 = this.f5177r;
        int i12 = savedState5.mAnchorPosition;
        if (i12 != -1) {
            this.f5171l = i12;
            c1148b.f5194c = savedState5.mAnchorLayoutFromEnd;
        } else {
            c1148b.f5194c = this.f5169j;
        }
        if (savedState5.mSpanLookupSize > 1) {
            LazySpanLookup lazySpanLookup = this.f5173n;
            lazySpanLookup.f5185a = savedState5.mSpanLookup;
            lazySpanLookup.f5186b = savedState5.mFullSpanItems;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m6044g() {
        int iM6102l = this.f5162c[0].m6102l(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f5161b; i10++) {
            if (this.f5162c[i10].m6102l(Integer.MIN_VALUE) != iM6102l) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateDefaultLayoutParams() {
        return this.f5165f == 0 ? new C1149c(-2, -1) : new C1149c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C1149c((ViewGroup.MarginLayoutParams) layoutParams) : new C1149c(layoutParams);
    }

    public int getOrientation() {
        return this.f5165f;
    }

    public boolean getReverseLayout() {
        return this.f5168i;
    }

    /* JADX INFO: renamed from: h */
    public boolean m6045h() {
        int iM6106p = this.f5162c[0].m6106p(Integer.MIN_VALUE);
        for (int i10 = 1; i10 < this.f5161b; i10++) {
            if (this.f5162c[i10].m6106p(Integer.MIN_VALUE) != iM6106p) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m6046i(View view, C1149c c1149c, C1170o c1170o) {
        if (c1170o.f5464e == 1) {
            if (c1149c.f5200f) {
                m6042e(view);
                return;
            } else {
                c1149c.f5199e.m6091a(view);
                return;
            }
        }
        if (c1149c.f5200f) {
            m6027N(view);
        } else {
            c1149c.f5199e.m6111u(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean isAutoMeasureEnabled() {
        return this.f5174o != 0;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: j */
    public final int m6047j(int i10) {
        if (getChildCount() == 0) {
            return this.f5169j ? 1 : -1;
        }
        return (i10 < m6061x()) != this.f5169j ? -1 : 1;
    }

    /* JADX INFO: renamed from: k */
    public boolean m6048k() {
        int iM6061x;
        int iM6062y;
        if (getChildCount() == 0 || this.f5174o == 0 || !isAttachedToWindow()) {
            return false;
        }
        if (this.f5169j) {
            iM6061x = m6062y();
            iM6062y = m6061x();
        } else {
            iM6061x = m6061x();
            iM6062y = m6062y();
        }
        if (iM6061x == 0 && m6021G() != null) {
            this.f5173n.m6065b();
            requestSimpleAnimationsInNextLayout();
            requestLayout();
            return true;
        }
        if (!this.f5181v) {
            return false;
        }
        int i10 = this.f5169j ? -1 : 1;
        int i11 = iM6062y + 1;
        LazySpanLookup.FullSpanItem fullSpanItemM6068e = this.f5173n.m6068e(iM6061x, i11, i10, true);
        if (fullSpanItemM6068e == null) {
            this.f5181v = false;
            this.f5173n.m6067d(i11);
            return false;
        }
        LazySpanLookup.FullSpanItem fullSpanItemM6068e2 = this.f5173n.m6068e(iM6061x, fullSpanItemM6068e.f5187a, i10 * (-1), true);
        LazySpanLookup lazySpanLookup = this.f5173n;
        if (fullSpanItemM6068e2 == null) {
            lazySpanLookup.m6067d(fullSpanItemM6068e.f5187a);
        } else {
            lazySpanLookup.m6067d(fullSpanItemM6068e2.f5187a + 1);
        }
        requestSimpleAnimationsInNextLayout();
        requestLayout();
        return true;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m6049l(C1150d c1150d) {
        boolean z10;
        if (!this.f5169j) {
            if (c1150d.m6105o() > this.f5163d.mo6377m()) {
                z10 = c1150d.m6104n(c1150d.f5201a.get(0)).f5200f;
                return !z10;
            }
            return false;
        }
        if (c1150d.m6101k() < this.f5163d.mo6373i()) {
            ArrayList<View> arrayList = c1150d.f5201a;
            z10 = c1150d.m6104n(arrayList.get(arrayList.size() - 1)).f5200f;
            return !z10;
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final LazySpanLookup.FullSpanItem m6050m(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f5189c = new int[this.f5161b];
        for (int i11 = 0; i11 < this.f5161b; i11++) {
            fullSpanItem.f5189c[i11] = i10 - this.f5162c[i11].m6102l(i10);
        }
        return fullSpanItem;
    }

    /* JADX INFO: renamed from: n */
    public final LazySpanLookup.FullSpanItem m6051n(int i10) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f5189c = new int[this.f5161b];
        for (int i11 = 0; i11 < this.f5161b; i11++) {
            fullSpanItem.f5189c[i11] = this.f5162c[i11].m6106p(i10) - i10;
        }
        return fullSpanItem;
    }

    /* JADX INFO: renamed from: o */
    public final void m6052o() {
        this.f5163d = AbstractC1175t.m6366b(this, this.f5165f);
        this.f5164e = AbstractC1175t.m6366b(this, 1 - this.f5165f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.f5161b; i11++) {
            this.f5162c[i11].m6108r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.f5161b; i11++) {
            this.f5162c[i11].m6108r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onAdapterChanged(RecyclerView.AbstractC1126h abstractC1126h, RecyclerView.AbstractC1126h abstractC1126h2) {
        this.f5173n.m6065b();
        for (int i10 = 0; i10 < this.f5161b; i10++) {
            this.f5162c[i10].m6095e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C1141w c1141w) {
        super.onDetachedFromWindow(recyclerView, c1141w);
        removeCallbacks(this.f5184y);
        for (int i10 = 0; i10 < this.f5161b; i10++) {
            this.f5162c[i10].m6095e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public View onFocusSearchFailed(View view, int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        View viewFindContainingItemView;
        View viewM6103m;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        int iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i10);
        if (iConvertFocusDirectionToLayoutDirection == Integer.MIN_VALUE) {
            return null;
        }
        C1149c c1149c = (C1149c) viewFindContainingItemView.getLayoutParams();
        boolean z10 = c1149c.f5200f;
        C1150d c1150d = c1149c.f5199e;
        int iM6062y = iConvertFocusDirectionToLayoutDirection == 1 ? m6062y() : m6061x();
        m6038Y(iM6062y, c1116a0);
        m6032S(iConvertFocusDirectionToLayoutDirection);
        C1170o c1170o = this.f5167h;
        c1170o.f5462c = c1170o.f5463d + iM6062y;
        c1170o.f5461b = (int) (this.f5163d.mo6378n() * 0.33333334f);
        C1170o c1170o2 = this.f5167h;
        c1170o2.f5467h = true;
        c1170o2.f5460a = false;
        m6053p(c1141w, c1170o2, c1116a0);
        this.f5175p = this.f5169j;
        if (!z10 && (viewM6103m = c1150d.m6103m(iM6062y, iConvertFocusDirectionToLayoutDirection)) != null && viewM6103m != viewFindContainingItemView) {
            return viewM6103m;
        }
        if (m6025L(iConvertFocusDirectionToLayoutDirection)) {
            for (int i11 = this.f5161b - 1; i11 >= 0; i11--) {
                View viewM6103m2 = this.f5162c[i11].m6103m(iM6062y, iConvertFocusDirectionToLayoutDirection);
                if (viewM6103m2 != null && viewM6103m2 != viewFindContainingItemView) {
                    return viewM6103m2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f5161b; i12++) {
                View viewM6103m3 = this.f5162c[i12].m6103m(iM6062y, iConvertFocusDirectionToLayoutDirection);
                if (viewM6103m3 != null && viewM6103m3 != viewFindContainingItemView) {
                    return viewM6103m3;
                }
            }
        }
        boolean z11 = (this.f5168i ^ true) == (iConvertFocusDirectionToLayoutDirection == -1);
        if (!z10) {
            View viewFindViewByPosition = findViewByPosition(z11 ? c1150d.m6096f() : c1150d.m6097g());
            if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
                return viewFindViewByPosition;
            }
        }
        if (m6025L(iConvertFocusDirectionToLayoutDirection)) {
            for (int i13 = this.f5161b - 1; i13 >= 0; i13--) {
                if (i13 != c1150d.f5205e) {
                    C1150d[] c1150dArr = this.f5162c;
                    View viewFindViewByPosition2 = findViewByPosition(z11 ? c1150dArr[i13].m6096f() : c1150dArr[i13].m6097g());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f5161b; i14++) {
                C1150d[] c1150dArr2 = this.f5162c;
                View viewFindViewByPosition3 = findViewByPosition(z11 ? c1150dArr2[i14].m6096f() : c1150dArr2[i14].m6097g());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewM6056s = m6056s(false);
            View viewM6055r = m6055r(false);
            if (viewM6056s == null || viewM6055r == null) {
                return;
            }
            int position = getPosition(viewM6056s);
            int position2 = getPosition(viewM6055r);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        m6020F(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsChanged(RecyclerView recyclerView) {
        this.f5173n.m6065b();
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        m6020F(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        m6020F(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        m6020F(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutChildren(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        m6024K(c1141w, c1116a0, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onLayoutCompleted(RecyclerView.C1116a0 c1116a0) {
        super.onLayoutCompleted(c1116a0);
        this.f5171l = -1;
        this.f5172m = Integer.MIN_VALUE;
        this.f5177r = null;
        this.f5180u.m6086c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            this.f5177r = savedState;
            if (this.f5171l != -1) {
                savedState.invalidateAnchorPositionInfo();
                this.f5177r.invalidateSpanInfo();
            }
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public Parcelable onSaveInstanceState() {
        int iM6106p;
        int iMo6377m;
        int[] iArr;
        if (this.f5177r != null) {
            return new SavedState(this.f5177r);
        }
        SavedState savedState = new SavedState();
        savedState.mReverseLayout = this.f5168i;
        savedState.mAnchorLayoutFromEnd = this.f5175p;
        savedState.mLastLayoutRTL = this.f5176q;
        LazySpanLookup lazySpanLookup = this.f5173n;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f5185a) == null) {
            savedState.mSpanLookupSize = 0;
        } else {
            savedState.mSpanLookup = iArr;
            savedState.mSpanLookupSize = iArr.length;
            savedState.mFullSpanItems = lazySpanLookup.f5186b;
        }
        if (getChildCount() <= 0) {
            savedState.mAnchorPosition = -1;
            savedState.mVisibleAnchorPosition = -1;
            savedState.mSpanOffsetsSize = 0;
            return savedState;
        }
        savedState.mAnchorPosition = this.f5175p ? m6062y() : m6061x();
        savedState.mVisibleAnchorPosition = m6057t();
        int i10 = this.f5161b;
        savedState.mSpanOffsetsSize = i10;
        savedState.mSpanOffsets = new int[i10];
        for (int i11 = 0; i11 < this.f5161b; i11++) {
            boolean z10 = this.f5175p;
            C1150d[] c1150dArr = this.f5162c;
            if (z10) {
                iM6106p = c1150dArr[i11].m6102l(Integer.MIN_VALUE);
                if (iM6106p != Integer.MIN_VALUE) {
                    iMo6377m = this.f5163d.mo6373i();
                    iM6106p -= iMo6377m;
                }
            } else {
                iM6106p = c1150dArr[i11].m6106p(Integer.MIN_VALUE);
                if (iM6106p != Integer.MIN_VALUE) {
                    iMo6377m = this.f5163d.mo6377m();
                    iM6106p -= iMo6377m;
                }
            }
            savedState.mSpanOffsets[i11] = iM6106p;
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            m6048k();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: p */
    public final int m6053p(RecyclerView.C1141w c1141w, C1170o c1170o, RecyclerView.C1116a0 c1116a0) {
        int i10;
        int iM6063z;
        C1150d c1150dM6018D;
        int iM6017C;
        int iMo6369e;
        int iMo6377m;
        int iMo6369e2;
        ?? r10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r11 = 0;
        staggeredGridLayoutManager.f5170k.set(0, staggeredGridLayoutManager.f5161b, true);
        if (staggeredGridLayoutManager.f5167h.f5468i) {
            i10 = c1170o.f5464e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i10 = c1170o.f5464e == 1 ? c1170o.f5466g + c1170o.f5461b : c1170o.f5465f - c1170o.f5461b;
        }
        int i11 = i10;
        staggeredGridLayoutManager.m6034U(c1170o.f5464e, i11);
        boolean z10 = staggeredGridLayoutManager.f5169j;
        AbstractC1175t abstractC1175t = staggeredGridLayoutManager.f5163d;
        int iMo6373i = z10 ? abstractC1175t.mo6373i() : abstractC1175t.mo6377m();
        boolean z11 = false;
        ?? r12 = staggeredGridLayoutManager;
        while (c1170o.m6355a(c1116a0) && (r12.f5167h.f5468i || !r12.f5170k.isEmpty())) {
            View viewM6356b = c1170o.m6356b(c1141w);
            C1149c c1149c = (C1149c) viewM6356b.getLayoutParams();
            int iM5947b = c1149c.m5947b();
            int iM6070g = r12.f5173n.m6070g(iM5947b);
            ?? r13 = iM6070g == -1 ? 1 : r11;
            if (r13 != 0) {
                c1150dM6018D = c1149c.f5200f ? r12.f5162c[r11] : r12.m6018D(c1170o);
                r12.f5173n.m6077n(iM5947b, c1150dM6018D);
            } else {
                c1150dM6018D = r12.f5162c[iM6070g];
            }
            C1150d c1150d = c1150dM6018D;
            c1149c.f5199e = c1150d;
            if (c1170o.f5464e == 1) {
                r12.addView(viewM6356b);
            } else {
                r12.addView(viewM6356b, r11);
            }
            r12.m6023J(viewM6356b, c1149c, r11);
            int i12 = c1170o.f5464e;
            boolean z12 = c1149c.f5200f;
            if (i12 == 1) {
                iMo6369e = z12 ? r12.m6063z(iMo6373i) : c1150d.m6102l(iMo6373i);
                iM6017C = r12.f5163d.mo6369e(viewM6356b) + iMo6369e;
                if (r13 != 0 && c1149c.f5200f) {
                    LazySpanLookup.FullSpanItem fullSpanItemM6050m = r12.m6050m(iMo6369e);
                    fullSpanItemM6050m.f5188b = -1;
                    fullSpanItemM6050m.f5187a = iM5947b;
                    r12.f5173n.m6064a(fullSpanItemM6050m);
                }
            } else {
                iM6017C = z12 ? r12.m6017C(iMo6373i) : c1150d.m6106p(iMo6373i);
                iMo6369e = iM6017C - r12.f5163d.mo6369e(viewM6356b);
                if (r13 != 0 && c1149c.f5200f) {
                    LazySpanLookup.FullSpanItem fullSpanItemM6051n = r12.m6051n(iM6017C);
                    fullSpanItemM6051n.f5188b = 1;
                    fullSpanItemM6051n.f5187a = iM5947b;
                    r12.f5173n.m6064a(fullSpanItemM6051n);
                }
            }
            if (c1149c.f5200f && c1170o.f5463d == -1) {
                if (r13 != 0) {
                    r12.f5181v = true;
                } else {
                    if (!(c1170o.f5464e == 1 ? r12.m6044g() : r12.m6045h())) {
                        LazySpanLookup.FullSpanItem fullSpanItemM6069f = r12.f5173n.m6069f(iM5947b);
                        if (fullSpanItemM6069f != null) {
                            fullSpanItemM6069f.f5190d = true;
                        }
                        r12.f5181v = true;
                    }
                }
            }
            r12.m6046i(viewM6356b, c1149c, c1170o);
            if (r12.isLayoutRTL() && r12.f5165f == 1) {
                boolean z13 = c1149c.f5200f;
                AbstractC1175t abstractC1175t2 = r12.f5164e;
                iMo6369e2 = z13 ? abstractC1175t2.mo6373i() : abstractC1175t2.mo6373i() - (((r12.f5161b - 1) - c1150d.f5205e) * r12.f5166g);
                iMo6377m = iMo6369e2 - r12.f5164e.mo6369e(viewM6356b);
            } else {
                iMo6377m = c1149c.f5200f ? r12.f5164e.mo6377m() : (c1150d.f5205e * r12.f5166g) + r12.f5164e.mo6377m();
                iMo6369e2 = r12.f5164e.mo6369e(viewM6356b) + iMo6377m;
            }
            int i13 = iMo6369e2;
            int i14 = iMo6377m;
            if (r12.f5165f == 1) {
                r12.layoutDecoratedWithMargins(viewM6356b, i14, iMo6369e, i13, iM6017C);
                r10 = this;
            } else {
                r12.layoutDecoratedWithMargins(viewM6356b, iMo6369e, i14, iM6017C, i13);
                r10 = r12;
            }
            boolean z14 = c1149c.f5200f;
            C1170o c1170o2 = r10.f5167h;
            if (z14) {
                r10.m6034U(c1170o2.f5464e, i11);
            } else {
                r10.m6040a0(c1150d, c1170o2.f5464e, i11);
            }
            r10.m6028O(c1141w, r10.f5167h);
            if (r10.f5167h.f5467h && viewM6356b.hasFocusable()) {
                boolean z15 = c1149c.f5200f;
                BitSet bitSet = r10.f5170k;
                if (z15) {
                    bitSet.clear();
                } else {
                    bitSet.set(c1150d.f5205e, false);
                }
            }
            z11 = true;
            r11 = 0;
            r12 = r10;
        }
        if (!z11) {
            r12.m6028O(c1141w, r12.f5167h);
        }
        int i15 = r12.f5167h.f5464e;
        AbstractC1175t abstractC1175t3 = r12.f5163d;
        if (i15 == -1) {
            iM6063z = r12.f5163d.mo6377m() - r12.m6017C(abstractC1175t3.mo6377m());
        } else {
            iM6063z = r12.m6063z(abstractC1175t3.mo6373i()) - r12.f5163d.mo6373i();
        }
        if (iM6063z > 0) {
            return Math.min(c1170o.f5461b, iM6063z);
        }
        return 0;
    }

    /* JADX INFO: renamed from: q */
    public final int m6054q(int i10) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            int position = getPosition(getChildAt(i11));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: r */
    public View m6055r(boolean z10) {
        int iMo6377m = this.f5163d.mo6377m();
        int iMo6373i = this.f5163d.mo6373i();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iMo6371g = this.f5163d.mo6371g(childAt);
            int iMo6368d = this.f5163d.mo6368d(childAt);
            if (iMo6368d > iMo6377m && iMo6371g < iMo6373i) {
                if (iMo6368d <= iMo6373i || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void resolveShouldLayoutReverse() {
        if (this.f5165f == 1 || !isLayoutRTL()) {
            this.f5169j = this.f5168i;
        } else {
            this.f5169j = !this.f5168i;
        }
    }

    /* JADX INFO: renamed from: s */
    public View m6056s(boolean z10) {
        int iMo6377m = this.f5163d.mo6377m();
        int iMo6373i = this.f5163d.mo6373i();
        int childCount = getChildCount();
        View view = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int iMo6371g = this.f5163d.mo6371g(childAt);
            if (this.f5163d.mo6368d(childAt) > iMo6377m && iMo6371g < iMo6373i) {
                if (iMo6371g >= iMo6377m || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public int scrollBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        m6026M(i10, c1116a0);
        int iM6053p = m6053p(c1141w, this.f5167h, c1116a0);
        if (this.f5167h.f5461b >= iM6053p) {
            i10 = i10 < 0 ? -iM6053p : iM6053p;
        }
        this.f5163d.mo6382r(-i10);
        this.f5175p = this.f5169j;
        C1170o c1170o = this.f5167h;
        c1170o.f5461b = 0;
        m6028O(c1141w, c1170o);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollHorizontallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        return scrollBy(i10, c1141w, c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void scrollToPosition(int i10) {
        SavedState savedState = this.f5177r;
        if (savedState != null && savedState.mAnchorPosition != i10) {
            savedState.invalidateAnchorPositionInfo();
        }
        this.f5171l = i10;
        this.f5172m = Integer.MIN_VALUE;
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i10, int i11) {
        SavedState savedState = this.f5177r;
        if (savedState != null) {
            savedState.invalidateAnchorPositionInfo();
        }
        this.f5171l = i10;
        this.f5172m = i11;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public int scrollVerticallyBy(int i10, RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0) {
        return scrollBy(i10, c1141w, c1116a0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void setMeasuredDimension(Rect rect, int i10, int i11) {
        int iChooseSize;
        int iChooseSize2;
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (this.f5165f == 1) {
            iChooseSize2 = RecyclerView.AbstractC1134p.chooseSize(i11, rect.height() + paddingTop, getMinimumHeight());
            iChooseSize = RecyclerView.AbstractC1134p.chooseSize(i10, (this.f5166g * this.f5161b) + paddingLeft, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.AbstractC1134p.chooseSize(i10, rect.width() + paddingLeft, getMinimumWidth());
            iChooseSize2 = RecyclerView.AbstractC1134p.chooseSize(i11, (this.f5166g * this.f5161b) + paddingTop, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    public void setOrientation(int i10) {
        if (i10 != 0 && i10 != 1) {
            C16412h0.m82600a("invalid orientation.");
            return;
        }
        assertNotInLayoutOrScroll(null);
        if (i10 == this.f5165f) {
            return;
        }
        this.f5165f = i10;
        AbstractC1175t abstractC1175t = this.f5163d;
        this.f5163d = this.f5164e;
        this.f5164e = abstractC1175t;
        requestLayout();
    }

    public void setReverseLayout(boolean z10) {
        assertNotInLayoutOrScroll(null);
        SavedState savedState = this.f5177r;
        if (savedState != null && savedState.mReverseLayout != z10) {
            savedState.mReverseLayout = z10;
        }
        this.f5168i = z10;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C1116a0 c1116a0, int i10) {
        C1171p c1171p = new C1171p(recyclerView.getContext());
        c1171p.setTargetPosition(i10);
        startSmoothScroll(c1171p);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public boolean supportsPredictiveItemAnimations() {
        return this.f5177r == null;
    }

    /* JADX INFO: renamed from: t */
    public int m6057t() {
        View viewM6055r = this.f5169j ? m6055r(true) : m6056s(true);
        if (viewM6055r == null) {
            return -1;
        }
        return getPosition(viewM6055r);
    }

    /* JADX INFO: renamed from: u */
    public final int m6058u(int i10) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            int position = getPosition(getChildAt(childCount));
            if (position >= 0 && position < i10) {
                return position;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: v */
    public final void m6059v(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, boolean z10) {
        int iMo6373i;
        int iM6063z = m6063z(Integer.MIN_VALUE);
        if (iM6063z != Integer.MIN_VALUE && (iMo6373i = this.f5163d.mo6373i() - iM6063z) > 0) {
            int i10 = iMo6373i - (-scrollBy(-iMo6373i, c1141w, c1116a0));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f5163d.mo6382r(i10);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m6060w(RecyclerView.C1141w c1141w, RecyclerView.C1116a0 c1116a0, boolean z10) {
        int iMo6377m;
        int iM6017C = m6017C(Integer.MAX_VALUE);
        if (iM6017C != Integer.MAX_VALUE && (iMo6377m = iM6017C - this.f5163d.mo6377m()) > 0) {
            int iScrollBy = iMo6377m - scrollBy(iMo6377m, c1141w, c1116a0);
            if (!z10 || iScrollBy <= 0) {
                return;
            }
            this.f5163d.mo6382r(-iScrollBy);
        }
    }

    /* JADX INFO: renamed from: x */
    public int m6061x() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    /* JADX INFO: renamed from: y */
    public int m6062y() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    /* JADX INFO: renamed from: z */
    public final int m6063z(int i10) {
        int iM6102l = this.f5162c[0].m6102l(i10);
        for (int i11 = 1; i11 < this.f5161b; i11++) {
            int iM6102l2 = this.f5162c[i11].m6102l(i10);
            if (iM6102l2 > iM6102l) {
                iM6102l = iM6102l2;
            }
        }
        return iM6102l;
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$c */
    public static class C1149c extends RecyclerView.C1135q {

        /* JADX INFO: renamed from: e */
        public C1150d f5199e;

        /* JADX INFO: renamed from: f */
        public boolean f5200f;

        public C1149c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* JADX INFO: renamed from: g */
        public final int m6088g() {
            C1150d c1150d = this.f5199e;
            if (c1150d == null) {
                return -1;
            }
            return c1150d.f5205e;
        }

        /* JADX INFO: renamed from: h */
        public boolean m6089h() {
            return this.f5200f;
        }

        /* JADX INFO: renamed from: i */
        public void m6090i(boolean z10) {
            this.f5200f = z10;
        }

        public C1149c(int i10, int i11) {
            super(i10, i11);
        }

        public C1149c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public C1149c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1134p
    public RecyclerView.C1135q generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new C1149c(context, attributeSet);
    }

    public static class LazySpanLookup {

        /* JADX INFO: renamed from: a */
        public int[] f5185a;

        /* JADX INFO: renamed from: b */
        public List<FullSpanItem> f5186b;

        /* JADX INFO: renamed from: a */
        public void m6064a(FullSpanItem fullSpanItem) {
            if (this.f5186b == null) {
                this.f5186b = new ArrayList();
            }
            int size = this.f5186b.size();
            int i10 = 0;
            while (true) {
                List<FullSpanItem> list = this.f5186b;
                if (i10 >= size) {
                    list.add(fullSpanItem);
                    return;
                }
                FullSpanItem fullSpanItem2 = list.get(i10);
                if (fullSpanItem2.f5187a == fullSpanItem.f5187a) {
                    this.f5186b.remove(i10);
                }
                if (fullSpanItem2.f5187a >= fullSpanItem.f5187a) {
                    this.f5186b.add(i10, fullSpanItem);
                    return;
                }
                i10++;
            }
        }

        /* JADX INFO: renamed from: b */
        public void m6065b() {
            int[] iArr = this.f5185a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5186b = null;
        }

        /* JADX INFO: renamed from: c */
        public void m6066c(int i10) {
            int[] iArr = this.f5185a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f5185a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[m6078o(i10)];
                this.f5185a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f5185a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX INFO: renamed from: d */
        public int m6067d(int i10) {
            List<FullSpanItem> list = this.f5186b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (this.f5186b.get(size).f5187a >= i10) {
                        this.f5186b.remove(size);
                    }
                }
            }
            return m6071h(i10);
        }

        /* JADX INFO: renamed from: e */
        public FullSpanItem m6068e(int i10, int i11, int i12, boolean z10) {
            List<FullSpanItem> list = this.f5186b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                FullSpanItem fullSpanItem = this.f5186b.get(i13);
                int i14 = fullSpanItem.f5187a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || fullSpanItem.f5188b == i12 || (z10 && fullSpanItem.f5190d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        public FullSpanItem m6069f(int i10) {
            List<FullSpanItem> list = this.f5186b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f5186b.get(size);
                if (fullSpanItem.f5187a == i10) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public int m6070g(int i10) {
            int[] iArr = this.f5185a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        /* JADX INFO: renamed from: h */
        public int m6071h(int i10) {
            int[] iArr = this.f5185a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int iM6072i = m6072i(i10);
            int[] iArr2 = this.f5185a;
            if (iM6072i == -1) {
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f5185a.length;
            }
            int iMin = Math.min(iM6072i + 1, iArr2.length);
            Arrays.fill(this.f5185a, i10, iMin, -1);
            return iMin;
        }

        /* JADX INFO: renamed from: i */
        public final int m6072i(int i10) {
            if (this.f5186b == null) {
                return -1;
            }
            FullSpanItem fullSpanItemM6069f = m6069f(i10);
            if (fullSpanItemM6069f != null) {
                this.f5186b.remove(fullSpanItemM6069f);
            }
            int size = this.f5186b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (this.f5186b.get(i11).f5187a >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = this.f5186b.get(i11);
            this.f5186b.remove(i11);
            return fullSpanItem.f5187a;
        }

        /* JADX INFO: renamed from: j */
        public void m6073j(int i10, int i11) {
            int[] iArr = this.f5185a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m6066c(i12);
            int[] iArr2 = this.f5185a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f5185a, i10, i12, -1);
            m6075l(i10, i11);
        }

        /* JADX INFO: renamed from: k */
        public void m6074k(int i10, int i11) {
            int[] iArr = this.f5185a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            m6066c(i12);
            int[] iArr2 = this.f5185a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f5185a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m6076m(i10, i11);
        }

        /* JADX INFO: renamed from: l */
        public final void m6075l(int i10, int i11) {
            List<FullSpanItem> list = this.f5186b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f5186b.get(size);
                int i12 = fullSpanItem.f5187a;
                if (i12 >= i10) {
                    fullSpanItem.f5187a = i12 + i11;
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public final void m6076m(int i10, int i11) {
            List<FullSpanItem> list = this.f5186b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = this.f5186b.get(size);
                int i13 = fullSpanItem.f5187a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f5186b.remove(size);
                    } else {
                        fullSpanItem.f5187a = i13 - i11;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: n */
        public void m6077n(int i10, C1150d c1150d) {
            m6066c(i10);
            this.f5185a[i10] = c1150d.f5205e;
        }

        /* JADX INFO: renamed from: o */
        public int m6078o(int i10) {
            int length = this.f5185a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        public static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new C1145a();

            /* JADX INFO: renamed from: a */
            public int f5187a;

            /* JADX INFO: renamed from: b */
            public int f5188b;

            /* JADX INFO: renamed from: c */
            public int[] f5189c;

            /* JADX INFO: renamed from: d */
            public boolean f5190d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem$a */
            public class C1145a implements Parcelable.Creator<FullSpanItem> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i10) {
                    return new FullSpanItem[i10];
                }
            }

            public FullSpanItem(Parcel parcel) {
                this.f5187a = parcel.readInt();
                this.f5188b = parcel.readInt();
                this.f5190d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f5189c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            /* JADX INFO: renamed from: a */
            public int m6079a(int i10) {
                int[] iArr = this.f5189c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f5187a + ", mGapDir=" + this.f5188b + ", mHasUnwantedGapAfter=" + this.f5190d + ", mGapPerSpan=" + Arrays.toString(this.f5189c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f5187a);
                parcel.writeInt(this.f5188b);
                parcel.writeInt(this.f5190d ? 1 : 0);
                int[] iArr = this.f5189c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f5189c);
                }
            }

            public FullSpanItem() {
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1146a();
        boolean mAnchorLayoutFromEnd;
        int mAnchorPosition;
        List<LazySpanLookup.FullSpanItem> mFullSpanItems;
        boolean mLastLayoutRTL;
        boolean mReverseLayout;
        int[] mSpanLookup;
        int mSpanLookupSize;
        int[] mSpanOffsets;
        int mSpanOffsetsSize;
        int mVisibleAnchorPosition;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$SavedState$a */
        public class C1146a implements Parcelable.Creator<SavedState> {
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
            this.mVisibleAnchorPosition = parcel.readInt();
            int i10 = parcel.readInt();
            this.mSpanOffsetsSize = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.mSpanOffsets = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.mSpanLookupSize = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.mSpanLookup = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.mReverseLayout = parcel.readInt() == 1;
            this.mAnchorLayoutFromEnd = parcel.readInt() == 1;
            this.mLastLayoutRTL = parcel.readInt() == 1;
            this.mFullSpanItems = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public void invalidateAnchorPositionInfo() {
            this.mSpanOffsets = null;
            this.mSpanOffsetsSize = 0;
            this.mAnchorPosition = -1;
            this.mVisibleAnchorPosition = -1;
        }

        public void invalidateSpanInfo() {
            this.mSpanOffsets = null;
            this.mSpanOffsetsSize = 0;
            this.mSpanLookupSize = 0;
            this.mSpanLookup = null;
            this.mFullSpanItems = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.mAnchorPosition);
            parcel.writeInt(this.mVisibleAnchorPosition);
            parcel.writeInt(this.mSpanOffsetsSize);
            if (this.mSpanOffsetsSize > 0) {
                parcel.writeIntArray(this.mSpanOffsets);
            }
            parcel.writeInt(this.mSpanLookupSize);
            if (this.mSpanLookupSize > 0) {
                parcel.writeIntArray(this.mSpanLookup);
            }
            parcel.writeInt(this.mReverseLayout ? 1 : 0);
            parcel.writeInt(this.mAnchorLayoutFromEnd ? 1 : 0);
            parcel.writeInt(this.mLastLayoutRTL ? 1 : 0);
            parcel.writeList(this.mFullSpanItems);
        }

        public SavedState() {
        }

        public SavedState(SavedState savedState) {
            this.mSpanOffsetsSize = savedState.mSpanOffsetsSize;
            this.mAnchorPosition = savedState.mAnchorPosition;
            this.mVisibleAnchorPosition = savedState.mVisibleAnchorPosition;
            this.mSpanOffsets = savedState.mSpanOffsets;
            this.mSpanLookupSize = savedState.mSpanLookupSize;
            this.mSpanLookup = savedState.mSpanLookup;
            this.mReverseLayout = savedState.mReverseLayout;
            this.mAnchorLayoutFromEnd = savedState.mAnchorLayoutFromEnd;
            this.mLastLayoutRTL = savedState.mLastLayoutRTL;
            this.mFullSpanItems = savedState.mFullSpanItems;
        }
    }
}
