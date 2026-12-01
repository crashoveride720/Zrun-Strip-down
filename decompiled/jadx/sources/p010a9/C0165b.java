package p010a9;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p365h9.C14196k;
import p477m8.C15927i;
import p510o8.InterfaceC16723v;
import p677v8.C19267w;

/* JADX INFO: renamed from: a9.b */
/* JADX INFO: loaded from: classes3.dex */
public class C0165b implements InterfaceC0168e<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a */
    public final Resources f667a;

    public C0165b(Resources resources) {
        this.f667a = (Resources) C14196k.m74656d(resources);
    }

    @Override // p010a9.InterfaceC0168e
    /* JADX INFO: renamed from: a */
    public InterfaceC16723v<BitmapDrawable> mo787a(InterfaceC16723v<Bitmap> interfaceC16723v, C15927i c15927i) {
        return C19267w.m93013e(this.f667a, interfaceC16723v);
    }
}
