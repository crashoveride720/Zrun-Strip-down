package p516oe;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.C8688j;

/* JADX INFO: renamed from: oe.c0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16781c0 {

    /* JADX INFO: renamed from: a */
    public final C16777b<?> f87097a;

    /* JADX INFO: renamed from: b */
    public final Feature f87098b;

    public /* synthetic */ C16781c0(C16777b c16777b, Feature feature, C16778b0 c16778b0) {
        this.f87097a = c16777b;
        this.f87098b = feature;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C16781c0)) {
            C16781c0 c16781c0 = (C16781c0) obj;
            if (C8688j.m45785a(this.f87097a, c16781c0.f87097a) && C8688j.m45785a(this.f87098b, c16781c0.f87098b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return C8688j.m45786b(this.f87097a, this.f87098b);
    }

    public final String toString() {
        return C8688j.m45787c(this).m45788a("key", this.f87097a).m45788a("feature", this.f87098b).toString();
    }
}
