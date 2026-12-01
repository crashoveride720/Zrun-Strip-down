package p479mb;

import p412jb.C14814i;

/* JADX INFO: renamed from: mb.c */
/* JADX INFO: loaded from: classes3.dex */
public class C15943c {

    /* JADX INFO: renamed from: a */
    public float f84471a;

    /* JADX INFO: renamed from: b */
    public float f84472b;

    /* JADX INFO: renamed from: c */
    public float f84473c;

    /* JADX INFO: renamed from: d */
    public float f84474d;

    /* JADX INFO: renamed from: e */
    public int f84475e;

    /* JADX INFO: renamed from: f */
    public int f84476f;

    /* JADX INFO: renamed from: g */
    public int f84477g;

    /* JADX INFO: renamed from: h */
    public C14814i.a f84478h;

    /* JADX INFO: renamed from: i */
    public float f84479i;

    /* JADX INFO: renamed from: j */
    public float f84480j;

    public C15943c(float f10, float f11, float f12, float f13, int i10, C14814i.a aVar) {
        this.f84475e = -1;
        this.f84477g = -1;
        this.f84471a = f10;
        this.f84472b = f11;
        this.f84473c = f12;
        this.f84474d = f13;
        this.f84476f = i10;
        this.f84478h = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m81448a(C15943c c15943c) {
        return c15943c != null && this.f84476f == c15943c.f84476f && this.f84471a == c15943c.f84471a && this.f84477g == c15943c.f84477g && this.f84475e == c15943c.f84475e;
    }

    /* JADX INFO: renamed from: b */
    public C14814i.a m81449b() {
        return this.f84478h;
    }

    /* JADX INFO: renamed from: c */
    public int m81450c() {
        return this.f84476f;
    }

    /* JADX INFO: renamed from: d */
    public int m81451d() {
        return this.f84477g;
    }

    /* JADX INFO: renamed from: e */
    public float m81452e() {
        return this.f84471a;
    }

    /* JADX INFO: renamed from: f */
    public float m81453f() {
        return this.f84473c;
    }

    /* JADX INFO: renamed from: g */
    public float m81454g() {
        return this.f84472b;
    }

    /* JADX INFO: renamed from: h */
    public float m81455h() {
        return this.f84474d;
    }

    /* JADX INFO: renamed from: i */
    public void m81456i(float f10, float f11) {
        this.f84479i = f10;
        this.f84480j = f11;
    }

    public String toString() {
        return "Highlight, x: " + this.f84471a + ", y: " + this.f84472b + ", dataSetIndex: " + this.f84476f + ", stackIndex (only stacked barentry): " + this.f84477g;
    }

    public C15943c(float f10, float f11, float f12, float f13, int i10, int i11, C14814i.a aVar) {
        this(f10, f11, f12, f13, i10, aVar);
        this.f84477g = i11;
    }
}
