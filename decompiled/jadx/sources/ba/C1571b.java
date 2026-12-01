package ba;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.p057b.C3582i;
import com.drake.brv.layoutmanager.HoverGridLayoutManager;
import com.drake.brv.layoutmanager.HoverLinearLayoutManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import no.InterfaceC16571p;
import p678v9.C19275e;
import p678v9.C19276f;
import p725x9.EnumC20106a;
import p739xn.C20221e0;

/* JADX INFO: renamed from: ba.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C1571b {

    /* JADX INFO: renamed from: ba.b$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l<C19276f, C20221e0> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ int f7209f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ boolean f7210g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ EnumC20106a f7211h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, boolean z10, EnumC20106a enumC20106a) {
            super(1);
            this.f7209f = i10;
            this.f7210g = z10;
            this.f7211h = enumC20106a;
        }

        /* JADX INFO: renamed from: b */
        public final void m8232b(C19276f c19276f) {
            c19276f.getClass();
            c19276f.m93105o(this.f7209f, this.f7210g);
            c19276f.m93107s(this.f7211h);
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ C20221e0 invoke(C19276f c19276f) {
            m8232b(c19276f);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m8216a(RecyclerView recyclerView, List<? extends Object> list, boolean z10, int i10) {
        recyclerView.getClass();
        m8221f(recyclerView).m93067p(list, z10, i10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8217b(RecyclerView recyclerView, List list, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        if ((i11 & 4) != 0) {
            i10 = -1;
        }
        m8216a(recyclerView, list, z10, i10);
    }

    /* JADX INFO: renamed from: c */
    public static final RecyclerView m8218c(RecyclerView recyclerView, int i10, EnumC20106a enumC20106a, boolean z10) {
        recyclerView.getClass();
        enumC20106a.getClass();
        return m8219d(recyclerView, new a(i10, z10, enumC20106a));
    }

    /* JADX INFO: renamed from: d */
    public static final RecyclerView m8219d(RecyclerView recyclerView, InterfaceC16567l<? super C19276f, C20221e0> interfaceC16567l) {
        recyclerView.getClass();
        interfaceC16567l.getClass();
        Context context = recyclerView.getContext();
        context.getClass();
        C19276f c19276f = new C19276f(context);
        interfaceC16567l.invoke(c19276f);
        recyclerView.addItemDecoration(c19276f);
        return recyclerView;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ RecyclerView m8220e(RecyclerView recyclerView, int i10, EnumC20106a enumC20106a, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            enumC20106a = EnumC20106a.HORIZONTAL;
        }
        if ((i11 & 4) != 0) {
            z10 = true;
        }
        return m8218c(recyclerView, i10, enumC20106a, z10);
    }

    /* JADX INFO: renamed from: f */
    public static final C19275e m8221f(RecyclerView recyclerView) {
        recyclerView.getClass();
        RecyclerView.AbstractC1126h adapter = recyclerView.getAdapter();
        C19275e c19275e = adapter instanceof C19275e ? (C19275e) adapter : null;
        if (c19275e != null) {
            return c19275e;
        }
        C3582i.m15514a("RecyclerView without BindingAdapter");
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final List<Object> m8222g(RecyclerView recyclerView) {
        recyclerView.getClass();
        return m8221f(recyclerView).m93043E();
    }

    /* JADX INFO: renamed from: h */
    public static final ArrayList<Object> m8223h(RecyclerView recyclerView) {
        recyclerView.getClass();
        List<Object> listM93043E = m8221f(recyclerView).m93043E();
        ArrayList<Object> arrayList = listM93043E instanceof ArrayList ? (ArrayList) listM93043E : null;
        if (arrayList != null) {
            return arrayList;
        }
        C3582i.m15514a("[BindingAdapter.models] is null, no data");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final RecyclerView m8224i(RecyclerView recyclerView, int i10, int i11, boolean z10, boolean z11) {
        recyclerView.getClass();
        HoverGridLayoutManager hoverGridLayoutManager = new HoverGridLayoutManager(recyclerView.getContext(), i10, i11, z10);
        hoverGridLayoutManager.m43820Z(z11);
        recyclerView.setLayoutManager(hoverGridLayoutManager);
        return recyclerView;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ RecyclerView m8225j(RecyclerView recyclerView, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 1;
        }
        if ((i12 & 2) != 0) {
            i11 = 1;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            z11 = true;
        }
        return m8224i(recyclerView, i10, i11, z10, z11);
    }

    /* JADX INFO: renamed from: k */
    public static final RecyclerView m8226k(RecyclerView recyclerView, int i10, boolean z10, boolean z11, boolean z12) {
        recyclerView.getClass();
        HoverLinearLayoutManager hoverLinearLayoutManager = new HoverLinearLayoutManager(recyclerView.getContext(), i10, z10);
        hoverLinearLayoutManager.m43852E(z11);
        hoverLinearLayoutManager.setStackFromEnd(z12);
        recyclerView.setLayoutManager(hoverLinearLayoutManager);
        return recyclerView;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ RecyclerView m8227l(RecyclerView recyclerView, int i10, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        return m8226k(recyclerView, i10, z10, z11, z12);
    }

    /* JADX INFO: renamed from: m */
    public static final void m8228m(RecyclerView recyclerView, List<? extends Object> list, boolean z10, Runnable runnable) {
        recyclerView.getClass();
        m8221f(recyclerView).m93062X(list, z10, runnable);
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ void m8229n(RecyclerView recyclerView, List list, boolean z10, Runnable runnable, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        if ((i10 & 4) != 0) {
            runnable = null;
        }
        m8228m(recyclerView, list, z10, runnable);
    }

    /* JADX INFO: renamed from: o */
    public static final void m8230o(RecyclerView recyclerView, List<? extends Object> list) {
        recyclerView.getClass();
        m8221f(recyclerView).m93064a0(list);
    }

    /* JADX INFO: renamed from: p */
    public static final C19275e m8231p(RecyclerView recyclerView, InterfaceC16571p<? super C19275e, ? super RecyclerView, C20221e0> interfaceC16571p) {
        recyclerView.getClass();
        interfaceC16571p.getClass();
        C19275e c19275e = new C19275e();
        interfaceC16571p.invoke(c19275e, recyclerView);
        recyclerView.setAdapter(c19275e);
        return c19275e;
    }
}
