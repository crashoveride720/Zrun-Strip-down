package p677v8;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import p365h9.C14196k;
import p510o8.InterfaceC16719r;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: v8.w */
/* JADX INFO: loaded from: classes3.dex */
public final class C19267w implements InterfaceC16723v<BitmapDrawable>, InterfaceC16719r {

    /* JADX INFO: renamed from: a */
    public final Resources f97306a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16723v<Bitmap> f97307b;

    public C19267w(Resources resources, InterfaceC16723v<Bitmap> interfaceC16723v) {
        this.f97306a = (Resources) C14196k.m74656d(resources);
        this.f97307b = (InterfaceC16723v) C14196k.m74656d(interfaceC16723v);
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC16723v<BitmapDrawable> m93013e(Resources resources, InterfaceC16723v<Bitmap> interfaceC16723v) {
        if (interfaceC16723v == null) {
            return null;
        }
        return new C19267w(resources, interfaceC16723v);
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: a */
    public void mo83702a() {
        this.f97307b.mo83702a();
    }

    @Override // p510o8.InterfaceC16719r
    /* JADX INFO: renamed from: b */
    public void mo83720b() {
        InterfaceC16723v<Bitmap> interfaceC16723v = this.f97307b;
        if (interfaceC16723v instanceof InterfaceC16719r) {
            ((InterfaceC16719r) interfaceC16723v).mo83720b();
        }
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: c */
    public Class<BitmapDrawable> mo83704c() {
        return BitmapDrawable.class;
    }

    @Override // p510o8.InterfaceC16723v
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f97306a, this.f97307b.get());
    }

    @Override // p510o8.InterfaceC16723v
    public int getSize() {
        return this.f97307b.getSize();
    }
}
