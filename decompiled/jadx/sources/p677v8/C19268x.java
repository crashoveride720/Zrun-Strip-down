package p677v8;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: v8.x */
/* JADX INFO: loaded from: classes3.dex */
public final class C19268x implements InterfaceC15929k<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C19259o f97308a;

    public C19268x(C19259o c19259o) {
        this.f97308a = c19259o;
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<Bitmap> mo81379a(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, C15927i c15927i) throws IOException {
        return this.f97308a.m92985d(parcelFileDescriptor, i10, i11, c15927i);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(ParcelFileDescriptor parcelFileDescriptor, C15927i c15927i) {
        return m93017e(parcelFileDescriptor) && this.f97308a.m92990o(parcelFileDescriptor);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m93017e(ParcelFileDescriptor parcelFileDescriptor) {
        String str = Build.MANUFACTURER;
        return !("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912;
    }
}
