package p360h4;

import androidx.media3.common.C1072a;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p472m3.C15876i0;
import p472m3.InterfaceC15878j0;
import p472m3.InterfaceC15888o0;
import p472m3.InterfaceC15891q;
import p472m3.InterfaceC15893r;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18643w0;

/* JADX INFO: renamed from: h4.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14152i {

    /* JADX INFO: renamed from: b */
    public InterfaceC15888o0 f78166b;

    /* JADX INFO: renamed from: c */
    public InterfaceC15893r f78167c;

    /* JADX INFO: renamed from: d */
    public InterfaceC14150g f78168d;

    /* JADX INFO: renamed from: e */
    public long f78169e;

    /* JADX INFO: renamed from: f */
    public long f78170f;

    /* JADX INFO: renamed from: g */
    public long f78171g;

    /* JADX INFO: renamed from: h */
    public int f78172h;

    /* JADX INFO: renamed from: i */
    public int f78173i;

    /* JADX INFO: renamed from: k */
    public long f78175k;

    /* JADX INFO: renamed from: l */
    public boolean f78176l;

    /* JADX INFO: renamed from: m */
    public boolean f78177m;

    /* JADX INFO: renamed from: a */
    public final C14148e f78165a = new C14148e();

    /* JADX INFO: renamed from: j */
    public b f78174j = new b();

    /* JADX INFO: renamed from: h4.i$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public C1072a f78178a;

        /* JADX INFO: renamed from: b */
        public InterfaceC14150g f78179b;
    }

    /* JADX INFO: renamed from: h4.i$c */
    public static final class c implements InterfaceC14150g {
        public c() {
        }

        @Override // p360h4.InterfaceC14150g
        /* JADX INFO: renamed from: a */
        public long mo74497a(InterfaceC15891q interfaceC15891q) {
            return -1L;
        }

        @Override // p360h4.InterfaceC14150g
        /* JADX INFO: renamed from: b */
        public InterfaceC15878j0 mo74498b() {
            return new InterfaceC15878j0.b(-9223372036854775807L);
        }

        @Override // p360h4.InterfaceC14150g
        /* JADX INFO: renamed from: c */
        public void mo74499c(long j10) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m74526a() {
        C18598a.m90020i(this.f78166b);
        C18643w0.m90423h(this.f78167c);
    }

    /* JADX INFO: renamed from: b */
    public long m74527b(long j10) {
        return (j10 * 1000000) / ((long) this.f78173i);
    }

    /* JADX INFO: renamed from: c */
    public long m74528c(long j10) {
        return (((long) this.f78173i) * j10) / 1000000;
    }

    /* JADX INFO: renamed from: d */
    public void m74529d(InterfaceC15893r interfaceC15893r, InterfaceC15888o0 interfaceC15888o0) {
        this.f78167c = interfaceC15893r;
        this.f78166b = interfaceC15888o0;
        mo74508l(true);
    }

    /* JADX INFO: renamed from: e */
    public void mo74530e(long j10) {
        this.f78171g = j10;
    }

    /* JADX INFO: renamed from: f */
    public abstract long mo74506f(C18615i0 c18615i0);

    /* JADX INFO: renamed from: g */
    public final int m74531g(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        m74526a();
        int i10 = this.f78172h;
        if (i10 == 0) {
            return m74533j(interfaceC15891q);
        }
        if (i10 == 1) {
            interfaceC15891q.mo81224i((int) this.f78170f);
            this.f78172h = 2;
            return 0;
        }
        if (i10 == 2) {
            C18643w0.m90423h(this.f78168d);
            return m74534k(interfaceC15891q, c15876i0);
        }
        if (i10 == 3) {
            return -1;
        }
        C11759a0.m64510a();
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m74532h(InterfaceC15891q interfaceC15891q) throws IOException {
        while (this.f78165a.m74517d(interfaceC15891q)) {
            this.f78175k = interfaceC15891q.getPosition() - this.f78170f;
            if (!mo74507i(this.f78165a.m74516c(), this.f78170f, this.f78174j)) {
                return true;
            }
            this.f78170f = interfaceC15891q.getPosition();
        }
        this.f78172h = 3;
        return false;
    }

    /* JADX INFO: renamed from: i */
    public abstract boolean mo74507i(C18615i0 c18615i0, long j10, b bVar) throws IOException;

    /* JADX INFO: renamed from: j */
    public final int m74533j(InterfaceC15891q interfaceC15891q) throws IOException {
        if (!m74532h(interfaceC15891q)) {
            return -1;
        }
        C1072a c1072a = this.f78174j.f78178a;
        this.f78173i = c1072a.f4680H;
        if (!this.f78177m) {
            this.f78166b.mo72592a(c1072a);
            this.f78177m = true;
        }
        InterfaceC14150g interfaceC14150g = this.f78174j.f78179b;
        if (interfaceC14150g != null) {
            this.f78168d = interfaceC14150g;
        } else if (interfaceC15891q.getLength() == -1) {
            this.f78168d = new c();
        } else {
            C14149f c14149fM74515b = this.f78165a.m74515b();
            this.f78168d = new C14144a(this, this.f78170f, interfaceC15891q.getLength(), c14149fM74515b.f78158h + c14149fM74515b.f78159i, c14149fM74515b.f78153c, (c14149fM74515b.f78152b & 4) != 0);
        }
        this.f78172h = 2;
        this.f78165a.m74519f();
        return 0;
    }

    /* JADX INFO: renamed from: k */
    public final int m74534k(InterfaceC15891q interfaceC15891q, C15876i0 c15876i0) throws IOException {
        long jMo74497a = this.f78168d.mo74497a(interfaceC15891q);
        if (jMo74497a >= 0) {
            c15876i0.f84255a = jMo74497a;
            return 1;
        }
        if (jMo74497a < -1) {
            mo74530e(-(jMo74497a + 2));
        }
        if (!this.f78176l) {
            InterfaceC15878j0 interfaceC15878j0 = (InterfaceC15878j0) C18598a.m90020i(this.f78168d.mo74498b());
            this.f78167c.mo72505u(interfaceC15878j0);
            this.f78166b.m81266d(interfaceC15878j0.mo72506f());
            this.f78176l = true;
        }
        if (this.f78175k <= 0 && !this.f78165a.m74517d(interfaceC15891q)) {
            this.f78172h = 3;
            return -1;
        }
        this.f78175k = 0L;
        C18615i0 c18615i0M74516c = this.f78165a.m74516c();
        long jMo74506f = mo74506f(c18615i0M74516c);
        if (jMo74506f >= 0) {
            long j10 = this.f78171g;
            if (j10 + jMo74506f >= this.f78169e) {
                long jM74527b = m74527b(j10);
                this.f78166b.m81268f(c18615i0M74516c, c18615i0M74516c.m90121j());
                this.f78166b.mo72593b(jM74527b, 1, c18615i0M74516c.m90121j(), 0, null);
                this.f78169e = -1L;
            }
        }
        this.f78171g += jMo74506f;
        return 0;
    }

    /* JADX INFO: renamed from: l */
    public void mo74508l(boolean z10) {
        if (z10) {
            this.f78174j = new b();
            this.f78170f = 0L;
            this.f78172h = 0;
        } else {
            this.f78172h = 1;
        }
        this.f78169e = -1L;
        this.f78171g = 0L;
    }

    /* JADX INFO: renamed from: m */
    public final void m74535m(long j10, long j11) {
        this.f78165a.m74518e();
        if (j10 == 0) {
            mo74508l(!this.f78176l);
        } else if (this.f78172h != 0) {
            this.f78169e = m74528c(j11);
            ((InterfaceC14150g) C18643w0.m90423h(this.f78168d)).mo74499c(this.f78169e);
            this.f78172h = 2;
        }
    }
}
