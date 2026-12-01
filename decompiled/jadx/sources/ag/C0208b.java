package ag;

import android.graphics.RectF;
import com.zijun.voicelib.llm.LlmConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: ag.b */
/* JADX INFO: loaded from: classes4.dex */
public final class C0208b implements InterfaceC0210d {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0210d f802a;

    /* JADX INFO: renamed from: b */
    public final float f803b;

    public C0208b(float f10, InterfaceC0210d interfaceC0210d) {
        while (interfaceC0210d instanceof C0208b) {
            interfaceC0210d = ((C0208b) interfaceC0210d).f802a;
            f10 += ((C0208b) interfaceC0210d).f803b;
        }
        this.f802a = interfaceC0210d;
        this.f803b = f10;
    }

    @Override // ag.InterfaceC0210d
    /* JADX INFO: renamed from: a */
    public float mo926a(RectF rectF) {
        return Math.max(LlmConfig.TEMPERATURE_MIN, this.f802a.mo926a(rectF) + this.f803b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0208b)) {
            return false;
        }
        C0208b c0208b = (C0208b) obj;
        return this.f802a.equals(c0208b.f802a) && this.f803b == c0208b.f803b;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f802a, Float.valueOf(this.f803b)});
    }
}
