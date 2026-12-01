package p624s8;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.C8214a;
import com.bumptech.glide.load.data.C8222i;
import com.bumptech.glide.load.data.C8227n;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p350g9.C13927d;
import p477m8.C15927i;

/* JADX INFO: renamed from: s8.y */
/* JADX INFO: loaded from: classes3.dex */
public class C18441y<Data> implements InterfaceC18431o<Uri, Data> {

    /* JADX INFO: renamed from: b */
    public static final Set<String> f94057b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: a */
    public final c<Data> f94058a;

    /* JADX INFO: renamed from: s8.y$a */
    public static final class a implements InterfaceC18432p<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f94059a;

        public a(ContentResolver contentResolver) {
            this.f94059a = contentResolver;
        }

        @Override // p624s8.C18441y.c
        /* JADX INFO: renamed from: a */
        public InterfaceC8217d<AssetFileDescriptor> mo89467a(Uri uri) {
            return new C8214a(this.f94059a, uri);
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, AssetFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18441y(this);
        }
    }

    /* JADX INFO: renamed from: s8.y$b */
    public static class b implements InterfaceC18432p<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f94060a;

        public b(ContentResolver contentResolver) {
            this.f94060a = contentResolver;
        }

        @Override // p624s8.C18441y.c
        /* JADX INFO: renamed from: a */
        public InterfaceC8217d<ParcelFileDescriptor> mo89467a(Uri uri) {
            return new C8222i(this.f94060a, uri);
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, ParcelFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18441y(this);
        }
    }

    /* JADX INFO: renamed from: s8.y$c */
    public interface c<Data> {
        /* JADX INFO: renamed from: a */
        InterfaceC8217d<Data> mo89467a(Uri uri);
    }

    /* JADX INFO: renamed from: s8.y$d */
    public static class d implements InterfaceC18432p<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a */
        public final ContentResolver f94061a;

        public d(ContentResolver contentResolver) {
            this.f94061a = contentResolver;
        }

        @Override // p624s8.C18441y.c
        /* JADX INFO: renamed from: a */
        public InterfaceC8217d<InputStream> mo89467a(Uri uri) {
            return new C8227n(this.f94061a, uri);
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, InputStream> mo89371d(C18435s c18435s) {
            return new C18441y(this);
        }
    }

    public C18441y(c<Data> cVar) {
        this.f94058a = cVar;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<Data> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(uri), this.f94058a.mo89467a(uri));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return f94057b.contains(uri.getScheme());
    }
}
