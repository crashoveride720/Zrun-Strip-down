package p490n6;

import android.content.Context;
import no.InterfaceC16556a;
import p029b7.C1525f;
import p029b7.InterfaceC1523d;
import p348g7.C13879e;
import p553p6.C17399h;
import p553p6.InterfaceC17392a;
import p696w6.InterfaceC19670d;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: n6.r */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC16424r {

    /* JADX INFO: renamed from: n6.r$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Context f85782a;

        /* JADX INFO: renamed from: b */
        public C1525f.b f85783b = C1525f.b.f7071p;

        /* JADX INFO: renamed from: c */
        public InterfaceC20227i<? extends InterfaceC19670d> f85784c = null;

        /* JADX INFO: renamed from: d */
        public InterfaceC20227i<? extends InterfaceC17392a> f85785d = null;

        /* JADX INFO: renamed from: e */
        public AbstractC16415j.c f85786e = null;

        /* JADX INFO: renamed from: f */
        public C16411h f85787f = null;

        /* JADX INFO: renamed from: g */
        public final C16418l.a f85788g = new C16418l.a();

        public a(Context context) {
            this.f85782a = C13879e.m73625b(context);
        }

        /* JADX INFO: renamed from: a */
        public static InterfaceC19670d m82645a(a aVar) {
            return InterfaceC19670d.a.m94108d(new InterfaceC19670d.a(), aVar.f85782a, 0.0d, 2, null).m94109b();
        }

        /* JADX INFO: renamed from: b */
        public static InterfaceC17392a m82646b() {
            return C17399h.m85147c();
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC16424r m82647c() {
            Context context = this.f85782a;
            C1525f.b bVar = this.f85783b;
            C1525f.b bVarM8056a = bVar.m8056a((8191 & 1) != 0 ? bVar.f7072a : null, (8191 & 2) != 0 ? bVar.f7073b : null, (8191 & 4) != 0 ? bVar.f7074c : null, (8191 & 8) != 0 ? bVar.f7075d : null, (8191 & 16) != 0 ? bVar.f7076e : null, (8191 & 32) != 0 ? bVar.f7077f : null, (8191 & 64) != 0 ? bVar.f7078g : null, (8191 & 128) != 0 ? bVar.f7079h : null, (8191 & 256) != 0 ? bVar.f7080i : null, (8191 & 512) != 0 ? bVar.f7081j : null, (8191 & 1024) != 0 ? bVar.f7082k : null, (8191 & 2048) != 0 ? bVar.f7083l : null, (8191 & 4096) != 0 ? bVar.f7084m : null, (8191 & 8192) != 0 ? bVar.f7085n : this.f85788g.m82634a());
            InterfaceC20227i<? extends InterfaceC19670d> interfaceC20227iM95603a = this.f85784c;
            if (interfaceC20227iM95603a == null) {
                interfaceC20227iM95603a = C20228j.m95603a(new InterfaceC16556a() { // from class: n6.p
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return InterfaceC16424r.a.m82645a(this.f85781a);
                    }
                });
            }
            InterfaceC20227i<? extends InterfaceC17392a> interfaceC20227iM95603a2 = this.f85785d;
            if (interfaceC20227iM95603a2 == null) {
                interfaceC20227iM95603a2 = C20228j.m95603a(new InterfaceC16556a() { // from class: n6.q
                    @Override // no.InterfaceC16556a
                    public final Object invoke() {
                        return InterfaceC16424r.a.m82646b();
                    }
                });
            }
            AbstractC16415j.c cVar = this.f85786e;
            if (cVar == null) {
                cVar = AbstractC16415j.c.f85772b;
            }
            C16411h c16411h = this.f85787f;
            if (c16411h == null) {
                c16411h = new C16411h();
            }
            return new C16428v(new C16428v.a(context, bVarM8056a, interfaceC20227iM95603a, interfaceC20227iM95603a2, cVar, c16411h, null));
        }

        /* JADX INFO: renamed from: d */
        public final a m82648d(C16411h c16411h) {
            this.f85787f = c16411h;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public final C16418l.a m82649e() {
            return this.f85788g;
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC17392a mo82640a();

    /* JADX INFO: renamed from: b */
    C1525f.b mo82641b();

    /* JADX INFO: renamed from: c */
    C16411h mo82642c();

    /* JADX INFO: renamed from: d */
    InterfaceC1523d mo82643d(C1525f c1525f);

    /* JADX INFO: renamed from: e */
    InterfaceC19670d mo82644e();
}
