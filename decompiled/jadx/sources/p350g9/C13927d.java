package p350g9;

import java.security.MessageDigest;
import p365h9.C14196k;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: g9.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C13927d implements InterfaceC15924f {

    /* JADX INFO: renamed from: b */
    public final Object f77237b;

    public C13927d(Object obj) {
        this.f77237b = C14196k.m74656d(obj);
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C13927d) {
            return this.f77237b.equals(((C13927d) obj).f77237b);
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return this.f77237b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f77237b + '}';
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f77237b.toString().getBytes(InterfaceC15924f.f84420a));
    }
}
