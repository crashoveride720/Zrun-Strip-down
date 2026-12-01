package p677v8;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import org.bouncycastle.crypto.generators.C17173b;
import p365h9.C14197l;
import p477m8.InterfaceC15931m;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.g */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC19251g implements InterfaceC15931m<Bitmap> {
    public abstract Bitmap transform(InterfaceC17419d interfaceC17419d, Bitmap bitmap, int i10, int i11);

    @Override // p477m8.InterfaceC15931m
    public final InterfaceC16723v<Bitmap> transform(Context context, InterfaceC16723v<Bitmap> interfaceC16723v, int i10, int i11) {
        if (!C14197l.m74679v(i10, i11)) {
            C17173b.m84765a("Cannot apply transformation on width: ", i10, " or height: ", i11, " less than or equal to zero and not Target.SIZE_ORIGINAL");
            return null;
        }
        InterfaceC17419d interfaceC17419dM43554g = ComponentCallbacks2C8200b.m43543d(context).m43554g();
        Bitmap bitmap = interfaceC16723v.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapTransform = transform(interfaceC17419dM43554g, bitmap, i10, i11);
        return bitmap.equals(bitmapTransform) ? interfaceC16723v : C19250f.m92939e(bitmapTransform, interfaceC17419dM43554g);
    }
}
