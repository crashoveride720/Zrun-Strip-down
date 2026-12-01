package androidx.room;

import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16571p;

/* JADX INFO: renamed from: androidx.room.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1217q0 implements InterfaceC2018i.b {

    /* JADX INFO: renamed from: b */
    public static final a f5668b = new a(null);

    /* JADX INFO: renamed from: a */
    public final InterfaceC2015f f5669a;

    public C1217q0(InterfaceC2015f interfaceC2015f) {
        interfaceC2015f.getClass();
        this.f5669a = interfaceC2015f;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2015f m6590a() {
        return this.f5669a;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        return InterfaceC2018i.b.a.m8622c(this, cVar);
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: d */
    public <R> R mo6502d(R r10, InterfaceC16571p<? super R, ? super InterfaceC2018i.b, ? extends R> interfaceC16571p) {
        return (R) InterfaceC2018i.b.a.m8620a(this, r10, interfaceC16571p);
    }

    @Override // bo.InterfaceC2018i
    /* JADX INFO: renamed from: f1 */
    public InterfaceC2018i mo6503f1(InterfaceC2018i interfaceC2018i) {
        return InterfaceC2018i.b.a.m8623d(this, interfaceC2018i);
    }

    @Override // bo.InterfaceC2018i.b
    public InterfaceC2018i.c<C1217q0> getKey() {
        return f5668b;
    }

    @Override // bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        return (E) InterfaceC2018i.b.a.m8621b(this, cVar);
    }

    /* JADX INFO: renamed from: androidx.room.q0$a */
    public static final class a implements InterfaceC2018i.c<C1217q0> {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
