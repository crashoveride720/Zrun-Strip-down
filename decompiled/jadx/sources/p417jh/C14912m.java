package p417jh;

/* JADX INFO: renamed from: jh.m */
/* JADX INFO: loaded from: classes4.dex */
public final class C14912m {

    /* JADX INFO: renamed from: a */
    public int f81092a = 0;

    /* JADX INFO: renamed from: b */
    public a f81093b = a.NUMERIC;

    /* JADX INFO: renamed from: jh.m$a */
    public enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    /* JADX INFO: renamed from: a */
    public int m77337a() {
        return this.f81092a;
    }

    /* JADX INFO: renamed from: b */
    public void m77338b(int i10) {
        this.f81092a += i10;
    }

    /* JADX INFO: renamed from: c */
    public boolean m77339c() {
        return this.f81093b == a.ALPHA;
    }

    /* JADX INFO: renamed from: d */
    public boolean m77340d() {
        return this.f81093b == a.ISO_IEC_646;
    }

    /* JADX INFO: renamed from: e */
    public void m77341e() {
        this.f81093b = a.ALPHA;
    }

    /* JADX INFO: renamed from: f */
    public void m77342f() {
        this.f81093b = a.ISO_IEC_646;
    }

    /* JADX INFO: renamed from: g */
    public void m77343g() {
        this.f81093b = a.NUMERIC;
    }

    /* JADX INFO: renamed from: h */
    public void m77344h(int i10) {
        this.f81092a = i10;
    }
}
