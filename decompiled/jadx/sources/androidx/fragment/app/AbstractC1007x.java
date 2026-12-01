package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: androidx.fragment.app.x */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1007x {
    @Deprecated
    /* JADX INFO: renamed from: b */
    public Fragment m5173b(Context context, String str, Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }

    /* JADX INFO: renamed from: c */
    public abstract View mo4757c(int i10);

    /* JADX INFO: renamed from: d */
    public abstract boolean mo4758d();
}
