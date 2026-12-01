package p671v2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import p416jg.C14898u;
import p416jg.InterfaceC14897t;
import p518og.C16853q;
import p518og.InterfaceExecutorServiceC16852p;
import p518og.InterfaceFutureC16850n;
import p631t2.C18643w0;
import p631t2.InterfaceC18610g;

/* JADX INFO: renamed from: v2.i */
/* JADX INFO: loaded from: classes.dex */
public final class C19185i implements InterfaceC18610g {

    /* JADX INFO: renamed from: e */
    public static final InterfaceC14897t<InterfaceExecutorServiceC16852p> f97010e = C14898u.m77322a(new InterfaceC14897t() { // from class: v2.g
        @Override // p416jg.InterfaceC14897t
        public final Object get() {
            return C16853q.m84206b(Executors.newSingleThreadExecutor());
        }
    });

    /* JADX INFO: renamed from: a */
    public final InterfaceExecutorServiceC16852p f97011a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC19182f.a f97012b;

    /* JADX INFO: renamed from: c */
    public final BitmapFactory.Options f97013c;

    /* JADX INFO: renamed from: d */
    public final int f97014d;

    public C19185i(InterfaceExecutorServiceC16852p interfaceExecutorServiceC16852p, InterfaceC19182f.a aVar, BitmapFactory.Options options, int i10) {
        this.f97011a = interfaceExecutorServiceC16852p;
        this.f97012b = aVar;
        this.f97013c = options;
        this.f97014d = i10;
    }

    /* JADX INFO: renamed from: e */
    public static Bitmap m92682e(InterfaceC19182f interfaceC19182f, Uri uri, BitmapFactory.Options options, int i10) throws IOException {
        try {
            interfaceC19182f.mo72531l(new C19189m(uri));
            byte[] bArrM92686b = C19188l.m92686b(interfaceC19182f);
            return C19179c.m92678a(bArrM92686b, bArrM92686b.length, options, i10);
        } finally {
            interfaceC19182f.close();
        }
    }

    @Override // p631t2.InterfaceC18610g
    /* JADX INFO: renamed from: a */
    public boolean mo90054a(String str) {
        return C18643w0.m90453v0(str);
    }

    @Override // p631t2.InterfaceC18610g
    /* JADX INFO: renamed from: b */
    public InterfaceFutureC16850n<Bitmap> mo90055b(final Uri uri) {
        return this.f97011a.submit(new Callable() { // from class: v2.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C19185i c19185i = this.f97008a;
                return C19185i.m92682e(c19185i.f97012b.mo92679a(), uri, c19185i.f97013c, c19185i.f97014d);
            }
        });
    }
}
