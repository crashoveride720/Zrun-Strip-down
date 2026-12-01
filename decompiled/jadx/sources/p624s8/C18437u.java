package p624s8;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import java.util.List;
import p477m8.C15927i;

/* JADX INFO: renamed from: s8.u */
/* JADX INFO: loaded from: classes3.dex */
public final class C18437u<DataT> implements InterfaceC18431o<Uri, DataT> {

    /* JADX INFO: renamed from: a */
    public final Context f94048a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18431o<Integer, DataT> f94049b;

    /* JADX INFO: renamed from: s8.u$a */
    public static final class a implements InterfaceC18432p<Uri, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a */
        public final Context f94050a;

        public a(Context context) {
            this.f94050a = context;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, AssetFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18437u(this.f94050a, c18435s.m89443d(Integer.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: s8.u$b */
    public static final class b implements InterfaceC18432p<Uri, InputStream> {

        /* JADX INFO: renamed from: a */
        public final Context f94051a;

        public b(Context context) {
            this.f94051a = context;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Uri, InputStream> mo89371d(C18435s c18435s) {
            return new C18437u(this.f94051a, c18435s.m89443d(Integer.class, InputStream.class));
        }
    }

    public C18437u(Context context, InterfaceC18431o<Integer, DataT> interfaceC18431o) {
        this.f94048a = context.getApplicationContext();
        this.f94049b = interfaceC18431o;
    }

    /* JADX INFO: renamed from: e */
    public static InterfaceC18432p<Uri, AssetFileDescriptor> m89452e(Context context) {
        return new a(context);
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC18432p<Uri, InputStream> m89453f(Context context) {
        return new b(context);
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<DataT> mo89367b(Uri uri, int i10, int i11, C15927i c15927i) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 1) {
            return m89456g(uri, i10, i11, c15927i);
        }
        if (pathSegments.size() == 2) {
            return m89457h(uri, i10, i11, c15927i);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri);
        return null;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(Uri uri) {
        return "android.resource".equals(uri.getScheme()) && this.f94048a.getPackageName().equals(uri.getAuthority());
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC18431o.a<DataT> m89456g(Uri uri, int i10, int i11, C15927i c15927i) {
        try {
            int i12 = Integer.parseInt(uri.getPathSegments().get(0));
            if (i12 != 0) {
                return this.f94049b.mo89367b(Integer.valueOf(i12), i10, i11, c15927i);
            }
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri);
            }
            return null;
        } catch (NumberFormatException e10) {
            if (Log.isLoggable("ResourceUriLoader", 5)) {
                Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri, e10);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC18431o.a<DataT> m89457h(Uri uri, int i10, int i11, C15927i c15927i) {
        List<String> pathSegments = uri.getPathSegments();
        int identifier = this.f94048a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), this.f94048a.getPackageName());
        if (identifier != 0) {
            return this.f94049b.mo89367b(Integer.valueOf(identifier), i10, i11, c15927i);
        }
        if (!Log.isLoggable("ResourceUriLoader", 5)) {
            return null;
        }
        Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri);
        return null;
    }
}
