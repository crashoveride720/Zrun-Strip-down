package p720x4;

import android.content.Context;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import kg.AbstractC15348b0;
import p004a3.InterfaceC0120y;
import p296e3.InterfaceC13262b;
import p321f3.C13542q;
import p321f3.InterfaceC13505c0;
import p344g3.InterfaceC13825h;
import p359h3.AbstractC14121e0;
import p359h3.C14131n;
import p428k3.InterfaceC15214l0;
import p472m3.C15883m;
import p567q2.AbstractC17569k0;
import p567q2.C17557e0;
import p567q2.C17577o0;
import p567q2.InterfaceC17561g0;
import p631t2.C18598a;
import p631t2.C18642w;
import p631t2.C18643w0;
import p631t2.InterfaceC18614i;
import p745y2.C20452m;
import p745y2.C20502u2;
import p745y2.InterfaceC20385a4;
import p745y2.InterfaceC20477q0;
import p745y2.InterfaceC20513w3;

/* JADX INFO: renamed from: x4.o1 */
/* JADX INFO: loaded from: classes.dex */
public final class C20005o1 implements InterfaceC19937a {

    /* JADX INFO: renamed from: a */
    public final Context f99270a;

    /* JADX INFO: renamed from: b */
    public final C20047z f99271b;

    /* JADX INFO: renamed from: c */
    public final C19967g f99272c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC20477q0 f99273d;

    /* JADX INFO: renamed from: e */
    public int f99274e;

    /* JADX INFO: renamed from: x4.o1$b */
    public static final class b implements InterfaceC19937a.b {

        /* JADX INFO: renamed from: a */
        public final Context f99275a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC19977i.a f99276b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18614i f99277c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC13505c0.a f99278d;

        /* JADX INFO: renamed from: e */
        public final AbstractC14121e0.a f99279e;

        /* JADX INFO: renamed from: f */
        public final LogSessionId f99280f;

        public b(Context context, InterfaceC19977i.a aVar, InterfaceC18614i interfaceC18614i, InterfaceC13505c0.a aVar2, AbstractC14121e0.a aVar3, LogSessionId logSessionId) {
            this.f99275a = context;
            this.f99276b = aVar;
            this.f99277c = interfaceC18614i;
            this.f99278d = aVar2;
            this.f99279e = aVar3;
            this.f99280f = logSessionId;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ AbstractC14121e0 m94962b(C14131n.e eVar, Context context) {
            C14131n c14131n = new C14131n(context);
            c14131n.m74421c0(eVar);
            return c14131n;
        }

        @Override // p720x4.InterfaceC19937a.b
        /* JADX INFO: renamed from: a */
        public InterfaceC19937a mo94570a(C20047z c20047z, Looper looper, InterfaceC19937a.c cVar, InterfaceC19937a.a aVar) {
            InterfaceC13505c0.a c13542q;
            AbstractC14121e0.a aVar2;
            InterfaceC13505c0.a aVar3 = this.f99278d;
            if (aVar3 == null) {
                C15883m c15883m = new C15883m();
                if (c20047z.f99525d) {
                    c15883m.m81249o(4);
                }
                c13542q = new C13542q(this.f99275a, c15883m);
            } else {
                c13542q = aVar3;
            }
            AbstractC14121e0.a aVar4 = this.f99279e;
            if (aVar4 == null) {
                final C14131n.e eVarMo74462F = new C14131n.e.a(this.f99275a).m74467f0(true).m74466e0(false).mo74462F();
                aVar2 = new AbstractC14121e0.a() { // from class: x4.p1
                    @Override // p359h3.AbstractC14121e0.a
                    /* JADX INFO: renamed from: a */
                    public final AbstractC14121e0 mo74375a(Context context) {
                        return C20005o1.b.m94962b(eVarMo74462F, context);
                    }
                };
            } else {
                aVar2 = aVar4;
            }
            return new C20005o1(this.f99275a, c20047z, c13542q, this.f99276b, aVar.f98844a, looper, cVar, this.f99277c, aVar2, this.f99280f);
        }
    }

