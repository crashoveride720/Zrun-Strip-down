package p489n5;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import no.InterfaceC16573r;
import p474m5.C15905a;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15910f;
import p474m5.InterfaceC15911g;
import p614rp.C18248r0;
import p739xn.C20228j;
import p739xn.EnumC20229k;
import p739xn.InterfaceC20227i;

/* JADX INFO: renamed from: n5.f */
/* JADX INFO: loaded from: classes.dex */
public final class C16390f implements InterfaceC15907c {

    /* JADX INFO: renamed from: b */
    public static final a f85695b = new a(null);

    /* JADX INFO: renamed from: c */
    public static final String[] f85696c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: d */
    public static final String[] f85697d = new String[0];

    /* JADX INFO: renamed from: e */
    public static final InterfaceC20227i<Method> f85698e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC20227i<Method> f85699f;

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase f85700a;

    static {
        EnumC20229k enumC20229k = EnumC20229k.PUBLICATION;
        f85698e = C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: n5.d
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16390f.m82535l();
            }
        });
        f85699f = C20228j.m95604b(enumC20229k, new InterfaceC16556a() { // from class: n5.e
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C16390f.m82532g();
            }
        });
    }

    public C16390f(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        this.f85700a = sQLiteDatabase;
    }

    /* JADX INFO: renamed from: g */
    public static Method m82532g() {
        Class<?> returnType;
        try {
            Method methodM82544d = f85695b.m82544d();
            if (methodM82544d == null || (returnType = methodM82544d.getReturnType()) == null) {
                return null;
            }
            Class cls = Integer.TYPE;
            return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static Cursor m82533j(InterfaceC16573r interfaceC16573r, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        return (Cursor) interfaceC16573r.mo10289a(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: renamed from: k */
    public static Cursor m82534k(InterfaceC15910f interfaceC15910f, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        sQLiteQuery.getClass();
        interfaceC15910f.mo6538c(new C16395k(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: renamed from: l */
    public static Method m82535l() {
        try {
            Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    public static SQLiteCursor m82536m(InterfaceC15910f interfaceC15910f, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        sQLiteQuery.getClass();
        interfaceC15910f.mo6538c(new C16395k(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: renamed from: F */
    public void m82538F(SQLiteTransactionListener sQLiteTransactionListener) {
        sQLiteTransactionListener.getClass();
        this.f85700a.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: G0 */
    public InterfaceC15911g mo75785G0(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.f85700a.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new C16396l(sQLiteStatementCompileStatement);
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: I */
    public boolean mo75786I() {
        return this.f85700a.enableWriteAheadLogging();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: J */
    public void mo75787J() {
        this.f85700a.setTransactionSuccessful();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: K */
    public void mo75788K(String str, Object[] objArr) throws SQLException {
        str.getClass();
        objArr.getClass();
        this.f85700a.execSQL(str, objArr);
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: L */
    public void mo75789L() {
        this.f85700a.beginTransactionNonExclusive();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: L0 */
    public void mo81345L0() throws IllegalAccessException, InvocationTargetException {
        m82539P(null);
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: M */
    public Cursor mo75790M(final InterfaceC15910f interfaceC15910f, CancellationSignal cancellationSignal) {
        interfaceC15910f.getClass();
        SQLiteDatabase sQLiteDatabase = this.f85700a;
        SQLiteDatabase.CursorFactory cursorFactory = new SQLiteDatabase.CursorFactory() { // from class: n5.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C16390f.m82534k(interfaceC15910f, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        String strMo6539g = interfaceC15910f.mo6539g();
        String[] strArr = f85697d;
        cancellationSignal.getClass();
        Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, strMo6539g, strArr, null, cancellationSignal);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    @SuppressLint({"BanUncheckedReflection"})
    /* JADX INFO: renamed from: P */
    public final void m82539P(SQLiteTransactionListener sQLiteTransactionListener) throws IllegalAccessException, InvocationTargetException {
        a aVar = f85695b;
        if (aVar.m82543c() == null || aVar.m82544d() == null) {
            if (sQLiteTransactionListener != null) {
                m82538F(sQLiteTransactionListener);
                return;
            } else {
                mo75796v();
                return;
            }
        }
        Method methodM82543c = aVar.m82543c();
        methodM82543c.getClass();
        Method methodM82544d = aVar.m82544d();
        methodM82544d.getClass();
        Object objInvoke = methodM82544d.invoke(this.f85700a, null);
        if (objInvoke != null) {
            methodM82543c.invoke(objInvoke, 0, sQLiteTransactionListener, 0, null);
        } else {
            C18248r0.m88772a("Required value was null.");
        }
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: R */
    public void mo75791R() {
        this.f85700a.endTransaction();
    }

    /* JADX INFO: renamed from: W */
    public final boolean m82540W(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        return C15526s.m79938b(this.f85700a, sQLiteDatabase);
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: W0 */
    public Cursor mo75792W0(String str) {
        str.getClass();
        return mo75798w0(new C15905a(str));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f85700a.close();
    }

    @Override // p474m5.InterfaceC15907c
    public String getPath() {
        return this.f85700a.getPath();
    }

    @Override // p474m5.InterfaceC15907c
    public int getVersion() {
        return this.f85700a.getVersion();
    }

    @Override // p474m5.InterfaceC15907c
    public boolean isOpen() {
        return this.f85700a.isOpen();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: o1 */
    public boolean mo75794o1() {
        return this.f85700a.isWriteAheadLoggingEnabled();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: t */
    public boolean mo75795t() {
        return this.f85700a.inTransaction();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: v */
    public void mo75796v() {
        this.f85700a.beginTransaction();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: w */
    public List<Pair<String, String>> mo75797w() {
        return this.f85700a.getAttachedDbs();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: w0 */
    public Cursor mo75798w0(final InterfaceC15910f interfaceC15910f) {
        interfaceC15910f.getClass();
        final InterfaceC16573r interfaceC16573r = new InterfaceC16573r() { // from class: n5.b
            @Override // no.InterfaceC16573r
            /* JADX INFO: renamed from: a */
            public final Object mo10289a(Object obj, Object obj2, Object obj3, Object obj4) {
                return C16390f.m82536m(interfaceC15910f, (SQLiteDatabase) obj, (SQLiteCursorDriver) obj2, (String) obj3, (SQLiteQuery) obj4);
            }
        };
        Cursor cursorRawQueryWithFactory = this.f85700a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: n5.c
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return C16390f.m82533j(interfaceC16573r, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC15910f.mo6539g(), f85697d, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: y */
    public void mo75799y() {
        this.f85700a.disableWriteAheadLogging();
    }

    @Override // p474m5.InterfaceC15907c
    /* JADX INFO: renamed from: z */
    public void mo75800z(String str) throws SQLException {
        str.getClass();
        this.f85700a.execSQL(str);
    }

    /* JADX INFO: renamed from: n5.f$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: c */
        public final Method m82543c() {
            return (Method) C16390f.f85699f.getValue();
        }

        /* JADX INFO: renamed from: d */
        public final Method m82544d() {
            return (Method) C16390f.f85698e.getValue();
        }

        public a() {
        }
    }
}
