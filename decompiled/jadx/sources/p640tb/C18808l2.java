package p640tb;

import android.os.Bundle;
import com.zijun.voicelib.llm.LlmConfig;
import p416jg.C14888k;
import p456ld.C15678a;

/* JADX INFO: renamed from: tb.l2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18808l2 extends AbstractC18868y2 {

    /* JADX INFO: renamed from: c */
    public static final InterfaceC18790i.a<C18808l2> f95534c = new InterfaceC18790i.a() { // from class: tb.k2
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C18808l2.m91343e(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final float f95535b;

    public C18808l2(float f10) {
        C15678a.m80390b(f10 >= LlmConfig.TEMPERATURE_MIN && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f95535b = f10;
    }

    /* JADX INFO: renamed from: c */
    private static String m91341c(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: renamed from: e */
    public static C18808l2 m91343e(Bundle bundle) {
        C15678a.m80389a(bundle.getInt(m91341c(0), -1) == 1);
        float f10 = bundle.getFloat(m91341c(1), -1.0f);
        return f10 == -1.0f ? new C18808l2() : new C18808l2(f10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof C18808l2) && this.f95535b == ((C18808l2) obj).f95535b;
    }

    public int hashCode() {
        return C14888k.m77277b(Float.valueOf(this.f95535b));
    }

    public C18808l2() {
        this.f95535b = -1.0f;
    }
}
