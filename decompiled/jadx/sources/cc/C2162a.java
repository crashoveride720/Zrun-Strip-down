package cc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import p330fc.C13648k;
import p456ld.C15678a;
import p456ld.C15681b0;
import p640tb.C18822o1;
import p754yb.C20603v;
import p754yb.InterfaceC20589h;
import p754yb.InterfaceC20590i;
import p754yb.InterfaceC20591j;
import p754yb.InterfaceC20604w;

/* JADX INFO: renamed from: cc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C2162a implements InterfaceC20589h {

    /* JADX INFO: renamed from: b */
    public InterfaceC20591j f9819b;

    /* JADX INFO: renamed from: c */
    public int f9820c;

    /* JADX INFO: renamed from: d */
    public int f9821d;

    /* JADX INFO: renamed from: e */
    public int f9822e;

    /* JADX INFO: renamed from: g */
    public MotionPhotoMetadata f9824g;

    /* JADX INFO: renamed from: h */
    public InterfaceC20590i f9825h;

    /* JADX INFO: renamed from: i */
    public C2164c f9826i;

    /* JADX INFO: renamed from: j */
    public C13648k f9827j;

    /* JADX INFO: renamed from: a */
    public final C15681b0 f9818a = new C15681b0(6);

    /* JADX INFO: renamed from: f */
    public long f9823f = -1;

    /* JADX INFO: renamed from: d */
    public static MotionPhotoMetadata m9201d(String str, long j10) throws IOException {
        C2163b c2163bM9220a;
        if (j10 == -1 || (c2163bM9220a = C2166e.m9220a(str)) == null) {
            return null;
        }
        return c2163bM9220a.m9211a(j10);
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: a */
    public void mo807a(long j10, long j11) {
        if (j10 == 0) {
            this.f9820c = 0;
            this.f9827j = null;
        } else if (this.f9820c == 5) {
            ((C13648k) C15678a.m80393e(this.f9827j)).mo807a(j10, j11);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9202b(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f9818a.m80430L(2);
        interfaceC20590i.mo97096k(this.f9818a.m80439d(), 0, 2);
        interfaceC20590i.mo97092g(this.f9818a.m80428J() - 2);
    }

    /* JADX INFO: renamed from: c */
    public final void m9203c() {
        m9204e(new Metadata.Entry[0]);
        ((InterfaceC20591j) C15678a.m80393e(this.f9819b)).mo9214j();
        this.f9819b.mo9216u(new InterfaceC20604w.b(-9223372036854775807L));
        this.f9820c = 6;
    }

    /* JADX INFO: renamed from: e */
    public final void m9204e(Metadata.Entry... entryArr) {
        ((InterfaceC20591j) C15678a.m80393e(this.f9819b)).mo9215l(1024, 4).mo88149e(new C18822o1.b().m91454K("image/jpeg").m91467X(new Metadata(entryArr)).m91448E());
    }

    /* JADX INFO: renamed from: f */
    public final int m9205f(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f9818a.m80430L(2);
        interfaceC20590i.mo97096k(this.f9818a.m80439d(), 0, 2);
        return this.f9818a.m80428J();
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: g */
    public void mo812g(InterfaceC20591j interfaceC20591j) {
        this.f9819b = interfaceC20591j;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: h */
    public int mo813h(InterfaceC20590i interfaceC20590i, C20603v c20603v) throws IOException {
        int i10 = this.f9820c;
        if (i10 == 0) {
            m9206j(interfaceC20590i);
            return 0;
        }
        if (i10 == 1) {
            m9208l(interfaceC20590i);
            return 0;
        }
        if (i10 == 2) {
            m9207k(interfaceC20590i);
            return 0;
        }
        if (i10 == 4) {
            long position = interfaceC20590i.getPosition();
            long j10 = this.f9823f;
            if (position != j10) {
                c20603v.f101369a = j10;
                return 1;
            }
            m9209m(interfaceC20590i);
            return 0;
        }
        if (i10 != 5) {
            if (i10 == 6) {
                return -1;
            }
            C11759a0.m64510a();
            return 0;
        }
        if (this.f9826i == null || interfaceC20590i != this.f9825h) {
            this.f9825h = interfaceC20590i;
            this.f9826i = new C2164c(interfaceC20590i, this.f9823f);
        }
        int iMo813h = ((C13648k) C15678a.m80393e(this.f9827j)).mo813h(this.f9826i, c20603v);
        if (iMo813h == 1) {
            c20603v.f101369a += this.f9823f;
        }
        return iMo813h;
    }

    @Override // p754yb.InterfaceC20589h
    /* JADX INFO: renamed from: i */
    public boolean mo814i(InterfaceC20590i interfaceC20590i) throws IOException {
        if (m9205f(interfaceC20590i) != 65496) {
            return false;
        }
        int iM9205f = m9205f(interfaceC20590i);
        this.f9821d = iM9205f;
        if (iM9205f == 65504) {
            m9202b(interfaceC20590i);
            this.f9821d = m9205f(interfaceC20590i);
        }
        if (this.f9821d != 65505) {
            return false;
        }
        interfaceC20590i.mo97092g(2);
        this.f9818a.m80430L(6);
        interfaceC20590i.mo97096k(this.f9818a.m80439d(), 0, 6);
        return this.f9818a.m80424F() == 1165519206 && this.f9818a.m80428J() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final void m9206j(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f9818a.m80430L(2);
        interfaceC20590i.readFully(this.f9818a.m80439d(), 0, 2);
        int iM80428J = this.f9818a.m80428J();
        this.f9821d = iM80428J;
        if (iM80428J == 65498) {
            if (this.f9823f != -1) {
                this.f9820c = 4;
                return;
            } else {
                m9203c();
                return;
            }
        }
        if ((iM80428J < 65488 || iM80428J > 65497) && iM80428J != 65281) {
            this.f9820c = 1;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m9207k(InterfaceC20590i interfaceC20590i) throws IOException {
        String strM80459x;
        int i10 = this.f9821d;
        int i11 = this.f9822e;
        if (i10 == 65505) {
            C15681b0 c15681b0 = new C15681b0(i11);
            interfaceC20590i.readFully(c15681b0.m80439d(), 0, this.f9822e);
            if (this.f9824g == null && "http://ns.adobe.com/xap/1.0/".equals(c15681b0.m80459x()) && (strM80459x = c15681b0.m80459x()) != null) {
                MotionPhotoMetadata motionPhotoMetadataM9201d = m9201d(strM80459x, interfaceC20590i.getLength());
                this.f9824g = motionPhotoMetadataM9201d;
                if (motionPhotoMetadataM9201d != null) {
                    this.f9823f = motionPhotoMetadataM9201d.videoStartPosition;
                }
            }
        } else {
            interfaceC20590i.mo97094i(i11);
        }
        this.f9820c = 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m9208l(InterfaceC20590i interfaceC20590i) throws IOException {
        this.f9818a.m80430L(2);
        interfaceC20590i.readFully(this.f9818a.m80439d(), 0, 2);
        this.f9822e = this.f9818a.m80428J() - 2;
        this.f9820c = 2;
    }

    /* JADX INFO: renamed from: m */
    public final void m9209m(InterfaceC20590i interfaceC20590i) throws IOException {
        if (!interfaceC20590i.mo97089b(this.f9818a.m80439d(), 0, 1, true)) {
            m9203c();
            return;
        }
        interfaceC20590i.mo97090d();
        if (this.f9827j == null) {
            this.f9827j = new C13648k();
        }
        C2164c c2164c = new C2164c(interfaceC20590i, this.f9823f);
        this.f9826i = c2164c;
        if (!this.f9827j.mo814i(c2164c)) {
            m9203c();
        } else {
            this.f9827j.mo812g(new C2165d(this.f9823f, (InterfaceC20591j) C15678a.m80393e(this.f9819b)));
            m9210n();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m9210n() {
        m9204e((Metadata.Entry) C15678a.m80393e(this.f9824g));
        this.f9820c = 5;
    }

    @Override // p754yb.InterfaceC20589h
    public void release() {
        C13648k c13648k = this.f9827j;
        if (c13648k != null) {
            c13648k.release();
        }
    }
}
