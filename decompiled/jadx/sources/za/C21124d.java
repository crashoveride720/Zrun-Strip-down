package za;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.github.gzuliyujiang.imagepicker.AbstractC8517g;
import com.github.gzuliyujiang.imagepicker.ActivityResult;
import com.github.gzuliyujiang.imagepicker.C8511a;
import com.hjq.permissions.Permission;
import java.io.File;
import p382i1.C14437c;

/* JADX INFO: renamed from: za.d */
/* JADX INFO: loaded from: classes3.dex */
public class C21124d {

    /* JADX INFO: renamed from: a */
    public Uri f102639a;

    /* JADX INFO: renamed from: b */
    public boolean f102640b;

    /* JADX INFO: renamed from: c */
    public AbstractC8517g f102641c;

    /* JADX INFO: renamed from: za.d$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final C21124d f102642a = new C21124d();
    }

    public C21124d() {
        this.f102640b = true;
    }

    /* JADX INFO: renamed from: a */
    public static C21124d m98653a() {
        return b.f102642a;
    }

    /* JADX INFO: renamed from: b */
    public final void m98654b(Context context, Intent intent) {
        ActivityResult activityResult = intent != null ? (ActivityResult) intent.getParcelableExtra("CROP_IMAGE_EXTRA_RESULT") : null;
        if (activityResult == null) {
            return;
        }
        Exception error = activityResult.getError();
        if (error != null) {
            AbstractC8517g abstractC8517g = this.f102641c;
            if (abstractC8517g != null) {
                abstractC8517g.m44938c(error);
                return;
            }
            return;
        }
        Uri uri = activityResult.getUri();
        this.f102639a = uri;
        AbstractC8517g abstractC8517g2 = this.f102641c;
        if (abstractC8517g2 != null) {
            abstractC8517g2.mo10550d(m98656d(context, uri));
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m98655c(Activity activity, Fragment fragment, Uri uri) {
        if (this.f102641c != null) {
            this.f102641c.mo10551f(m98656d(activity != null ? activity : fragment.getContext(), uri));
        }
        if (this.f102640b) {
            if (uri == null || uri.equals(Uri.EMPTY)) {
                AbstractC8517g abstractC8517g = this.f102641c;
                if (abstractC8517g != null) {
                    abstractC8517g.m44938c(new IllegalArgumentException("Uri is null or empty"));
                    return;
                }
                return;
            }
            C8511a c8511a = new C8511a(uri);
            AbstractC8517g abstractC8517g2 = this.f102641c;
            if (abstractC8517g2 != null) {
                abstractC8517g2.mo10549a(c8511a);
            }
            if (activity != null) {
                c8511a.m44864p(activity);
            } else {
                c8511a.m44865q(fragment);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final Uri m98656d(Context context, Uri uri) {
        if ("content".equals(uri.getScheme())) {
            String strM98648h = C21123c.m98648h(context, uri);
            if (!TextUtils.isEmpty(strM98648h)) {
                return Uri.fromFile(new File(strM98648h));
            }
        }
        return uri;
    }

    /* JADX INFO: renamed from: e */
    public void m98657e(Activity activity, int i10, int i11, Intent intent) {
        m98659g(activity, null, i10, i11, intent);
    }

    /* JADX INFO: renamed from: f */
    public void m98658f(Fragment fragment, int i10, int i11, Intent intent) {
        m98659g(null, fragment, i10, i11, intent);
    }

    /* JADX INFO: renamed from: g */
    public final void m98659g(Activity activity, Fragment fragment, int i10, int i11, Intent intent) {
        if (i11 != -1) {
            AbstractC8517g abstractC8517g = this.f102641c;
            if (abstractC8517g != null) {
                abstractC8517g.m44937b();
                return;
            }
            return;
        }
        Activity activity2 = activity != null ? activity : fragment.getActivity();
        if (activity2 == null || i10 != 200) {
            if (i10 == 203) {
                m98654b(activity2, intent);
                return;
            }
            return;
        }
        Uri uriM98647g = C21123c.m98647g(activity2, intent);
        if (C21123c.m98651k(activity2, uriM98647g)) {
            if (activity != null) {
                C14437c.m75378q(activity, new String[]{Permission.READ_EXTERNAL_STORAGE}, 201);
                return;
            } else {
                fragment.requestPermissions(new String[]{Permission.READ_EXTERNAL_STORAGE}, 201);
                return;
            }
        }
        if (activity != null) {
            m98655c(activity, null, uriM98647g);
        } else {
            m98655c(null, fragment, uriM98647g);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m98660h(Activity activity, int i10, String[] strArr, int[] iArr) {
        m98662j(activity, null, i10, strArr, iArr);
    }

    /* JADX INFO: renamed from: i */
    public void m98661i(Fragment fragment, int i10, String[] strArr, int[] iArr) {
        m98662j(null, fragment, i10, strArr, iArr);
    }

    /* JADX INFO: renamed from: j */
    public final void m98662j(Activity activity, Fragment fragment, int i10, String[] strArr, int[] iArr) {
        if (i10 == 2011) {
            if (iArr.length <= 0 || iArr[0] != 0) {
                AbstractC8517g abstractC8517g = this.f102641c;
                if (abstractC8517g != null) {
                    abstractC8517g.m44939e(strArr, "没有相机权限");
                    return;
                }
                return;
            }
            boolean z10 = this.f102640b;
            if (activity != null) {
                m98663k(activity, z10, this.f102641c);
                return;
            } else {
                m98664l(fragment, z10, this.f102641c);
                return;
            }
        }
        if (i10 == 201) {
            Uri uri = this.f102639a;
            if (uri == null || iArr.length <= 0 || iArr[0] != 0) {
                AbstractC8517g abstractC8517g2 = this.f102641c;
                if (abstractC8517g2 != null) {
                    abstractC8517g2.m44939e(strArr, "没有外部存储权限");
                    return;
                }
                return;
            }
            if (activity != null) {
                m98655c(activity, null, uri);
            } else {
                m98655c(null, fragment, uri);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m98663k(Activity activity, boolean z10, AbstractC8517g abstractC8517g) {
        this.f102640b = z10;
        this.f102641c = abstractC8517g;
        if (C21123c.m98650j(activity)) {
            C14437c.m75378q(activity, new String[]{Permission.CAMERA}, 2011);
        } else {
            activity.startActivityForResult(C21123c.m98641a(activity), 200);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m98664l(Fragment fragment, boolean z10, AbstractC8517g abstractC8517g) {
        this.f102640b = z10;
        this.f102641c = abstractC8517g;
        if (C21123c.m98650j(fragment.requireActivity())) {
            fragment.requestPermissions(new String[]{Permission.CAMERA}, 2011);
        } else {
            fragment.startActivityForResult(C21123c.m98641a(fragment.requireActivity()), 200);
        }
    }

    /* JADX INFO: renamed from: m */
    public void m98665m(Activity activity, boolean z10, AbstractC8517g abstractC8517g) {
        this.f102640b = z10;
        this.f102641c = abstractC8517g;
        activity.startActivityForResult(C21123c.m98645e(), 200);
    }

    /* JADX INFO: renamed from: n */
    public void m98666n(Fragment fragment, boolean z10, AbstractC8517g abstractC8517g) {
        this.f102640b = z10;
        this.f102641c = abstractC8517g;
        fragment.startActivityForResult(C21123c.m98645e(), 200);
    }
}
