package p016an;

import com.zijun.voicelib.llm.LlmConfig;
import kotlin.jvm.internal.C15509j;

/* JADX INFO: renamed from: an.x2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C0442x2 implements InterfaceC0380i0 {

    /* JADX INFO: renamed from: a */
    public final float f1646a;

    public /* synthetic */ C0442x2(float f10, int i10, C15509j c15509j) {
        this((i10 & 1) != 0 ? LlmConfig.TEMPERATURE_MIN : f10);
    }

    /* JADX INFO: renamed from: a */
    public final float m1627a() {
        return this.f1646a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0442x2) && Float.compare(this.f1646a, ((C0442x2) obj).f1646a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f1646a);
    }

    public String toString() {
        return "TempCardItem(value=" + this.f1646a + ")";
    }

    public C0442x2(float f10) {
        this.f1646a = f10;
    }

    public C0442x2() {
        this(LlmConfig.TEMPERATURE_MIN, 1, null);
    }
}
