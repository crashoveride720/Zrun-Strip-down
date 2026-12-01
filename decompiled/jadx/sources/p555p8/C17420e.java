package p555p8;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: p8.e */
/* JADX INFO: loaded from: classes3.dex */
public class C17420e implements InterfaceC17419d {
    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: a */
    public void mo85180a(int i10) {
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: b */
    public void mo85181b() {
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: c */
    public void mo85182c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: d */
    public Bitmap mo85183d(int i10, int i11, Bitmap.Config config) {
        return Bitmap.createBitmap(i10, i11, config);
    }

    @Override // p555p8.InterfaceC17419d
    /* JADX INFO: renamed from: e */
    public Bitmap mo85184e(int i10, int i11, Bitmap.Config config) {
        return mo85183d(i10, i11, config);
    }
}
