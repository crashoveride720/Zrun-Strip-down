package p624s8;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import com.bumptech.glide.load.data.C8221h;
import com.bumptech.glide.load.data.C8226m;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.InputStream;
import p350g9.C13927d;
import p477m8.C15927i;

/* JADX INFO: renamed from: s8.a */
/* JADX INFO: loaded from: classes3.dex */
public class C18417a<Data> implements InterfaceC18431o<Uri, Data> {

    /* JADX INFO: renamed from: c */
    public static final int f93958c = 22;

    /* JADX INFO: renamed from: a */
    public final AssetManager f93959a;

    /* JADX INFO: renamed from: b */
    public final a<Data> f93960b;

    /* JADX INFO: renamed from: s8.a$a */
    public interface a<Data> {
        /* JADX INFO: renamed from: a */
        InterfaceC8217d<Data> mo89370a(AssetManager assetManager, String str);
    }

    /* JADX INFO: renamed from: s8.a$b */
    public static class b implements InterfaceC18432p<Uri, AssetFileDescriptor>, a<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final AssetManager f93961a;

        public b(AssetManager assetManager) {
            this.f93961a = assetManager;
        }

        @Override // p624s8.C18417a.a
        /* JADX INFO: renamed from: a */
        public InterfaceC8217d<AssetFileDescriptor> mo89370a(AssetManager assetManager, String str) {
            return new C8221h(assetManager, str);
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, AssetFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18417a(this.f93961a, this);
        }
    }

    /* JADX INFO: renamed from: s8.a$c */
    public static class c implements InterfaceC18432p<Uri, InputStream>, a<InputStream> {

        /* JADX INFO: renamed from: a */
        public final AssetManager f93962a;

        public c(AssetManager assetManager) {
            this.f93962a = assetManager;
        }

        @Override // p624s8.C18417a.a
        /* JADX INFO: renamed from: a */
        public InterfaceC8217d<InputStream> mo89370a(AssetManager assetManager, String str) {
            return new C8226m(assetManager, str);
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, InputStream> mo89371d(C18435s c18435s) {
            return new C18417a(this.f93962a, this);
        }
    }

    public C18417a(AssetManager assetManager, a<Data> aVar) {
        this.f93959a = assetManager;
        this.f93960b = aVar;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<Data> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(uri), this.f93960b.mo89370a(this.f93959a, uri.toString().substring(f93958c)));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
