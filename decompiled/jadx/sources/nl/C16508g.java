package nl;

import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: nl.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C16508g {

    /* JADX INFO: renamed from: a */
    public int f86087a;

    /* JADX INFO: renamed from: b */
    public final float f86088b;

    /* JADX INFO: renamed from: c */
    public final long f86089c;

    /* JADX INFO: renamed from: d */
    public final String f86090d;

    public /* synthetic */ C16508g(int i10, float f10, long j10, String str, int i11, C15509j c15509j) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? LlmConfig.TEMPERATURE_MIN : f10, j10, str);
    }

    /* JADX INFO: renamed from: a */
    public final float m82976a() {
        return this.f86088b;
    }

    /* JADX INFO: renamed from: b */
    public final int m82977b() {
        return this.f86087a;
    }

    /* JADX INFO: renamed from: c */
    public final String m82978c() {
        return this.f86090d;
    }

    /* JADX INFO: renamed from: d */
    public final long m82979d() {
        return this.f86089c;
    }

    /* JADX INFO: renamed from: e */
    public final void m82980e(int i10) {
        this.f86087a = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16508g)) {
            return false;
        }
        C16508g c16508g = (C16508g) obj;
        return this.f86087a == c16508g.f86087a && Float.compare(this.f86088b, c16508g.f86088b) == 0 && this.f86089c == c16508g.f86089c && C15526s.m79938b(this.f86090d, c16508g.f86090d);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f86087a) * 31) + Float.hashCode(this.f86088b)) * 31) + Long.hashCode(this.f86089c)) * 31) + this.f86090d.hashCode();
    }

    public String toString() {
        return "BloodSugarEntity(id=" + this.f86087a + ", bsValue=" + this.f86088b + ", time=" + this.f86089c + ", mac=" + this.f86090d + ")";
    }

    public C16508g(int i10, float f10, long j10, String str) {
        str.getClass();
        this.f86087a = i10;
        this.f86088b = f10;
        this.f86089c = j10;
        this.f86090d = str;
    }
}
