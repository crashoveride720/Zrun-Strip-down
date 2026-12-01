package p781zd;

import android.graphics.Bitmap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: zd.s0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C21201s0 {

    /* JADX INFO: renamed from: a */
    public final Map f102901a = new ConcurrentHashMap();

    public C21201s0() {
        new AtomicInteger(0);
    }

    /* JADX INFO: renamed from: a */
    public final Bitmap m98972a(Integer num) {
        return (Bitmap) this.f102901a.get(num);
    }
}
