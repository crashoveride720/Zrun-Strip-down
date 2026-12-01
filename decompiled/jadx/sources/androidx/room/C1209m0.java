package androidx.room;

import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import jo.C15099c;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import p361h5.AbstractC14154a;
import p474m5.C15905a;
import p474m5.InterfaceC15907c;
import p474m5.InterfaceC15908d;
import p507o5.C16649a;
import p687vo.C19606c0;
import p739xn.C20232n;
import p739xn.C20238t;
import p765yn.C20802q;

/* JADX INFO: renamed from: androidx.room.m0 */
/* JADX INFO: loaded from: classes.dex */
public class C1209m0 extends InterfaceC15908d.a {

    /* JADX INFO: renamed from: h */
    public static final a f5602h = new a(null);

    /* JADX INFO: renamed from: c */
    public C1188c f5603c;

    /* JADX INFO: renamed from: d */
    public final List<AbstractC1189c0.b> f5604d;

    /* JADX INFO: renamed from: e */
    public final b f5605e;

    /* JADX INFO: renamed from: f */
    public final String f5606f;

    /* JADX INFO: renamed from: g */
    public final String f5607g;

    /* JADX INFO: renamed from: androidx.room.m0$b */
    public static abstract class b {
        public final int version;

        public b(int i10) {
            this.version = i10;
        }

        public abstract void createAllTables(InterfaceC15907c interfaceC15907c);

        public abstract void dropAllTables(InterfaceC15907c interfaceC15907c);

        public abstract void onCreate(InterfaceC15907c interfaceC15907c);

        public abstract void onOpen(InterfaceC15907c interfaceC15907c);

        public void onPostMigrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
        }

        public void onPreMigrate(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
        }

        public c onValidateSchema(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            validateMigration(interfaceC15907c);
            return new c(true, null);
        }

