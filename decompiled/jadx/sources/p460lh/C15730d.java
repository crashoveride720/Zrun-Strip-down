package p460lh;

/* JADX INFO: renamed from: lh.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C15730d {

    /* JADX INFO: renamed from: a */
    public final int f83947a;

    /* JADX INFO: renamed from: b */
    public final int f83948b;

    /* JADX INFO: renamed from: c */
    public final int f83949c;

    /* JADX INFO: renamed from: d */
    public final int f83950d;

    /* JADX INFO: renamed from: e */
    public int f83951e = -1;

    public C15730d(int i10, int i11, int i12, int i13) {
        this.f83947a = i10;
        this.f83948b = i11;
        this.f83949c = i12;
        this.f83950d = i13;
    }

    /* JADX INFO: renamed from: a */
    public int m80800a() {
        return this.f83949c;
    }

    /* JADX INFO: renamed from: b */
    public int m80801b() {
        return this.f83948b;
    }

    /* JADX INFO: renamed from: c */
    public int m80802c() {
        return this.f83951e;
    }

    /* JADX INFO: renamed from: d */
    public int m80803d() {
        return this.f83947a;
    }

    /* JADX INFO: renamed from: e */
    public int m80804e() {
        return this.f83950d;
    }

    /* JADX INFO: renamed from: f */
    public int m80805f() {
        return this.f83948b - this.f83947a;
    }

    /* JADX INFO: renamed from: g */
    public boolean m80806g() {
        return m80807h(this.f83951e);
    }

    /* JADX INFO: renamed from: h */
    public boolean m80807h(int i10) {
        return i10 != -1 && this.f83949c == (i10 % 3) * 3;
    }

    /* JADX INFO: renamed from: i */
    public void m80808i(int i10) {
        this.f83951e = i10;
    }

    /* JADX INFO: renamed from: j */
    public void m80809j() {
        this.f83951e = ((this.f83950d / 30) * 3) + (this.f83949c / 3);
    }

    public String toString() {
        return this.f83951e + "|" + this.f83950d;
    }
}
