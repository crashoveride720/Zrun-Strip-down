package p676v7;

/* JADX INFO: renamed from: v7.j */
/* JADX INFO: loaded from: classes.dex */
public class C19225j {

    /* JADX INFO: renamed from: a */
    public float f97169a;

    /* JADX INFO: renamed from: b */
    public int f97170b;

    /* JADX INFO: renamed from: a */
    public void m92828a(float f10) {
        float f11 = this.f97169a + f10;
        this.f97169a = f11;
        int i10 = this.f97170b + 1;
        this.f97170b = i10;
        if (i10 == Integer.MAX_VALUE) {
            this.f97169a = f11 / 2.0f;
            this.f97170b = i10 / 2;
        }
    }
}
