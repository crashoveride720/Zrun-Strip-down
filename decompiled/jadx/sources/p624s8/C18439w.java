package p624s8;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import java.io.File;
import java.io.InputStream;
import p477m8.C15927i;

/* JADX INFO: renamed from: s8.w */
/* JADX INFO: loaded from: classes3.dex */
public class C18439w<Data> implements InterfaceC18431o<String, Data> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18431o<Uri, Data> f94053a;

    /* JADX INFO: renamed from: s8.w$a */
    public static final class a implements InterfaceC18432p<String, AssetFileDescriptor> {
        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<String, AssetFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18439w(c18435s.m89443d(Uri.class, AssetFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: s8.w$b */
    public static class b implements InterfaceC18432p<String, ParcelFileDescriptor> {
        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<String, ParcelFileDescriptor> mo89371d(C18435s c18435s) {
            return new C18439w(c18435s.m89443d(Uri.class, ParcelFileDescriptor.class));
        }
    }

    /* JADX INFO: renamed from: s8.w$c */
    public static class c implements InterfaceC18432p<String, InputStream> {
        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<String, InputStream> mo89371d(C18435s c18435s) {
            return new C18439w(c18435s.m89443d(Uri.class, InputStream.class));
        }
    }

    public C18439w(InterfaceC18431o<Uri, Data> interfaceC18431o) {
        this.f94053a = interfaceC18431o;
    }

    /* JADX INFO: renamed from: e */
    public static Uri m89459e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m89460f(str);
        }
        Uri uri = Uri.parse(str);
        return uri.getScheme() == null ? m89460f(str) : uri;
    }

    /* JADX INFO: renamed from: f */
    public static Uri m89460f(String str) {
        return Uri.fromFile(new File(str));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<Data> mo89367b(String str, int i10, int i11, C15927i c15927i) {
        Uri uriM89459e = m89459e(str);
        if (uriM89459e == null || !this.f94053a.mo89366a(uriM89459e)) {
            return null;
        }
        return this.f94053a.mo89367b(uriM89459e, i10, i11, c15927i);
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(String str) {
        return true;
    }
}
