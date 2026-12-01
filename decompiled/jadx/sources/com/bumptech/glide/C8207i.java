package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.baidu.p055ar.C3119f0;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C8224k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;
import p010a9.C0164a;
import p010a9.C0165b;
import p010a9.C0166c;
import p010a9.C0167d;
import p047c9.AbstractC2154a;
import p047c9.InterfaceC2155b;
import p365h9.C14191f;
import p454l8.InterfaceC15654a;
import p477m8.InterfaceC15929k;
import p555p8.InterfaceC17417b;
import p555p8.InterfaceC17419d;
import p596r5.C17995a;
import p614rp.C18248r0;
import p624s8.C18417a;
import p624s8.C18418b;
import p624s8.C18419c;
import p624s8.C18420d;
import p624s8.C18421e;
import p624s8.C18422f;
import p624s8.C18423g;
import p624s8.C18424h;
import p624s8.C18428l;
import p624s8.C18436t;
import p624s8.C18437u;
import p624s8.C18438v;
import p624s8.C18439w;
import p624s8.C18440x;
import p624s8.C18441y;
import p624s8.C18442z;
import p624s8.InterfaceC18432p;
import p637t8.C18739a;
import p637t8.C18740b;
import p637t8.C18741c;
import p637t8.C18742d;
import p637t8.C18745g;
import p677v8.C19240a;
import p677v8.C19242b;
import p677v8.C19243b0;
import p677v8.C19244c;
import p677v8.C19247d0;
import p677v8.C19249e0;
import p677v8.C19253i;
import p677v8.C19254j;
import p677v8.C19257m;
import p677v8.C19259o;
import p677v8.C19262r;
import p677v8.C19266v;
import p677v8.C19268x;
import p677v8.C19270z;
import p698w8.C19681a;
import p724x8.C20099e;
import p724x8.C20104j;
import p724x8.C20105k;
import p751y8.C20561a;
import p777z8.C21103a;
import p777z8.C21105c;
import p777z8.C21106d;
import p777z8.C21110h;
import p777z8.C21112j;

/* JADX INFO: renamed from: com.bumptech.glide.i */
/* JADX INFO: loaded from: classes3.dex */
public final class C8207i {

    /* JADX INFO: renamed from: com.bumptech.glide.i$a */
    public class a implements C14191f.b<C8206h> {

        /* JADX INFO: renamed from: a */
        public boolean f39802a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ComponentCallbacks2C8200b f39803b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ List f39804c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ AbstractC2154a f39805d;

        public a(ComponentCallbacks2C8200b componentCallbacks2C8200b, List list, AbstractC2154a abstractC2154a) {
            this.f39803b = componentCallbacks2C8200b;
            this.f39804c = list;
            this.f39805d = abstractC2154a;
        }

