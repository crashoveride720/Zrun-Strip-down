package p622s6;

import java.io.EOFException;
import kotlin.jvm.internal.C15509j;
import p614rp.AbstractC18255v;
import p614rp.C18231j;
import p614rp.C18241o;
import p614rp.InterfaceC18262y0;
import p739xn.C20239u;
import to.C18912h;

/* JADX INFO: renamed from: s6.a */
/* JADX INFO: loaded from: classes.dex */
public final class C18404a extends AbstractC18255v {

    /* JADX INFO: renamed from: b */
    public static final a f93939b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final C18241o f93940c = C18241o.f93358d.m88746b("0021F904");

    /* JADX INFO: renamed from: a */
    public final C18231j f93941a;

    public C18404a(InterfaceC18262y0 interfaceC18262y0) {
        super(interfaceC18262y0);
        this.f93941a = new C18231j();
    }

    /* JADX INFO: renamed from: X */
    private final boolean m89335X(long j10) {
        if (this.f93941a.size() >= j10) {
            return true;
        }
        long size = j10 - this.f93941a.size();
        return super.read(this.f93941a, size) == size;
    }

    /* JADX INFO: renamed from: k0 */
    private final long m89336k0(C18241o c18241o) {
        long jM88621P = -1;
        while (true) {
            jM88621P = this.f93941a.m88621P(c18241o.m88730f(0), jM88621P + 1);
            if (jM88621P == -1 || (m89335X(c18241o.m88719F()) && this.f93941a.mo88619N0(jM88621P, c18241o))) {
                break;
            }
        }
        return jM88621P;
    }

    /* JADX INFO: renamed from: c */
    public final long m89337c(C18231j c18231j, long j10) {
        return C18912h.m91893e(this.f93941a.read(c18231j, j10), 0L);
    }

    @Override // p614rp.AbstractC18255v, p614rp.InterfaceC18262y0
    public long read(C18231j c18231j, long j10) throws EOFException {
        m89335X(j10);
        if (this.f93941a.size() == 0) {
            return j10 == 0 ? 0L : -1L;
        }
        long jM89337c = 0;
        while (true) {
            long jM89336k0 = m89336k0(f93940c);
            if (jM89336k0 == -1) {
                break;
            }
            jM89337c += m89337c(c18231j, jM89336k0 + ((long) 4));
            if (m89335X(5L) && this.f93941a.m88610F(4L) == 0 && (((C20239u.m95630b(this.f93941a.m88610F(2L)) & 255) << 8) | (C20239u.m95630b(this.f93941a.m88610F(1L)) & 255)) < 2) {
                c18231j.writeByte(this.f93941a.m88610F(0L));
                c18231j.writeByte(10);
                c18231j.writeByte(0);
                this.f93941a.skip(3L);
            }
        }
        if (jM89337c < j10) {
            jM89337c += m89337c(c18231j, j10 - jM89337c);
        }
        if (jM89337c == 0) {
            return -1L;
        }
        return jM89337c;
    }

    /* JADX INFO: renamed from: s6.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
