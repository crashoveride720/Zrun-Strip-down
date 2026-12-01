package p406j5;

/* JADX INFO: renamed from: j5.f */
/* JADX INFO: loaded from: classes.dex */
public final class C14762f implements Comparable<C14762f> {

    /* JADX INFO: renamed from: a */
    public final int f80473a;

    /* JADX INFO: renamed from: b */
    public final int f80474b;

    /* JADX INFO: renamed from: c */
    public final String f80475c;

    /* JADX INFO: renamed from: d */
    public final String f80476d;

    public C14762f(int i10, int i11, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f80473a = i10;
        this.f80474b = i11;
        this.f80475c = str;
        this.f80476d = str2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C14762f c14762f) {
        c14762f.getClass();
        int i10 = this.f80473a - c14762f.f80473a;
        return i10 == 0 ? this.f80474b - c14762f.f80474b : i10;
    }

    /* JADX INFO: renamed from: b */
    public final String m76532b() {
        return this.f80475c;
    }

    /* JADX INFO: renamed from: c */
    public final int m76533c() {
        return this.f80473a;
    }

    /* JADX INFO: renamed from: d */
    public final String m76534d() {
        return this.f80476d;
    }
}
