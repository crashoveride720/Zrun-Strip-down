package p010a9;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p477m8.C15927i;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;
import p677v8.C19250f;
import p777z8.C21105c;

/* JADX INFO: renamed from: a9.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C0166c implements InterfaceC0168e<Drawable, byte[]> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17419d f668a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC0168e<Bitmap, byte[]> f669b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0168e<C21105c, byte[]> f670c;

    public C0166c(InterfaceC17419d interfaceC17419d, InterfaceC0168e<Bitmap, byte[]> interfaceC0168e, InterfaceC0168e<C21105c, byte[]> interfaceC0168e2) {
        this.f668a = interfaceC17419d;
        this.f669b = interfaceC0168e;
        this.f670c = interfaceC0168e2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static InterfaceC16723v<C21105c> m788b(InterfaceC16723v<Drawable> interfaceC16723v) {
        return interfaceC16723v;
    }

    @Override // p010a9.InterfaceC0168e
    /* JADX INFO: renamed from: a */
    public InterfaceC16723v<byte[]> mo787a(InterfaceC16723v<Drawable> interfaceC16723v, C15927i c15927i) {
        Drawable drawable = interfaceC16723v.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f669b.mo787a(C19250f.m92939e(((BitmapDrawable) drawable).getBitmap(), this.f668a), c15927i);
        }
        if (drawable instanceof C21105c) {
            return this.f670c.mo787a(m788b(interfaceC16723v), c15927i);
        }
        return null;
    }
}
