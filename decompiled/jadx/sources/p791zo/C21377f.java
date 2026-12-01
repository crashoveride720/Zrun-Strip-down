package p791zo;

import android.os.Handler;
import android.os.Looper;
import bo.InterfaceC2018i;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16567l;
import p739xn.C20221e0;
import p766yo.C20834e1;
import p766yo.C20835e2;
import p766yo.C20887p2;
import p766yo.InterfaceC20844g1;
import p766yo.InterfaceC20867l;
import p766yo.InterfaceC20913w0;
import to.C18912h;

/* JADX INFO: renamed from: zo.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C21377f extends AbstractC21378g implements InterfaceC20913w0 {

    /* JADX INFO: renamed from: c */
    public final Handler f103408c;

    /* JADX INFO: renamed from: d */
    public final String f103409d;

    /* JADX INFO: renamed from: e */
    public final boolean f103410e;

    /* JADX INFO: renamed from: f */
    public final C21377f f103411f;

    public C21377f(Handler handler, String str, boolean z10) {
        super(null);
        this.f103408c = handler;
        this.f103409d = str;
        this.f103410e = z10;
        this.f103411f = z10 ? this : new C21377f(handler, str, true);
    }

    /* JADX INFO: renamed from: E1 */
    public static void m99586E1(InterfaceC20867l interfaceC20867l, C21377f c21377f) {
        interfaceC20867l.mo75286p(c21377f, C20221e0.f100007a);
    }

    /* JADX INFO: renamed from: F1 */
    public static void m99587F1(C21377f c21377f, Runnable runnable) {
        c21377f.f103408c.removeCallbacks(runnable);
    }

    /* JADX INFO: renamed from: G1 */
    public static C20221e0 m99588G1(C21377f c21377f, Runnable runnable, Throwable th2) {
        c21377f.f103408c.removeCallbacks(runnable);
        return C20221e0.f100007a;
    }

    /* JADX INFO: renamed from: H1 */
    public final void m99589H1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        C20835e2.m97809c(interfaceC2018i, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C20834e1.m97804b().mo70893w1(interfaceC2018i, runnable);
    }

    @Override // p791zo.AbstractC21378g, p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: I0 */
    public InterfaceC20844g1 mo70890I0(long j10, final Runnable runnable, InterfaceC2018i interfaceC2018i) {
        if (this.f103408c.postDelayed(runnable, C18912h.m91897i(j10, 4611686018427387903L))) {
            return new InterfaceC20844g1() { // from class: zo.c
                @Override // p766yo.InterfaceC20844g1
                /* JADX INFO: renamed from: c */
                public final void mo8674c() {
                    C21377f.m99587F1(this.f103402a, runnable);
                }
            };
        }
        m99589H1(interfaceC2018i, runnable);
        return C20887p2.f102116a;
    }

    @Override // p766yo.AbstractC20875m2
    /* JADX INFO: renamed from: I1, reason: merged with bridge method [inline-methods] */
    public C21377f mo97983C1() {
        return this.f103411f;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C21377f)) {
            return false;
        }
        C21377f c21377f = (C21377f) obj;
        return c21377f.f103408c == this.f103408c && c21377f.f103410e == this.f103410e;
    }

    public int hashCode() {
        return System.identityHashCode(this.f103408c) ^ (this.f103410e ? 1231 : 1237);
    }

    @Override // p766yo.InterfaceC20913w0
    /* JADX INFO: renamed from: p0 */
    public void mo70892p0(long j10, final InterfaceC20867l<? super C20221e0> interfaceC20867l) {
        final Runnable runnable = new Runnable() { // from class: zo.d
            @Override // java.lang.Runnable
            public final void run() {
                C21377f.m99586E1(interfaceC20867l, this);
            }
        };
        if (this.f103408c.postDelayed(runnable, C18912h.m91897i(j10, 4611686018427387903L))) {
            interfaceC20867l.mo75287q(new InterfaceC16567l() { // from class: zo.e
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C21377f.m99588G1(this.f103406a, runnable, (Throwable) obj);
                }
            });
        } else {
            m99589H1(interfaceC20867l.getContext(), runnable);
        }
    }

    @Override // p766yo.AbstractC20875m2, p766yo.AbstractC20858j0
    public String toString() {
        String strM97984D1 = m97984D1();
        if (strM97984D1 != null) {
            return strM97984D1;
        }
        String string = this.f103409d;
        if (string == null) {
            string = this.f103408c.toString();
        }
        if (!this.f103410e) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: w1 */
    public void mo70893w1(InterfaceC2018i interfaceC2018i, Runnable runnable) {
        if (this.f103408c.post(runnable)) {
            return;
        }
        m99589H1(interfaceC2018i, runnable);
    }

    @Override // p766yo.AbstractC20858j0
    /* JADX INFO: renamed from: y1 */
    public boolean mo70973y1(InterfaceC2018i interfaceC2018i) {
        return (this.f103410e && C15526s.m79938b(Looper.myLooper(), this.f103408c.getLooper())) ? false : true;
    }

    public /* synthetic */ C21377f(Handler handler, String str, int i10, C15509j c15509j) {
        this(handler, (i10 & 2) != 0 ? null : str);
    }

    public C21377f(Handler handler, String str) {
        this(handler, str, false);
    }
}
