package p777z8;

import android.graphics.Bitmap;
import p454l8.InterfaceC15654a;
import p555p8.InterfaceC17417b;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: z8.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C21104b implements InterfaceC15654a.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17419d f102572a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17417b f102573b;

    public C21104b(InterfaceC17419d interfaceC17419d, InterfaceC17417b interfaceC17417b) {
        this.f102572a = interfaceC17419d;
        this.f102573b = interfaceC17417b;
    }

    @Override // p454l8.InterfaceC15654a.a
    /* JADX INFO: renamed from: a */
    public void mo80326a(Bitmap bitmap) {
        this.f102572a.mo85182c(bitmap);
    }

    @Override // p454l8.InterfaceC15654a.a
    /* JADX INFO: renamed from: b */
    public byte[] mo80327b(int i10) {
        InterfaceC17417b interfaceC17417b = this.f102573b;
        return interfaceC17417b == null ? new byte[i10] : (byte[]) interfaceC17417b.mo85175c(i10, byte[].class);
    }

    @Override // p454l8.InterfaceC15654a.a
    /* JADX INFO: renamed from: c */
    public Bitmap mo80328c(int i10, int i11, Bitmap.Config config) {
        return this.f102572a.mo85184e(i10, i11, config);
    }

    @Override // p454l8.InterfaceC15654a.a
    /* JADX INFO: renamed from: d */
    public int[] mo80329d(int i10) {
        InterfaceC17417b interfaceC17417b = this.f102573b;
        return interfaceC17417b == null ? new int[i10] : (int[]) interfaceC17417b.mo85175c(i10, int[].class);
    }

    @Override // p454l8.InterfaceC15654a.a
    /* JADX INFO: renamed from: e */
    public void mo80330e(byte[] bArr) {
        InterfaceC17417b interfaceC17417b = this.f102573b;
        if (interfaceC17417b == null) {
            return;
        }
        interfaceC17417b.put(bArr);
    }

    @Override // p454l8.InterfaceC15654a.a
    /* JADX INFO: renamed from: f */
    public void mo80331f(int[] iArr) {
        InterfaceC17417b interfaceC17417b = this.f102573b;
        if (interfaceC17417b == null) {
            return;
        }
        interfaceC17417b.put(iArr);
    }
}
