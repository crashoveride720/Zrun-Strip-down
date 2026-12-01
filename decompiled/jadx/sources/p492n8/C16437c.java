package p492n8;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.ComponentCallbacks2C8200b;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.C8220g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: n8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C16437c implements InterfaceC8217d<InputStream> {

    /* JADX INFO: renamed from: a */
    public final Uri f85831a;

    /* JADX INFO: renamed from: b */
    public final C16439e f85832b;

    /* JADX INFO: renamed from: c */
    public InputStream f85833c;

    /* JADX INFO: renamed from: n8.c$a */
    public static class a implements InterfaceC16438d {

        /* JADX INFO: renamed from: b */
        public static final String[] f85834b = {"_data"};

        /* JADX INFO: renamed from: a */
        public final ContentResolver f85835a;

        public a(ContentResolver contentResolver) {
            this.f85835a = contentResolver;
        }

        @Override // p492n8.InterfaceC16438d
        /* JADX INFO: renamed from: a */
        public Cursor mo82702a(Uri uri) {
            return this.f85835a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f85834b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: renamed from: n8.c$b */
    public static class b implements InterfaceC16438d {

        /* JADX INFO: renamed from: b */
        public static final String[] f85836b = {"_data"};

        /* JADX INFO: renamed from: a */
        public final ContentResolver f85837a;

        public b(ContentResolver contentResolver) {
            this.f85837a = contentResolver;
        }

        @Override // p492n8.InterfaceC16438d
        /* JADX INFO: renamed from: a */
        public Cursor mo82702a(Uri uri) {
            return this.f85837a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f85836b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public C16437c(Uri uri, C16439e c16439e) {
        this.f85831a = uri;
        this.f85832b = c16439e;
    }

    /* JADX INFO: renamed from: c */
    public static C16437c m82698c(Context context, Uri uri, InterfaceC16438d interfaceC16438d) {
        return new C16437c(uri, new C16439e(ComponentCallbacks2C8200b.m43543d(context).m43558k().m43586g(), interfaceC16438d, ComponentCallbacks2C8200b.m43543d(context).m43553f(), context.getContentResolver()));
    }

    /* JADX INFO: renamed from: f */
    public static C16437c m82699f(Context context, Uri uri) {
        return m82698c(context, uri, new a(context.getContentResolver()));
    }

    /* JADX INFO: renamed from: g */
    public static C16437c m82700g(Context context, Uri uri) {
        return m82698c(context, uri, new b(context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: a */
    public Class<InputStream> mo43683a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8217d
    /* JADX INFO: renamed from: b */
    public void mo43688b() {
        InputStream inputStream = this.f85833c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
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
    public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super InputStream> aVar) throws Throwable {
        try {
            InputStream inputStreamM82701h = m82701h();
            this.f85833c = inputStreamM82701h;
            aVar.mo43697f(inputStreamM82701h);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e10);
            }
            aVar.mo43696c(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public final InputStream m82701h() throws Throwable {
        InputStream inputStreamM82706d = this.f85832b.m82706d(this.f85831a);
        int iM82703a = inputStreamM82706d != null ? this.f85832b.m82703a(this.f85831a) : -1;
        return iM82703a != -1 ? new C8220g(inputStreamM82706d, iM82703a) : inputStreamM82706d;
    }
}
