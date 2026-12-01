package ge;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: ge.a */
/* JADX INFO: loaded from: classes3.dex */
public class C13943a {

    /* JADX INFO: renamed from: a */
    public final Context f77346a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f77347b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    public final AtomicReference f77348c = new AtomicReference(a.UNKNOWN);

    /* JADX INFO: renamed from: d */
    public final AtomicReference f77349d = new AtomicReference(b.UNKNOWN);

    /* JADX INFO: renamed from: e */
    public final AtomicReference f77350e = new AtomicReference(c.UNKNOWN);

    /* JADX INFO: renamed from: ge.a$a */
    public enum a {
        UNKNOWN(0),
        INVALID_DATA_SOURCE(1),
        EXTREME_LOW(2),
        VERY_LOW(3),
        LOW(4),
        MID(5),
        MID_PLUS(6),
        HIGH(7),
        VERY_HIGH(8),
        EXTREME_HIGH(9);


        /* JADX INFO: renamed from: a */
        public final int f77362a;

        a(int i10) {
            this.f77362a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static a m73772a(int i10) {
            for (a aVar : values()) {
                if (aVar.f77362a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public int m73773b() {
            return this.f77362a;
        }
    }

    /* JADX INFO: renamed from: ge.a$b */
    public enum b {
        UNKNOWN(0),
        INVALID_DATA_SOURCE(1),
        EXTREME_LOW(2),
        VERY_LOW(3),
        LOW(4),
        MID(5),
        MID_PLUS(6),
        HIGH(7),
        VERY_HIGH(8),
        EXTREME_HIGH(9);


        /* JADX INFO: renamed from: a */
        public final int f77374a;

        b(int i10) {
            this.f77374a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static b m73774a(int i10) {
            for (b bVar : values()) {
                if (bVar.f77374a == i10) {
                    return bVar;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ge.a$c */
    public enum c {
        UNKNOWN(0),
        INVALID_DATA_SOURCE(1),
        EXTREME_LOW(2),
        LOW(3),
        MID(4),
        MID_PLUS(5),
        HIGH(6),
        EXTREME_HIGH(7);


        /* JADX INFO: renamed from: a */
        public final int f77384a;

        c(int i10) {
            this.f77384a = i10;
        }

        /* JADX INFO: renamed from: a */
        public static c m73775a(int i10) {
            for (c cVar : values()) {
                if (cVar.f77384a == i10) {
                    return cVar;
                }
            }
            return null;
        }
    }

    public C13943a(Context context) {
        this.f77346a = context;
    }

    /* JADX INFO: renamed from: a */
    public a m73766a() {
        return (a) this.f77348c.get();
    }

    /* JADX INFO: renamed from: b */
    public c m73767b() {
        return (c) this.f77350e.get();
    }

    /* JADX INFO: renamed from: c */
    public void m73768c() {
        AtomicBoolean atomicBoolean = this.f77347b;
        if (atomicBoolean.get()) {
            return;
        }
        a aVarM73772a = a.m73772a(this.f77346a.getSharedPreferences("admob", 0).getInt("advertised_memory_tier", a.UNKNOWN.m73773b()));
        if (aVarM73772a != null) {
            this.f77348c.set(aVarM73772a);
        }
        atomicBoolean.set(true);
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m73769d(a aVar) {
        if (aVar == null) {
            return;
        }
        this.f77348c.set(aVar);
        this.f77346a.getSharedPreferences("admob", 0).edit().putInt("advertised_memory_tier", aVar.m73773b()).apply();
    }

    /* JADX INFO: renamed from: e */
    public void m73770e(b bVar) {
        if (bVar != null) {
            this.f77349d.set(bVar);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m73771f(c cVar) {
        if (cVar != null) {
            this.f77350e.set(cVar);
        }
    }
}
