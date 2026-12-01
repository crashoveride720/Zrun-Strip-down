package p022b0;

import android.util.Size;
import android.view.Surface;
import com.baidu.p057b.C3582i;

/* JADX INFO: renamed from: b0.f */
/* JADX INFO: loaded from: classes.dex */
public final class C1363f extends AbstractC1341a2 {

    /* JADX INFO: renamed from: a */
    public final Surface f6302a;

    /* JADX INFO: renamed from: b */
    public final Size f6303b;

    /* JADX INFO: renamed from: c */
    public final int f6304c;

    public C1363f(Surface surface, Size size, int i10) {
        if (surface == null) {
            C3582i.m15514a("Null surface");
            throw null;
        }
        this.f6302a = surface;
        if (size == null) {
            C3582i.m15514a("Null size");
            throw null;
        }
        this.f6303b = size;
        this.f6304c = i10;
    }

    @Override // p022b0.AbstractC1341a2
    /* JADX INFO: renamed from: b */
    public int mo7180b() {
        return this.f6304c;
    }

    @Override // p022b0.AbstractC1341a2
    /* JADX INFO: renamed from: c */
    public Size mo7181c() {
        return this.f6303b;
    }

    @Override // p022b0.AbstractC1341a2
    /* JADX INFO: renamed from: d */
    public Surface mo7182d() {
        return this.f6302a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1341a2) {
            AbstractC1341a2 abstractC1341a2 = (AbstractC1341a2) obj;
            if (this.f6302a.equals(abstractC1341a2.mo7182d()) && this.f6303b.equals(abstractC1341a2.mo7181c()) && this.f6304c == abstractC1341a2.mo7180b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f6302a.hashCode() ^ 1000003) * 1000003) ^ this.f6303b.hashCode()) * 1000003) ^ this.f6304c;
    }

    public String toString() {
        return "OutputSurface{surface=" + this.f6302a + ", size=" + this.f6303b + ", imageFormat=" + this.f6304c + "}";
    }
}
