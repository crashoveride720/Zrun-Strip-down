package p269d;

import androidx.lifecycle.LifecycleOwner;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: renamed from: d.y */
/* JADX INFO: loaded from: classes.dex */
public final class C12934y {

    /* JADX INFO: renamed from: d.y$a */
    public static final class a extends AbstractC12931v {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC16567l<AbstractC12931v, C20221e0> f73229d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z10, InterfaceC16567l<? super AbstractC12931v, C20221e0> interfaceC16567l) {
            super(z10);
            this.f73229d = interfaceC16567l;
        }

        @Override // p269d.AbstractC12931v
        /* JADX INFO: renamed from: d */
        public void mo4911d() {
            this.f73229d.invoke(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC12931v m69822a(C12932w c12932w, LifecycleOwner lifecycleOwner, boolean z10, InterfaceC16567l<? super AbstractC12931v, C20221e0> interfaceC16567l) {
        c12932w.getClass();
        interfaceC16567l.getClass();
        a aVar = new a(z10, interfaceC16567l);
        if (lifecycleOwner != null) {
            c12932w.m69800h(lifecycleOwner, aVar);
            return aVar;
        }
        c12932w.m69801i(aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ AbstractC12931v m69823b(C12932w c12932w, LifecycleOwner lifecycleOwner, boolean z10, InterfaceC16567l interfaceC16567l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lifecycleOwner = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return m69822a(c12932w, lifecycleOwner, z10, interfaceC16567l);
    }
}
