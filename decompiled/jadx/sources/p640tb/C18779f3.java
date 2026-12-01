package p640tb;

import android.os.Bundle;
import com.zijun.voicelib.llm.LlmConfig;
import p416jg.C14888k;
import p456ld.C15678a;

/* JADX INFO: renamed from: tb.f3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18779f3 extends AbstractC18868y2 {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC18790i.a<C18779f3> f95364d = new InterfaceC18790i.a() { // from class: tb.e3
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18779f3.m91134e(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f95365b;

    /* JADX INFO: renamed from: c */
    public final float f95366c;

    public C18779f3(int i10, float f10) {
        boolean z10 = false;
        C15678a.m80390b(i10 > 0, "maxStars must be a positive integer");
        if (f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= i10) {
            z10 = true;
        }
        C15678a.m80390b(z10, "starRating is out of range [0, maxStars]");
        this.f95365b = i10;
        this.f95366c = f10;
    }

    /* JADX INFO: renamed from: c */
    private static String m91132c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: e */
    public static C18779f3 m91134e(Bundle bundle) {
        C15678a.m80389a(bundle.getInt(m91132c(0), -1) == 2);
        int i10 = bundle.getInt(m91132c(1), 5);
        float f10 = bundle.getFloat(m91132c(2), -1.0f);
        return f10 == -1.0f ? new C18779f3(i10) : new C18779f3(i10, f10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C18779f3)) {
            return false;
        }
        C18779f3 c18779f3 = (C18779f3) obj;
        return this.f95365b == c18779f3.f95365b && this.f95366c == c18779f3.f95366c;
    }

    public int hashCode() {
        return C14888k.m77277b(Integer.valueOf(this.f95365b), Float.valueOf(this.f95366c));
    }

    public C18779f3(int i10) {
        C15678a.m80390b(i10 > 0, "maxStars must be a positive integer");
        this.f95365b = i10;
        this.f95366c = -1.0f;
    }
}
