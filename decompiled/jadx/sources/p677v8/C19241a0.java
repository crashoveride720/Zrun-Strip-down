package p677v8;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p365h9.C14196k;
import p365h9.C14197l;
import p477m8.InterfaceC15924f;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C19241a0 extends AbstractC19251g {

    /* JADX INFO: renamed from: c */
    public static final byte[] f97217c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(InterfaceC15924f.f84420a);

    /* JADX INFO: renamed from: b */
    public final int f97218b;

    public C19241a0(int i10) {
        C14196k.m74653a(i10 > 0, "roundingRadius must be greater than 0.");
        this.f97218b = i10;
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        return (obj instanceof C19241a0) && this.f97218b == ((C19241a0) obj).f97218b;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return C14197l.m74673p(-569625254, C14197l.m74672o(this.f97218b));
    }

    @Override // p677v8.AbstractC19251g
    public Bitmap transform(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11) {
        return C19245c0.m92906n(interfaceC17419d, bitmap, this.f97218b);
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f97217c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f97218b).array());
    }
}
