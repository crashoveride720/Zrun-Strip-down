package p653u8;

import android.content.Context;
import java.security.MessageDigest;
import p477m8.InterfaceC15931m;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: u8.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C18978d<T> implements InterfaceC15931m<T> {

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15931m<?> f96450b = new C18978d();

    /* JADX INFO: renamed from: a */
    public static <T> C18978d<T> m92210a() {
        return (C18978d) f96450b;
    }

    @Override // p477m8.InterfaceC15931m
    public InterfaceC16723v<T> transform(Context context, InterfaceC16723v<T> interfaceC16723v, int i10, int i11) {
        return interfaceC16723v;
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
    }
}
