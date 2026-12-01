package p316eq;

/* JADX INFO: renamed from: eq.d */
/* JADX INFO: loaded from: classes6.dex */
public class C13448d {

    /* JADX INFO: renamed from: a */
    public final String f75356a;

    /* JADX INFO: renamed from: b */
    public final Object f75357b;

    /* JADX INFO: renamed from: c */
    public final boolean f75358c;

    public C13448d(String str, Object obj, boolean z10) {
        this.f75356a = str;
        this.f75357b = obj;
        this.f75358c = z10;
    }

    /* JADX INFO: renamed from: a */
    public String m71984a() {
        return this.f75356a;
    }

    /* JADX INFO: renamed from: b */
    public Object m71985b() {
        return this.f75357b;
    }

    /* JADX INFO: renamed from: c */
    public boolean m71986c() {
        return this.f75358c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C13448d) {
            return ((C13448d) obj).m71984a().equals(m71984a());
        }
        return false;
    }

    public int hashCode() {
        return this.f75356a.hashCode();
    }

    public C13448d(String str, Object obj) {
        this(str, obj, false);
    }
}
