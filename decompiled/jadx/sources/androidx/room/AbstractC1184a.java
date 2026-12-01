package androidx.room;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16567l;
import p323f5.C13573b;
import p361h5.AbstractC14154a;
import p406j5.C14765i;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15634c;
import p451l5.InterfaceC15635d;
import p465lo.C15829a;
import p614rp.C18248r0;
import p687vo.C19606c0;
import p739xn.C20221e0;
import p739xn.C20232n;
import p739xn.C20233o;
import p739xn.C20234p;
import p739xn.C20238t;
import p765yn.C20802q;

/* JADX INFO: renamed from: androidx.room.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1184a {

    /* JADX INFO: renamed from: c */
    public static final a f5489c = new a(null);

    /* JADX INFO: renamed from: a */
    public boolean f5490a;

    /* JADX INFO: renamed from: b */
    public boolean f5491b;

    /* JADX INFO: renamed from: androidx.room.a$b */
    public final class b implements InterfaceC15634c {

        /* JADX INFO: renamed from: a */
        public final InterfaceC15634c f5492a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AbstractC1184a f5493b;

        /* JADX INFO: renamed from: androidx.room.a$b$a */
        public static final class a implements InterfaceC16567l {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ String f5494a;

            public a(String str) {
                this.f5494a = str;
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Void invoke(Throwable th2) {
                th2.getClass();
                throw new IllegalStateException("Unable to open database '" + this.f5494a + "'. Was a proper path / name used in Room's database builder?", th2);
            }
        }

        public b(AbstractC1184a abstractC1184a, InterfaceC15634c interfaceC15634c) {
            interfaceC15634c.getClass();
            this.f5493b = abstractC1184a;
            this.f5492a = interfaceC15634c;
        }

        /* JADX INFO: renamed from: c */
        public static InterfaceC15633b m6435c(AbstractC1184a abstractC1184a, b bVar, String str) throws Exception {
            if (abstractC1184a.f5491b) {
                C18248r0.m88772a("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                return null;
            }
            InterfaceC15633b interfaceC15633bMo6436a = bVar.f5492a.mo6436a(str);
            if (abstractC1184a.f5490a) {
                abstractC1184a.m6415g(interfaceC15633bMo6436a);
                return interfaceC15633bMo6436a;
            }
            try {
                abstractC1184a.f5491b = true;
                abstractC1184a.m6417i(interfaceC15633bMo6436a);
                return interfaceC15633bMo6436a;
            } finally {
                abstractC1184a.f5491b = false;
            }
        }

        @Override // p451l5.InterfaceC15634c
        /* JADX INFO: renamed from: a */
        public InterfaceC15633b mo6436a(String str) {
            str.getClass();
            return m6438d(this.f5493b.mo6412A(str));
        }

        @Override // p451l5.InterfaceC15634c
        /* JADX INFO: renamed from: b */
        public boolean mo6437b() {
            return this.f5492a.mo6437b();
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC15633b m6438d(final String str) {
            C13573b c13573b = new C13573b(str, (this.f5493b.f5490a || this.f5493b.f5491b || C15526s.m79938b(str, ":memory:")) ? false : true);
            final AbstractC1184a abstractC1184a = this.f5493b;
            return (InterfaceC15633b) c13573b.m72663b(new InterfaceC16556a() { // from class: androidx.room.b
                @Override // no.InterfaceC16556a
                public final Object invoke() {
                    return AbstractC1184a.b.m6435c(abstractC1184a, this, str);
                }
            }, new a(str));
        }
    }

    /* JADX INFO: renamed from: androidx.room.a$c */
    public static final /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5495a;

        static {
            int[] iArr = new int[AbstractC1189c0.d.values().length];
            try {
                iArr[AbstractC1189c0.d.TRUNCATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1189c0.d.WRITE_AHEAD_LOGGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5495a = iArr;
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo6412A(String str);

    /* JADX INFO: renamed from: B */
    public final void m6413B(InterfaceC15633b interfaceC15633b) throws Exception {
        m6420l(interfaceC15633b);
        C15632a.m80246a(interfaceC15633b, C1199h0.m6505a(mo6426r().m6510c()));
    }

    /* JADX INFO: renamed from: f */
    public final void m6414f(InterfaceC15633b interfaceC15633b) throws Exception {
        Object objM95611b;
        if (m6428t(interfaceC15633b)) {
            InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
            try {
                String strMo73565a1 = interfaceC15635dMo73562t1.mo73568r1() ? interfaceC15635dMo73562t1.mo73565a1(0) : null;
                C15829a.m80880a(interfaceC15635dMo73562t1, null);
                if (C15526s.m79938b(mo6426r().m6510c(), strMo73565a1) || C15526s.m79938b(mo6426r().m6511d(), strMo73565a1)) {
                    return;
                }
                throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + mo6426r().m6510c() + ", found: " + strMo73565a1).toString());
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                    throw th3;
                }
            }
        }
        C15632a.m80246a(interfaceC15633b, "BEGIN EXCLUSIVE TRANSACTION");
        try {
            C20233o.a aVar = C20233o.f100018b;
            AbstractC1201i0.a aVarMo6517j = mo6426r().mo6517j(interfaceC15633b);
            if (!aVarMo6517j.f5593a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarMo6517j.f5594b).toString());
            }
            mo6426r().mo6515h(interfaceC15633b);
            m6413B(interfaceC15633b);
            objM95611b = C20233o.m95611b(C20221e0.f100007a);
            if (C20233o.m95617h(objM95611b)) {
                C15632a.m80246a(interfaceC15633b, "END TRANSACTION");
            }
            Throwable thM95614e = C20233o.m95614e(objM95611b);
            if (thM95614e == null) {
                C20233o.m95610a(objM95611b);
            } else {
                C15632a.m80246a(interfaceC15633b, "ROLLBACK TRANSACTION");
                throw thM95614e;
            }
        } catch (Throwable th4) {
            C20233o.a aVar2 = C20233o.f100018b;
            objM95611b = C20233o.m95611b(C20234p.m95620a(th4));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6415g(InterfaceC15633b interfaceC15633b) throws Exception {
        m6416h(interfaceC15633b);
        m6419k(interfaceC15633b);
        mo6426r().mo6514g(interfaceC15633b);
    }

    /* JADX INFO: renamed from: h */
    public final void m6416h(InterfaceC15633b interfaceC15633b) throws Exception {
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("PRAGMA busy_timeout");
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            long j10 = interfaceC15635dMo73562t1.getLong(0);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            if (j10 < 3000) {
                C15632a.m80246a(interfaceC15633b, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6417i(InterfaceC15633b interfaceC15633b) throws Exception {
        Object objM95611b;
        m6416h(interfaceC15633b);
        m6418j(interfaceC15633b);
        m6419k(interfaceC15633b);
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("PRAGMA user_version");
        try {
            interfaceC15635dMo73562t1.mo73568r1();
            int i10 = (int) interfaceC15635dMo73562t1.getLong(0);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            if (i10 != mo6426r().m6512e()) {
                C15632a.m80246a(interfaceC15633b, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    C20233o.a aVar = C20233o.f100018b;
                    if (i10 == 0) {
                        m6432x(interfaceC15633b);
                    } else {
                        m6433y(interfaceC15633b, i10, mo6426r().m6512e());
                    }
                    C15632a.m80246a(interfaceC15633b, "PRAGMA user_version = " + mo6426r().m6512e());
                    objM95611b = C20233o.m95611b(C20221e0.f100007a);
                } catch (Throwable th2) {
                    C20233o.a aVar2 = C20233o.f100018b;
                    objM95611b = C20233o.m95611b(C20234p.m95620a(th2));
                }
                if (C20233o.m95617h(objM95611b)) {
                    C15632a.m80246a(interfaceC15633b, "END TRANSACTION");
                }
                Throwable thM95614e = C20233o.m95614e(objM95611b);
                if (thM95614e != null) {
                    C15632a.m80246a(interfaceC15633b, "ROLLBACK TRANSACTION");
                    throw thM95614e;
                }
            }
            m6434z(interfaceC15633b);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6418j(InterfaceC15633b interfaceC15633b) throws Exception {
        if (mo6423o().f5507g == AbstractC1189c0.d.WRITE_AHEAD_LOGGING) {
            C15632a.m80246a(interfaceC15633b, "PRAGMA journal_mode = WAL");
        } else {
            C15632a.m80246a(interfaceC15633b, "PRAGMA journal_mode = TRUNCATE");
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6419k(InterfaceC15633b interfaceC15633b) throws Exception {
        if (mo6423o().f5507g == AbstractC1189c0.d.WRITE_AHEAD_LOGGING) {
            C15632a.m80246a(interfaceC15633b, "PRAGMA synchronous = NORMAL");
        } else {
            C15632a.m80246a(interfaceC15633b, "PRAGMA synchronous = FULL");
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m6420l(InterfaceC15633b interfaceC15633b) throws Exception {
        C15632a.m80246a(interfaceC15633b, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* JADX INFO: renamed from: m */
    public final void m6421m(InterfaceC15633b interfaceC15633b) throws Exception {
        if (!mo6423o().f5519s) {
            mo6426r().mo6509b(interfaceC15633b);
            return;
        }
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
        try {
            List listM97716c = C20802q.m97716c();
            while (interfaceC15635dMo73562t1.mo73568r1()) {
                String strMo73565a1 = interfaceC15635dMo73562t1.mo73565a1(0);
                if (!C19606c0.m93828U(strMo73565a1, "sqlite_", false, 2, null) && !C15526s.m79938b(strMo73565a1, "android_metadata")) {
                    listM97716c.add(C20238t.m95628a(strMo73565a1, Boolean.valueOf(C15526s.m79938b(interfaceC15635dMo73562t1.mo73565a1(1), "view"))));
                }
            }
            List<C20232n> listM97714a = C20802q.m97714a(listM97716c);
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            for (C20232n c20232n : listM97714a) {
                String str = (String) c20232n.m95606a();
                if (((Boolean) c20232n.m95607b()).booleanValue()) {
                    C15632a.m80246a(interfaceC15633b, "DROP VIEW IF EXISTS `" + str + '`');
                } else {
                    C15632a.m80246a(interfaceC15633b, "DROP TABLE IF EXISTS `" + str + '`');
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public abstract List<AbstractC1189c0.b> mo6422n();

    /* JADX INFO: renamed from: o */
    public abstract C1188c mo6423o();

    /* JADX INFO: renamed from: p */
    public final int m6424p(AbstractC1189c0.d dVar) {
        dVar.getClass();
        int i10 = c.f5495a[dVar.ordinal()];
        if (i10 == 1) {
            return 1;
        }
        if (i10 == 2) {
            return 4;
        }
        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + dVar + '\'').toString());
    }

    /* JADX INFO: renamed from: q */
    public final int m6425q(AbstractC1189c0.d dVar) {
        dVar.getClass();
        int i10 = c.f5495a[dVar.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 1;
        }
        throw new IllegalStateException(("Can't get max number of writers for journal mode '" + dVar + '\'').toString());
    }

    /* JADX INFO: renamed from: r */
    public abstract AbstractC1201i0 mo6426r();

    /* JADX INFO: renamed from: s */
    public final boolean m6427s(InterfaceC15633b interfaceC15633b) throws Exception {
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (interfaceC15635dMo73562t1.mo73568r1() && interfaceC15635dMo73562t1.getLong(0) == 0) {
                z10 = true;
            }
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return z10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public final boolean m6428t(InterfaceC15633b interfaceC15633b) throws Exception {
        InterfaceC15635d interfaceC15635dMo73562t1 = interfaceC15633b.mo73562t1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z10 = false;
            if (interfaceC15635dMo73562t1.mo73568r1() && interfaceC15635dMo73562t1.getLong(0) != 0) {
                z10 = true;
            }
            C15829a.m80880a(interfaceC15635dMo73562t1, null);
            return z10;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15829a.m80880a(interfaceC15635dMo73562t1, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final void m6429u(InterfaceC15633b interfaceC15633b) {
        Iterator<T> it = mo6422n().iterator();
        while (it.hasNext()) {
            ((AbstractC1189c0.b) it.next()).m6458a(interfaceC15633b);
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m6430v(InterfaceC15633b interfaceC15633b) {
        Iterator<T> it = mo6422n().iterator();
        while (it.hasNext()) {
            ((AbstractC1189c0.b) it.next()).m6460c(interfaceC15633b);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m6431w(InterfaceC15633b interfaceC15633b) {
        Iterator<T> it = mo6422n().iterator();
        while (it.hasNext()) {
            ((AbstractC1189c0.b) it.next()).m6462e(interfaceC15633b);
        }
    }

    /* JADX INFO: renamed from: x */
    public final void m6432x(InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        boolean zM6427s = m6427s(interfaceC15633b);
        mo6426r().mo6508a(interfaceC15633b);
        if (!zM6427s) {
            AbstractC1201i0.a aVarMo6517j = mo6426r().mo6517j(interfaceC15633b);
            if (!aVarMo6517j.f5593a) {
                throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + aVarMo6517j.f5594b).toString());
            }
        }
        m6413B(interfaceC15633b);
        mo6426r().mo6513f(interfaceC15633b);
        m6429u(interfaceC15633b);
    }

    /* JADX INFO: renamed from: y */
    public final void m6433y(InterfaceC15633b interfaceC15633b, int i10, int i11) {
        interfaceC15633b.getClass();
        List<AbstractC14154a> listM76538b = C14765i.m76538b(mo6423o().f5504d, i10, i11);
        if (listM76538b == null) {
            if (!C14765i.m76540d(mo6423o(), i10, i11)) {
                m6421m(interfaceC15633b);
                m6430v(interfaceC15633b);
                mo6426r().mo6508a(interfaceC15633b);
                return;
            } else {
                throw new IllegalStateException(("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
            }
        }
        mo6426r().mo6516i(interfaceC15633b);
        Iterator<T> it = listM76538b.iterator();
        while (it.hasNext()) {
            ((AbstractC14154a) it.next()).migrate(interfaceC15633b);
        }
        AbstractC1201i0.a aVarMo6517j = mo6426r().mo6517j(interfaceC15633b);
        if (aVarMo6517j.f5593a) {
            mo6426r().mo6515h(interfaceC15633b);
            m6413B(interfaceC15633b);
        } else {
            throw new IllegalStateException(("Migration didn't properly handle: " + aVarMo6517j.f5594b).toString());
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m6434z(InterfaceC15633b interfaceC15633b) {
        interfaceC15633b.getClass();
        m6414f(interfaceC15633b);
        mo6426r().mo6514g(interfaceC15633b);
        m6431w(interfaceC15633b);
        this.f5490a = true;
    }

    /* JADX INFO: renamed from: androidx.room.a$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
