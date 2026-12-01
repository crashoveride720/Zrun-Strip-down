package p510o8;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p365h9.C14193h;
import p365h9.C14197l;
import p477m8.C15927i;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15931m;
import p555p8.InterfaceC17417b;

/* JADX INFO: renamed from: o8.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C16725x implements InterfaceC15924f {

    /* JADX INFO: renamed from: j */
    public static final C14193h<Class<?>, byte[]> f86893j = new C14193h<>(50);

    /* JADX INFO: renamed from: b */
    public final InterfaceC17417b f86894b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15924f f86895c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC15924f f86896d;

    /* JADX INFO: renamed from: e */
    public final int f86897e;

    /* JADX INFO: renamed from: f */
    public final int f86898f;

    /* JADX INFO: renamed from: g */
    public final Class<?> f86899g;

    /* JADX INFO: renamed from: h */
    public final C15927i f86900h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC15931m<?> f86901i;

    public C16725x(InterfaceC17417b interfaceC17417b, InterfaceC15924f interfaceC15924f, InterfaceC15924f interfaceC15924f2, int i10, int i11, InterfaceC15931m<?> interfaceC15931m, Class<?> cls, C15927i c15927i) {
        this.f86894b = interfaceC17417b;
        this.f86895c = interfaceC15924f;
        this.f86896d = interfaceC15924f2;
        this.f86897e = i10;
        this.f86898f = i11;
        this.f86901i = interfaceC15931m;
        this.f86899g = cls;
        this.f86900h = c15927i;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m83733a() {
        C14193h<Class<?>, byte[]> c14193h = f86893j;
        byte[] bArrM74643g = c14193h.m74643g(this.f86899g);
        if (bArrM74643g != null) {
            return bArrM74643g;
        }
        byte[] bytes = this.f86899g.getName().getBytes(InterfaceC15924f.f84420a);
        c14193h.m74647k(this.f86899g, bytes);
        return bytes;
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C16725x) {
            C16725x c16725x = (C16725x) obj;
            if (this.f86898f == c16725x.f86898f && this.f86897e == c16725x.f86897e && C14197l.m74662e(this.f86901i, c16725x.f86901i) && this.f86899g.equals(c16725x.f86899g) && this.f86895c.equals(c16725x.f86895c) && this.f86896d.equals(c16725x.f86896d) && this.f86900h.equals(c16725x.f86900h)) {
                return true;
            }
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        int iHashCode = (((((this.f86895c.hashCode() * 31) + this.f86896d.hashCode()) * 31) + this.f86897e) * 31) + this.f86898f;
        InterfaceC15931m<?> interfaceC15931m = this.f86901i;
        if (interfaceC15931m != null) {
            iHashCode = (iHashCode * 31) + interfaceC15931m.hashCode();
        }
        return (((iHashCode * 31) + this.f86899g.hashCode()) * 31) + this.f86900h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f86895c + ", signature=" + this.f86896d + ", width=" + this.f86897e + ", height=" + this.f86898f + ", decodedResourceClass=" + this.f86899g + ", transformation='" + this.f86901i + "', options=" + this.f86900h + '}';
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f86894b.mo85176d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f86897e).putInt(this.f86898f).array();
        this.f86896d.updateDiskCacheKey(messageDigest);
        this.f86895c.updateDiskCacheKey(messageDigest);
        messageDigest.update(bArr);
        InterfaceC15931m<?> interfaceC15931m = this.f86901i;
        if (interfaceC15931m != null) {
            interfaceC15931m.updateDiskCacheKey(messageDigest);
        }
        this.f86900h.updateDiskCacheKey(messageDigest);
        messageDigest.update(m83733a());
        this.f86894b.put(bArr);
    }
}
