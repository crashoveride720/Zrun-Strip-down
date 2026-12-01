package p489n5;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import fo.C13782b;
import fo.InterfaceC13781a;
import java.io.File;
import java.util.UUID;
import kotlin.jvm.internal.C15509j;
import no.InterfaceC16556a;
import p474m5.C15906b;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;
import p508o6.C16666h;
import p552p5.C17391a;
import p739xn.C20228j;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: n5.h */
/* JADX INFO: loaded from: classes.dex */
public final class C16392h implements InterfaceC15908d {

    /* JADX INFO: renamed from: h */
    public static final a f85702h = new a(null);

    /* JADX INFO: renamed from: a */
    public final Context f85703a;

    /* JADX INFO: renamed from: b */
    public final String f85704b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15908d.a f85705c;

    /* JADX INFO: renamed from: d */
    public final boolean f85706d;

    /* JADX INFO: renamed from: e */
    public final boolean f85707e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC20227i<c> f85708f;

    /* JADX INFO: renamed from: g */
    public boolean f85709g;

    /* JADX INFO: renamed from: n5.h$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public C16390f f85710a;

        public b(C16390f c16390f) {
            this.f85710a = c16390f;
        }

        /* JADX INFO: renamed from: a */
        public final C16390f m82547a() {
            return this.f85710a;
        }

