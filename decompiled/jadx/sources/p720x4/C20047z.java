package p720x4;

import java.util.Objects;
import kg.AbstractC15379l1;
import p567q2.C17590w;
import p567q2.InterfaceC17574n;
import p593r2.InterfaceC17979g;
import p631t2.C18598a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: x4.z */
/* JADX INFO: loaded from: classes.dex */
public final class C20047z {

    /* JADX INFO: renamed from: a */
    public final C17590w f99522a;

    /* JADX INFO: renamed from: b */
    public final boolean f99523b;

    /* JADX INFO: renamed from: c */
    public final boolean f99524c;

    /* JADX INFO: renamed from: d */
    public final boolean f99525d;

    /* JADX INFO: renamed from: e */
    public final long f99526e;

    /* JADX INFO: renamed from: f */
    public final int f99527f;

    /* JADX INFO: renamed from: g */
    public final C19964f1 f99528g;

    /* JADX INFO: renamed from: h */
    public long f99529h;

    public C20047z(C17590w c17590w, boolean z10, boolean z11, boolean z12, long j10, int i10, C19964f1 c19964f1) {
        C18598a.m90019h((z10 && z11) ? false : true, "Audio and video cannot both be removed");
        if (m95148d(c17590w)) {
            C18598a.m90012a(j10 != -9223372036854775807L);
            C18598a.m90012a((z10 || z12 || !c19964f1.f99017a.isEmpty()) ? false : true);
        }
        this.f99522a = c17590w;
        this.f99523b = z10;
        this.f99524c = z11;
        this.f99525d = z12;
        this.f99526e = j10;
        this.f99527f = i10;
        this.f99528g = c19964f1;
        this.f99529h = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m95148d(C17590w c17590w) {
        return Objects.equals(c17590w.f89735a, "androidx-media3-GapMediaItem");
    }

    /* JADX INFO: renamed from: a */
    public b m95149a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public long m95150b(long j10) {
        long jMo385e;
        long j11 = -9223372036854775807L;
        if (this.f99523b) {
            jMo385e = -9223372036854775807L;
        } else {
            AbstractC15379l1<InterfaceC17979g> abstractC15379l1Mo79325o = this.f99528g.f99017a.iterator();
            jMo385e = j10;
            while (abstractC15379l1Mo79325o.hasNext()) {
                jMo385e = abstractC15379l1Mo79325o.next().mo385e(jMo385e);
            }
        }
        if (!this.f99524c) {
            AbstractC15379l1<InterfaceC17574n> abstractC15379l1Mo79325o2 = this.f99528g.f99018b.iterator();
            while (abstractC15379l1Mo79325o2.hasNext()) {
                j10 = abstractC15379l1Mo79325o2.next().m85780e(j10);
            }
            j11 = j10;
        }
        return Math.max(jMo385e, j11);
    }

    /* JADX INFO: renamed from: c */
    public boolean m95151c() {
        return m95148d(this.f99522a);
    }

    /* JADX INFO: renamed from: x4.z$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public C17590w f99530a;

        /* JADX INFO: renamed from: b */
        public boolean f99531b;

        /* JADX INFO: renamed from: c */
        public boolean f99532c;

        /* JADX INFO: renamed from: d */
        public boolean f99533d;

        /* JADX INFO: renamed from: e */
        public long f99534e;

        /* JADX INFO: renamed from: f */
        public int f99535f;

        /* JADX INFO: renamed from: g */
        public C19964f1 f99536g;

        public b(C17590w c17590w) {
            this.f99530a = c17590w;
            C17590w.h hVar = c17590w.f89736b;
            this.f99534e = hVar == null ? -9223372036854775807L : C18643w0.m90371K0(hVar.f89839i);
            this.f99535f = -2147483647;
            this.f99536g = C19964f1.f99016c;
        }

        /* JADX INFO: renamed from: a */
        public C20047z m95152a() {
            return new C20047z(this.f99530a, this.f99531b, this.f99532c, this.f99533d, this.f99534e, this.f99535f, this.f99536g);
        }

        /* JADX INFO: renamed from: b */
        public b m95153b(long j10) {
            C18598a.m90012a(j10 > 0);
            this.f99534e = j10;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m95154c(C19964f1 c19964f1) {
            this.f99536g = c19964f1;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m95155d(C17590w c17590w) {
            this.f99530a = c17590w;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m95156e(boolean z10) {
            this.f99531b = z10;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public b m95157f(boolean z10) {
            this.f99532c = z10;
            return this;
        }

        public b(C20047z c20047z) {
            this.f99530a = c20047z.f99522a;
            this.f99531b = c20047z.f99523b;
            this.f99532c = c20047z.f99524c;
            this.f99533d = c20047z.f99525d;
            this.f99534e = c20047z.f99526e;
            this.f99535f = c20047z.f99527f;
            this.f99536g = c20047z.f99528g;
        }
    }
}
