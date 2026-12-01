package p016an;

import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.t1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0425t1 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final float f1597a;

    public /* synthetic */ C0425t1(float f10, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? LlmConfig.TEMPERATURE_MIN : f10);
    }

    /* JADX INFO: renamed from: a */
    public final float m1569a() {
        return this.f1597a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0425t1) && Float.compare(this.f1597a, ((C0425t1) obj).f1597a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f1597a);
    }

    public String toString() {
        return "MetCardItem(value=" + this.f1597a + ")";
    }

    public C0425t1(float f10) {
        this.f1597a = f10;
    }

    public C0425t1() {
        this(LlmConfig.TEMPERATURE_MIN, 1, null);
    }
}