        @Override // p365h9.C14191f.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C8206h get() {
            if (this.f39802a) {
                C18248r0.m88772a("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
                return null;
            }
            C17995a.m87751a("Glide registry");
            this.f39802a = true;
            try {
                return C8207i.m43598a(this.f39803b, this.f39804c, this.f39805d);
            } finally {
                this.f39802a = false;
                C17995a.m87752b();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C8206h m43598a(ComponentCallbacks2C8200b componentCallbacks2C8200b, List<InterfaceC2155b> list, AbstractC2154a abstractC2154a) {
        InterfaceC17419d interfaceC17419dM43554g = componentCallbacks2C8200b.m43554g();
        InterfaceC17417b interfaceC17417bM43553f = componentCallbacks2C8200b.m43553f();
        Context applicationContext = componentCallbacks2C8200b.m43557j().getApplicationContext();
        C8203e c8203eM43572g = componentCallbacks2C8200b.m43557j().m43572g();
        C8206h c8206h = new C8206h();
        m43599b(applicationContext, c8206h, interfaceC17419dM43554g, interfaceC17417bM43553f, c8203eM43572g);
        m43600c(applicationContext, componentCallbacks2C8200b, c8206h, list, abstractC2154a);
        return c8206h;
    }

    /* JADX INFO: renamed from: b */
    public static void m43599b(Context context, C8206h c8206h, InterfaceC17419d interfaceC17419d, InterfaceC17417b interfaceC17417b, C8203e c8203e) {
        InterfaceC15929k c19253i;
        InterfaceC15929k c19243b0;
        C8206h c8206h2;
        c8206h.m43594o(new C19257m());
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 27) {
            c8206h.m43594o(new C19262r());
        }
        Resources resources = context.getResources();
        List<ImageHeaderParser> listM43586g = c8206h.m43586g();
        C21103a c21103a = new C21103a(context, listM43586g, interfaceC17419d, interfaceC17417b);
        InterfaceC15929k<ParcelFileDescriptor, Bitmap> interfaceC15929kM92924m = C19249e0.m92924m(interfaceC17419d);
        C19259o c19259o = new C19259o(c8206h.m43586g(), resources.getDisplayMetrics(), interfaceC17419d, interfaceC17417b);
        if (i10 < 28 || !c8203e.m43575a(C8201c.b.class)) {
            c19253i = new C19253i(c19259o);
            c19243b0 = new C19243b0(c19259o, interfaceC17417b);
        } else {
            c19243b0 = new C19266v();
            c19253i = new C19254j();
        }
        if (i10 >= 28) {
            c8206h.m43584e("Animation", InputStream.class, Drawable.class, C20099e.m95293f(listM43586g, interfaceC17417b));
            c8206h.m43584e("Animation", ByteBuffer.class, Drawable.class, C20099e.m95292a(listM43586g, interfaceC17417b));
        }
        C20104j c20104j = new C20104j(context);
        C19244c c19244c = new C19244c(interfaceC17417b);
        C0164a c0164a = new C0164a();
        C0167d c0167d = new C0167d();
        ContentResolver contentResolver = context.getContentResolver();
        c8206h.m43582c(ByteBuffer.class, new C18419c()).m43582c(InputStream.class, new C18438v(interfaceC17417b)).m43584e("Bitmap", ByteBuffer.class, Bitmap.class, c19253i).m43584e("Bitmap", InputStream.class, Bitmap.class, c19243b0);
        if (ParcelFileDescriptorRewinder.m43676c()) {
            c8206h.m43584e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new C19268x(c19259o));
        }
        c8206h.m43584e("Bitmap", AssetFileDescriptor.class, Bitmap.class, C19249e0.m92916c(interfaceC17419d));
        c8206h.m43584e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, interfaceC15929kM92924m).m43581b(Bitmap.class, Bitmap.class, C18440x.a.m89464a()).m43584e("Bitmap", Bitmap.class, Bitmap.class, new C19247d0()).m43583d(Bitmap.class, c19244c).m43584e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new C19240a(resources, c19253i)).m43584e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new C19240a(resources, c19243b0)).m43584e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new C19240a(resources, interfaceC15929kM92924m)).m43583d(BitmapDrawable.class, new C19242b(interfaceC17419d, c19244c)).m43584e("Animation", InputStream.class, C21105c.class, new C21112j(listM43586g, c21103a, interfaceC17417b)).m43584e("Animation", ByteBuffer.class, C21105c.class, c21103a).m43583d(C21105c.class, new C21106d()).m43581b(InterfaceC15654a.class, InterfaceC15654a.class, C18440x.a.m89464a()).m43584e("Bitmap", InterfaceC15654a.class, Bitmap.class, new C21110h(interfaceC17419d)).m43580a(Uri.class, Drawable.class, c20104j).m43580a(Uri.class, Bitmap.class, new C19270z(c20104j, interfaceC17419d)).m43595p(new C19681a.a()).m43581b(File.class, ByteBuffer.class, new C18420d.b()).m43581b(File.class, InputStream.class, new C18423g.e()).m43580a(File.class, File.class, new C20561a()).m43581b(File.class, ParcelFileDescriptor.class, new C18423g.b()).m43581b(File.class, File.class, C18440x.a.m89464a()).m43595p(new C8224k.a(interfaceC17417b));
        if (ParcelFileDescriptorRewinder.m43676c()) {
            c8206h2 = c8206h;
            c8206h2.m43595p(new ParcelFileDescriptorRewinder.C8213a());
        } else {
            c8206h2 = c8206h;
        }
        InterfaceC18432p<Integer, InputStream> interfaceC18432pM89388g = C18422f.m89388g(context);
        InterfaceC18432p<Integer, AssetFileDescriptor> interfaceC18432pM89386c = C18422f.m89386c(context);
        InterfaceC18432p<Integer, Drawable> interfaceC18432pM89387e = C18422f.m89387e(context);
        Class cls = Integer.TYPE;
        c8206h2.m43581b(cls, InputStream.class, interfaceC18432pM89388g).m43581b(Integer.class, InputStream.class, interfaceC18432pM89388g).m43581b(cls, AssetFileDescriptor.class, interfaceC18432pM89386c).m43581b(Integer.class, AssetFileDescriptor.class, interfaceC18432pM89386c).m43581b(cls, Drawable.class, interfaceC18432pM89387e).m43581b(Integer.class, Drawable.class, interfaceC18432pM89387e).m43581b(Uri.class, InputStream.class, C18437u.m89453f(context)).m43581b(Uri.class, AssetFileDescriptor.class, C18437u.m89452e(context));
        C18436t.c cVar = new C18436t.c(resources);
        C18436t.a aVar = new C18436t.a(resources);
        C18436t.b bVar = new C18436t.b(resources);
        c8206h2.m43581b(Integer.class, Uri.class, cVar).m43581b(cls, Uri.class, cVar).m43581b(Integer.class, AssetFileDescriptor.class, aVar).m43581b(cls, AssetFileDescriptor.class, aVar).m43581b(Integer.class, InputStream.class, bVar).m43581b(cls, InputStream.class, bVar);
        c8206h2.m43581b(String.class, InputStream.class, new C18421e.c()).m43581b(Uri.class, InputStream.class, new C18421e.c()).m43581b(String.class, InputStream.class, new C18439w.c()).m43581b(String.class, ParcelFileDescriptor.class, new C18439w.b()).m43581b(String.class, AssetFileDescriptor.class, new C18439w.a()).m43581b(Uri.class, InputStream.class, new C18417a.c(context.getAssets())).m43581b(Uri.class, AssetFileDescriptor.class, new C18417a.b(context.getAssets())).m43581b(Uri.class, InputStream.class, new C18740b.a(context)).m43581b(Uri.class, InputStream.class, new C18741c.a(context));
        if (i10 >= 29) {
            c8206h2.m43581b(Uri.class, InputStream.class, new C18742d.c(context));
            c8206h2.m43581b(Uri.class, ParcelFileDescriptor.class, new C18742d.b(context));
        }
        c8206h2.m43581b(Uri.class, InputStream.class, new C18441y.d(contentResolver)).m43581b(Uri.class, ParcelFileDescriptor.class, new C18441y.b(contentResolver)).m43581b(Uri.class, AssetFileDescriptor.class, new C18441y.a(contentResolver)).m43581b(Uri.class, InputStream.class, new C18442z.a()).m43581b(URL.class, InputStream.class, new C18745g.a()).m43581b(Uri.class, File.class, new C18428l.a(context)).m43581b(C18424h.class, InputStream.class, new C18739a.a()).m43581b(byte[].class, ByteBuffer.class, new C18418b.a()).m43581b(byte[].class, InputStream.class, new C18418b.d()).m43581b(Uri.class, Uri.class, C18440x.a.m89464a()).m43581b(Drawable.class, Drawable.class, C18440x.a.m89464a()).m43580a(Drawable.class, Drawable.class, new C20105k()).m43596q(Bitmap.class, BitmapDrawable.class, new C0165b(resources)).m43596q(Bitmap.class, byte[].class, c0164a).m43596q(Drawable.class, byte[].class, new C0166c(interfaceC17419d, c0164a, c0167d)).m43596q(C21105c.class, byte[].class, c0167d);
        InterfaceC15929k<ByteBuffer, Bitmap> interfaceC15929kM92917d = C19249e0.m92917d(interfaceC17419d);
        c8206h2.m43580a(ByteBuffer.class, Bitmap.class, interfaceC15929kM92917d);
        c8206h2.m43580a(ByteBuffer.class, BitmapDrawable.class, new C19240a(resources, interfaceC15929kM92917d));
    }

    /* JADX INFO: renamed from: c */
    public static void m43600c(Context context, ComponentCallbacks2C8200b componentCallbacks2C8200b, C8206h c8206h, List<InterfaceC2155b> list, AbstractC2154a abstractC2154a) {
        for (InterfaceC2155b interfaceC2155b : list) {
            try {
                interfaceC2155b.m9152b(context, componentCallbacks2C8200b, c8206h);
            } catch (AbstractMethodError e10) {
                C3119f0.m13693a("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(interfaceC2155b.getClass().getName()), e10);
                return;
            }
        }
        if (abstractC2154a != null) {
            abstractC2154a.m9153a(context, componentCallbacks2C8200b, c8206h);
        }
    }

    /* JADX INFO: renamed from: d */
    public static C14191f.b<C8206h> m43601d(ComponentCallbacks2C8200b componentCallbacks2C8200b, List<InterfaceC2155b> list, AbstractC2154a abstractC2154a) {
        return new a(componentCallbacks2C8200b, list, abstractC2154a);
    }
}
