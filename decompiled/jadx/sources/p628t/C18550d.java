package p628t;

import android.hardware.camera2.params.DynamicRangeProfiles;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p742y.C20286d0;

/* JADX INFO: renamed from: t.d */
/* JADX INFO: loaded from: classes.dex */
public final class C18550d {

    /* JADX INFO: renamed from: a */
    public static final Map<Long, C20286d0> f94345a;

    /* JADX INFO: renamed from: b */
    public static final Map<C20286d0, List<Long>> f94346b;

    static {
        HashMap map = new HashMap();
        f94345a = map;
        HashMap map2 = new HashMap();
        f94346b = map2;
        C20286d0 c20286d0 = C20286d0.f100103d;
        map.put(1L, c20286d0);
        map2.put(c20286d0, Collections.singletonList(1L));
        map.put(2L, C20286d0.f100105f);
        map2.put((C20286d0) map.get(2L), Collections.singletonList(2L));
        C20286d0 c20286d1 = C20286d0.f100106g;
        map.put(4L, c20286d1);
        map2.put(c20286d1, Collections.singletonList(4L));
        C20286d0 c20286d2 = C20286d0.f100107h;
        map.put(8L, c20286d2);
        map2.put(c20286d2, Collections.singletonList(8L));
        List<Long> listAsList = Arrays.asList(64L, 128L, 16L, 32L);
        Iterator<Long> it = listAsList.iterator();
        while (it.hasNext()) {
            f94345a.put(it.next(), C20286d0.f100108i);
        }
        f94346b.put(C20286d0.f100108i, listAsList);
        List<Long> listAsList2 = Arrays.asList(1024L, Long.valueOf(PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH), 256L, 512L);
        Iterator<Long> it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            f94345a.put(it2.next(), C20286d0.f100109j);
        }
        f94346b.put(C20286d0.f100109j, listAsList2);
    }

    /* JADX INFO: renamed from: a */
    public static Long m89926a(C20286d0 c20286d0, DynamicRangeProfiles dynamicRangeProfiles) {
        List<Long> list = f94346b.get(c20286d0);
        if (list == null) {
            return null;
        }
        Set supportedProfiles = dynamicRangeProfiles.getSupportedProfiles();
        for (Long l10 : list) {
            if (supportedProfiles.contains(l10)) {
                return l10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C20286d0 m89927b(long j10) {
        return f94345a.get(Long.valueOf(j10));
    }
}
