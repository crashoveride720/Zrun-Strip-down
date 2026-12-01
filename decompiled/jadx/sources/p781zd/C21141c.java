package p781zd;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: zd.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C21141c {
    /* JADX INFO: renamed from: a */
    public static boolean m98790a(View view) {
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass().getName().startsWith("androidx.compose.ui")) {
                return true;
            }
        }
        return false;
    }
}
