package p348g7;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p765yn.C20771a0;
import p765yn.C20795m0;
import p765yn.C20803r;

/* JADX INFO: renamed from: g7.c */
/* JADX INFO: loaded from: classes.dex */
public final class C13875c {
    /* JADX INFO: renamed from: a */
    public static final <K, V> Map<K, V> m73618a(int i10, float f10) {
        return new LinkedHashMap(i10, f10, true);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Map m73619b(int i10, float f10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            f10 = 0.75f;
        }
        return m73618a(i10, f10);
    }

    /* JADX INFO: renamed from: c */
    public static final <T> List<T> m73620c(List<? extends T> list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? Collections.unmodifiableList(new ArrayList(list)) : Collections.singletonList(C20771a0.m97532X(list));
        }
        return C20803r.m97725l();
    }

    /* JADX INFO: renamed from: d */
    public static final <K, V> Map<K, V> m73621d(Map<K, ? extends V> map) {
        int size = map.size();
        if (size == 0) {
            return C20795m0.m97642h();
        }
        if (size != 1) {
            return Collections.unmodifiableMap(new LinkedHashMap(map));
        }
        Map.Entry entry = (Map.Entry) C20771a0.m97531W(map.entrySet());
        return Collections.singletonMap(entry.getKey(), entry.getValue());
    }
}
