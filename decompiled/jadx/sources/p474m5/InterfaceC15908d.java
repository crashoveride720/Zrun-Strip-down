package p474m5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p490n6.C16412h0;
import p687vo.C19606c0;

/* JADX INFO: renamed from: m5.d */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC15908d extends Closeable {

    /* JADX INFO: renamed from: m5.d$c */
    public interface c {
        /* JADX INFO: renamed from: a */
        InterfaceC15908d mo6859a(b bVar);
    }

    /* JADX INFO: renamed from: V0 */
    InterfaceC15907c mo75780V0();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);

    /* JADX INFO: renamed from: m5.d$a */
    public static abstract class a {

        /* JADX INFO: renamed from: b */
        public static final C21742a f84388b = new C21742a(null);

        /* JADX INFO: renamed from: a */
        public final int f84389a;

        public a(int i10) {
            this.f84389a = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m81346a(String str) {
            if (C19606c0.m93815H(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = C15526s.m79939c(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            if (str.subSequence(i10, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e10) {
                Log.w("SupportSQLite", "delete failed: ", e10);
            }
        }

        /* JADX INFO: renamed from: b */
        public void mo6523b(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
        }

        /* JADX INFO: renamed from: c */
        public void m81347c(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + interfaceC15907c + ".path");
            if (!interfaceC15907c.isOpen()) {
                String path = interfaceC15907c.getPath();
                if (path != null) {
                    m81346a(path);
                    return;
                }
                return;
            }
            List<Pair<String, String>> listMo75797w = null;
            try {
                try {
                    listMo75797w = interfaceC15907c.mo75797w();
                } finally {
                    if (listMo75797w != null) {
                        Iterator<T> it = listMo75797w.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            obj.getClass();
                            m81346a((String) obj);
                        }
                    } else {
                        String path2 = interfaceC15907c.getPath();
                        if (path2 != null) {
                            m81346a(path2);
                        }
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                interfaceC15907c.close();
            } catch (IOException unused2) {
            }
            if (listMo75797w != null) {
                return;
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract void mo6524d(InterfaceC15907c interfaceC15907c);

        /* JADX INFO: renamed from: e */
        public abstract void mo6525e(InterfaceC15907c interfaceC15907c, int i10, int i11);

        /* JADX INFO: renamed from: f */
        public void mo6526f(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo6527g(InterfaceC15907c interfaceC15907c, int i10, int i11);

        /* JADX INFO: renamed from: m5.d$a$a, reason: collision with other inner class name */
        public static final class C21742a {
            public /* synthetic */ C21742a(C15509j c15509j) {
                this();
            }

            public C21742a() {
            }
        }
    }

    /* JADX INFO: renamed from: m5.d$b */
    public static final class b {

        /* JADX INFO: renamed from: f */
        public static final C21743b f84390f = new C21743b(null);

        /* JADX INFO: renamed from: a */
        public final Context f84391a;

        /* JADX INFO: renamed from: b */
        public final String f84392b;

        /* JADX INFO: renamed from: c */
        public final a f84393c;

        /* JADX INFO: renamed from: d */
        public final boolean f84394d;

        /* JADX INFO: renamed from: e */
        public final boolean f84395e;

        /* JADX INFO: renamed from: m5.d$b$a */
        public static class a {

            /* JADX INFO: renamed from: a */
            public final Context f84396a;

            /* JADX INFO: renamed from: b */
            public String f84397b;

            /* JADX INFO: renamed from: c */
            public a f84398c;

            /* JADX INFO: renamed from: d */
            public boolean f84399d;

            /* JADX INFO: renamed from: e */
            public boolean f84400e;

            public a(Context context) {
                context.getClass();
                this.f84396a = context;
            }

            /* JADX INFO: renamed from: a */
            public b m81349a() {
                String str;
                a aVar = this.f84398c;
                if (aVar == null) {
                    C16412h0.m82600a("Must set a callback to create the configuration.");
                    return null;
                }
                if (!this.f84399d || ((str = this.f84397b) != null && str.length() != 0)) {
                    return new b(this.f84396a, this.f84397b, aVar, this.f84399d, this.f84400e);
                }
                C16412h0.m82600a("Must set a non-null database name to a configuration that uses the no backup directory.");
                return null;
            }

            /* JADX INFO: renamed from: b */
            public a m81350b(a aVar) {
                aVar.getClass();
                this.f84398c = aVar;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public a m81351c(String str) {
                this.f84397b = str;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public a m81352d(boolean z10) {
                this.f84399d = z10;
                return this;
            }
        }

        public b(Context context, String str, a aVar, boolean z10, boolean z11) {
            context.getClass();
            aVar.getClass();
            this.f84391a = context;
            this.f84392b = str;
            this.f84393c = aVar;
            this.f84394d = z10;
            this.f84395e = z11;
        }

        /* JADX INFO: renamed from: a */
        public static final a m81348a(Context context) {
            return f84390f.m81353a(context);
        }

        /* JADX INFO: renamed from: m5.d$b$b, reason: collision with other inner class name */
        public static final class C21743b {
            public /* synthetic */ C21743b(C15509j c15509j) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m81353a(Context context) {
                context.getClass();
                return new a(context);
            }

            public C21743b() {
            }
        }
    }
}
