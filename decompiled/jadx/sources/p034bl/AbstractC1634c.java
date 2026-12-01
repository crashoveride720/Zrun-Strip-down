package p034bl;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.AbstractC0901o;
import androidx.databinding.C0892g;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.C15526s;
import p467lq.C15836a;

/* JADX INFO: renamed from: bl.c */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC1634c<T extends AbstractC0901o> extends Fragment {

    /* JADX INFO: renamed from: d */
    public final String f7345d = getClass().getSimpleName();

    /* JADX INFO: renamed from: e */
    public T f7346e;

    /* JADX INFO: renamed from: f */
    public Context f7347f;

    /* JADX INFO: renamed from: k */
    public abstract int mo1277k();

    /* JADX INFO: renamed from: l */
    public final T m8331l() {
        T t10 = this.f7346e;
        if (t10 != null) {
            return t10;
        }
        C15526s.m79949m("mBind");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final String m8332m() {
        return this.f7345d;
    }

    /* JADX INFO: renamed from: n */
    public final void m8333n(T t10) {
        t10.getClass();
        this.f7346e = t10;
    }

    /* JADX INFO: renamed from: o */
    public final void m8334o(Context context) {
        context.getClass();
        this.f7347f = context;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        m8334o(context);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        C15836a.f84054a.m80962q(this.f7345d).mo80953a("onCreateView: ", new Object[0]);
        AbstractC0901o abstractC0901oM4508h = C0892g.m4508h(layoutInflater, mo1277k(), viewGroup, false);
        abstractC0901oM4508h.getClass();
        m8333n(abstractC0901oM4508h);
        return m8331l().m4557s();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m8331l().m4550K();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C15836a.f84054a.m80962q(this.f7345d).mo80953a("onStop: ", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
    }
}
