package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.recyclerview.widget.t */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1175t {

    /* JADX INFO: renamed from: a */
    public final RecyclerView.AbstractC1134p f5473a;

    /* JADX INFO: renamed from: b */
    public int f5474b;

    /* JADX INFO: renamed from: c */
    public final Rect f5475c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.t$a */
    public class a extends AbstractC1175t {
        public a(RecyclerView.AbstractC1134p abstractC1134p) {
            super(abstractC1134p, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: d */
        public int mo6368d(View view) {
            return this.f5473a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C1135q) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: e */
        public int mo6369e(View view) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            return this.f5473a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c1135q).leftMargin + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: f */
        public int mo6370f(View view) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            return this.f5473a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: g */
        public int mo6371g(View view) {
            return this.f5473a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C1135q) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: h */
        public int mo6372h() {
            return this.f5473a.getWidth();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: i */
        public int mo6373i() {
            return this.f5473a.getWidth() - this.f5473a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: j */
        public int mo6374j() {
            return this.f5473a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: k */
        public int mo6375k() {
            return this.f5473a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: l */
        public int mo6376l() {
            return this.f5473a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: m */
        public int mo6377m() {
            return this.f5473a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: n */
        public int mo6378n() {
            return (this.f5473a.getWidth() - this.f5473a.getPaddingLeft()) - this.f5473a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: p */
        public int mo6380p(View view) {
            this.f5473a.getTransformedBoundingBox(view, true, this.f5475c);
            return this.f5475c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: q */
        public int mo6381q(View view) {
            this.f5473a.getTransformedBoundingBox(view, true, this.f5475c);
            return this.f5475c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: r */
        public void mo6382r(int i10) {
            this.f5473a.offsetChildrenHorizontal(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.t$b */
    public class b extends AbstractC1175t {
        public b(RecyclerView.AbstractC1134p abstractC1134p) {
            super(abstractC1134p, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: d */
        public int mo6368d(View view) {
            return this.f5473a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C1135q) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: e */
        public int mo6369e(View view) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            return this.f5473a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) c1135q).topMargin + ((ViewGroup.MarginLayoutParams) c1135q).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: f */
        public int mo6370f(View view) {
            RecyclerView.C1135q c1135q = (RecyclerView.C1135q) view.getLayoutParams();
            return this.f5473a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) c1135q).leftMargin + ((ViewGroup.MarginLayoutParams) c1135q).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: g */
        public int mo6371g(View view) {
            return this.f5473a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C1135q) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: h */
        public int mo6372h() {
            return this.f5473a.getHeight();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: i */
        public int mo6373i() {
            return this.f5473a.getHeight() - this.f5473a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: j */
        public int mo6374j() {
            return this.f5473a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: k */
        public int mo6375k() {
            return this.f5473a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: l */
        public int mo6376l() {
            return this.f5473a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: m */
        public int mo6377m() {
            return this.f5473a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: n */
        public int mo6378n() {
            return (this.f5473a.getHeight() - this.f5473a.getPaddingTop()) - this.f5473a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: p */
        public int mo6380p(View view) {
            this.f5473a.getTransformedBoundingBox(view, true, this.f5475c);
            return this.f5475c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: q */
        public int mo6381q(View view) {
            this.f5473a.getTransformedBoundingBox(view, true, this.f5475c);
            return this.f5475c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC1175t
        /* JADX INFO: renamed from: r */
        public void mo6382r(int i10) {
            this.f5473a.offsetChildrenVertical(i10);
        }
    }

    public AbstractC1175t(RecyclerView.AbstractC1134p abstractC1134p) {
        this.f5474b = Integer.MIN_VALUE;
        this.f5475c = new Rect();
        this.f5473a = abstractC1134p;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC1175t m6365a(RecyclerView.AbstractC1134p abstractC1134p) {
        return new a(abstractC1134p);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC1175t m6366b(RecyclerView.AbstractC1134p abstractC1134p, int i10) {
        if (i10 == 0) {
            return m6365a(abstractC1134p);
        }
        if (i10 == 1) {
            return m6367c(abstractC1134p);
        }
        C16412h0.m82600a("invalid orientation");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC1175t m6367c(RecyclerView.AbstractC1134p abstractC1134p) {
        return new b(abstractC1134p);
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo6368d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo6369e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo6370f(View view);

    /* JADX INFO: renamed from: g */
    public abstract int mo6371g(View view);

    /* JADX INFO: renamed from: h */
    public abstract int mo6372h();

    /* JADX INFO: renamed from: i */
    public abstract int mo6373i();

    /* JADX INFO: renamed from: j */
    public abstract int mo6374j();

    /* JADX INFO: renamed from: k */
    public abstract int mo6375k();

    /* JADX INFO: renamed from: l */
    public abstract int mo6376l();

    /* JADX INFO: renamed from: m */
    public abstract int mo6377m();

    /* JADX INFO: renamed from: n */
    public abstract int mo6378n();

    /* JADX INFO: renamed from: o */
    public int m6379o() {
        if (Integer.MIN_VALUE == this.f5474b) {
            return 0;
        }
        return mo6378n() - this.f5474b;
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo6380p(View view);

    /* JADX INFO: renamed from: q */
    public abstract int mo6381q(View view);

    /* JADX INFO: renamed from: r */
    public abstract void mo6382r(int i10);

    /* JADX INFO: renamed from: s */
    public void m6383s() {
        this.f5474b = mo6378n();
    }

    public /* synthetic */ AbstractC1175t(RecyclerView.AbstractC1134p abstractC1134p, a aVar) {
        this(abstractC1134p);
    }
}
