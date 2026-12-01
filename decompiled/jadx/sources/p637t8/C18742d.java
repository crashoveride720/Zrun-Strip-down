package p637t8;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import com.hjq.permissions.Permission;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import p350g9.C13927d;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p492n8.C16436b;
import p624s8.C18435s;
import p624s8.InterfaceC18431o;
import p624s8.InterfaceC18432p;

/* JADX INFO: renamed from: t8.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C18742d<DataT> implements InterfaceC18431o<Uri, DataT> {

    /* JADX INFO: renamed from: a */
    public final Context f95161a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18431o<File, DataT> f95162b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18431o<Uri, DataT> f95163c;

    /* JADX INFO: renamed from: d */
    public final Class<DataT> f95164d;

    /* JADX INFO: renamed from: t8.d$a */
    public static abstract class a<DataT> implements InterfaceC18432p<Uri, DataT> {

        /* JADX INFO: renamed from: a */
        public final Context f95165a;

        /* JADX INFO: renamed from: b */
        public final Class<DataT> f95166b;

        public a(Context context, Class<DataT> cls) {
            this.f95165a = context;
            this.f95166b = cls;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public final InterfaceC18431o<Uri, DataT> mo89371d(C18435s c18435s) {
            return new C18742d(this.f95165a, c18435s.m89443d(File.class, this.f95166b), c18435s.m89443d(Uri.class, this.f95166b), this.f95166b);
        }
    }

    /* JADX INFO: renamed from: t8.d$b */
    public static final class b extends a<ParcelFileDescriptor> {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: renamed from: t8.d$c */
    public static final class c extends a<InputStream> {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: t8.d$d */
    public static final class d<DataT> implements InterfaceC8217d<DataT> {

        /* JADX INFO: renamed from: k */
        public static final String[] f95167k = {"_data"};

        /* JADX INFO: renamed from: a */
        public final Context f95168a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC18431o<File, DataT> f95169b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC18431o<Uri, DataT> f95170c;

        /* JADX INFO: renamed from: d */
        public final Uri f95171d;

        /* JADX INFO: renamed from: e */
        public final int f95172e;

        /* JADX INFO: renamed from: f */
        public final int f95173f;

        /* JADX INFO: renamed from: g */
        public final C15927i f95174g;

        /* JADX INFO: renamed from: h */
        public final Class<DataT> f95175h;

        /* JADX INFO: renamed from: i */
        public volatile boolean f95176i;

        /* JADX INFO: renamed from: j */
        public volatile InterfaceC8217d<DataT> f95177j;

        public d(Context context, InterfaceC18431o<File, DataT> interfaceC18431o, InterfaceC18431o<Uri, DataT> interfaceC18431o2, Uri uri, int i10, int i11, C15927i c15927i, Class<DataT> cls) {
            this.f95168a = context.getApplicationContext();
            this.f95169b = interfaceC18431o;
            this.f95170c = interfaceC18431o2;
            this.f95171d = uri;
            this.f95172e = i10;
            this.f95173f = i11;
            this.f95174g = c15927i;
            this.f95175h = cls;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<DataT> mo43683a() {
            return this.f95175h;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
            InterfaceC8217d<DataT> interfaceC8217d = this.f95177j;
            if (interfaceC8217d != null) {
                interfaceC8217d.mo43688b();
            }
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC18431o.a<DataT> m90880c() throws FileNotFoundException {
            if (Environment.isExternalStorageLegacy()) {
                return this.f95169b.mo89367b(m90883h(this.f95171d), this.f95172e, this.f95173f, this.f95174g);
            }
            if (C16436b.m82692a(this.f95171d)) {
                return this.f95170c.mo89367b(this.f95171d, this.f95172e, this.f95173f, this.f95174g);
            }
            boolean zM90882g = m90882g();
            Uri requireOriginal = this.f95171d;
            if (zM90882g) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            return this.f95170c.mo89367b(requireOriginal, this.f95172e, this.f95173f, this.f95174g);
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        public void cancel() {
            this.f95176i = true;
            InterfaceC8217d<DataT> interfaceC8217d = this.f95177j;
            if (interfaceC8217d != null) {
                interfaceC8217d.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: d */
        public EnumC15919a mo43690d() {
            return EnumC15919a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super DataT> aVar) {
            try {
                InterfaceC8217d<DataT> interfaceC8217dM90881f = m90881f();
                if (interfaceC8217dM90881f == null) {
                    aVar.mo43696c(new IllegalArgumentException("Failed to build fetcher for: " + this.f95171d));
                } else {
                    this.f95177j = interfaceC8217dM90881f;
                    if (this.f95176i) {
                        cancel();
                    } else {
                        interfaceC8217dM90881f.mo43691e(enumC8205g, aVar);
                    }
                }
            } catch (FileNotFoundException e10) {
                aVar.mo43696c(e10);
            }
        }

        /* JADX INFO: renamed from: f */
        public final InterfaceC8217d<DataT> m90881f() throws FileNotFoundException {
            InterfaceC18431o.a<DataT> aVarM90880c = m90880c();
            if (aVarM90880c != null) {
                return aVarM90880c.f94020c;
            }
            return null;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m90882g() {
            return this.f95168a.checkSelfPermission(Permission.ACCESS_MEDIA_LOCATION) == 0;
        }

        /* JADX INFO: renamed from: h */
        public final File m90883h(Uri uri) throws FileNotFoundException {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f95168a.getContentResolver().query(uri, f95167k, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (TextUtils.isEmpty(string)) {
                    throw new FileNotFoundException("File path was empty in media store for: " + uri);
                }
                File file = new File(string);
                cursorQuery.close();
                return file;
            } catch (Throwable th2) {
                if (0 == 0) {
                    throw th2;
                }
                cursor.close();
                throw th2;
            }
        }
    }

    public C18742d(Context context, InterfaceC18431o<File, DataT> interfaceC18431o, InterfaceC18431o<Uri, DataT> interfaceC18431o2, Class<DataT> cls) {
        this.f95161a = context.getApplicationContext();
        this.f95162b = interfaceC18431o;
        this.f95163c = interfaceC18431o2;
        this.f95164d = cls;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<DataT> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(uri), new d(this.f95161a, this.f95162b, this.f95163c, uri, i10, i11, c15927i, this.f95164d));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && C16436b.m82694c(uri);
    }
}
