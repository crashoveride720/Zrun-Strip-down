package p497nj;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import p419jj.InterfaceC14924e;
import p461lj.InterfaceC15742a;

/* JADX INFO: renamed from: nj.a */
/* JADX INFO: loaded from: classes3.dex */
public class C16492a {

    /* JADX INFO: renamed from: nj.a$a */
    public class a implements AppBarLayout.InterfaceC10273e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC15742a f85999a;

        public a(InterfaceC15742a interfaceC15742a) {
            this.f85999a = interfaceC15742a;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.InterfaceC10269a
        /* JADX INFO: renamed from: a */
        public void mo59586a(AppBarLayout appBarLayout, int i10) {
            this.f85999a.mo80875j(i10 >= 0, appBarLayout.getTotalScrollRange() + i10 <= 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m82864a(View view, InterfaceC14924e interfaceC14924e, InterfaceC15742a interfaceC15742a) {
        try {
            if (view instanceof CoordinatorLayout) {
                interfaceC14924e.mo63889e().mo63865b(false);
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View childAt = viewGroup.getChildAt(childCount);
                    if (childAt instanceof AppBarLayout) {
                        ((AppBarLayout) childAt).m59510b(new a(interfaceC15742a));
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
