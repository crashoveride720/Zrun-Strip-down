package p761yj;

import android.app.Activity;
import android.app.Fragment;
import android.view.View;
import p683vj.C19528b;
import p787zj.InterfaceC21255a;

/* JADX INFO: renamed from: yj.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C20688a implements InterfaceC21255a {
    @Override // p787zj.InterfaceC21255a
    /* JADX INFO: renamed from: a */
    public <T> T mo97283a(String str, Object obj, C19528b c19528b) {
        View view;
        if (c19528b == null || c19528b.m93708a() == 0) {
            return null;
        }
        if (obj instanceof View) {
            return (T) ((View) obj).findViewById(c19528b.m93708a());
        }
        if (obj instanceof Activity) {
            return (T) ((Activity) obj).findViewById(c19528b.m93708a());
        }
        if (obj instanceof Fragment) {
            View view2 = ((Fragment) obj).getView();
            view2.getClass();
            return (T) view2.findViewById(c19528b.m93708a());
        }
        if (!(obj instanceof androidx.fragment.app.Fragment) || (view = ((androidx.fragment.app.Fragment) obj).getView()) == null) {
            return null;
        }
        return (T) view.findViewById(c19528b.m93708a());
    }
}
