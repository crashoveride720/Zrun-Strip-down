package ag;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: ag.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C0209c implements InterfaceC0210d {

    /* JADX INFO: renamed from: a */
    public final float f804a;

    public C0209c(float f10) {
        this.f804a = f10;
    }

    /* JADX INFO: renamed from: b */
    public static C0209c m928b(C0207a c0207a) {
        return new C0209c(c0207a.m927b());
    }

    /* JADX INFO: renamed from: c */
    public static float m929c(RectF rectF) {
        return Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f);
    }

    @Override // ag.InterfaceC0210d
    /* JADX INFO: renamed from: a */
    public float mo926a(RectF rectF) {
        return Math.min(this.f804a, m929c(rectF));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0209c) && this.f804a == ((C0209c) obj).f804a;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f804a)});
    }
}
