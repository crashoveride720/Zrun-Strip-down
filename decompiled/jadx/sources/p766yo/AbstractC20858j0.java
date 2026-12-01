package p766yo;

import bo.AbstractC2010a;
import bo.AbstractC2011b;
import bo.InterfaceC2014e;
import bo.InterfaceC2015f;
import bo.InterfaceC2018i;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;
import p290dp.C13192i;
import p290dp.C13194j;
import p290dp.C13198l;
import p290dp.C13200m;
import p614rp.C18237m;

/* JADX INFO: renamed from: yo.j0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20858j0 extends AbstractC2010a implements InterfaceC2015f {

    /* JADX INFO: renamed from: b */
    public static final a f102069b = new a(null);

    public AbstractC20858j0() {
        super(InterfaceC2015f.f9275h1);
    }

    /* JADX INFO: renamed from: B1 */
    public static /* synthetic */ AbstractC20858j0 m97934B1(AbstractC20858j0 abstractC20858j0, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            C18237m.m88688a("Super calls with default arguments not supported in this target, function: limitedParallelism");
            return null;
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return abstractC20858j0.mo70888A1(i10, str);
    }

    /* JADX INFO: renamed from: A1 */
    public AbstractC20858j0 mo70888A1(int i10, String str) {
        C13200m.m70901a(i10);
        return new C13198l(this, i10, str);
    }

    @Override // bo.InterfaceC2015f
    /* JADX INFO: renamed from: E0 */
    public final void mo8613E0(InterfaceC2014e<?> interfaceC2014e) {
        interfaceC2014e.getClass();
        ((C13192i) interfaceC2014e).m70873w();
    }

    @Override // bo.InterfaceC2015f
    /* JADX INFO: renamed from: J0 */
    public final <T> InterfaceC2014e<T> mo8614J0(InterfaceC2014e<? super T> interfaceC2014e) {
        return new C13192i(this, interfaceC2014e);
    }

    @Override // bo.AbstractC2010a, bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: c */
    public InterfaceC2018i mo6501c(InterfaceC2018i.c<?> cVar) {
        return InterfaceC2015f.a.m8616b(this, cVar);
    }

    @Override // bo.AbstractC2010a, bo.InterfaceC2018i.b, bo.InterfaceC2018i
    /* JADX INFO: renamed from: j */
    public <E extends InterfaceC2018i.b> E mo6504j(InterfaceC2018i.c<E> cVar) {
        return (E) InterfaceC2015f.a.m8615a(this, cVar);
    }

    public String toString() {
        return C20893r0.m98038a(this) + '@' + C20893r0.m98039b(this);
    }

    /* JADX INFO: renamed from: w1 */
    public abstract void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable);

    /* JADX INFO: renamed from: x1 */
    public void mo70894x1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        C13194j.m70877c(this, interfaceC2018i, runnable);
    }

    /* JADX INFO: renamed from: y1 */
    public boolean mo70973y1(InterfaceC2018i interfaceC2018i) {
        return true;
    }

    /* JADX INFO: renamed from: z1 */
    public /* synthetic */ AbstractC20858j0 m97935z1(int i10) {
        return mo70888A1(i10, null);
    }

    /* JADX INFO: renamed from: yo.j0$a */
    public static final class a extends AbstractC2011b<InterfaceC2015f, AbstractC20858j0> {
        public a() {
            super(InterfaceC2015f.f9275h1, new InterfaceC16567l() { // from class: yo.i0
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return AbstractC20858j0.a.m97936c((InterfaceC2018i.b) obj);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public static AbstractC20858j0 m97936c(InterfaceC2018i.b bVar) {
            if (bVar instanceof AbstractC20858j0) {
                return (AbstractC20858j0) bVar;
            }
            return null;
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }
}
