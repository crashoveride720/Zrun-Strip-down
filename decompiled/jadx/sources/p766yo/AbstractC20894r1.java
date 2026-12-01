package p766yo;

import bo.AbstractC2011b;
import bo.InterfaceC2018i;
import java.io.Closeable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16567l;

/* JADX INFO: renamed from: yo.r1 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC20894r1 extends AbstractC20858j0 implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: c */
    public static final a f102119c = new a(null);

    /* JADX INFO: renamed from: C1 */
    public abstract Executor mo73219C1();

    /* JADX INFO: renamed from: yo.r1$a */
    public static final class a extends AbstractC2011b<AbstractC20858j0, AbstractC20894r1> {
        public a() {
            super(AbstractC20858j0.f102069b, new InterfaceC16567l() { // from class: yo.q1
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return AbstractC20894r1.a.m98041c((InterfaceC2018i.b) obj);
                }
            });
        }

        /* JADX INFO: renamed from: c */
        public static AbstractC20894r1 m98041c(InterfaceC2018i.b bVar) {
            if (bVar instanceof AbstractC20894r1) {
                return (AbstractC20894r1) bVar;
            }
            return null;
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }
}
