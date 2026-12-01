package p009a8;

/* JADX INFO: renamed from: a8.h */
/* JADX INFO: loaded from: classes.dex */
public class C0154h {

    /* JADX INFO: renamed from: a */
    public final long f637a;

    /* JADX INFO: renamed from: b */
    public final EnumC0153g f638b;

    /* JADX INFO: renamed from: c */
    public final String f639c;

    public C0154h(long j10, EnumC0153g enumC0153g, String str) {
        this.f637a = j10;
        this.f638b = enumC0153g;
        this.f639c = str;
    }

    /* JADX INFO: renamed from: a */
    public String m763a() {
        return this.f639c;
    }

    public String toString() {
        return "Log{sessionId=" + this.f637a + ", level=" + this.f638b + ", message='" + this.f639c + "'}";
    }
}
