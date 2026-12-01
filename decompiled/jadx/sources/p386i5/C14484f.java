package p386i5;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.room.InterfaceC1190d;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.C15500e0;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15521p;
import kotlin.jvm.internal.C15532y;
import no.InterfaceC16567l;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;
import p474m5.InterfaceC15909e;
import p474m5.InterfaceC15910f;
import p474m5.InterfaceC15911g;
import p739xn.C20221e0;

/* JADX INFO: renamed from: i5.f */
/* JADX INFO: loaded from: classes.dex */
public final class C14484f implements InterfaceC15908d, InterfaceC1190d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15908d f79604a;

    /* JADX INFO: renamed from: b */
    public final C14480b f79605b;

    /* JADX INFO: renamed from: c */
    public final a f79606c;

    /* JADX INFO: renamed from: i5.f$a */
    public static final class a implements InterfaceC15907c {

        /* JADX INFO: renamed from: a */
        public final C14480b f79607a;

        /* JADX INFO: renamed from: i5.f$a$b */
        public static final /* synthetic */ class b extends C15521p implements InterfaceC16567l<InterfaceC15907c, Boolean> {

            /* JADX INFO: renamed from: b */
            public static final b f79609b = new b();

            public b() {
                super(1, InterfaceC15907c.class, "inTransaction", "inTransaction()Z", 0);
            }

            @Override // no.InterfaceC16567l
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(InterfaceC15907c interfaceC15907c) {
                interfaceC15907c.getClass();
                return Boolean.valueOf(interfaceC15907c.mo75795t());
            }
        }

        public a(C14480b c14480b) {
            c14480b.getClass();
            this.f79607a = c14480b;
        }

        /* JADX INFO: renamed from: c */
        public static Object m75782c(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static C20221e0 m75783d(String str, Object[] objArr, InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            interfaceC15907c.mo75788K(str, objArr);
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: e */
        public static C20221e0 m75784e(String str, InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            interfaceC15907c.mo75800z(str);
            return C20221e0.f100007a;
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: G0 */
        public InterfaceC15911g mo75785G0(String str) {
            str.getClass();
            return new b(str, this.f79607a);
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: I */
        public boolean mo75786I() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: J */
        public void mo75787J() {
            InterfaceC15907c interfaceC15907cM75774h = this.f79607a.m75774h();
            interfaceC15907cM75774h.getClass();
            interfaceC15907cM75774h.mo75787J();
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: K */
        public void mo75788K(final String str, final Object[] objArr) throws SQLException {
            str.getClass();
            objArr.getClass();
            this.f79607a.m75773g(new InterfaceC16567l() { // from class: i5.d
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C14484f.a.m75783d(str, objArr, (InterfaceC15907c) obj);
                }
            });
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: L */
        public void mo75789L() {
            try {
                this.f79607a.m75775i().mo75789L();
            } catch (Throwable th2) {
                this.f79607a.m75772f();
                throw th2;
            }
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: M */
        public Cursor mo75790M(InterfaceC15910f interfaceC15910f, CancellationSignal cancellationSignal) {
            interfaceC15910f.getClass();
            try {
                return new c(this.f79607a.m75775i().mo75790M(interfaceC15910f, cancellationSignal), this.f79607a);
            } catch (Throwable th2) {
                this.f79607a.m75772f();
                throw th2;
            }
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: R */
        public void mo75791R() {
            try {
                InterfaceC15907c interfaceC15907cM75774h = this.f79607a.m75774h();
                interfaceC15907cM75774h.getClass();
                interfaceC15907cM75774h.mo75791R();
            } finally {
                this.f79607a.m75772f();
            }
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: W0 */
        public Cursor mo75792W0(String str) {
            str.getClass();
            try {
                return new c(this.f79607a.m75775i().mo75792W0(str), this.f79607a);
            } catch (Throwable th2) {
                this.f79607a.m75772f();
                throw th2;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f79607a.m75771e();
        }

        /* JADX INFO: renamed from: g */
        public final void m75793g() {
            this.f79607a.m75773g(new InterfaceC16567l() { // from class: i5.e
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C14484f.a.m75782c((InterfaceC15907c) obj);
                }
            });
        }

        @Override // p474m5.InterfaceC15907c
        public String getPath() {
            return (String) this.f79607a.m75773g(new C15500e0() { // from class: i5.f.a.d
                @Override // kotlin.reflect.InterfaceC15544j
                public Object get(Object obj) {
                    return ((InterfaceC15907c) obj).getPath();
                }
            });
        }

        @Override // p474m5.InterfaceC15907c
        public int getVersion() {
            return ((Number) this.f79607a.m75773g(new C15532y() { // from class: i5.f.a.e
                @Override // kotlin.jvm.internal.C15532y, kotlin.reflect.InterfaceC15544j
                public Object get(Object obj) {
                    return Integer.valueOf(((InterfaceC15907c) obj).getVersion());
                }
            })).intValue();
        }

        @Override // p474m5.InterfaceC15907c
        public boolean isOpen() {
            return this.f79607a.m75778l();
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: o1 */
        public boolean mo75794o1() {
            return ((Boolean) this.f79607a.m75773g(new C15500e0() { // from class: i5.f.a.c
                @Override // kotlin.reflect.InterfaceC15544j
                public Object get(Object obj) {
                    return Boolean.valueOf(((InterfaceC15907c) obj).mo75794o1());
                }
            })).booleanValue();
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: t */
        public boolean mo75795t() {
            if (this.f79607a.m75774h() == null) {
                return false;
            }
            return ((Boolean) this.f79607a.m75773g(b.f79609b)).booleanValue();
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: v */
        public void mo75796v() {
            try {
                this.f79607a.m75775i().mo75796v();
            } catch (Throwable th2) {
                this.f79607a.m75772f();
                throw th2;
            }
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: w */
        public List<Pair<String, String>> mo75797w() {
            return (List) this.f79607a.m75773g(new C15500e0() { // from class: i5.f.a.a
                @Override // kotlin.reflect.InterfaceC15544j
                public Object get(Object obj) {
                    return ((InterfaceC15907c) obj).mo75797w();
                }
            });
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: w0 */
        public Cursor mo75798w0(InterfaceC15910f interfaceC15910f) {
            interfaceC15910f.getClass();
            try {
                return new c(this.f79607a.m75775i().mo75798w0(interfaceC15910f), this.f79607a);
            } catch (Throwable th2) {
                this.f79607a.m75772f();
                throw th2;
            }
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: y */
        public void mo75799y() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        @Override // p474m5.InterfaceC15907c
        /* JADX INFO: renamed from: z */
        public void mo75800z(final String str) throws SQLException {
            str.getClass();
            this.f79607a.m75773g(new InterfaceC16567l() { // from class: i5.c
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C14484f.a.m75784e(str, (InterfaceC15907c) obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: i5.f$c */
    public static final class c implements Cursor {

        /* JADX INFO: renamed from: a */
        public final Cursor f79621a;

        /* JADX INFO: renamed from: b */
        public final C14480b f79622b;

        public c(Cursor cursor, C14480b c14480b) {
            cursor.getClass();
            c14480b.getClass();
            this.f79621a = cursor;
            this.f79622b = c14480b;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f79621a.close();
            this.f79622b.m75772f();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f79621a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Override // android.database.Cursor
        public void deactivate() {
            this.f79621a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i10) {
            return this.f79621a.getBlob(i10);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.f79621a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.f79621a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) {
            return this.f79621a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i10) {
            return this.f79621a.getColumnName(i10);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.f79621a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.f79621a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i10) {
            return this.f79621a.getDouble(i10);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.f79621a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i10) {
            return this.f79621a.getFloat(i10);
        }

        @Override // android.database.Cursor
        public int getInt(int i10) {
            return this.f79621a.getInt(i10);
        }

        @Override // android.database.Cursor
        public long getLong(int i10) {
            return this.f79621a.getLong(i10);
        }

        @Override // android.database.Cursor
        public Uri getNotificationUri() {
            return this.f79621a.getNotificationUri();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.f79621a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i10) {
            return this.f79621a.getShort(i10);
        }

        @Override // android.database.Cursor
        public String getString(int i10) {
            return this.f79621a.getString(i10);
        }

        @Override // android.database.Cursor
        public int getType(int i10) {
            return this.f79621a.getType(i10);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.f79621a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.f79621a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.f79621a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.f79621a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.f79621a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.f79621a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i10) {
            return this.f79621a.isNull(i10);
        }

        @Override // android.database.Cursor
        public boolean move(int i10) {
            return this.f79621a.move(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.f79621a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.f79621a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.f79621a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i10) {
            return this.f79621a.moveToPosition(i10);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.f79621a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.f79621a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f79621a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        public boolean requery() {
            return this.f79621a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.f79621a.respond(bundle);
        }

        @Override // android.database.Cursor
        public void setExtras(Bundle bundle) {
            this.f79621a.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f79621a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f79621a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f79621a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public C14484f(InterfaceC15908d interfaceC15908d, C14480b c14480b) {
        interfaceC15908d.getClass();
        c14480b.getClass();
        this.f79604a = interfaceC15908d;
        this.f79605b = c14480b;
        this.f79606c = new a(c14480b);
        c14480b.m75777k(mo6478g());
    }

    @Override // p474m5.InterfaceC15908d
    /* JADX INFO: renamed from: V0 */
    public InterfaceC15907c mo75780V0() {
        this.f79606c.m75793g();
        return this.f79606c;
    }

    @Override // p474m5.InterfaceC15908d, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f79606c.close();
    }

    @Override // androidx.room.InterfaceC1190d
    /* JADX INFO: renamed from: g */
    public InterfaceC15908d mo6478g() {
        return this.f79604a;
    }

    @Override // p474m5.InterfaceC15908d
    public String getDatabaseName() {
        return this.f79604a.getDatabaseName();
    }

    /* JADX INFO: renamed from: j */
    public final C14480b m75781j() {
        return this.f79605b;
    }

    @Override // p474m5.InterfaceC15908d
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f79604a.setWriteAheadLoggingEnabled(z10);
    }

    /* JADX INFO: renamed from: i5.f$b */
    public static final class b implements InterfaceC15911g {

        /* JADX INFO: renamed from: h */
        public static final a f79613h = new a(null);

        /* JADX INFO: renamed from: a */
        public final String f79614a;

        /* JADX INFO: renamed from: b */
        public final C14480b f79615b;

        /* JADX INFO: renamed from: c */
        public int[] f79616c;

        /* JADX INFO: renamed from: d */
        public long[] f79617d;

        /* JADX INFO: renamed from: e */
        public double[] f79618e;

        /* JADX INFO: renamed from: f */
        public String[] f79619f;

        /* JADX INFO: renamed from: g */
        public byte[][] f79620g;

        public b(String str, C14480b c14480b) {
            str.getClass();
            c14480b.getClass();
            this.f79614a = str;
            this.f79615b = c14480b;
            this.f79616c = new int[0];
            this.f79617d = new long[0];
            this.f79618e = new double[0];
            this.f79619f = new String[0];
            this.f79620g = new byte[0][];
        }

        /* JADX INFO: renamed from: c */
        public static int m75802c(InterfaceC15911g interfaceC15911g) {
            interfaceC15911g.getClass();
            return interfaceC15911g.mo75807B();
        }

        /* JADX INFO: renamed from: d */
        public static C20221e0 m75803d(InterfaceC15911g interfaceC15911g) {
            interfaceC15911g.getClass();
            interfaceC15911g.execute();
            return C20221e0.f100007a;
        }

        /* JADX INFO: renamed from: e */
        public static long m75804e(InterfaceC15911g interfaceC15911g) {
            interfaceC15911g.getClass();
            return interfaceC15911g.mo75811v0();
        }

        /* JADX INFO: renamed from: g */
        public static Object m75805g(b bVar, InterfaceC16567l interfaceC16567l, InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            InterfaceC15911g interfaceC15911gMo75785G0 = interfaceC15907c.mo75785G0(bVar.f79614a);
            bVar.m75806j(interfaceC15911gMo75785G0);
            return interfaceC16567l.invoke(interfaceC15911gMo75785G0);
        }

        /* JADX INFO: renamed from: j */
        private final void m75806j(InterfaceC15909e interfaceC15909e) {
            int length = this.f79616c.length;
            for (int i10 = 1; i10 < length; i10++) {
                int i11 = this.f79616c[i10];
                if (i11 == 1) {
                    interfaceC15909e.mo6540i(i10, this.f79617d[i10]);
                } else if (i11 == 2) {
                    interfaceC15909e.mo6537b(i10, this.f79618e[i10]);
                } else if (i11 == 3) {
                    String str = this.f79619f[i10];
                    str.getClass();
                    interfaceC15909e.mo6535C0(i10, str);
                } else if (i11 == 4) {
                    byte[] bArr = this.f79620g[i10];
                    bArr.getClass();
                    interfaceC15909e.mo6536S0(i10, bArr);
                } else if (i11 == 5) {
                    interfaceC15909e.mo6544s(i10);
                }
            }
        }

        @Override // p474m5.InterfaceC15911g
        /* JADX INFO: renamed from: B */
        public int mo75807B() {
            return ((Number) m75809l(new InterfaceC16567l() { // from class: i5.g
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return Integer.valueOf(C14484f.b.m75802c((InterfaceC15911g) obj));
                }
            })).intValue();
        }

        @Override // p474m5.InterfaceC15909e
        /* JADX INFO: renamed from: C0 */
        public void mo6535C0(int i10, String str) {
            str.getClass();
            m75808k(3, i10);
            this.f79616c[i10] = 3;
            this.f79619f[i10] = str;
        }

        @Override // p474m5.InterfaceC15909e
        /* JADX INFO: renamed from: S0 */
        public void mo6536S0(int i10, byte[] bArr) {
            bArr.getClass();
            m75808k(4, i10);
            this.f79616c[i10] = 4;
            this.f79620g[i10] = bArr;
        }

        @Override // p474m5.InterfaceC15909e
        /* JADX INFO: renamed from: b */
        public void mo6537b(int i10, double d10) {
            m75808k(2, i10);
            this.f79616c[i10] = 2;
            this.f79618e[i10] = d10;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            mo75810u();
        }

        @Override // p474m5.InterfaceC15911g
        public void execute() {
            m75809l(new InterfaceC16567l() { // from class: i5.i
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C14484f.b.m75803d((InterfaceC15911g) obj);
                }
            });
        }

        @Override // p474m5.InterfaceC15909e
        /* JADX INFO: renamed from: i */
        public void mo6540i(int i10, long j10) {
            m75808k(1, i10);
            this.f79616c[i10] = 1;
            this.f79617d[i10] = j10;
        }

        /* JADX INFO: renamed from: k */
        public final void m75808k(int i10, int i11) {
            int i12 = i11 + 1;
            int[] iArr = this.f79616c;
            if (iArr.length < i12) {
                this.f79616c = Arrays.copyOf(iArr, i12);
            }
            if (i10 == 1) {
                long[] jArr = this.f79617d;
                if (jArr.length < i12) {
                    this.f79617d = Arrays.copyOf(jArr, i12);
                    return;
                }
                return;
            }
            if (i10 == 2) {
                double[] dArr = this.f79618e;
                if (dArr.length < i12) {
                    this.f79618e = Arrays.copyOf(dArr, i12);
                    return;
                }
                return;
            }
            if (i10 == 3) {
                String[] strArr = this.f79619f;
                if (strArr.length < i12) {
                    this.f79619f = (String[]) Arrays.copyOf(strArr, i12);
                    return;
                }
                return;
            }
            if (i10 != 4) {
                return;
            }
            byte[][] bArr = this.f79620g;
            if (bArr.length < i12) {
                this.f79620g = (byte[][]) Arrays.copyOf(bArr, i12);
            }
        }

        /* JADX INFO: renamed from: l */
        public final <T> T m75809l(final InterfaceC16567l<? super InterfaceC15911g, ? extends T> interfaceC16567l) {
            return (T) this.f79615b.m75773g(new InterfaceC16567l() { // from class: i5.j
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return C14484f.b.m75805g(this.f79623a, interfaceC16567l, (InterfaceC15907c) obj);
                }
            });
        }

        @Override // p474m5.InterfaceC15909e
        /* JADX INFO: renamed from: s */
        public void mo6544s(int i10) {
            m75808k(5, i10);
            this.f79616c[i10] = 5;
        }

        @Override // p474m5.InterfaceC15909e
        /* JADX INFO: renamed from: u */
        public void mo75810u() {
            this.f79616c = new int[0];
            this.f79617d = new long[0];
            this.f79618e = new double[0];
            this.f79619f = new String[0];
            this.f79620g = new byte[0][];
        }

        @Override // p474m5.InterfaceC15911g
        /* JADX INFO: renamed from: v0 */
        public long mo75811v0() {
            return ((Number) m75809l(new InterfaceC16567l() { // from class: i5.h
                @Override // no.InterfaceC16567l
                public final Object invoke(Object obj) {
                    return Long.valueOf(C14484f.b.m75804e((InterfaceC15911g) obj));
                }
            })).longValue();
        }

        /* JADX INFO: renamed from: i5.f$b$a */
        public static final class a {
            public /* synthetic */ a(C15509j c15509j) {
                this();
            }

            public a() {
            }
        }
    }
}
