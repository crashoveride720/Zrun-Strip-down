package p755yc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.umeng.analytics.pro.C11759a0;
import java.util.Collections;
import java.util.List;
import p456ld.C15678a;
import p456ld.C15703m0;
import p456ld.C15710s;
import p456ld.C15714w;
import p640tb.AbstractC18775f;
import p640tb.C18822o1;
import p640tb.C18827p1;
import p640tb.InterfaceC18754a3;
import p701wb.C19691f;

/* JADX INFO: renamed from: yc.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C20620m extends AbstractC18775f implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    public int f101438A;

    /* JADX INFO: renamed from: B */
    public long f101439B;

    /* JADX INFO: renamed from: n */
    public final Handler f101440n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC20619l f101441o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC20616i f101442p;

    /* JADX INFO: renamed from: q */
    public final C18827p1 f101443q;

    /* JADX INFO: renamed from: r */
    public boolean f101444r;

    /* JADX INFO: renamed from: s */
    public boolean f101445s;

    /* JADX INFO: renamed from: t */
    public boolean f101446t;

    /* JADX INFO: renamed from: u */
    public int f101447u;

    /* JADX INFO: renamed from: v */
    public C18822o1 f101448v;

    /* JADX INFO: renamed from: w */
    public InterfaceC20614g f101449w;

    /* JADX INFO: renamed from: x */
    public C20617j f101450x;

    /* JADX INFO: renamed from: y */
    public AbstractC20618k f101451y;

    /* JADX INFO: renamed from: z */
    public AbstractC20618k f101452z;

    public C20620m(InterfaceC20619l interfaceC20619l, Looper looper, InterfaceC20616i interfaceC20616i) {
        super(3);
        this.f101441o = (InterfaceC20619l) C15678a.m80393e(interfaceC20619l);
        this.f101440n = looper == null ? null : C15703m0.m80654t(looper, this);
        this.f101442p = interfaceC20616i;
        this.f101443q = new C18827p1();
        this.f101439B = -9223372036854775807L;
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: N */
    public void mo45227N() {
        this.f101448v = null;
        this.f101439B = -9223372036854775807L;
        m97194X();
        m97200d0();
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: P */
    public void mo45228P(long j10, boolean z10) {
        m97194X();
        this.f101444r = false;
        this.f101445s = false;
        this.f101439B = -9223372036854775807L;
        if (this.f101447u != 0) {
            m97201e0();
        } else {
            m97199c0();
            ((InterfaceC20614g) C15678a.m80393e(this.f101449w)).flush();
        }
    }

    @Override // p640tb.AbstractC18775f
    /* JADX INFO: renamed from: T */
    public void mo45229T(C18822o1[] c18822o1Arr, long j10, long j11) {
        this.f101448v = c18822o1Arr[0];
        if (this.f101449w != null) {
            this.f101447u = 1;
        } else {
            m97197a0();
        }
    }

    /* JADX INFO: renamed from: X */
    public final void m97194X() {
        m97203g0(Collections.EMPTY_LIST);
    }

    /* JADX INFO: renamed from: Y */
    public final long m97195Y() {
        if (this.f101438A == -1) {
            return Long.MAX_VALUE;
        }
        C15678a.m80393e(this.f101451y);
        if (this.f101438A >= this.f101451y.mo844d()) {
            return Long.MAX_VALUE;
        }
        return this.f101451y.mo843c(this.f101438A);
    }

    /* JADX INFO: renamed from: Z */
    public final void m97196Z(C20615h c20615h) {
        String strValueOf = String.valueOf(this.f101448v);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Subtitle decoding failed. streamFormat=");
        sb2.append(strValueOf);
        C15710s.m80712d("TextRenderer", sb2.toString(), c20615h);
        m97194X();
        m97201e0();
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: a */
    public boolean mo45233a() {
        return this.f101445s;
    }

    /* JADX INFO: renamed from: a0 */
    public final void m97197a0() {
        this.f101446t = true;
        this.f101449w = this.f101442p.mo97192c((C18822o1) C15678a.m80393e(this.f101448v));
    }

    @Override // p640tb.InterfaceC18754a3
    /* JADX INFO: renamed from: b */
    public int mo45235b(C18822o1 c18822o1) {
        if (this.f101442p.mo97191b(c18822o1)) {
            return InterfaceC18754a3.m90928o(c18822o1.f95601E == 0 ? 4 : 2);
        }
        return C15714w.m80741n(c18822o1.f95614l) ? InterfaceC18754a3.m90928o(1) : InterfaceC18754a3.m90928o(0);
    }

    /* JADX INFO: renamed from: b0 */
    public final void m97198b0(List<C20609b> list) {
        this.f101441o.onCues(list);
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: c */
    public boolean mo45237c() {
        return true;
    }

    /* JADX INFO: renamed from: c0 */
    public final void m97199c0() {
        this.f101450x = null;
        this.f101438A = -1;
        AbstractC20618k abstractC20618k = this.f101451y;
        if (abstractC20618k != null) {
            abstractC20618k.mo94194r();
            this.f101451y = null;
        }
        AbstractC20618k abstractC20618k2 = this.f101452z;
        if (abstractC20618k2 != null) {
            abstractC20618k2.mo94194r();
            this.f101452z = null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m97200d0() {
        m97199c0();
        ((InterfaceC20614g) C15678a.m80393e(this.f101449w)).release();
        this.f101449w = null;
        this.f101447u = 0;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m97201e0() {
        m97200d0();
        m97197a0();
    }

    /* JADX INFO: renamed from: f0 */
    public void m97202f0(long j10) {
        C15678a.m80394f(mo91094r());
        this.f101439B = j10;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m97203g0(List<C20609b> list) {
        Handler handler = this.f101440n;
        if (handler != null) {
            handler.obtainMessage(0, list).sendToTarget();
        } else {
            m97198b0(list);
        }
    }

    @Override // p640tb.InterfaceC18872z2, p640tb.InterfaceC18754a3
    public String getName() {
        return "TextRenderer";
    }

    @Override // p640tb.InterfaceC18872z2
    /* JADX INFO: renamed from: h */
    public void mo45238h(long j10, long j11) throws C19691f {
        boolean z10;
        if (mo91094r()) {
            long j12 = this.f101439B;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                m97199c0();
                this.f101445s = true;
            }
        }
        if (this.f101445s) {
            return;
        }
        if (this.f101452z == null) {
            ((InterfaceC20614g) C15678a.m80393e(this.f101449w)).mo97182b(j10);
            try {
                this.f101452z = ((InterfaceC20614g) C15678a.m80393e(this.f101449w)).mo94182a();
            } catch (C20615h e10) {
                m97196Z(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f101451y != null) {
            long jM97195Y = m97195Y();
            z10 = false;
            while (jM97195Y <= j10) {
                this.f101438A++;
                jM97195Y = m97195Y();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        AbstractC20618k abstractC20618k = this.f101452z;
        if (abstractC20618k != null) {
            if (abstractC20618k.m94174n()) {
                if (!z10 && m97195Y() == Long.MAX_VALUE) {
                    if (this.f101447u == 2) {
                        m97201e0();
                    } else {
                        m97199c0();
                        this.f101445s = true;
                    }
                }
            } else if (abstractC20618k.f98379b <= j10) {
                AbstractC20618k abstractC20618k2 = this.f101451y;
                if (abstractC20618k2 != null) {
                    abstractC20618k2.mo94194r();
                }
                this.f101438A = abstractC20618k.mo841a(j10);
                this.f101451y = abstractC20618k;
                this.f101452z = null;
                z10 = true;
            }
        }
        if (z10) {
            C15678a.m80393e(this.f101451y);
            m97203g0(this.f101451y.mo842b(j10));
        }
        if (this.f101447u == 2) {
            return;
        }
        while (!this.f101444r) {
            try {
                C20617j c20617jMo94184d = this.f101450x;
                if (c20617jMo94184d == null) {
                    c20617jMo94184d = ((InterfaceC20614g) C15678a.m80393e(this.f101449w)).mo94184d();
                    if (c20617jMo94184d == null) {
                        return;
                    } else {
                        this.f101450x = c20617jMo94184d;
                    }
                }
                if (this.f101447u == 1) {
                    c20617jMo94184d.m94176q(4);
                    ((InterfaceC20614g) C15678a.m80393e(this.f101449w)).mo94183c(c20617jMo94184d);
                    this.f101450x = null;
                    this.f101447u = 2;
                    return;
                }
                int iM91087U = m91087U(this.f101443q, c20617jMo94184d, 0);
                if (iM91087U == -4) {
                    if (c20617jMo94184d.m94174n()) {
                        this.f101444r = true;
                        this.f101446t = false;
                    } else {
                        C18822o1 c18822o1 = this.f101443q.f95686b;
                        if (c18822o1 == null) {
                            return;
                        }
                        c20617jMo94184d.f101435i = c18822o1.f95618p;
                        c20617jMo94184d.m94191t();
                        this.f101446t &= !c20617jMo94184d.m94175o();
                    }
                    if (!this.f101446t) {
                        ((InterfaceC20614g) C15678a.m80393e(this.f101449w)).mo94183c(c20617jMo94184d);
                        this.f101450x = null;
                    }
                } else if (iM91087U == -3) {
                    return;
                }
            } catch (C20615h e11) {
                m97196Z(e11);
                return;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 0) {
            m97198b0((List) message.obj);
            return true;
        }
        C11759a0.m64510a();
        return false;
    }

    public C20620m(InterfaceC20619l interfaceC20619l, Looper looper) {
        this(interfaceC20619l, looper, InterfaceC20616i.f101434a);
    }
}
