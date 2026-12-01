package androidx.lifecycle;

import kotlin.jvm.internal.AbstractC15528u;
import kotlin.jvm.internal.C15526s;
import kotlin.jvm.internal.InterfaceC15515m;
import no.InterfaceC16567l;
import p483n.InterfaceC16370a;
import p739xn.C20221e0;
import p739xn.InterfaceC20222f;

/* JADX INFO: renamed from: androidx.lifecycle.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1060v0 {

    /* JADX INFO: renamed from: androidx.lifecycle.v0$a */
    public static final class a extends AbstractC15528u implements InterfaceC16567l {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C1065y f4595f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC16370a f4596g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1065y c1065y, InterfaceC16370a interfaceC16370a) {
            super(1);
            this.f4595f = c1065y;
            this.f4596g = interfaceC16370a;
        }

        /* JADX INFO: renamed from: b */
        public final void m5368b(Object obj) {
            this.f4595f.setValue(this.f4596g.apply(obj));
        }

        @Override // no.InterfaceC16567l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m5368b(obj);
            return C20221e0.f100007a;
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.v0$b */
    public static final class b implements InterfaceC1017b0, InterfaceC15515m {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC16567l f4597a;

        public b(InterfaceC16567l interfaceC16567l) {
            interfaceC16567l.getClass();
            this.f4597a = interfaceC16567l;
        }

        @Override // kotlin.jvm.internal.InterfaceC15515m
        /* JADX INFO: renamed from: a */
        public final InterfaceC20222f<?> mo5369a() {
            return this.f4597a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC1017b0) && (obj instanceof InterfaceC15515m)) {
                return C15526s.m79938b(mo5369a(), ((InterfaceC15515m) obj).mo5369a());
            }
            return false;
        }

        public final int hashCode() {
            return mo5369a().hashCode();
        }

        @Override // androidx.lifecycle.InterfaceC1017b0
        public final /* synthetic */ void onChanged(Object obj) {
            this.f4597a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ AbstractC1063x m5367a(AbstractC1063x abstractC1063x, InterfaceC16370a interfaceC16370a) {
        abstractC1063x.getClass();
        interfaceC16370a.getClass();
        C1065y c1065y = new C1065y();
        c1065y.addSource(abstractC1063x, new b(new a(c1065y, interfaceC16370a)));
        return c1065y;
    }
}
