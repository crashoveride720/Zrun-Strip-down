package p640tb;

import android.os.Bundle;
import com.zijun.voicelib.llm.LlmConfig;
import p456ld.C15678a;
import p456ld.C15703m0;

/* JADX INFO: renamed from: tb.q2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18833q2 implements InterfaceC18790i {

    /* JADX INFO: renamed from: d */
    public static final C18833q2 f95688d = new C18833q2(1.0f);

    /* JADX INFO: renamed from: e */
    public static final InterfaceC18790i.a<C18833q2> f95689e = new InterfaceC18790i.a() { // from class: tb.p2
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18833q2.m91496a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final float f95690a;

    /* JADX INFO: renamed from: b */
    public final float f95691b;

    /* JADX INFO: renamed from: c */
    public final int f95692c;

    public C18833q2(float f10, float f11) {
        C15678a.m80389a(f10 > LlmConfig.TEMPERATURE_MIN);
        C15678a.m80389a(f11 > LlmConfig.TEMPERATURE_MIN);
        this.f95690a = f10;
        this.f95691b = f11;
        this.f95692c = Math.round(f10 * 1000.0f);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C18833q2 m91496a(Bundle bundle) {
        return new C18833q2(bundle.getFloat(m91497c(0), 1.0f), bundle.getFloat(m91497c(1), 1.0f));
    }

    /* JADX INFO: renamed from: c */
    private static String m91497c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: b */
    public long m91498b(long j10) {
        return j10 * ((long) this.f95692c);
    }

    /* JADX INFO: renamed from: d */
    public C18833q2 m91499d(float f10) {
        return new C18833q2(f10, this.f95691b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C18833q2.class == obj.getClass()) {
            C18833q2 c18833q2 = (C18833q2) obj;
            if (this.f95690a == c18833q2.f95690a && this.f95691b == c18833q2.f95691b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f95690a)) * 31) + Float.floatToRawIntBits(this.f95691b);
    }

    public String toString() {
        return C15703m0.m80666z("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f95690a), Float.valueOf(this.f95691b));
    }

    public C18833q2(float f10) {
        this(f10, 1.0f);
    }
}
