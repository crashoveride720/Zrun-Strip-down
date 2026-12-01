package p697w7;

/* JADX INFO: renamed from: w7.d */
/* JADX INFO: loaded from: classes.dex */
public class C19680d {

    /* JADX INFO: renamed from: a */
    public float f98338a;

    /* JADX INFO: renamed from: b */
    public float f98339b;

    public C19680d(float f10, float f11) {
        this.f98338a = f10;
        this.f98339b = f11;
    }

    /* JADX INFO: renamed from: a */
    public boolean m94154a(float f10, float f11) {
        return this.f98338a == f10 && this.f98339b == f11;
    }

    /* JADX INFO: renamed from: b */
    public float m94155b() {
        return this.f98338a;
    }

    /* JADX INFO: renamed from: c */
    public float m94156c() {
        return this.f98339b;
    }

    /* JADX INFO: renamed from: d */
    public void m94157d(float f10, float f11) {
        this.f98338a = f10;
        this.f98339b = f11;
    }

    public String toString() {
        return m94155b() + "x" + m94156c();
    }

    public C19680d() {
        this(1.0f, 1.0f);
    }
}