        public void validateMigration(InterfaceC15907c interfaceC15907c) {
            interfaceC15907c.getClass();
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    /* JADX INFO: renamed from: androidx.room.m0$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final boolean f5608a;

        /* JADX INFO: renamed from: b */
        public final String f5609b;

        public c(boolean z10, String str) {
            this.f5608a = z10;
            this.f5609b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1209m0(C1188c c1188c, b bVar, String str, String str2) {
        super(bVar.version);
        c1188c.getClass();
        bVar.getClass();
        str.getClass();
        str2.getClass();
        this.f5604d = c1188c.f5505e;
        this.f5603c = c1188c;
        this.f5605e = bVar;
        this.f5606f = str;
        this.f5607g = str2;
    }

    @Override // p474m5.InterfaceC15908d.a
    /* JADX INFO: renamed from: b */
    public void mo6523b(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        super.mo6523b(interfaceC15907c);
    }

    @Override // p474m5.InterfaceC15908d.a
    /* JADX INFO: renamed from: d */
    public void mo6524d(InterfaceC15907c interfaceC15907c) throws IllegalAccessException, IOException, InvocationTargetException {
        interfaceC15907c.getClass();
        boolean zM6532b = f5602h.m6532b(interfaceC15907c);
        this.f5605e.createAllTables(interfaceC15907c);
        if (!zM6532b) {
            c cVarOnValidateSchema = this.f5605e.onValidateSchema(interfaceC15907c);
            if (!cVarOnValidateSchema.f5608a) {
                C1207l0.m6522a("Pre-packaged database has an invalid schema: ", cVarOnValidateSchema.f5609b);
                return;
            }
        }
        m6530j(interfaceC15907c);
        this.f5605e.onCreate(interfaceC15907c);
        List<AbstractC1189c0.b> list = this.f5604d;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC1189c0.b) it.next()).mo6459b(interfaceC15907c);
            }
        }
    }

    @Override // p474m5.InterfaceC15908d.a
    /* JADX INFO: renamed from: e */
    public void mo6525e(InterfaceC15907c interfaceC15907c, int i10, int i11) throws IllegalAccessException, IOException, InvocationTargetException {
        interfaceC15907c.getClass();
        mo6527g(interfaceC15907c, i10, i11);
    }

    @Override // p474m5.InterfaceC15908d.a
    /* JADX INFO: renamed from: f */
    public void mo6526f(InterfaceC15907c interfaceC15907c) throws IllegalAccessException, IOException, InvocationTargetException {
        interfaceC15907c.getClass();
        super.mo6526f(interfaceC15907c);
        m6528h(interfaceC15907c);
        this.f5605e.onOpen(interfaceC15907c);
        List<AbstractC1189c0.b> list = this.f5604d;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((AbstractC1189c0.b) it.next()).mo6463f(interfaceC15907c);
            }
        }
        this.f5603c = null;
    }

    @Override // p474m5.InterfaceC15908d.a
    /* JADX INFO: renamed from: g */
    public void mo6527g(InterfaceC15907c interfaceC15907c, int i10, int i11) throws IllegalAccessException, IOException, InvocationTargetException {
        List<AbstractC14154a> listM6469d;
        interfaceC15907c.getClass();
        C1188c c1188c = this.f5603c;
        if (c1188c != null && (listM6469d = c1188c.f5504d.m6469d(i10, i11)) != null) {
            this.f5605e.onPreMigrate(interfaceC15907c);
            Iterator<T> it = listM6469d.iterator();
            while (it.hasNext()) {
                ((AbstractC14154a) it.next()).migrate(new C16649a(interfaceC15907c));
            }
            c cVarOnValidateSchema = this.f5605e.onValidateSchema(interfaceC15907c);
            if (!cVarOnValidateSchema.f5608a) {
                C1207l0.m6522a("Migration didn't properly handle: ", cVarOnValidateSchema.f5609b);
                return;
            } else {
                this.f5605e.onPostMigrate(interfaceC15907c);
                m6530j(interfaceC15907c);
                return;
            }
        }
        C1188c c1188c2 = this.f5603c;
        if (c1188c2 == null || c1188c2.m6445f(i10, i11)) {
            throw new IllegalStateException("A migration from " + i10 + " to " + i11 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if (c1188c2.f5519s) {
            f5602h.m6531a(interfaceC15907c);
        } else {
            this.f5605e.dropAllTables(interfaceC15907c);
        }
        List<AbstractC1189c0.b> list = this.f5604d;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((AbstractC1189c0.b) it2.next()).m6461d(interfaceC15907c);
            }
        }
        this.f5605e.createAllTables(interfaceC15907c);
    }

    /* JADX INFO: renamed from: h */
    public final void m6528h(InterfaceC15907c interfaceC15907c) throws IllegalAccessException, IOException, InvocationTargetException {
        if (!f5602h.m6533c(interfaceC15907c)) {
            c cVarOnValidateSchema = this.f5605e.onValidateSchema(interfaceC15907c);
            if (!cVarOnValidateSchema.f5608a) {
                C1207l0.m6522a("Pre-packaged database has an invalid schema: ", cVarOnValidateSchema.f5609b);
                return;
            } else {
                this.f5605e.onPostMigrate(interfaceC15907c);
                m6530j(interfaceC15907c);
                return;
            }
        }
        Cursor cursorMo75798w0 = interfaceC15907c.mo75798w0(new C15905a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            Cursor cursor = cursorMo75798w0;
            String string = cursor.moveToFirst() ? cursor.getString(0) : null;
            C15099c.m78093a(cursorMo75798w0, null);
            if (C15526s.m79938b(this.f5606f, string) || C15526s.m79938b(this.f5607g, string)) {
                return;
            }
            C1205k0.m6521a("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: ", this.f5606f, ", found: ", string);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(cursorMo75798w0, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6529i(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.mo75800z("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    /* JADX INFO: renamed from: j */
    public final void m6530j(InterfaceC15907c interfaceC15907c) {
        m6529i(interfaceC15907c);
        interfaceC15907c.mo75800z(C1199h0.m6505a(this.f5606f));
    }

    /* JADX INFO: renamed from: androidx.room.m0$a */
    public static final class a {
        public /* synthetic */ a(C15509j c15509j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m6531a(InterfaceC15907c interfaceC15907c) throws IllegalAccessException, IOException, InvocationTargetException {
            interfaceC15907c.getClass();
            Cursor cursorMo75792W0 = interfaceC15907c.mo75792W0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                Cursor cursor = cursorMo75792W0;
                List listM97716c = C20802q.m97716c();
                while (cursor.moveToNext()) {
                    String string = cursor.getString(0);
                    string.getClass();
                    if (!C19606c0.m93828U(string, "sqlite_", false, 2, null) && !C15526s.m79938b(string, "android_metadata")) {
                        listM97716c.add(C20238t.m95628a(string, Boolean.valueOf(C15526s.m79938b(cursor.getString(1), "view"))));
                    }
                }
                List<C20232n> listM97714a = C20802q.m97714a(listM97716c);
                C15099c.m78093a(cursorMo75792W0, null);
                for (C20232n c20232n : listM97714a) {
                    String str = (String) c20232n.m95606a();
                    if (((Boolean) c20232n.m95607b()).booleanValue()) {
                        interfaceC15907c.mo75800z("DROP VIEW IF EXISTS " + str);
                    } else {
                        interfaceC15907c.mo75800z("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(cursorMo75792W0, th2);
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m6532b(InterfaceC15907c interfaceC15907c) throws IllegalAccessException, IOException, InvocationTargetException {
            interfaceC15907c.getClass();
            Cursor cursorMo75792W0 = interfaceC15907c.mo75792W0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                Cursor cursor = cursorMo75792W0;
                boolean z10 = false;
                if (cursor.moveToFirst() && cursor.getInt(0) == 0) {
                    z10 = true;
                }
                C15099c.m78093a(cursorMo75792W0, null);
                return z10;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(cursorMo75792W0, th2);
                    throw th3;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final boolean m6533c(InterfaceC15907c interfaceC15907c) throws IllegalAccessException, IOException, InvocationTargetException {
            interfaceC15907c.getClass();
            Cursor cursorMo75792W0 = interfaceC15907c.mo75792W0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                Cursor cursor = cursorMo75792W0;
                boolean z10 = false;
                if (cursor.moveToFirst() && cursor.getInt(0) != 0) {
                    z10 = true;
                }
                C15099c.m78093a(cursorMo75792W0, null);
                return z10;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C15099c.m78093a(cursorMo75792W0, th2);
                    throw th3;
                }
            }
        }

        public a() {
        }
    }
}
