package ag;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: ag.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C0216j implements InterfaceC0210d {

    /* JADX INFO: renamed from: a */
    public final float f856a;

    public C0216j(float f10) {
        this.f856a = f10;
    }

    /* JADX INFO: renamed from: b */
    private static float m1008b(RectF rectF) {
        return Math.min(rectF.width(), rectF.height());
    }

    @Override // ag.InterfaceC0210d
    /* JADX INFO: renamed from: a */
    public float mo926a(RectF rectF) {
        return this.f856a * m1008b(rectF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0216j) && this.f856a == ((C0216j) obj).f856a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f856a)});
    }
}
