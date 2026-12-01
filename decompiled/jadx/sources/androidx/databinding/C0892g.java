package androidx.databinding;

import android.R;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.baidu.p055ar.C2968b0;
import p490n6.C16412h0;

/* JADX INFO: renamed from: androidx.databinding.g */
/* JADX INFO: loaded from: classes.dex */
public class C0892g {

    /* JADX INFO: renamed from: a */
    public static AbstractC0890e f3908a = new DataBinderMapperImpl();

    /* JADX INFO: renamed from: b */
    public static InterfaceC0891f f3909b = null;

    /* JADX INFO: renamed from: a */
    public static <T extends AbstractC0901o> T m4501a(View view) {
        return (T) m4502b(view, f3909b);
    }

    /* JADX INFO: renamed from: b */
    public static <T extends AbstractC0901o> T m4502b(View view, InterfaceC0891f interfaceC0891f) {
        T t10 = (T) m4506f(view);
        if (t10 != null) {
            return t10;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            C16412h0.m82600a("View is not a binding layout");
            return null;
        }
        int iMo4465d = f3908a.mo4465d((String) tag);
        if (iMo4465d != 0) {
            return (T) f3908a.mo4463b(interfaceC0891f, view, iMo4465d);
        }
        C2968b0.m13077a("View is not a binding layout. Tag: ", tag);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static <T extends AbstractC0901o> T m4503c(InterfaceC0891f interfaceC0891f, View view, int i10) {
        return (T) f3908a.mo4463b(interfaceC0891f, view, i10);
    }

    /* JADX INFO: renamed from: d */
    public static <T extends AbstractC0901o> T m4504d(InterfaceC0891f interfaceC0891f, View[] viewArr, int i10) {
        return (T) f3908a.mo4464c(interfaceC0891f, viewArr, i10);
    }

    /* JADX INFO: renamed from: e */
    public static <T extends AbstractC0901o> T m4505e(InterfaceC0891f interfaceC0891f, ViewGroup viewGroup, int i10, int i11) {
        int childCount = viewGroup.getChildCount();
        int i12 = childCount - i10;
        if (i12 == 1) {
            return (T) m4503c(interfaceC0891f, viewGroup.getChildAt(childCount - 1), i11);
        }
        View[] viewArr = new View[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            viewArr[i13] = viewGroup.getChildAt(i13 + i10);
        }
        return (T) m4504d(interfaceC0891f, viewArr, i11);
    }

    /* JADX INFO: renamed from: f */
    public static <T extends AbstractC0901o> T m4506f(View view) {
        return (T) AbstractC0901o.m4537q(view);
    }

    /* JADX INFO: renamed from: g */
    public static InterfaceC0891f m4507g() {
        return f3909b;
    }

    /* JADX INFO: renamed from: h */
    public static <T extends AbstractC0901o> T m4508h(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10) {
        return (T) m4509i(layoutInflater, i10, viewGroup, z10, f3909b);
    }

    /* JADX INFO: renamed from: i */
    public static <T extends AbstractC0901o> T m4509i(LayoutInflater layoutInflater, int i10, ViewGroup viewGroup, boolean z10, InterfaceC0891f interfaceC0891f) {
        boolean z11 = viewGroup != null && z10;
        return z11 ? (T) m4505e(interfaceC0891f, viewGroup, z11 ? viewGroup.getChildCount() : 0, i10) : (T) m4503c(interfaceC0891f, layoutInflater.inflate(i10, viewGroup, z10), i10);
    }

    /* JADX INFO: renamed from: j */
    public static <T extends AbstractC0901o> T m4510j(Activity activity, int i10) {
        return (T) m4511k(activity, i10, f3909b);
    }

    /* JADX INFO: renamed from: k */
    public static <T extends AbstractC0901o> T m4511k(Activity activity, int i10, InterfaceC0891f interfaceC0891f) {
        activity.setContentView(i10);
        return (T) m4505e(interfaceC0891f, (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content), 0, i10);
    }
}
