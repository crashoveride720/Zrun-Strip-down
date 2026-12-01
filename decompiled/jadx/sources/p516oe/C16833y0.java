package p516oe;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.C8625c;
import java.util.Map;
import java.util.Set;
import p306ef.C13351j;
import p743y0.C20363a;

/* JADX INFO: renamed from: oe.y0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16833y0 {

    /* JADX INFO: renamed from: a */
    public final C20363a<C16777b<?>, ConnectionResult> f87203a;

    /* JADX INFO: renamed from: b */
    public final C20363a<C16777b<?>, String> f87204b;

    /* JADX INFO: renamed from: c */
    public final C13351j<Map<C16777b<?>, String>> f87205c;

    /* JADX INFO: renamed from: d */
    public int f87206d;

    /* JADX INFO: renamed from: e */
    public boolean f87207e;

    /* JADX INFO: renamed from: a */
    public final Set<C16777b<?>> m84134a() {
        return this.f87203a.keySet();
    }

    /* JADX INFO: renamed from: b */
    public final void m84135b(C16777b<?> c16777b, ConnectionResult connectionResult, String str) {
        this.f87203a.put(c16777b, connectionResult);
        this.f87204b.put(c16777b, str);
        this.f87206d--;
        if (!connectionResult.isSuccess()) {
            this.f87207e = true;
        }
        if (this.f87206d == 0) {
            if (!this.f87207e) {
                this.f87205c.m71778c(this.f87204b);
            } else {
                this.f87205c.m71777b(new C8625c(this.f87203a));
            }
        }
    }
}
