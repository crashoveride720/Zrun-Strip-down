package androidx.fragment.app;

import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1066y0;
import androidx.lifecycle.C1068z0;
import androidx.lifecycle.InterfaceC1018b1;
import kotlin.jvm.internal.AbstractC15528u;
import kotlin.reflect.InterfaceC15538d;
import no.InterfaceC16556a;
import p448l2.AbstractC15623a;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: androidx.fragment.app.v0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1004v0 {

    /* JADX INFO: renamed from: androidx.fragment.app.v0$a */
    public static final class a extends AbstractC15528u implements InterfaceC16556a<C1068z0.c> {

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ Fragment f4414f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Fragment fragment) {
            super(0);
            this.f4414f = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // no.InterfaceC16556a
        public final C1068z0.c invoke() {
            return this.f4414f.getDefaultViewModelProviderFactory();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <VM extends AbstractC1062w0> InterfaceC20227i<VM> m5166b(Fragment fragment, InterfaceC15538d<VM> interfaceC15538d, InterfaceC16556a<? extends C1015a1> interfaceC16556a, InterfaceC16556a<? extends AbstractC15623a> interfaceC16556a2, InterfaceC16556a<? extends C1068z0.c> interfaceC16556a3) {
        if (interfaceC16556a3 == null) {
            interfaceC16556a3 = new a(fragment);
        }
        return new C1066y0(interfaceC15538d, interfaceC16556a, interfaceC16556a3, interfaceC16556a2);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC1018b1 m5167c(InterfaceC20227i<? extends InterfaceC1018b1> interfaceC20227i) {
        return interfaceC20227i.getValue();
    }
}
