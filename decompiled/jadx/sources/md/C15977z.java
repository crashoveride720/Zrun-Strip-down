package md;

import android.os.Bundle;
import com.jieli.jl_rcsp.constant.Command;
import p640tb.InterfaceC18790i;

/* JADX INFO: renamed from: md.z */
/* JADX INFO: loaded from: classes3.dex */
public final class C15977z implements InterfaceC18790i {

    /* JADX INFO: renamed from: e */
    public static final C15977z f84639e = new C15977z(0, 0);

    /* JADX INFO: renamed from: f */
    public static final InterfaceC18790i.a<C15977z> f84640f = new InterfaceC18790i.a() { // from class: md.y
        @Override // p640tb.InterfaceC18790i.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC18790i mo76066a(Bundle bundle) {
            return C15977z.m81592a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f84641a;

    /* JADX INFO: renamed from: b */
    public final int f84642b;

    /* JADX INFO: renamed from: c */
    public final int f84643c;

    /* JADX INFO: renamed from: d */
    public final float f84644d;

    public C15977z(int i10, int i11, int i12, float f10) {
        this.f84641a = i10;
        this.f84642b = i11;
        this.f84643c = i12;
        this.f84644d = f10;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C15977z m81592a(Bundle bundle) {
        return new C15977z(bundle.getInt(m81593b(0), 0), bundle.getInt(m81593b(1), 0), bundle.getInt(m81593b(2), 0), bundle.getFloat(m81593b(3), 1.0f));
    }

    /* JADX INFO: renamed from: b */
    private static String m81593b(int i10) {
        return Integer.toString(i10, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C15977z) {
            C15977z c15977z = (C15977z) obj;
            if (this.f84641a == c15977z.f84641a && this.f84642b == c15977z.f84642b && this.f84643c == c15977z.f84643c && this.f84644d == c15977z.f84644d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((Command.CMD_GET_DEVICE_CONFIG_INFO + this.f84641a) * 31) + this.f84642b) * 31) + this.f84643c) * 31) + Float.floatToRawIntBits(this.f84644d);
    }

    public C15977z(int i10, int i11) {
        this(i10, i11, 0, 1.0f);
    }
}
