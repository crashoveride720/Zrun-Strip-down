package va;

import android.view.View;
import com.drake.statelayout.StateLayout;

/* JADX INFO: renamed from: va.a */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC19277a {

    /* JADX INFO: renamed from: a */
    public static final a f97387a = a.f97388b;

    /* JADX INFO: renamed from: va.a$a */
    public static final class a implements InterfaceC19277a {

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ a f97388b = new a();

        @Override // va.InterfaceC19277a
        /* JADX INFO: renamed from: a */
        public void mo93118a(StateLayout stateLayout, View view, EnumC19280d enumC19280d, Object obj) {
            b.m93121b(this, stateLayout, view, enumC19280d, obj);
        }

        @Override // va.InterfaceC19277a
        /* JADX INFO: renamed from: b */
        public void mo93119b(StateLayout stateLayout, View view, EnumC19280d enumC19280d, Object obj) {
            b.m93120a(this, stateLayout, view, enumC19280d, obj);
        }
    }

    /* JADX INFO: renamed from: va.a$b */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static void m93120a(InterfaceC19277a interfaceC19277a, StateLayout stateLayout, View view, EnumC19280d enumC19280d, Object obj) {
            stateLayout.getClass();
            view.getClass();
            enumC19280d.getClass();
            if (stateLayout.indexOfChild(view) != -1) {
                view.setVisibility(0);
            } else {
                stateLayout.addView(view);
            }
        }

        /* JADX INFO: renamed from: b */
        public static void m93121b(InterfaceC19277a interfaceC19277a, StateLayout stateLayout, View view, EnumC19280d enumC19280d, Object obj) {
            stateLayout.getClass();
            view.getClass();
            enumC19280d.getClass();
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    void mo93118a(StateLayout stateLayout, View view, EnumC19280d enumC19280d, Object obj);

    /* JADX INFO: renamed from: b */
    void mo93119b(StateLayout stateLayout, View view, EnumC19280d enumC19280d, Object obj);
}
