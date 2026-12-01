package p344g3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;
import kg.AbstractC15407z;
import p321f3.InterfaceC13505c0;
import p405j4.AbstractC14751q;
import p405j4.C14736b;
import p405j4.C14739e;
import p405j4.C14747m;
import p405j4.C14750p;
import p405j4.InterfaceC14745k;
import p405j4.InterfaceC14746l;
import p567q2.C17549a0;
import p618s2.C18339a;
import p618s2.C18341c;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p692w2.C19651e;
import p692w2.C19652f;
import p745y2.AbstractC20428i;
import p745y2.C20507v2;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: g3.i */
/* JADX INFO: loaded from: classes.dex */
public final class C13826i extends AbstractC20428i implements Handler.Callback {

    /* JADX INFO: renamed from: A */
    public AbstractC14751q f76792A;

    /* JADX INFO: renamed from: B */
    public AbstractC14751q f76793B;

    /* JADX INFO: renamed from: C */
    public int f76794C;

    /* JADX INFO: renamed from: D */
    public final Handler f76795D;

    /* JADX INFO: renamed from: E */
    public final InterfaceC13825h f76796E;

    /* JADX INFO: renamed from: F */
    public final C20507v2 f76797F;

    /* JADX INFO: renamed from: G */
    public boolean f76798G;

    /* JADX INFO: renamed from: H */
    public boolean f76799H;

    /* JADX INFO: renamed from: I */
    public C1072a f76800I;

    /* JADX INFO: renamed from: J */
    public long f76801J;

    /* JADX INFO: renamed from: K */
    public long f76802K;

    /* JADX INFO: renamed from: L */
    public boolean f76803L;

    /* JADX INFO: renamed from: s */
    public final C14736b f76804s;

    /* JADX INFO: renamed from: t */
    public final C19652f f76805t;

    /* JADX INFO: renamed from: u */
    public InterfaceC13818a f76806u;

    /* JADX INFO: renamed from: v */
    public final InterfaceC13824g f76807v;

    /* JADX INFO: renamed from: w */
    public boolean f76808w;

    /* JADX INFO: renamed from: x */
    public int f76809x;

    /* JADX INFO: renamed from: y */
    public InterfaceC14746l f76810y;

    /* JADX INFO: renamed from: z */
    public C14750p f76811z;

    public C13826i(InterfaceC13825h interfaceC13825h, Looper looper, InterfaceC13824g interfaceC13824g) {
        super(3);
        this.f76796E = (InterfaceC13825h) C18598a.m90016e(interfaceC13825h);
        this.f76795D = looper == null ? null : C18643w0.m90456x(looper, this);
        this.f76807v = interfaceC13824g;
        this.f76804s = new C14736b();
        this.f76805t = new C19652f(1);
        this.f76797F = new C20507v2();
        this.f76802K = -9223372036854775807L;
        this.f76801J = -9223372036854775807L;
        this.f76803L = false;
    }

    /* JADX INFO: renamed from: A0 */
    public static boolean m73326A0(C1072a c1072a) {
        return Objects.equals(c1072a.f4704o, "application/x-media3-cues");
    }

    /* JADX INFO: renamed from: v0 */
    private long m73327v0(long j10) {
        C18598a.m90018g(j10 != -9223372036854775807L);
        return j10 - m96430a0();
    }

