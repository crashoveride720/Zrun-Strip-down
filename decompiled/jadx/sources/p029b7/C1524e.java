package p029b7;

import kotlin.jvm.internal.C15526s;
import p490n6.InterfaceC16420n;

/* JADX INFO: renamed from: b7.e */
/* JADX INFO: loaded from: classes.dex */
public final class C1524e implements InterfaceC1531l {

    /* JADX INFO: renamed from: a */
    public final InterfaceC16420n f7015a;

    /* JADX INFO: renamed from: b */
    public final C1525f f7016b;

    /* JADX INFO: renamed from: c */
    public final Throwable f7017c;

    public C1524e(InterfaceC16420n interfaceC16420n, C1525f c1525f, Throwable th2) {
        this.f7015a = interfaceC16420n;
        this.f7016b = c1525f;
        this.f7017c = th2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524e)) {
            return false;
        }
        C1524e c1524e = (C1524e) obj;
        return C15526s.m79938b(this.f7015a, c1524e.f7015a) && C15526s.m79938b(this.f7016b, c1524e.f7016b) && C15526s.m79938b(this.f7017c, c1524e.f7017c);
    }

    @Override // p029b7.InterfaceC1531l
    public InterfaceC16420n getImage() {
        return this.f7015a;
    }

    @Override // p029b7.InterfaceC1531l
    public C1525f getRequest() {
        return this.f7016b;
    }

    public int hashCode() {
        InterfaceC16420n interfaceC16420n = this.f7015a;
        return ((((interfaceC16420n == null ? 0 : interfaceC16420n.hashCode()) * 31) + this.f7016b.hashCode()) * 31) + this.f7017c.hashCode();
    }

    public String toString() {
        return "ErrorResult(image=" + this.f7015a + ", request=" + this.f7016b + ", throwable=" + this.f7017c + ')';
    }
}
