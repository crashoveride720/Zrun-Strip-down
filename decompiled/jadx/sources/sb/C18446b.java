package sb;

import com.zijun.voicelib.llm.LlmConfig;

/* JADX INFO: renamed from: sb.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C18446b extends C18450f.a {

    /* JADX INFO: renamed from: e */
    public static C18450f<C18446b> f94070e;

    /* JADX INFO: renamed from: c */
    public float f94071c;

    /* JADX INFO: renamed from: d */
    public float f94072d;

    static {
        C18450f<C18446b> c18450fM89496a = C18450f.m89496a(256, new C18446b(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN));
        f94070e = c18450fM89496a;
        c18450fM89496a.m89502g(0.5f);
    }

    public C18446b(float f10, float f11) {
        this.f94071c = f10;
        this.f94072d = f11;
    }

    /* JADX INFO: renamed from: b */
    public static C18446b m89484b(float f10, float f11) {
        C18446b c18446b = (C18446b) f94070e.m89497b();
        c18446b.f94071c = f10;
        c18446b.f94072d = f11;
        return c18446b;
    }

    /* JADX INFO: renamed from: c */
    public static void m89485c(C18446b c18446b) {
        f94070e.m89498c(c18446b);
    }

    @Override // sb.C18450f.a
    /* JADX INFO: renamed from: a */
    public C18450f.a mo89486a() {
        return new C18446b(LlmConfig.TEMPERATURE_MIN, LlmConfig.TEMPERATURE_MIN);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C18446b) {
            C18446b c18446b = (C18446b) obj;
            if (this.f94071c == c18446b.f94071c && this.f94072d == c18446b.f94072d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f94071c) ^ Float.floatToIntBits(this.f94072d);
    }

    public String toString() {
        return this.f94071c + "x" + this.f94072d;
    }

    public C18446b() {
    }
}
