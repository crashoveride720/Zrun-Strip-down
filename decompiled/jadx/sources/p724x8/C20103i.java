package p724x8;

import android.graphics.drawable.Drawable;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: x8.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C20103i extends AbstractC20101g<Drawable> {
    public C20103i(Drawable drawable) {
        super(drawable);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC16723v<Drawable> m95314e(Drawable drawable) {
        if (drawable != null) {
            return new C20103i(drawable);
        }
        return null;
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public void mo83702a() {
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<Drawable> mo83704c() {
        return this.f99712a.getClass();
    }

    @Override // p510o8.InterfaceC16723v
    public int getSize() {
        return Math.max(1, this.f99712a.getIntrinsicWidth() * this.f99712a.getIntrinsicHeight() * 4);
    }
}
