package p777z8;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import java.security.MessageDigest;
import p365h9.C14196k;
import p477m8.InterfaceC15931m;
import p510o8.InterfaceC16723v;
import p677v8.C19250f;

/* JADX INFO: renamed from: z8.f */
/* JADX INFO: loaded from: classes3.dex */
public class C21108f implements InterfaceC15931m<C21105c> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15931m<Bitmap> f102586b;

    public C21108f(InterfaceC15931m<Bitmap> interfaceC15931m) {
        this.f102586b = (InterfaceC15931m) C14196k.m74656d(interfaceC15931m);
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C21108f) {
            return this.f102586b.equals(((C21108f) obj).f102586b);
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return this.f102586b.hashCode();
    }

    @Override // p477m8.InterfaceC15931m
    public InterfaceC16723v<C21105c> transform(Context context, InterfaceC16723v<C21105c> interfaceC16723v, int i10, int i11) {
        C21105c c21105c = interfaceC16723v.get();
        InterfaceC16723v<Bitmap> c19250f = new C19250f(c21105c.m98588e(), ComponentCallbacks2C8200b.m43543d(context).m43554g());
        InterfaceC16723v<Bitmap> interfaceC16723vTransform = this.f102586b.transform(context, c19250f, i10, i11);
        if (!c19250f.equals(interfaceC16723vTransform)) {
            c19250f.mo83702a();
        }
        c21105c.m98597n(this.f102586b, interfaceC16723vTransform.get());
        return interfaceC16723v;
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f102586b.updateDiskCacheKey(messageDigest);
    }
}
