package p409j8;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.C8196h;

/* JADX INFO: renamed from: j8.y */
/* JADX INFO: loaded from: classes3.dex */
public class C14803y {
    /* JADX INFO: renamed from: a */
    public static boolean m76723a() {
        return TextUtils.getLayoutDirectionFromLocale(C8196h.m43469a().getResources().getConfiguration().getLocales().get(0)) == 1;
    }

    /* JADX INFO: renamed from: b */
    public static View m76724b(int i10) {
        return ((LayoutInflater) C8196h.m43469a().getSystemService("layout_inflater")).inflate(i10, (ViewGroup) null);
    }
}
