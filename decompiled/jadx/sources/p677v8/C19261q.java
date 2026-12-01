package p677v8;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import java.security.MessageDigest;
import org.bouncycastle.math.C17283a;
import p477m8.InterfaceC15931m;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.q */
/* JADX INFO: loaded from: classes3.dex */
public class C19261q implements InterfaceC15931m<Drawable> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15931m<Bitmap> f97285b;

    /* JADX INFO: renamed from: c */
    public final boolean f97286c;

    public C19261q(InterfaceC15931m<Bitmap> interfaceC15931m, boolean z10) {
        this.f97285b = interfaceC15931m;
        this.f97286c = z10;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC15931m<BitmapDrawable> m92996a() {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC16723v<Drawable> m92997b(Context context, InterfaceC16723v<Bitmap> interfaceC16723v) {
        return C19267w.m93013e(context.getResources(), interfaceC16723v);
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C19261q) {
            return this.f97285b.equals(((C19261q) obj).f97285b);
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return this.f97285b.hashCode();
    }

    @Override // p477m8.InterfaceC15931m
    public InterfaceC16723v<Drawable> transform(Context context, InterfaceC16723v<Drawable> interfaceC16723v, int i10, int i11) {
        InterfaceC17419d interfaceC17419dM43554g = ComponentCallbacks2C8200b.m43543d(context).m43554g();
        Drawable drawable = interfaceC16723v.get();
        InterfaceC16723v<Bitmap> interfaceC16723vM92994a = C19260p.m92994a(interfaceC17419dM43554g, drawable, i10, i11);
        if (interfaceC16723vM92994a == null) {
            if (!this.f97286c) {
                return interfaceC16723v;
            }
            C17283a.m84787a("Unable to convert ", drawable, " to a Bitmap");
            return null;
        }
        InterfaceC16723v<Bitmap> interfaceC16723vTransform = this.f97285b.transform(context, interfaceC16723vM92994a, i10, i11);
        if (!interfaceC16723vTransform.equals(interfaceC16723vM92994a)) {
            return m92997b(context, interfaceC16723vTransform);
        }
        interfaceC16723vTransform.mo83702a();
        return interfaceC16723v;
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f97285b.updateDiskCacheKey(messageDigest);
    }
}
