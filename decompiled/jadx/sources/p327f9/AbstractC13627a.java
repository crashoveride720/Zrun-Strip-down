package p327f9;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: f9.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC13627a<R> implements InterfaceC13633g<R> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC13633g<Drawable> f76177a;

    /* JADX INFO: renamed from: f9.a$a */
    public final class a implements InterfaceC13632f<R> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC13632f<Drawable> f76178a;

        public a(InterfaceC13632f<Drawable> interfaceC13632f) {
            this.f76178a = interfaceC13632f;
        }

        @Override // p327f9.InterfaceC13632f
        /* JADX INFO: renamed from: a */
        public boolean mo72700a(R r10, InterfaceC13632f.a aVar) {
            return this.f76178a.mo72700a(new BitmapDrawable(aVar.getView().getResources(), AbstractC13627a.this.mo72699b(r10)), aVar);
        }
    }

    public AbstractC13627a(InterfaceC13633g<Drawable> interfaceC13633g) {
        this.f76177a = interfaceC13633g;
    }

    @Override // p327f9.InterfaceC13633g
    /* JADX INFO: renamed from: a */
    public InterfaceC13632f<R> mo72698a(EnumC15919a enumC15919a, boolean z10) {
        return new a(this.f76177a.mo72698a(enumC15919a, z10));
    }

    /* JADX INFO: renamed from: b */
    public abstract Bitmap mo72699b(R r10);
}
