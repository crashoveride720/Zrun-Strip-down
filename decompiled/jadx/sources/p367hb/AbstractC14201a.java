package p367hb;

/* JADX INFO: renamed from: hb.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC14201a<T> {

    /* JADX INFO: renamed from: b */
    public final float[] f78332b;

    /* JADX INFO: renamed from: c */
    public float f78333c = 1.0f;

    /* JADX INFO: renamed from: d */
    public float f78334d = 1.0f;

    /* JADX INFO: renamed from: e */
    public int f78335e = 0;

    /* JADX INFO: renamed from: f */
    public int f78336f = 0;

    /* JADX INFO: renamed from: a */
    public int f78331a = 0;

    public AbstractC14201a(int i10) {
        this.f78332b = new float[i10];
    }

    /* JADX INFO: renamed from: a */
    public void m74690a() {
        this.f78331a = 0;
    }

    /* JADX INFO: renamed from: b */
    public void m74691b(float f10, float f11) {
        this.f78333c = f10;
        this.f78334d = f11;
    }

    /* JADX INFO: renamed from: c */
    public int m74692c() {
        return this.f78332b.length;
    }
}
