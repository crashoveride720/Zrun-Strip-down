package ag;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: ag.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C0207a implements InterfaceC0210d {

    /* JADX INFO: renamed from: a */
    public final float f801a;

    public C0207a(float f10) {
        this.f801a = f10;
    }

    @Override // ag.InterfaceC0210d
    /* JADX INFO: renamed from: a */
    public float mo926a(RectF rectF) {
        return this.f801a;
    }

    /* JADX INFO: renamed from: b */
    public float m927b() {
        return this.f801a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0207a) && this.f801a == ((C0207a) obj).f801a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f801a)});
    }
}
