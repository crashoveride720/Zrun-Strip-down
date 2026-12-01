package p624s8;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.File;
import java.io.FileNotFoundException;
import p350g9.C13927d;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p492n8.C16436b;

/* JADX INFO: renamed from: s8.l */
/* JADX INFO: loaded from: classes3.dex */
public final class C18428l implements InterfaceC18431o<Uri, File> {

    /* JADX INFO: renamed from: a */
    public final Context f94007a;

    /* JADX INFO: renamed from: s8.l$a */
    public static final class a implements InterfaceC18432p<Uri, File> {

        /* JADX INFO: renamed from: a */
        public final Context f94008a;

        public a(Context context) {
            this.f94008a = context;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, File> mo89371d(C18435s c18435s) {
            return new C18428l(this.f94008a);
        }
    }

    /* JADX INFO: renamed from: s8.l$b */
    public static class b implements InterfaceC8217d<File> {

        /* JADX INFO: renamed from: c */
        public static final String[] f94009c = {"_data"};

        /* JADX INFO: renamed from: a */
        public final Context f94010a;

        /* JADX INFO: renamed from: b */
        public final Uri f94011b;

        public b(Context context, Uri uri) {
            this.f94010a = context;
            this.f94011b = uri;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<File> mo43683a() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: d */
        public EnumC15919a mo43690d() {
            return EnumC15919a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super File> aVar) {
            Cursor cursorQuery = this.f94010a.getContentResolver().query(this.f94011b, f94009c, null, null, null);
            String string = null;
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th2) {
                    cursorQuery.close();
                    throw th2;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.mo43697f(new File(string));
                return;
            }
            aVar.mo43696c(new FileNotFoundException("Failed to find file path for: " + this.f94011b));
        }
    }

    public C18428l(Context context) {
        this.f94007a = context;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<File> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(uri), new b(this.f94007a, uri));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return C16436b.m82694c(uri);
    }
}