    /* JADX INFO: renamed from: x0 */
    public static boolean m73328x0(InterfaceC14745k interfaceC14745k, long j10) {
        return interfaceC14745k != null && interfaceC14745k.mo76467d() > 0 && interfaceC14745k.mo76466c(interfaceC14745k.mo76467d() - 1) > j10;
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m73329B0(long j10) {
        if (this.f76798G || m96440o0(this.f76797F, this.f76805t, 0) != -4) {
            return false;
        }
        if (this.f76805t.m94044l()) {
            this.f76798G = true;
            return false;
        }
        this.f76805t.m94058u();
        ByteBuffer byteBuffer = (ByteBuffer) C18598a.m90016e(this.f76805t.f98245d);
        C14739e c14739eM76460a = this.f76804s.m76460a(this.f76805t.f98247f, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f76805t.mo9047f();
        return this.f76806u.mo73317d(c14739eM76460a, j10);
    }

    /* JADX INFO: renamed from: C0 */
    public final void m73330C0() {
        this.f76811z = null;
        this.f76794C = -1;
        AbstractC14751q abstractC14751q = this.f76792A;
        if (abstractC14751q != null) {
            abstractC14751q.mo9040s();
            this.f76792A = null;
        }
        AbstractC14751q abstractC14751q2 = this.f76793B;
        if (abstractC14751q2 != null) {
            abstractC14751q2.mo9040s();
            this.f76793B = null;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m73331D0() {
        m73330C0();
        ((InterfaceC14746l) C18598a.m90016e(this.f76810y)).release();
        this.f76810y = null;
        this.f76809x = 0;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m73332E0(long j10) {
        boolean zM73329B0 = m73329B0(j10);
        long jMo73316c = this.f76806u.mo73316c(this.f76801J);
        if (jMo73316c == Long.MIN_VALUE && this.f76798G && !zM73329B0) {
            this.f76799H = true;
        }
        if (jMo73316c != Long.MIN_VALUE && jMo73316c <= j10) {
            zM73329B0 = true;
        }
        if (zM73329B0) {
            AbstractC15407z<C18339a> abstractC15407zMo73314a = this.f76806u.mo73314a(j10);
            long jMo73315b = this.f76806u.mo73315b(j10);
            m73336I0(new C18341c(abstractC15407zMo73314a, m73327v0(jMo73315b)));
            this.f76806u.mo73318e(jMo73315b);
        }
        this.f76801J = j10;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m73333F0(long j10) throws C19651e {
        boolean z10;
        this.f76801J = j10;
        if (this.f76793B == null) {
            ((InterfaceC14746l) C18598a.m90016e(this.f76810y)).mo76478b(j10);
            try {
                this.f76793B = ((InterfaceC14746l) C18598a.m90016e(this.f76810y)).mo9033a();
            } catch (C14747m e10) {
                m73341w0(e10);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f76792A != null) {
            long jM73340u0 = m73340u0();
            z10 = false;
            while (jM73340u0 <= j10) {
                this.f76794C++;
                jM73340u0 = m73340u0();
                z10 = true;
            }
        } else {
            z10 = false;
        }
        AbstractC14751q abstractC14751q = this.f76793B;
        if (abstractC14751q != null) {
            if (abstractC14751q.m94044l()) {
                if (!z10 && m73340u0() == Long.MAX_VALUE) {
                    if (this.f76809x == 2) {
                        m73334G0();
                    } else {
                        m73330C0();
                        this.f76799H = true;
                    }
                }
            } else if (abstractC14751q.f98253b <= j10) {
                AbstractC14751q abstractC14751q2 = this.f76792A;
                if (abstractC14751q2 != null) {
                    abstractC14751q2.mo9040s();
                }
                this.f76794C = abstractC14751q.mo76464a(j10);
                this.f76792A = abstractC14751q;
                this.f76793B = null;
                z10 = true;
            }
        }
        if (z10) {
            C18598a.m90016e(this.f76792A);
            m73336I0(new C18341c(this.f76792A.mo76465b(j10), m73327v0(m73339t0(j10))));
        }
        if (this.f76809x == 2) {
            return;
        }
        while (!this.f76798G) {
            try {
                C14750p c14750pMo78863d = this.f76811z;
                if (c14750pMo78863d == null) {
                    c14750pMo78863d = ((InterfaceC14746l) C18598a.m90016e(this.f76810y)).mo78863d();
                    if (c14750pMo78863d == null) {
                        return;
                    } else {
                        this.f76811z = c14750pMo78863d;
                    }
                }
                if (this.f76809x == 1) {
                    c14750pMo78863d.m94049r(4);
                    ((InterfaceC14746l) C18598a.m90016e(this.f76810y)).mo78862c(c14750pMo78863d);
                    this.f76811z = null;
                    this.f76809x = 2;
                    return;
                }
                int iM96440o0 = m96440o0(this.f76797F, c14750pMo78863d, 0);
                if (iM96440o0 == -4) {
                    if (c14750pMo78863d.m94044l()) {
                        this.f76798G = true;
                        this.f76808w = false;
                    } else {
                        C1072a c1072a = this.f76797F.f101089b;
                        if (c1072a == null) {
                            return;
                        }
                        c14750pMo78863d.f80376j = c1072a.f4709t;
                        c14750pMo78863d.m94058u();
                        this.f76808w &= !c14750pMo78863d.m94046n();
                    }
                    if (!this.f76808w) {
                        ((InterfaceC14746l) C18598a.m90016e(this.f76810y)).mo78862c(c14750pMo78863d);
                        this.f76811z = null;
                    }
                } else if (iM96440o0 == -3) {
                    return;
                }
            } catch (C14747m e11) {
                m73341w0(e11);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m73334G0() {
        m73331D0();
        m73342y0();
    }

    /* JADX INFO: renamed from: H0 */
    public void m73335H0(long j10) {
        C18598a.m90018g(mo96444r());
        this.f76802K = j10;
    }

    /* JADX INFO: renamed from: I0 */
    public final void m73336I0(C18341c c18341c) {
        Handler handler = this.f76795D;
        if (handler != null) {
            handler.obtainMessage(1, c18341c).sendToTarget();
        } else {
            m73343z0(c18341c);
        }
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: a */
    public boolean mo629a() {
        return this.f76799H;
    }

    @Override // p745y2.InterfaceC20518x3
    /* JADX INFO: renamed from: b */
    public int mo9055b(C1072a c1072a) {
        if (m73326A0(c1072a) || this.f76807v.mo73324b(c1072a)) {
            return InterfaceC20518x3.m96837o(c1072a.f4688P == 0 ? 4 : 2);
        }
        return C17549a0.m85625n(c1072a.f4704o) ? InterfaceC20518x3.m96837o(1) : InterfaceC20518x3.m96837o(0);
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: c */
    public boolean mo631c() {
        C1072a c1072a = this.f76800I;
        if (c1072a == null) {
            return true;
        }
        if (!m73326A0((C1072a) C18598a.m90016e(c1072a))) {
            return !this.f76799H && (!this.f76798G || m73328x0(this.f76792A, this.f76801J) || m73328x0(this.f76793B, this.f76801J) || this.f76811z == null);
        }
        if (((InterfaceC13818a) C18598a.m90016e(this.f76806u)).mo73316c(this.f76801J) != Long.MIN_VALUE) {
            return true;
        }
        try {
            mo96442q();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: d0 */
    public void mo633d0() {
        this.f76800I = null;
        this.f76802K = -9223372036854775807L;
        m73338s0();
        this.f76801J = -9223372036854775807L;
        if (this.f76810y != null) {
            m73331D0();
        }
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: g0 */
    public void mo636g0(long j10, boolean z10) {
        this.f76801J = j10;
        InterfaceC13818a interfaceC13818a = this.f76806u;
        if (interfaceC13818a != null) {
            interfaceC13818a.clear();
        }
        m73338s0();
        this.f76798G = false;
        this.f76799H = false;
        this.f76802K = -9223372036854775807L;
        C1072a c1072a = this.f76800I;
        if (c1072a == null || m73326A0(c1072a)) {
            return;
        }
        if (this.f76809x != 0) {
            m73334G0();
            return;
        }
        m73330C0();
        InterfaceC14746l interfaceC14746l = (InterfaceC14746l) C18598a.m90016e(this.f76810y);
        interfaceC14746l.flush();
        interfaceC14746l.mo78864f(m96427X());
    }

    @Override // p745y2.InterfaceC20513w3, p745y2.InterfaceC20518x3
    public String getName() {
        return "TextRenderer";
    }

    @Override // p745y2.InterfaceC20513w3
    /* JADX INFO: renamed from: h */
    public void mo9056h(long j10, long j11) throws C19651e {
        if (mo96444r()) {
            long j12 = this.f76802K;
            if (j12 != -9223372036854775807L && j10 >= j12) {
                m73330C0();
                this.f76799H = true;
            }
        }
        if (this.f76799H) {
            return;
        }
        if (m73326A0((C1072a) C18598a.m90016e(this.f76800I))) {
            C18598a.m90016e(this.f76806u);
            m73332E0(j10);
        } else {
            m73337r0();
            m73333F0(j10);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 1) {
            m73343z0((C18341c) message.obj);
            return true;
        }
        C11759a0.m64510a();
        return false;
    }

    @Override // p745y2.AbstractC20428i
    /* JADX INFO: renamed from: m0 */
    public void mo9057m0(C1072a[] c1072aArr, long j10, long j11, InterfaceC13505c0.b bVar) {
        C1072a c1072a = c1072aArr[0];
        this.f76800I = c1072a;
        if (m73326A0(c1072a)) {
            this.f76806u = this.f76800I.f4685M == 1 ? new C13822e() : new C13823f();
            return;
        }
        m73337r0();
        if (this.f76810y != null) {
            this.f76809x = 1;
        } else {
            m73342y0();
        }
    }

    /* JADX INFO: renamed from: r0 */
    public final void m73337r0() {
        C18598a.m90019h(this.f76803L || Objects.equals(this.f76800I.f4704o, "application/cea-608") || Objects.equals(this.f76800I.f4704o, "application/x-mp4-cea-608") || Objects.equals(this.f76800I.f4704o, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f76800I.f4704o + " samples (expected application/x-media3-cues).");
    }

    /* JADX INFO: renamed from: s0 */
    public final void m73338s0() {
        m73336I0(new C18341c(AbstractC15407z.m79719C(), m73327v0(this.f76801J)));
    }

    /* JADX INFO: renamed from: t0 */
    public final long m73339t0(long j10) {
        int iMo76464a = this.f76792A.mo76464a(j10);
        if (iMo76464a == 0 || this.f76792A.mo76467d() == 0) {
            return this.f76792A.f98253b;
        }
        AbstractC14751q abstractC14751q = this.f76792A;
        return iMo76464a == -1 ? abstractC14751q.mo76466c(abstractC14751q.mo76467d() - 1) : abstractC14751q.mo76466c(iMo76464a - 1);
    }

    /* JADX INFO: renamed from: u0 */
    public final long m73340u0() {
        if (this.f76794C == -1) {
            return Long.MAX_VALUE;
        }
        C18598a.m90016e(this.f76792A);
        if (this.f76794C >= this.f76792A.mo76467d()) {
            return Long.MAX_VALUE;
        }
        return this.f76792A.mo76466c(this.f76794C);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m73341w0(C14747m c14747m) {
        C18642w.m90340e("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f76800I, c14747m);
        m73338s0();
        m73334G0();
    }

    /* JADX INFO: renamed from: y0 */
    public final void m73342y0() {
        this.f76808w = true;
        InterfaceC14746l interfaceC14746lMo73323a = this.f76807v.mo73323a((C1072a) C18598a.m90016e(this.f76800I));
        this.f76810y = interfaceC14746lMo73323a;
        interfaceC14746lMo73323a.mo78864f(m96427X());
    }

    /* JADX INFO: renamed from: z0 */
    public final void m73343z0(C18341c c18341c) {
        this.f76796E.onCues(c18341c.f93654a);
        this.f76796E.mo73325y(c18341c);
    }

    public C13826i(InterfaceC13825h interfaceC13825h, Looper looper) {
        this(interfaceC13825h, looper, InterfaceC13824g.f76790a);
    }
}
