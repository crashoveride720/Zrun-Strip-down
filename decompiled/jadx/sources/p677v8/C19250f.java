package p677v8;

import android.graphics.Bitmap;
import p365h9.C14196k;
import p365h9.C14197l;
import p510o8.InterfaceC16719r;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.f */
/* JADX INFO: loaded from: classes3.dex */
public class C19250f implements InterfaceC16723v<Bitmap>, InterfaceC16719r {

    /* JADX INFO: renamed from: a */
    public final Bitmap f97247a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17419d f97248b;

    public C19250f(Bitmap bitmap, InterfaceC17419d interfaceC17419d) {
        this.f97247a = (Bitmap) C14196k.m74657e(bitmap, "Bitmap must not be null");
        this.f97248b = (InterfaceC17419d) C14196k.m74657e(interfaceC17419d, "BitmapPool must not be null");
    }

    /* JADX INFO: renamed from: e */
    public static C19250f m92939e(Bitmap bitmap, InterfaceC17419d interfaceC17419d) {
        if (bitmap == null) {
            return null;
        }
        return new C19250f(bitmap, interfaceC17419d);
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public void mo83702a() {
        this.f97248b.mo85182c(this.f97247a);
    }

    @Override // p510o8.InterfaceC16719r
    /* JADX INFO: renamed from: b */
    public void mo83720b() {
        this.f97247a.prepareToDraw();
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<Bitmap> mo83704c() {
        return Bitmap.class;
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f97247a;
    }

    @Override // p510o8.InterfaceC16723v
    public int getSize() {
        return C14197l.m74666i(this.f97247a);
    }
}
