package p516oe;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.internal.C8690k;

/* JADX INFO: renamed from: oe.f */
/* JADX INFO: loaded from: classes3.dex */
public class C16789f {

    /* JADX INFO: renamed from: a */
    public final Object f87132a;

    public C16789f(Activity activity) {
        C8690k.m45798j(activity, "Activity must not be null");
        this.f87132a = activity;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m84067a() {
        return this.f87132a instanceof FragmentActivity;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m84068b() {
        return this.f87132a instanceof Activity;
    }

    /* JADX INFO: renamed from: c */
    public final Activity m84069c() {
        return (Activity) this.f87132a;
    }

    /* JADX INFO: renamed from: d */
    public final FragmentActivity m84070d() {
        return (FragmentActivity) this.f87132a;
    }
}
