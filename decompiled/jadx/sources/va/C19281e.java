package va;

import android.view.View;
import kotlin.jvm.internal.C15526s;

/* JADX INFO: renamed from: va.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C19281e {

    /* JADX INFO: renamed from: a */
    public View f97406a;

    /* JADX INFO: renamed from: b */
    public Object f97407b;

    public C19281e(View view, Object obj) {
        view.getClass();
        this.f97406a = view;
        this.f97407b = obj;
    }

    /* JADX INFO: renamed from: a */
    public final Object m93133a() {
        return this.f97407b;
    }

    /* JADX INFO: renamed from: b */
    public final View m93134b() {
        return this.f97406a;
    }

    /* JADX INFO: renamed from: c */
    public final void m93135c(Object obj) {
        this.f97407b = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19281e)) {
            return false;
        }
        C19281e c19281e = (C19281e) obj;
        return C15526s.m79938b(this.f97406a, c19281e.f97406a) && C15526s.m79938b(this.f97407b, c19281e.f97407b);
    }

    public int hashCode() {
        int iHashCode = this.f97406a.hashCode() * 31;
        Object obj = this.f97407b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public String toString() {
        return "StatusInfo(view=" + this.f97406a + ", tag=" + this.f97407b + ')';
    }
}
