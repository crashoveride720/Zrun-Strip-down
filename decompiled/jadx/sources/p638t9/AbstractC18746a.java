package p638t9;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.control.mndialoglibrary.R$layout;
import java.util.ArrayList;
import java.util.List;
import p638t9.C18747b;

/* JADX INFO: renamed from: t9.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC18746a<T, VH extends C18747b> extends RecyclerView.AbstractC1126h<C18747b> {

    /* JADX INFO: renamed from: q */
    public final ArrayList<AbstractC18748c> f95179q = new ArrayList<>();

    /* JADX INFO: renamed from: r */
    public boolean f95180r = false;

    /* JADX INFO: renamed from: s */
    public boolean f95181s;

    /* JADX INFO: renamed from: t */
    public View f95182t;

    /* JADX INFO: renamed from: u */
    public View f95183u;

    /* JADX INFO: renamed from: v */
    public View f95184v;

    /* JADX INFO: renamed from: w */
    public Context f95185w;

    /* JADX INFO: renamed from: x */
    public LayoutInflater f95186x;

    /* JADX INFO: renamed from: y */
    public List<T> f95187y;

    /* JADX INFO: renamed from: t9.a$a */
    public class a extends GridLayoutManager.AbstractC1109c {

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ RecyclerView f95188c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ GridLayoutManager f95189d;

        public a(RecyclerView recyclerView, GridLayoutManager gridLayoutManager) {
            this.f95188c = recyclerView;
            this.f95189d = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC1109c
        public int getSpanSize(int i10) {
            if (AbstractC18746a.this.m90899p(((AbstractC18746a) this.f95188c.getAdapter()).getItemViewType(i10))) {
                return this.f95189d.m5837o();
            }
            return 1;
        }
    }

    /* JADX INFO: renamed from: t9.a$b */
    public class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18747b f95191a;

        public b(C18747b c18747b) {
            this.f95191a = c18747b;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AbstractC18746a.this.f95179q == null || AbstractC18746a.this.f95179q.size() <= 0) {
                return;
            }
            for (int i10 = 0; i10 < AbstractC18746a.this.f95179q.size(); i10++) {
                AbstractC18748c abstractC18748c = (AbstractC18748c) AbstractC18746a.this.f95179q.get(i10);
                C18747b c18747b = this.f95191a;
                abstractC18748c.mo75214a(c18747b, c18747b.getLayoutPosition() - AbstractC18746a.this.m90897n());
            }
        }
    }

    /* JADX INFO: renamed from: t9.a$c */
    public class c implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C18747b f95193a;

        public c(C18747b c18747b) {
            this.f95193a = c18747b;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (AbstractC18746a.this.f95179q == null || AbstractC18746a.this.f95179q.size() <= 0) {
                return false;
            }
            for (int i10 = 0; i10 < AbstractC18746a.this.f95179q.size(); i10++) {
                AbstractC18748c abstractC18748c = (AbstractC18748c) AbstractC18746a.this.f95179q.get(i10);
                C18747b c18747b = this.f95193a;
                abstractC18748c.m90907b(c18747b, c18747b.getLayoutPosition() - AbstractC18746a.this.m90897n());
            }
            return true;
        }
    }

    public AbstractC18746a(Context context, List<T> list) {
        this.f95187y = list == null ? new ArrayList() : new ArrayList(list);
        this.f95185w = context;
        this.f95186x = LayoutInflater.from(context);
    }

    /* JADX INFO: renamed from: d */
    public void m90890d(List<T> list) {
        if (list != null) {
            this.f95187y.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: f */
    public void m90891f(AbstractC18748c abstractC18748c) {
        this.f95179q.add(abstractC18748c);
    }

    /* JADX INFO: renamed from: g */
    public abstract void mo75176g(VH vh2, T t10);

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public int getItemCount() {
        int size;
        int iM90896m;
        boolean z10 = this.f95180r;
        List<T> list = this.f95187y;
        if (z10) {
            size = list.size() + 1;
            iM90896m = m90897n();
        } else {
            size = list.size() + m90897n();
            iM90896m = m90896m();
        }
        int i10 = size + iM90896m;
        this.f95181s = false;
        if (i10 != 0) {
            return i10;
        }
        this.f95181s = true;
        return i10 + m90895l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public long getItemId(int i10) {
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public final int getItemViewType(int i10) {
        if (this.f95182t != null && i10 == 0) {
            return 256;
        }
        if (this.f95184v != null && getItemCount() == 1 && this.f95181s) {
            return 32;
        }
        if (i10 == this.f95187y.size() + m90897n()) {
            if (this.f95180r) {
                return 64;
            }
            if (this.f95183u != null) {
                return 128;
            }
        }
        return mo75177k(i10);
    }

    /* JADX INFO: renamed from: h */
    public void m90892h(VH vh2, T t10, List<Object> list) {
    }

    /* JADX INFO: renamed from: i */
    public final C18747b m90893i(ViewGroup viewGroup, int i10) {
        return new C18747b(m90898o(i10, viewGroup));
    }

    /* JADX INFO: renamed from: j */
    public final void m90894j(C18747b c18747b) {
        c18747b.itemView.setOnClickListener(new b(c18747b));
        c18747b.itemView.setOnLongClickListener(new c(c18747b));
    }

    /* JADX INFO: renamed from: k */
    public int mo75177k(int i10) {
        return super.getItemViewType(i10);
    }

    /* JADX INFO: renamed from: l */
    public int m90895l() {
        return this.f95184v == null ? 0 : 1;
    }

    /* JADX INFO: renamed from: m */
    public int m90896m() {
        return this.f95183u == null ? 0 : 1;
    }

    /* JADX INFO: renamed from: n */
    public int m90897n() {
        return this.f95182t == null ? 0 : 1;
    }

    /* JADX INFO: renamed from: o */
    public View m90898o(int i10, ViewGroup viewGroup) {
        return this.f95186x.inflate(i10, viewGroup, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView.AbstractC1134p layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.m5846x(new a(recyclerView, gridLayoutManager));
        }
    }

    /* JADX INFO: renamed from: p */
    public final boolean m90899p(int i10) {
        return i10 == 256 || i10 == 128 || i10 == 64 || i10 == 32;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C18747b c18747b, int i10) {
        int itemViewType = c18747b.getItemViewType();
        if (itemViewType == 32 || itemViewType == 64 || itemViewType == 128 || itemViewType == 256) {
            return;
        }
        mo75176g(c18747b, this.f95187y.get(c18747b.getLayoutPosition() - m90897n()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(C18747b c18747b, int i10, List<Object> list) {
        super.onBindViewHolder(c18747b, i10, list);
        int itemViewType = c18747b.getItemViewType();
        if (itemViewType == 32 || itemViewType == 64 || itemViewType == 128 || itemViewType == 256) {
            return;
        }
        m90892h(c18747b, this.f95187y.get(c18747b.getLayoutPosition() - m90897n()), list);
    }

    /* JADX INFO: renamed from: s */
    public abstract VH mo75178s(ViewGroup viewGroup, int i10);

    /* JADX INFO: renamed from: t */
    public VH m90902t(ViewGroup viewGroup) {
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final C18747b onCreateViewHolder(ViewGroup viewGroup, int i10) {
        if (i10 == 32) {
            return new C18747b(this.f95184v);
        }
        if (i10 == 64) {
            C18747b c18747bM90902t = m90902t(viewGroup);
            return c18747bM90902t == null ? m90893i(viewGroup, R$layout.footer_item_default_loading) : c18747bM90902t;
        }
        if (i10 == 128) {
            return new C18747b(this.f95183u);
        }
        if (i10 == 256) {
            return new C18747b(this.f95182t);
        }
        C18747b c18747bMo75178s = mo75178s(viewGroup, i10);
        m90894j(c18747bMo75178s);
        return c18747bMo75178s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(C18747b c18747b) {
        super.onViewAttachedToWindow(c18747b);
        if (m90899p(getItemViewType(c18747b.getLayoutPosition()))) {
            ViewGroup.LayoutParams layoutParams = c18747b.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.C1149c) {
                ((StaggeredGridLayoutManager.C1149c) layoutParams).m6090i(true);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m90905w(List<T> list) {
        this.f95187y.clear();
        m90890d(list);
    }
}
