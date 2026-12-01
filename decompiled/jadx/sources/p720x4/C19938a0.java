package p720x4;

import java.util.List;
import kg.AbstractC15407z;
import p631t2.C18598a;

/* JADX INFO: renamed from: x4.a0 */
/* JADX INFO: loaded from: classes.dex */
public final class C19938a0 {

    /* JADX INFO: renamed from: a */
    public final AbstractC15407z<C20047z> f98846a;

    /* JADX INFO: renamed from: b */
    public final boolean f98847b;

    /* JADX INFO: renamed from: c */
    public final boolean f98848c;

    /* JADX INFO: renamed from: d */
    public final boolean f98849d;

    public C19938a0(b bVar) {
        AbstractC15407z<C20047z> abstractC15407zM79747m = bVar.f98850a.m79747m();
        this.f98846a = abstractC15407zM79747m;
        boolean z10 = true;
        C18598a.m90013b(!abstractC15407zM79747m.isEmpty(), "The sequence must contain at least one EditedMediaItem.");
        if (abstractC15407zM79747m.get(0).m95151c() && !bVar.f98852c && !bVar.f98853d) {
            z10 = false;
        }
        C18598a.m90013b(z10, "If the first item in the sequence is a Gap, then forceAudioTrack or forceVideoTrack flag must be set");
        this.f98847b = bVar.f98851b;
        this.f98848c = bVar.f98852c;
        this.f98849d = bVar.f98853d;
    }

    /* JADX INFO: renamed from: a */
    public b m94576a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public boolean m94577b() {
        for (int i10 = 0; i10 < this.f98846a.size(); i10++) {
            if (this.f98846a.get(i10).m95151c()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: x4.a0$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final AbstractC15407z.a<C20047z> f98850a;

        /* JADX INFO: renamed from: b */
        public boolean f98851b;

        /* JADX INFO: renamed from: c */
        public boolean f98852c;

        /* JADX INFO: renamed from: d */
        public boolean f98853d;

        public b(C19938a0 c19938a0) {
            this.f98850a = new AbstractC15407z.a().m79745k(c19938a0.f98846a);
            this.f98851b = c19938a0.f98847b;
            this.f98852c = c19938a0.f98848c;
            this.f98853d = c19938a0.f98849d;
        }

        /* JADX INFO: renamed from: e */
        public C19938a0 m94582e() {
            return new C19938a0(this);
        }

        /* JADX INFO: renamed from: f */
        public b m94583f(boolean z10) {
            this.f98852c = z10;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public b m94584g(boolean z10) {
            this.f98851b = z10;
            return this;
        }

        public b(C20047z... c20047zArr) {
            this.f98850a = new AbstractC15407z.a().m79744j(c20047zArr);
        }

        public b(List<C20047z> list) {
            this.f98850a = new AbstractC15407z.a().m79745k(list);
        }
    }
}
