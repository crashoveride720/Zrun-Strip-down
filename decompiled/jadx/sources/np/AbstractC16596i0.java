package np;

import kotlin.jvm.internal.C15509j;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;

/* JADX INFO: renamed from: np.i0 */
/* JADX INFO: loaded from: classes5.dex */
@InterfaceC14683j(with = C16598j0.class)
public abstract class AbstractC16596i0 extends AbstractC16597j {
    public static final a Companion = new a(null);

    public AbstractC16596i0() {
        super(null);
    }

    /* JADX INFO: renamed from: e */
    public abstract String mo83174e();

    /* JADX INFO: renamed from: i */
    public abstract boolean mo83175i();

    public String toString() {
        return mo83174e();
    }

    /* JADX INFO: renamed from: np.i0$a */
    public static final class a {
        public a() {
        }

        public final InterfaceC14675b<AbstractC16596i0> serializer() {
            return C16598j0.f86351a;
        }

        public /* synthetic */ a(C15509j c15509j) {
            this();
        }
    }

    public /* synthetic */ AbstractC16596i0(C15509j c15509j) {
        this();
    }
}
