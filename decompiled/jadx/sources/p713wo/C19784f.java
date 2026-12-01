package p713wo;

import com.umeng.analytics.pro.C11807bt;
import p490n6.C16412h0;

/* JADX INFO: renamed from: wo.f */
/* JADX INFO: loaded from: classes5.dex */
public class C19784f extends C19783e {
    /* JADX INFO: renamed from: d */
    public static final EnumC19782d m94390d(char c10, boolean z10) {
        if (!z10) {
            if (c10 == 'D') {
                return EnumC19782d.DAYS;
            }
            throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + c10);
        }
        if (c10 == 'H') {
            return EnumC19782d.HOURS;
        }
        if (c10 == 'M') {
            return EnumC19782d.MINUTES;
        }
        if (c10 == 'S') {
            return EnumC19782d.SECONDS;
        }
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + c10);
    }

    /* JADX INFO: renamed from: e */
    public static final EnumC19782d m94391e(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && str.equals("us")) {
                                    return EnumC19782d.MICROSECONDS;
                                }
                            } else if (str.equals("ns")) {
                                return EnumC19782d.NANOSECONDS;
                            }
                        } else if (str.equals("ms")) {
                            return EnumC19782d.MILLISECONDS;
                        }
                    } else if (str.equals("s")) {
                        return EnumC19782d.SECONDS;
                    }
                } else if (str.equals("m")) {
                    return EnumC19782d.MINUTES;
                }
            } else if (str.equals(C11807bt.f67029aM)) {
                return EnumC19782d.HOURS;
            }
        } else if (str.equals("d")) {
            return EnumC19782d.DAYS;
        }
        C16412h0.m82600a("Unknown duration unit short name: ".concat(str));
        return null;
    }
}
