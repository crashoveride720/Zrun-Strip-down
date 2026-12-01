package p370he;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: he.y0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C14312y0 extends LinkedHashMap {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C14257b1 f78957a;

    public C14312y0(C14257b1 c14257b1) {
        Objects.requireNonNull(c14257b1);
        this.f78957a = c14257b1;
    }

    @Override // java.util.LinkedHashMap
    public final boolean removeEldestEntry(Map.Entry entry) {
        C14257b1 c14257b1 = this.f78957a;
        synchronized (c14257b1) {
            try {
                if (size() <= c14257b1.m74986g()) {
                    return false;
                }
                c14257b1.m74987h().add(new Pair((String) entry.getKey(), ((C14314z0) entry.getValue()).f78960b));
                return size() > c14257b1.m74986g();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
