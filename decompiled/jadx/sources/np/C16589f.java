package np;

import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;
import p563pp.AbstractC17522c;
import p614rp.C18230i0;

/* JADX INFO: renamed from: np.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C16589f {

    /* JADX INFO: renamed from: a */
    public boolean f86311a;

    /* JADX INFO: renamed from: b */
    public boolean f86312b;

    /* JADX INFO: renamed from: c */
    public boolean f86313c;

    /* JADX INFO: renamed from: d */
    public boolean f86314d;

    /* JADX INFO: renamed from: e */
    public boolean f86315e;

    /* JADX INFO: renamed from: f */
    public String f86316f;

    /* JADX INFO: renamed from: g */
    public boolean f86317g;

    /* JADX INFO: renamed from: h */
    public String f86318h;

    /* JADX INFO: renamed from: i */
    public EnumC16579a f86319i;

    /* JADX INFO: renamed from: j */
    public boolean f86320j;

    /* JADX INFO: renamed from: k */
    public boolean f86321k;

    /* JADX INFO: renamed from: l */
    public boolean f86322l;

    /* JADX INFO: renamed from: m */
    public boolean f86323m;

    /* JADX INFO: renamed from: n */
    public boolean f86324n;

    /* JADX INFO: renamed from: o */
    public boolean f86325o;

    /* JADX INFO: renamed from: p */
    public boolean f86326p;

    /* JADX INFO: renamed from: q */
    public AbstractC17522c f86327q;

    public C16589f(AbstractC16581b abstractC16581b) {
        abstractC16581b.getClass();
        this.f86311a = abstractC16581b.m83165c().m83207i();
        this.f86312b = abstractC16581b.m83165c().m83208j();
        this.f86313c = abstractC16581b.m83165c().m83209k();
        this.f86314d = abstractC16581b.m83165c().m83215q();
        this.f86315e = abstractC16581b.m83165c().m83211m();
        this.f86316f = abstractC16581b.m83165c().m83212n();
        this.f86317g = abstractC16581b.m83165c().m83205g();
        this.f86318h = abstractC16581b.m83165c().m83203e();
        this.f86319i = abstractC16581b.m83165c().m83204f();
        this.f86320j = abstractC16581b.m83165c().m83213o();
        abstractC16581b.m83165c().m83210l();
        this.f86321k = abstractC16581b.m83165c().m83206h();
        this.f86322l = abstractC16581b.m83165c().m83202d();
        this.f86323m = abstractC16581b.m83165c().m83199a();
        this.f86324n = abstractC16581b.m83165c().m83200b();
        this.f86325o = abstractC16581b.m83165c().m83201c();
        this.f86326p = abstractC16581b.m83165c().m83214p();
        this.f86327q = abstractC16581b.m83166d();
    }

    /* JADX INFO: renamed from: a */
    public final C16593h m83182a() {
        if (this.f86326p) {
            if (!C15526s.m79938b(this.f86318h, "type")) {
                C16412h0.m82600a("Class discriminator should not be specified when array polymorphism is specified");
                return null;
            }
            if (this.f86319i != EnumC16579a.POLYMORPHIC) {
                C16412h0.m82600a("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
                return null;
            }
        }
        boolean z10 = this.f86315e;
        String str = this.f86316f;
        if (z10) {
            if (!C15526s.m79938b(str, "    ")) {
                String str2 = this.f86316f;
                for (int i10 = 0; i10 < str2.length(); i10++) {
                    char cCharAt = str2.charAt(i10);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        C18230i0.m88597a("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ", this.f86316f);
                        return null;
                    }
                }
            }
        } else if (!C15526s.m79938b(str, "    ")) {
            C16412h0.m82600a("Indent should not be specified when default printing mode is used");
            return null;
        }
        return new C16593h(this.f86311a, this.f86313c, this.f86314d, this.f86325o, this.f86315e, this.f86312b, this.f86316f, this.f86317g, this.f86326p, this.f86318h, this.f86324n, this.f86320j, null, this.f86321k, this.f86322l, this.f86323m, this.f86319i);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC17522c m83183b() {
        return this.f86327q;
    }

    /* JADX INFO: renamed from: c */
    public final void m83184c(boolean z10) {
        this.f86317g = z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m83185d(boolean z10) {
        this.f86311a = z10;
    }

    /* JADX INFO: renamed from: e */
    public final void m83186e(boolean z10) {
        this.f86313c = z10;
    }

    /* JADX INFO: renamed from: f */
    public final void m83187f(boolean z10) {
        this.f86314d = z10;
    }
}
