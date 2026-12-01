package p516oe;

import com.google.android.gms.common.api.C8624b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import p306ef.C13351j;

/* JADX INFO: renamed from: oe.q */
/* JADX INFO: loaded from: classes3.dex */
public final class C16816q {

    /* JADX INFO: renamed from: a */
    public final Map<BasePendingResult<?>, Boolean> f87175a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public final Map<C13351j<?>, Boolean> f87176b = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b */
    public final <TResult> void m84114b(C13351j<TResult> c13351j, boolean z10) {
        this.f87176b.put(c13351j, Boolean.valueOf(z10));
        c13351j.m71776a().mo71754b(new C16814p(this, c13351j));
    }

    /* JADX INFO: renamed from: c */
    public final void m84115c(int i10, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        m84118f(true, new Status(20, sb2.toString()));
    }

    /* JADX INFO: renamed from: d */
    public final void m84116d() {
        m84118f(false, C16786e.f87105r);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m84117e() {
        return (this.f87175a.isEmpty() && this.f87176b.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: f */
    public final void m84118f(boolean z10, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f87175a) {
            map = new HashMap(this.f87175a);
        }
        synchronized (this.f87176b) {
            map2 = new HashMap(this.f87176b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z10 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m45633b(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z10 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C13351j) entry2.getKey()).m71779d(new C8624b(status));
            }
        }
    }
}
