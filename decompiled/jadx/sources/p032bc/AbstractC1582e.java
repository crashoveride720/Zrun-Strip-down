package p032bc;

import p456ld.C15681b0;
import p640tb.C18798j2;
import p754yb.InterfaceC20606y;

/* JADX INFO: renamed from: bc.e */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1582e {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20606y f7236a;

    /* JADX INFO: renamed from: bc.e$a */
    public static final class a extends C18798j2 {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    public AbstractC1582e(InterfaceC20606y interfaceC20606y) {
        this.f7236a = interfaceC20606y;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8262a(C15681b0 c15681b0, long j10) throws C18798j2 {
        return mo8240b(c15681b0) && mo8241c(c15681b0, j10);
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo8240b(C15681b0 c15681b0) throws C18798j2;

    /* JADX INFO: renamed from: c */
    public abstract boolean mo8241c(C15681b0 c15681b0, long j10) throws C18798j2;
}
