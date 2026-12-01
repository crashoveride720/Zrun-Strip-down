package p016an;

import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C0347a implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final float f1159a;

    /* JADX INFO: renamed from: b */
    public final float f1160b;

    /* JADX INFO: renamed from: c */
    public final boolean f1161c;

    /* JADX INFO: renamed from: d */
    public final boolean f1162d;

    public /* synthetic */ C0347a(float f10, float f11, boolean z10, boolean z11, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? 0.0f : f10, (i10 & 2) != 0 ? 0.0f : f11, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11);
    }

    /* JADX INFO: renamed from: a */
    public final float m1265a() {
        return this.f1160b;
    }

    /* JADX INFO: renamed from: b */
    public final float m1266b() {
        return this.f1159a;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1267c() {
        return this.f1162d;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1268d() {
        return this.f1161c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0347a)) {
            return false;
        }
        C0347a c0347a = (C0347a) obj;
        return Float.compare(this.f1159a, c0347a.f1159a) == 0 && Float.compare(this.f1160b, c0347a.f1160b) == 0 && this.f1161c == c0347a.f1161c && this.f1162d == c0347a.f1162d;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.f1159a) * 31) + Float.hashCode(this.f1160b)) * 31) + Boolean.hashCode(this.f1161c)) * 31) + Boolean.hashCode(this.f1162d);
    }

    public String toString() {
        return "BloodCardItem(bloodSugar=" + this.f1159a + ", bloodFat=" + this.f1160b + ", supportBloodSugar=" + this.f1161c + ", supportBloodFat=" + this.f1162d + ")";
    }

    public C0347a(float f10, float f11, boolean z10, boolean z11) {
        this.f1159a = f10;
        this.f1160b = f11;
        this.f1161c = z10;
        this.f1162d = z11;
    }

    public C0347a() {
        this(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN, false, false, 15, null);
    }
}
