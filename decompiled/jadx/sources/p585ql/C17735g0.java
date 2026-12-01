package p585ql;

import java.util.Arrays;
import kotlin.jvm.internal.C15518n0;
import kotlin.jvm.internal.C15526s;
import p687vo.C19604b0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: ql.g0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C17735g0 {

    /* JADX INFO: renamed from: a */
    public static final C17735g0 f90564a = new C17735g0();

    /* JADX INFO: renamed from: ql.g0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f90565a;

        /* JADX INFO: renamed from: b */
        public final boolean f90566b;

        public a(String str, boolean z10) {
            str.getClass();
            this.f90565a = str;
            this.f90566b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final String m86467a() {
            return this.f90565a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m86468b() {
            return this.f90566b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C15526s.m79938b(this.f90565a, aVar.f90565a) && this.f90566b == aVar.f90566b;
        }

        public int hashCode() {
            return (this.f90565a.hashCode() * 31) + Boolean.hashCode(this.f90566b);
        }

        public String toString() {
            return "ReconnectRequest(address=" + this.f90565a + ", isUseNewAdv=" + this.f90566b + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m86465a(String str) {
        String string = str != null ? C19614g0.m93920m1(str).toString() : null;
        if (string != null && string.length() != 0) {
            int iM93927r0 = C19614g0.m93927r0(string, ':', 0, false, 6, null) + 1;
            Integer numM93803w = C19604b0.m93803w(string.substring(iM93927r0), 16);
            if (numM93803w != null) {
                int iIntValue = numM93803w.intValue() + 1;
                C15518n0 c15518n0 = C15518n0.f83341a;
                return new a(string.substring(0, iM93927r0).concat(String.format("%02X", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue & 255)}, 1))), false);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final a m86466b(String str) {
        String string = str != null ? C19614g0.m93920m1(str).toString() : null;
        if (string == null || string.length() == 0) {
            return null;
        }
        return new a(string, true);
    }
}
