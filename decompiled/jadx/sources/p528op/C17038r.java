package p528op;

import kotlin.jvm.internal.C15521p;
import kp.InterfaceC15559f;
import mp.C16268e0;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: op.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C17038r {

    /* JADX INFO: renamed from: a */
    public final C16268e0 f87661a;

    /* JADX INFO: renamed from: b */
    public boolean f87662b;

    /* JADX INFO: renamed from: op.r$a */
    public static final /* synthetic */ class a extends C15521p implements InterfaceC16571p<InterfaceC15559f, Integer, Boolean> {
        public a(Object obj) {
            super(2, obj, C17038r.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        /* JADX INFO: renamed from: i */
        public final Boolean m84619i(InterfaceC15559f interfaceC15559f, int i10) {
            interfaceC15559f.getClass();
            return Boolean.valueOf(((C17038r) this.receiver).m84618e(interfaceC15559f, i10));
        }

        @Override // no.InterfaceC16571p
        public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC15559f interfaceC15559f, Integer num) {
            return m84619i(interfaceC15559f, num.intValue());
        }
    }

    public C17038r(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        this.f87661a = new C16268e0(interfaceC15559f, new a(this));
    }

    /* JADX INFO: renamed from: b */
    public final boolean m84615b() {
        return this.f87662b;
    }

    /* JADX INFO: renamed from: c */
    public final void m84616c(int i10) {
        this.f87661a.m82248a(i10);
    }

    /* JADX INFO: renamed from: d */
    public final int m84617d() {
        return this.f87661a.m82251d();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m84618e(InterfaceC15559f interfaceC15559f, int i10) {
        boolean z10 = !interfaceC15559f.mo79991j(i10) && interfaceC15559f.mo79989h(i10).mo79983b();
        this.f87662b = z10;
        return z10;
    }
}
