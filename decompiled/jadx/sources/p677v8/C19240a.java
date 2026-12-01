package p677v8;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.IOException;
import p365h9.C14196k;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: v8.a */
/* JADX INFO: loaded from: classes3.dex */
public class C19240a<DataType> implements InterfaceC15929k<DataType, BitmapDrawable> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15929k<DataType, Bitmap> f97215a;

    /* JADX INFO: renamed from: b */
    public final Resources f97216b;

    public C19240a(Resources resources, InterfaceC15929k<DataType, Bitmap> interfaceC15929k) {
        this.f97216b = (Resources) C14196k.m74656d(resources);
        this.f97215a = (InterfaceC15929k) C14196k.m74656d(interfaceC15929k);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: a */
    public InterfaceC16723v<BitmapDrawable> mo81379a(DataType datatype, int i10, int i11, C15927i c15927i) throws IOException {
        return C19267w.m93013e(this.f97216b, this.f97215a.mo81379a(datatype, i10, i11, c15927i));
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: b */
    public boolean mo81380b(DataType datatype, C15927i c15927i) throws IOException {
        return this.f97215a.mo81380b(datatype, c15927i);
    }
}
