package p724x8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.C1061w;
import com.baidu.p055ar.C2968b0;
import com.baidu.p055ar.constants.HttpConstants;
import java.util.List;
import p365h9.C14196k;
import p477m8.C15926h;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;
import retrofit2.C18128r;

/* JADX INFO: renamed from: x8.j */
/* JADX INFO: loaded from: classes3.dex */
public class C20104j implements InterfaceC15929k<Uri, Drawable> {

    /* JADX INFO: renamed from: b */
    public static final C15926h<Resources.Theme> f99713b = C15926h.m81367e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* JADX INFO: renamed from: a */
    public final Context f99714a;

    public C20104j(Context context) {
        this.f99714a = context.getApplicationContext();
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<Drawable> mo81379a(Uri uri, int i10, int i11, C15927i c15927i) {
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            C1061w.m5370a("Package name for ", uri, " is null or empty");
            return null;
        }
        Context contextM95316d = m95316d(uri, authority);
        int iM95319g = m95319g(contextM95316d, uri);
        Resources.Theme theme = ((String) C14196k.m74656d(authority)).equals(this.f99714a.getPackageName()) ? (Resources.Theme) c15927i.m81374a(f99713b) : null;
        Context context = this.f99714a;
        return C20103i.m95314e(theme == null ? C20100f.m95304b(context, contextM95316d, iM95319g) : C20100f.m95303a(context, iM95319g, theme));
    }

    /* JADX INFO: renamed from: d */
    public final Context m95316d(Uri uri, String str) {
        boolean zEquals = str.equals(this.f99714a.getPackageName());
        Context context = this.f99714a;
        if (zEquals) {
            return context;
        }
        try {
            return context.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.f99714a.getPackageName())) {
                return this.f99714a;
            }
            C18128r.m88358a("Failed to obtain context or unrecognized Uri format for: ", uri, e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public final int m95317e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            C18128r.m88358a("Unrecognized Uri format: ", uri, e10);
            return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m95318f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, HttpConstants.OS_TYPE_VALUE);
        }
        if (identifier != 0) {
            return identifier;
        }
        C2968b0.m13077a("Failed to find resource id for: ", uri);
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m95319g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m95318f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m95317e(uri);
        }
        C2968b0.m13077a("Unrecognized Uri format: ", uri);
        return 0;
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(Uri uri, C15927i c15927i) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
