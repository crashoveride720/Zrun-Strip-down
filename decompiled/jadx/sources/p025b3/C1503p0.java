package p025b3;

import android.util.Pair;
import java.util.Map;

/* JADX INFO: renamed from: b3.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1503p0 {
    /* JADX INFO: renamed from: a */
    public static long m7949a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Pair<Long, Long> m7950b(InterfaceC1496m interfaceC1496m) {
        Map<String, String> mapMo7855d = interfaceC1496m.mo7855d();
        if (mapMo7855d == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m7949a(mapMo7855d, "LicenseDurationRemaining")), Long.valueOf(m7949a(mapMo7855d, "PlaybackDurationRemaining")));
    }
}
