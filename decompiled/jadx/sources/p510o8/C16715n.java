package p510o8;

import java.security.MessageDigest;
import java.util.Map;
import p365h9.C14196k;
import p477m8.C15927i;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15931m;

/* JADX INFO: renamed from: o8.n */
/* JADX INFO: loaded from: classes3.dex */
public class C16715n implements InterfaceC15924f {

    /* JADX INFO: renamed from: b */
    public final Object f86847b;

    /* JADX INFO: renamed from: c */
    public final int f86848c;

    /* JADX INFO: renamed from: d */
    public final int f86849d;

    /* JADX INFO: renamed from: e */
    public final Class<?> f86850e;

    /* JADX INFO: renamed from: f */
    public final Class<?> f86851f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC15924f f86852g;

    /* JADX INFO: renamed from: h */
    public final Map<Class<?>, InterfaceC15931m<?>> f86853h;

    /* JADX INFO: renamed from: i */
    public final C15927i f86854i;

    /* JADX INFO: renamed from: j */
    public int f86855j;

    public C16715n(Object obj, InterfaceC15924f interfaceC15924f, int i10, int i11, Map<Class<?>, InterfaceC15931m<?>> map, Class<?> cls, Class<?> cls2, C15927i c15927i) {
        this.f86847b = C14196k.m74656d(obj);
        this.f86852g = (InterfaceC15924f) C14196k.m74657e(interfaceC15924f, "Signature must not be null");
        this.f86848c = i10;
        this.f86849d = i11;
        this.f86853h = (Map) C14196k.m74656d(map);
        this.f86850e = (Class) C14196k.m74657e(cls, "Resource class must not be null");
        this.f86851f = (Class) C14196k.m74657e(cls2, "Transcode class must not be null");
        this.f86854i = (C15927i) C14196k.m74656d(c15927i);
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C16715n) {
            C16715n c16715n = (C16715n) obj;
            if (this.f86847b.equals(c16715n.f86847b) && this.f86852g.equals(c16715n.f86852g) && this.f86849d == c16715n.f86849d && this.f86848c == c16715n.f86848c && this.f86853h.equals(c16715n.f86853h) && this.f86850e.equals(c16715n.f86850e) && this.f86851f.equals(c16715n.f86851f) && this.f86854i.equals(c16715n.f86854i)) {
                return true;
            }
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        if (this.f86855j == 0) {
            int iHashCode = this.f86847b.hashCode();
            this.f86855j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f86852g.hashCode()) * 31) + this.f86848c) * 31) + this.f86849d;
            this.f86855j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f86853h.hashCode();
            this.f86855j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f86850e.hashCode();
            this.f86855j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f86851f.hashCode();
            this.f86855j = iHashCode5;
            this.f86855j = (iHashCode5 * 31) + this.f86854i.hashCode();
        }
        return this.f86855j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f86847b + ", width=" + this.f86848c + ", height=" + this.f86849d + ", resourceClass=" + this.f86850e + ", transcodeClass=" + this.f86851f + ", signature=" + this.f86852g + ", hashCode=" + this.f86855j + ", transformations=" + this.f86853h + ", options=" + this.f86854i + '}';
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }
}
