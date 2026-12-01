package th;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AbstractC1172q;
import androidx.recyclerview.widget.RecyclerView;
import bm.AbstractC1761ia;
import cm.C2279n0;
import cm.EnumC2282o0;
import com.zijun.zrun.R;
import no.InterfaceC16567l;
import p402j1.C14715a;
import p508o6.C16666h;
import p739xn.C20221e0;

/* JADX INFO: renamed from: th.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C18887c extends AbstractC1172q<C2279n0, a> {

    /* JADX INFO: renamed from: s */
    public final InterfaceC16567l<C2279n0, C20221e0> f96013s;

    /* JADX INFO: renamed from: t */
    public final InterfaceC16567l<C2279n0, C20221e0> f96014t;

    /* JADX INFO: renamed from: th.c$a */
    public final class a extends RecyclerView.AbstractC1122d0 {

        /* JADX INFO: renamed from: G */
        public final AbstractC1761ia f96015G;

        /* JADX INFO: renamed from: H */
        public final /* synthetic */ C18887c f96016H;

        /* JADX INFO: renamed from: th.c$a$a, reason: collision with other inner class name */
        public static final /* synthetic */ class C21778a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f96017a;

            static {
                int[] iArr = new int[EnumC2282o0.values().length];
                try {
                    iArr[EnumC2282o0.CRASH.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC2282o0.NORMAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f96017a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C18887c c18887c, AbstractC1761ia abstractC1761ia) {
            super(abstractC1761ia.m4557s());
            abstractC1761ia.getClass();
            this.f96016H = c18887c;
            this.f96015G = abstractC1761ia;
        }

        /* JADX INFO: renamed from: a */
        public static void m91826a(C18887c c18887c, C2279n0 c2279n0, View view) {
            c18887c.f96013s.invoke(c2279n0);
        }

        /* JADX INFO: renamed from: b */
        public static void m91827b(C18887c c18887c, C2279n0 c2279n0, View view) {
            c18887c.f96014t.invoke(c2279n0);
        }

        /* JADX INFO: renamed from: c */
        public final void m91828c(final C2279n0 c2279n0) {
            c2279n0.getClass();
            AbstractC1761ia abstractC1761ia = this.f96015G;
            final C18887c c18887c = this.f96016H;
            abstractC1761ia.f8163D.setText(c2279n0.m9523e());
            abstractC1761ia.f8162C.setText(c2279n0.m9525g() + " • " + c2279n0.m9520b());
            abstractC1761ia.f8164E.setText(c2279n0.m9521c());
            int i10 = C21778a.f96017a[c2279n0.m9524f().ordinal()];
            if (i10 == 1) {
                abstractC1761ia.f8161B.setImageResource(R.drawable.ic_error);
                abstractC1761ia.f8161B.setColorFilter(C14715a.m76421b(abstractC1761ia.m4557s().getContext(), R.color.warn_red));
            } else if (i10 != 2) {
                C16666h.m83504a();
                return;
            } else {
                abstractC1761ia.f8161B.setImageResource(R.drawable.ic_file);
                abstractC1761ia.f8161B.setColorFilter(C14715a.m76421b(abstractC1761ia.m4557s().getContext(), R.color.text_grey_00));
            }
            abstractC1761ia.m4557s().setOnClickListener(new View.OnClickListener() { // from class: th.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C18887c.a.m91826a(c18887c, c2279n0, view);
                }
            });
            abstractC1761ia.f8160A.setOnClickListener(new View.OnClickListener() { // from class: th.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C18887c.a.m91827b(c18887c, c2279n0, view);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C18887c(InterfaceC16567l<? super C2279n0, C20221e0> interfaceC16567l, InterfaceC16567l<? super C2279n0, C20221e0> interfaceC16567l2) {
        super(new C18888d());
        interfaceC16567l.getClass();
        interfaceC16567l2.getClass();
        this.f96013s = interfaceC16567l;
        this.f96014t = interfaceC16567l2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i10) {
        aVar.getClass();
        C2279n0 item = getItem(i10);
        item.getClass();
        aVar.m91828c(item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC1126h
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i10) {
        viewGroup.getClass();
        AbstractC1761ia abstractC1761iaM8412O = AbstractC1761ia.m8412O(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        abstractC1761iaM8412O.getClass();
        return new a(this, abstractC1761iaM8412O);
    }
}
