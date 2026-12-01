package p677v8;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;
import p724x8.C20104j;

/* JADX INFO: renamed from: v8.z */
/* JADX INFO: loaded from: classes3.dex */
public class C19270z implements InterfaceC15929k<Uri, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C20104j f97315a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC17419d f97316b;

    public C19270z(C20104j c20104j, InterfaceC17419d interfaceC17419d) {
        this.f97315a = c20104j;
        this.f97316b = interfaceC17419d;
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<Bitmap> mo81379a(Uri uri, int i10, int i11, C15927i c15927i) {
        InterfaceC16723v<Drawable> interfaceC16723vMo81379a = this.f97315a.mo81379a(uri, i10, i11, c15927i);
        if (interfaceC16723vMo81379a == null) {
            return null;
        }
        return C19260p.m92994a(this.f97316b, interfaceC16723vMo81379a.get(), i10, i11);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(Uri uri, C15927i c15927i) {
        return "android.resource".equals(uri.getScheme());
    }
}