        /* JADX INFO: renamed from: b */
        public final void m82548b(C16390f c16390f) {
            this.f85710a = c16390f;
        }
    }

    public C16392h(Context context, String str, InterfaceC15908d.a aVar, boolean z10, boolean z11) {
        context.getClass();
        aVar.getClass();
        this.f85703a = context;
        this.f85704b = str;
        this.f85705c = aVar;
        this.f85706d = z10;
        this.f85707e = z11;
        this.f85708f = C20228j.m95603a(new InterfaceC16556a() { // from class: n5.g
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16392h.m82545c(this.f85701a);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static c m82545c(C16392h c16392h) {
        c cVar;
        if (c16392h.f85704b == null || !c16392h.f85706d) {
            cVar = new c(c16392h.f85703a, c16392h.f85704b, new b(null), c16392h.f85705c, c16392h.f85707e);
        } else {
            cVar = new c(c16392h.f85703a, new File(C15906b.m81344a(c16392h.f85703a), c16392h.f85704b).getAbsolutePath(), new b(null), c16392h.f85705c, c16392h.f85707e);
        }
        cVar.setWriteAheadLoggingEnabled(c16392h.f85709g);
        return cVar;
    }

    @Override // p474m5.InterfaceC15908d
    /* JADX INFO: renamed from: V0 */
    public InterfaceC15907c mo75780V0() {
        return m82546g().m82550d(true);
    }

    @Override // p474m5.InterfaceC15908d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f85708f.isInitialized()) {
            m82546g().close();
        }
    }

    /* JADX INFO: renamed from: g */
    public final c m82546g() {
        return this.f85708f.getValue();
    }

    @Override // p474m5.InterfaceC15908d
    public String getDatabaseName() {
        return this.f85704b;
    }

    @Override // p474m5.InterfaceC15908d
    public void setWriteAheadLoggingEnabled(boolean z10) {
        if (this.f85708f.isInitialized()) {
            m82546g().setWriteAheadLoggingEnabled(z10);
        }
        this.f85709g = z10;
    }

    /* JADX INFO: renamed from: n5.h$c */
    public static final class c extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: h */
        public static final C21744c f85711h = new C21744c(null);

        /* JADX INFO: renamed from: a */
        public final Context f85712a;

        /* JADX INFO: renamed from: b */
        public final b f85713b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC15908d.a f85714c;

        /* JADX INFO: renamed from: d */
        public final boolean f85715d;

        /* JADX INFO: renamed from: e */
        public boolean f85716e;

        /* JADX INFO: renamed from: f */
        public final C17391a f85717f;

        /* JADX INFO: renamed from: g */
        public boolean f85718g;

        /* JADX INFO: renamed from: n5.h$c$a */
        public static final class a extends RuntimeException {

            /* JADX INFO: renamed from: a */
            public final b f85719a;

            /* JADX INFO: renamed from: b */
            public final Throwable f85720b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, Throwable th2) {
                super(th2);
                bVar.getClass();
                th2.getClass();
                this.f85719a = bVar;
                this.f85720b = th2;
            }

            /* JADX INFO: renamed from: a */
            public final b m82554a() {
                return this.f85719a;
            }

            @Override // java.lang.Throwable
            public Throwable getCause() {
                return this.f85720b;
            }
        }

        /* JADX INFO: renamed from: n5.h$c$b */
        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN;


            /* JADX INFO: renamed from: g */
            public static final /* synthetic */ InterfaceC13781a f85727g = C13782b.m73170a(m82555a());
        }

        /* JADX INFO: renamed from: n5.h$c$d */
        public static final /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f85728a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f85728a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, final b bVar, final InterfaceC15908d.a aVar, boolean z10) {
            String string;
            super(context, str, null, aVar.f84389a, new DatabaseErrorHandler() { // from class: n5.i
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    C16392h.c.m82549c(aVar, bVar, sQLiteDatabase);
                }
            });
            context.getClass();
            bVar.getClass();
            aVar.getClass();
            this.f85712a = context;
            this.f85713b = bVar;
            this.f85714c = aVar;
            this.f85715d = z10;
            if (str == null) {
                string = UUID.randomUUID().toString();
                string.getClass();
            } else {
                string = str;
            }
            this.f85717f = new C17391a(string, context.getCacheDir(), false);
        }

        /* JADX INFO: renamed from: c */
        public static void m82549c(InterfaceC15908d.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            C21744c c21744c = f85711h;
            sQLiteDatabase.getClass();
            aVar.m81347c(c21744c.m82556a(bVar, sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                C17391a.m85068c(this.f85717f, false, 1, null);
                super.close();
                this.f85713b.m82548b(null);
                this.f85718g = false;
            } finally {
                this.f85717f.m85070d();
            }
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC15907c m82550d(boolean z10) {
            InterfaceC15907c interfaceC15907cM82551e;
            try {
                this.f85717f.m85069b((this.f85718g || getDatabaseName() == null) ? false : true);
                this.f85716e = false;
                SQLiteDatabase sQLiteDatabaseM82553j = m82553j(z10);
                if (this.f85716e) {
                    close();
                    interfaceC15907cM82551e = m82550d(z10);
                } else {
                    interfaceC15907cM82551e = m82551e(sQLiteDatabaseM82553j);
                }
                return interfaceC15907cM82551e;
            } finally {
                this.f85717f.m85070d();
            }
        }

        /* JADX INFO: renamed from: e */
        public final C16390f m82551e(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.getClass();
            return f85711h.m82556a(this.f85713b, sQLiteDatabase);
        }

        /* JADX INFO: renamed from: g */
        public final SQLiteDatabase m82552g(boolean z10) {
            if (z10) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            readableDatabase.getClass();
            return readableDatabase;
        }

        /* JADX INFO: renamed from: j */
        public final SQLiteDatabase m82553j(boolean z10) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z11 = this.f85718g;
            if (databaseName != null && !z11 && (parentFile = this.f85712a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return m82552g(z10);
            } catch (Throwable unused) {
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return m82552g(z10);
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof a) {
                        a aVar = (a) th;
                        Throwable cause = aVar.getCause();
                        int i10 = d.f85728a[aVar.m82554a().ordinal()];
                        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
                            throw cause;
                        }
                        if (i10 != 5) {
                            C16666h.m83504a();
                            return null;
                        }
                        if (!(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                        th = cause;
                    }
                    if (!(th instanceof SQLiteException) || databaseName == null || !this.f85715d) {
                        throw th;
                    }
                    this.f85712a.deleteDatabase(databaseName);
                    try {
                        return m82552g(z10);
                    } catch (a e10) {
                        throw e10.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.getClass();
            if (!this.f85716e && this.f85714c.f84389a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                this.f85714c.mo6523b(m82551e(sQLiteDatabase));
            } catch (Throwable th2) {
                throw new a(b.ON_CONFIGURE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.getClass();
            try {
                this.f85714c.mo6524d(m82551e(sQLiteDatabase));
            } catch (Throwable th2) {
                throw new a(b.ON_CREATE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            sQLiteDatabase.getClass();
            this.f85716e = true;
            try {
                this.f85714c.mo6525e(m82551e(sQLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(b.ON_DOWNGRADE, th2);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.getClass();
            if (!this.f85716e) {
                try {
                    this.f85714c.mo6526f(m82551e(sQLiteDatabase));
                } catch (Throwable th2) {
                    throw new a(b.ON_OPEN, th2);
                }
            }
            this.f85718g = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            sQLiteDatabase.getClass();
            this.f85716e = true;
            try {
                this.f85714c.mo6527g(m82551e(sQLiteDatabase), i10, i11);
            } catch (Throwable th2) {
                throw new a(b.ON_UPGRADE, th2);
            }
        }

        /* JADX INFO: renamed from: n5.h$c$c, reason: collision with other inner class name */
        public static final class C21744c {
            public /* synthetic */ C21744c(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final C16390f m82556a(b bVar, SQLiteDatabase sQLiteDatabase) {
                bVar.getClass();
                sQLiteDatabase.getClass();
                C16390f c16390fM82547a = bVar.m82547a();
                if (c16390fM82547a != null && c16390fM82547a.m82540W(sQLiteDatabase)) {
                    return c16390fM82547a;
                }
                C16390f c16390f = new C16390f(sQLiteDatabase);
                bVar.m82548b(c16390f);
                return c16390f;
            }

            public C21744c() {
            }
        }
    }

    /* JADX INFO: renamed from: n5.h$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        public a() {
        }
    }
}
