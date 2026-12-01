package p571q6;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import bo.InterfaceC2014e;
import p029b7.C1536q;
import p490n6.C16427u;
import p490n6.InterfaceC16424r;
import p508o6.EnumC16662f;

/* JADX INFO: renamed from: q6.b */
/* JADX INFO: loaded from: classes.dex */
public final class C17600b implements InterfaceC17610l {

    /* JADX INFO: renamed from: a */
    public final Bitmap f89993a;

    /* JADX INFO: renamed from: b */
    public final C1536q f89994b;

    /* JADX INFO: renamed from: q6.b$a */
    public static final class a implements InterfaceC17610l.a<Bitmap> {
        @Override // p571q6.InterfaceC17610l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC17610l mo74609a(Bitmap bitmap, C1536q c1536q, InterfaceC16424r interfaceC16424r) {
            return new C17600b(bitmap, c1536q);
        }
    }

    public C17600b(Bitmap bitmap, C1536q c1536q) {
        this.f89993a = bitmap;
        this.f89994b = c1536q;
    }

    @Override // p571q6.InterfaceC17610l
    /* JADX INFO: renamed from: a */
    public Object mo74608a(InterfaceC2014e<? super InterfaceC17609k> interfaceC2014e) {
        return new C17612n(C16427u.m82656c(new BitmapDrawable(this.f89994b.m8121c().getResources(), this.f89993a)), false, EnumC16662f.MEMORY);
    }
}
