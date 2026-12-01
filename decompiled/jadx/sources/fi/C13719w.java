package fi;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.luck.picture.lib.entity.LocalMedia;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: fi.w */
/* JADX INFO: loaded from: classes2.dex */
public final class C13719w {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Activity> f76564a;

    /* JADX INFO: renamed from: b */
    public final WeakReference<Fragment> f76565b;

    public C13719w(Activity activity, Fragment fragment) {
        this.f76564a = new WeakReference<>(activity);
        this.f76565b = new WeakReference<>(fragment);
    }

    /* JADX INFO: renamed from: a */
    public static C13719w m73094a(Fragment fragment) {
        return new C13719w(fragment);
    }

    /* JADX INFO: renamed from: d */
    public static List<LocalMedia> m73095d(Intent intent) {
        ArrayList parcelableArrayListExtra;
        return (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("extra_result_media")) == null) ? new ArrayList() : parcelableArrayListExtra;
    }

    /* JADX INFO: renamed from: e */
    public static List<LocalMedia> m73096e(Bundle bundle) {
        if (bundle != null) {
            return bundle.getParcelableArrayList("selectList");
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static Intent m73097g(List<LocalMedia> list) {
        return new Intent().putParcelableArrayListExtra("extra_result_media", (ArrayList) list);
    }

    /* JADX INFO: renamed from: h */
    public static void m73098h(Bundle bundle, List<LocalMedia> list) {
        bundle.putParcelableArrayList("selectList", (ArrayList) list);
    }

    /* JADX INFO: renamed from: b */
    public Activity m73099b() {
        return this.f76564a.get();
    }

    /* JADX INFO: renamed from: c */
    public Fragment m73100c() {
        WeakReference<Fragment> weakReference = this.f76565b;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public C13718v m73101f(int i10) {
        return new C13718v(this, i10);
    }

    public C13719w(Fragment fragment) {
        this(fragment.getActivity(), fragment);
    }
}
