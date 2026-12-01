package p045c7;

import android.view.View;

/* JADX INFO: renamed from: c7.n */
/* JADX INFO: loaded from: classes.dex */
public final class C2149n {
    /* JADX INFO: renamed from: a */
    public static final <T extends View> InterfaceC2148m<T> m9143a(T t10, boolean z10) {
        return new C2140e(t10, z10);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2148m m9144b(View view, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return m9143a(view, z10);
    }
}
