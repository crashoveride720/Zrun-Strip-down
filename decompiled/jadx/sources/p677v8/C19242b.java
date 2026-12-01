package p677v8;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import java.io.File;
import p477m8.C15927i;
import p477m8.EnumC15921c;
import p477m8.InterfaceC15930l;
import p510o8.InterfaceC16723v;
import p555p8.InterfaceC17419d;

/* JADX INFO: renamed from: v8.b */
/* JADX INFO: loaded from: classes3.dex */
public class C19242b implements InterfaceC15930l<BitmapDrawable> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC17419d f97219a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC15930l<Bitmap> f97220b;

    public C19242b(InterfaceC17419d interfaceC17419d, InterfaceC15930l<Bitmap> interfaceC15930l) {
        this.f97219a = interfaceC17419d;
        this.f97220b = interfaceC15930l;
    }

    @Override // p477m8.InterfaceC15930l
    /* JADX INFO: renamed from: b */
    public EnumC15921c mo81381b(C15927i c15927i) {
        return this.f97220b.mo81381b(c15927i);
    }

    @Override // p477m8.InterfaceC15922d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo81364a(InterfaceC16723v<BitmapDrawable> interfaceC16723v, File file, C15927i c15927i) {
        return this.f97220b.mo81364a((Bitmap) new C19250f(interfaceC16723v.get().getBitmap(), this.f97219a), file, c15927i);
    }
}
