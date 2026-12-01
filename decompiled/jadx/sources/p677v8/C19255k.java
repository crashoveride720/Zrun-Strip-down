package p677v8;

import android.graphics.Bitmap;
import java.security.MessageDigest;
import p477m8.InterfaceC15924f;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.k */
/* JADX INFO: loaded from: classes3.dex */
public class C19255k extends AbstractC19251g {

    /* JADX INFO: renamed from: b */
    public static final byte[] f97251b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(InterfaceC15924f.f84420a);

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        return obj instanceof C19255k;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return -599754482;
    }

    @Override // p677v8.AbstractC19251g
    public Bitmap transform(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        return C19245c0.m92894b(interfaceC17419d, bitmap, i10, i11);
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f97251b);
    }
}
