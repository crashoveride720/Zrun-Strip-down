package p510o8;

import java.security.MessageDigest;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: o8.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C16705d implements InterfaceC15924f {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15924f f86701b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15924f f86702c;

    public C16705d(InterfaceC15924f interfaceC15924f, InterfaceC15924f interfaceC15924f2) {
        this.f86701b = interfaceC15924f;
        this.f86702c = interfaceC15924f2;
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C16705d) {
            C16705d c16705d = (C16705d) obj;
            if (this.f86701b.equals(c16705d.f86701b) && this.f86702c.equals(c16705d.f86702c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return (this.f86701b.hashCode() * 31) + this.f86702c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f86701b + ", signature=" + this.f86702c + '}';
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f86701b.updateDiskCacheKey(messageDigest);
        this.f86702c.updateDiskCacheKey(messageDigest);
    }
}
