package p405j4;

import androidx.media3.common.C1072a;
import java.io.IOException;
import p472m3.InterfaceC15888o0;
import p567q2.C17549a0;
import p567q2.InterfaceC17566j;
import p614rp.C18221f;
import p631t2.C18598a;
import p631t2.C18615i0;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18624n;

/* JADX INFO: renamed from: j4.v */
/* JADX INFO: loaded from: classes.dex */
public final class C14756v implements InterfaceC15888o0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15888o0 f80391a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC14753s.a f80392b;

    /* JADX INFO: renamed from: h */
    public InterfaceC14753s f80398h;

    /* JADX INFO: renamed from: i */
    public C1072a f80399i;

    /* JADX INFO: renamed from: j */
    public boolean f80400j;

    /* JADX INFO: renamed from: c */
    public final C14738d f80393c = new C14738d();

    /* JADX INFO: renamed from: e */
    public int f80395e = 0;

    /* JADX INFO: renamed from: f */
    public int f80396f = 0;

    /* JADX INFO: renamed from: g */
    public byte[] f80397g = C18643w0.f94552f;

    /* JADX INFO: renamed from: d */
    public final C18615i0 f80394d = new C18615i0();

    public C14756v(InterfaceC15888o0 interfaceC15888o0, InterfaceC14753s.a aVar) {
        this.f80391a = interfaceC15888o0;
        this.f80392b = aVar;
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: a */
    public void mo72592a(C1072a c1072a) {
        C18598a.m90016e(c1072a.f4704o);
        C18598a.m90012a(C17549a0.m85621j(c1072a.f4704o) == 3);
        if (!c1072a.equals(this.f80399i)) {
            this.f80399i = c1072a;
            this.f80398h = this.f80392b.mo76470b(c1072a) ? this.f80392b.mo76471c(c1072a) : null;
        }
        InterfaceC14753s interfaceC14753s = this.f80398h;
        InterfaceC15888o0 interfaceC15888o0 = this.f80391a;
        if (interfaceC14753s == null) {
            interfaceC15888o0.mo72592a(c1072a);
        } else {
            interfaceC15888o0.mo72592a(c1072a.m5405b().m5489y0("application/x-media3-cues").m5459U(c1072a.f4704o).m5452C0(Long.MAX_VALUE).m5463Y(this.f80392b.mo76469a(c1072a)).m5454P());
        }
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: b */
    public void mo72593b(final long j10, final int i10, int i11, int i12, InterfaceC15888o0.a aVar) {
        if (this.f80398h == null) {
            this.f80391a.mo72593b(j10, i10, i11, i12, aVar);
            return;
        }
        C18598a.m90013b(aVar == null, "DRM on subtitles is not supported");
        int i13 = (this.f80396f - i12) - i11;
        try {
            this.f80398h.mo76491a(this.f80397g, i13, i11, InterfaceC14753s.b.m76495b(), new InterfaceC18624n() { // from class: j4.u
                @Override // p631t2.InterfaceC18624n
                public final void accept(Object obj) {
                    this.f80388a.m76499j((C14739e) obj, j10, i10);
                }
            });
        } catch (RuntimeException e10) {
            if (!this.f80400j) {
                throw e10;
            }
            C18642w.m90345j("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e10);
        }
        int i14 = i13 + i11;
        this.f80395e = i14;
        if (i14 == this.f80396f) {
            this.f80395e = 0;
            this.f80396f = 0;
        }
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: c */
    public int mo72594c(InterfaceC17566j interfaceC17566j, int i10, boolean z10, int i11) throws IOException {
        if (this.f80398h == null) {
            return this.f80391a.mo72594c(interfaceC17566j, i10, z10, i11);
        }
        m76498i(i10);
        int i12 = interfaceC17566j.read(this.f80397g, this.f80396f, i10);
        if (i12 != -1) {
            this.f80396f += i12;
            return i12;
        }
        if (z10) {
            return -1;
        }
        C18221f.m88573a();
        return 0;
    }

    @Override // p472m3.InterfaceC15888o0
    /* JADX INFO: renamed from: g */
    public void mo72595g(C18615i0 c18615i0, int i10, int i11) {
        if (this.f80398h == null) {
            this.f80391a.mo72595g(c18615i0, i10, i11);
            return;
        }
        m76498i(i10);
        c18615i0.m90128q(this.f80397g, this.f80396f, i10);
        this.f80396f += i10;
    }

    /* JADX INFO: renamed from: i */
    public final void m76498i(int i10) {
        int length = this.f80397g.length;
        int i11 = this.f80396f;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f80395e;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f80397g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f80395e, bArr2, 0, i12);
        this.f80395e = 0;
        this.f80396f = i12;
        this.f80397g = bArr2;
    }

    /* JADX INFO: renamed from: j */
    public final void m76499j(C14739e c14739e, long j10, int i10) {
        long j11;
        C18598a.m90020i(this.f80399i);
        byte[] bArrM76461a = this.f80393c.m76461a(c14739e.f80353a, c14739e.f80355c);
        this.f80394d.m90108X(bArrM76461a);
        this.f80391a.m81268f(this.f80394d, bArrM76461a.length);
        long j12 = c14739e.f80354b;
        C1072a c1072a = this.f80399i;
        if (j12 == -9223372036854775807L) {
            C18598a.m90018g(c1072a.f4709t == Long.MAX_VALUE);
            j11 = j10;
        } else {
            long j13 = c1072a.f4709t;
            j11 = j13 == Long.MAX_VALUE ? j12 + j10 : j12 + j13;
        }
        this.f80391a.mo72593b(j11, i10 | 1, bArrM76461a.length, 0, null);
    }

    /* JADX INFO: renamed from: k */
    public void m76500k(boolean z10) {
        this.f80400j = z10;
    }
}
