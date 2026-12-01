package androidx.core.view;

import android.content.Context;
import android.view.PointerIcon;

/* JADX INFO: renamed from: androidx.core.view.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0811o0 {

    /* JADX INFO: renamed from: a */
    public final PointerIcon f3809a;

    /* JADX INFO: renamed from: androidx.core.view.o0$a */
    public static class a {
        /* JADX INFO: renamed from: a */
        public static PointerIcon m4237a(Context context, int i10) {
            return PointerIcon.getSystemIcon(context, i10);
        }
    }

    public C0811o0(PointerIcon pointerIcon) {
        this.f3809a = pointerIcon;
    }

    /* JADX INFO: renamed from: b */
    public static C0811o0 m4235b(Context context, int i10) {
        return new C0811o0(a.m4237a(context, i10));
    }

    /* JADX INFO: renamed from: a */
    public Object m4236a() {
        return this.f3809a;
    }
}
