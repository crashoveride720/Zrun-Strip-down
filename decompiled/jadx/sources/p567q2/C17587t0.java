package p567q2;

import com.jieli.jl_rcsp.constant.Command;
import p631t2.C18643w0;

/* JADX INFO: renamed from: q2.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C17587t0 {

    /* JADX INFO: renamed from: e */
    public static final C17587t0 f89713e = new C17587t0(0, 0);

    /* JADX INFO: renamed from: f */
    public static final String f89714f = C18643w0.m90449t0(0);

    /* JADX INFO: renamed from: g */
    public static final String f89715g = C18643w0.m90449t0(1);

    /* JADX INFO: renamed from: h */
    public static final String f89716h = C18643w0.m90449t0(3);

    /* JADX INFO: renamed from: a */
    public final int f89717a;

    /* JADX INFO: renamed from: b */
    public final int f89718b;

    /* JADX INFO: renamed from: c */
    @Deprecated
    public final int f89719c;

    /* JADX INFO: renamed from: d */
    public final float f89720d;

    public C17587t0(int i10, int i11, float f10) {
        this.f89717a = i10;
        this.f89718b = i11;
        this.f89719c = 0;
        this.f89720d = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17587t0) {
            C17587t0 c17587t0 = (C17587t0) obj;
            if (this.f89717a == c17587t0.f89717a && this.f89718b == c17587t0.f89718b && this.f89720d == c17587t0.f89720d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((Command.CMD_GET_DEVICE_CONFIG_INFO + this.f89717a) * 31) + this.f89718b) * 31) + Float.floatToRawIntBits(this.f89720d);
    }

    public C17587t0(int i10, int i11) {
        this(i10, i11, 1.0f);
    }
}
