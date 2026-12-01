package p727xb;

import android.util.Pair;
import com.google.android.exoplayer2.drm.InterfaceC8538d;
import java.util.Map;

/* JADX INFO: renamed from: xb.y */
/* JADX INFO: loaded from: classes3.dex */
public final class C20132y {
    /* JADX INFO: renamed from: a */
    public static long m95335a(Map<String, String> map, String str) {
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
    public static Pair<Long, Long> m95336b(InterfaceC8538d interfaceC8538d) {
        Map<String, String> mapMo45086d = interfaceC8538d.mo45086d();
        if (mapMo45086d == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m95335a(mapMo45086d, "LicenseDurationRemaining")), Long.valueOf(m95335a(mapMo45086d, "PlaybackDurationRemaining")));
    }
}
