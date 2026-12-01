package p353gk;

/* JADX INFO: renamed from: gk.b */
/* JADX INFO: loaded from: classes5.dex */
public class C14033b {

    /* JADX INFO: renamed from: a */
    public int f77610a;

    /* JADX INFO: renamed from: b */
    public int f77611b;

    /* JADX INFO: renamed from: c */
    public int f77612c;

    public C14033b(int i10, int i11, int i12) {
        this.f77610a = i10;
        this.f77611b = i11;
        this.f77612c = i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C14033b c14033b = (C14033b) obj;
            if (this.f77610a == c14033b.f77610a && this.f77611b == c14033b.f77611b && this.f77612c == c14033b.f77612c) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f77610a * 31) + this.f77611b) * 31) + this.f77612c;
    }
}