    /* JADX INFO: renamed from: x4.o1$c */
    public final class c implements InterfaceC17561g0.d {

        /* JADX INFO: renamed from: a */
        public final InterfaceC19937a.c f99281a;

        public c(InterfaceC19937a.c cVar) {
            this.f99281a = cVar;
        }

        @Override // p567q2.InterfaceC17561g0.d
        /* JADX INFO: renamed from: B */
        public void mo85691B(C17557e0 c17557e0) {
            Throwable cause = c17557e0.getCause();
            if ((cause instanceof C20502u2) && ((C20502u2) cause).f101071a == 1) {
                C18642w.m90340e("ExoPlayerAssetLoader", "Releasing the player timed out.", c17557e0);
            } else {
                this.f99281a.mo94575f(C20013q1.m95009a(c17557e0, ((Integer) C18598a.m90016e(C20013q1.f99332d.getOrDefault(c17557e0.m85649a(), 1000))).intValue()));
            }
        }

        @Override // p567q2.InterfaceC17561g0.d
        /* JADX INFO: renamed from: G */
        public void mo85693G(AbstractC17569k0 abstractC17569k0, int i10) {
            try {
                if (C20005o1.this.f99274e != 1) {
                    return;
                }
                AbstractC17569k0.c cVar = new AbstractC17569k0.c();
                abstractC17569k0.m85735n(0, cVar);
                if (cVar.f89547k) {
                    return;
                }
                long j10 = cVar.f89549m;
                C20005o1.this.f99274e = (j10 <= 0 || j10 == -9223372036854775807L) ? 3 : 2;
                this.f99281a.mo94574e(cVar.f89549m);
            } catch (RuntimeException e10) {
                this.f99281a.mo94575f(C20013q1.m95009a(e10, 1000));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r3v8, types: [x4.a$c] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p567q2.InterfaceC17561g0.d
        /* JADX INFO: renamed from: O */
        public void mo85697O(C17577o0 c17577o0) {
            try {
                ?? M85823b = c17577o0.m85823b(1);
                ?? r10 = M85823b;
                if (c17577o0.m85823b(2)) {
                    r10 = M85823b + 1;
                }
                C20005o1.m94961i(c17577o0);
                if (r10 <= 0) {
                    this.f99281a.mo94575f(C20013q1.m95009a(new IllegalStateException(C19961e3.m94738i(C20005o1.this.f99270a, C20005o1.this.f99271b.f99522a) ? "The asset loader has no audio or video track to output. Try setting an image duration on input image MediaItems." : "The asset loader has no audio or video track to output."), 1001));
                } else {
                    this.f99281a.mo94573c(r10);
                    C20005o1.this.f99273d.play();
                }
            } catch (RuntimeException e10) {
                this.f99281a.mo94575f(C20013q1.m95009a(e10, 1000));
            }
        }
    }

    /* JADX INFO: renamed from: x4.o1$d */
    public static final class d implements InterfaceC20385a4 {

        /* JADX INFO: renamed from: a */
        public final C19956d3 f99283a = new C19956d3();

        /* JADX INFO: renamed from: b */
        public final boolean f99284b;

        /* JADX INFO: renamed from: c */
        public final boolean f99285c;

        /* JADX INFO: renamed from: d */
        public final boolean f99286d;

        /* JADX INFO: renamed from: e */
        public final InterfaceC19977i.a f99287e;

        /* JADX INFO: renamed from: f */
        public final int f99288f;

        /* JADX INFO: renamed from: g */
        public final InterfaceC19937a.c f99289g;

        /* JADX INFO: renamed from: h */
        public final LogSessionId f99290h;

        public d(boolean z10, boolean z11, boolean z12, InterfaceC19977i.a aVar, int i10, InterfaceC19937a.c cVar, LogSessionId logSessionId) {
            this.f99284b = z10;
            this.f99285c = z11;
            this.f99286d = z12;
            this.f99287e = aVar;
            this.f99288f = i10;
            this.f99289g = cVar;
            this.f99290h = logSessionId;
        }

        @Override // p745y2.InterfaceC20385a4
        /* JADX INFO: renamed from: a */
        public InterfaceC20513w3[] mo94963a(Handler handler, InterfaceC15214l0 interfaceC15214l0, InterfaceC0120y interfaceC0120y, InterfaceC13825h interfaceC13825h, InterfaceC13262b interfaceC13262b) {
            ArrayList arrayList = new ArrayList();
            if (!this.f99284b) {
                arrayList.add(new C19993l1(this.f99287e, this.f99283a, this.f99289g, this.f99290h));
            }
            if (!this.f99285c) {
                arrayList.add(new C20001n1(this.f99286d, this.f99287e, this.f99288f, this.f99283a, this.f99289g, this.f99290h));
            }
            return (InterfaceC20513w3[]) arrayList.toArray(new InterfaceC20513w3[0]);
        }
    }

    public C20005o1(Context context, C20047z c20047z, InterfaceC13505c0.a aVar, InterfaceC19977i.a aVar2, int i10, Looper looper, InterfaceC19937a.c cVar, InterfaceC18614i interfaceC18614i, AbstractC14121e0.a aVar3, LogSessionId logSessionId) {
        this.f99270a = context;
        this.f99271b = c20047z;
        C19967g c19967g = new C19967g(aVar2);
        this.f99272c = c19967g;
        AbstractC14121e0 abstractC14121e0Mo74375a = aVar3.mo74375a(context);
        InterfaceC20477q0.b bVarM96567q = new InterfaceC20477q0.b(context, new d(c20047z.f99523b, c20047z.f99524c, c20047z.f99525d, c19967g, i10, cVar, logSessionId)).m96565o(aVar).m96566p(abstractC14121e0Mo74375a).m96563m(new C20452m.b().m96500b(50000, 50000, 100, 200).m96499a()).m96564n(looper).m96567q(false);
        if (aVar2 instanceof C20011q) {
            bVarM96567q.m96561k(((C20011q) aVar2).m94997o());
        }
        if (interfaceC18614i != InterfaceC18614i.f94451a) {
            bVarM96567q.m96562l(interfaceC18614i);
        }
        InterfaceC20477q0 interfaceC20477q0M96560j = bVarM96567q.m96560j();
        this.f99273d = interfaceC20477q0M96560j;
        interfaceC20477q0M96560j.mo85666C(new c(cVar));
        this.f99274e = 0;
    }

    /* JADX INFO: renamed from: i */
    public static void m94961i(C17577o0 c17577o0) {
        for (int i10 = 0; i10 < c17577o0.m85822a().size(); i10++) {
            int iM85825b = c17577o0.m85822a().get(i10).m85825b();
            if (iM85825b != 1 && iM85825b != 2) {
                C18642w.m90344i("ExoPlayerAssetLoader", "Unsupported track type: " + iM85825b);
            }
        }
    }

    @Override // p720x4.InterfaceC19937a
    /* JADX INFO: renamed from: d */
    public int mo94568d(C19960e2 c19960e2) {
        if (this.f99274e == 2) {
            long duration = this.f99273d.getDuration();
            c19960e2.f99006a = C18643w0.m90385R0(Math.min(this.f99273d.getCurrentPosition(), duration), duration);
        }
        return this.f99274e;
    }

    @Override // p720x4.InterfaceC19937a
    /* JADX INFO: renamed from: g */
    public AbstractC15348b0<Integer, String> mo94569g() {
        AbstractC15348b0.a aVar = new AbstractC15348b0.a();
        String strM94769c = this.f99272c.m94769c();
        if (strM94769c != null) {
            aVar.mo79352f(1, strM94769c);
        }
        String strM94770d = this.f99272c.m94770d();
        if (strM94770d != null) {
            aVar.mo79352f(2, strM94770d);
        }
        return aVar.mo79349c();
    }

    @Override // p720x4.InterfaceC19937a
    public void release() {
        this.f99273d.release();
        this.f99274e = 0;
    }

    @Override // p720x4.InterfaceC19937a
    public void start() {
        this.f99273d.mo85663z(this.f99271b.f99522a);
        this.f99273d.mo85668a();
        this.f99274e = 1;
    }
}
