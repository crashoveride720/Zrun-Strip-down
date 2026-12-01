package p516oe;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.baidu.p055ar.C3119f0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: oe.g1 */
/* JADX INFO: loaded from: classes3.dex */
public final class FragmentC16794g1 extends Fragment implements InterfaceC16795h {

    /* JADX INFO: renamed from: b */
    public static final WeakHashMap f87136b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final C16800i1 f87137a = new C16800i1();

    /* JADX INFO: renamed from: a */
    public static FragmentC16794g1 m84077a(Activity activity) {
        FragmentC16794g1 fragmentC16794g1;
        WeakHashMap weakHashMap = f87136b;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (fragmentC16794g1 = (FragmentC16794g1) weakReference.get()) != null) {
            return fragmentC16794g1;
        }
        try {
            FragmentC16794g1 fragmentC16794g2 = (FragmentC16794g1) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (fragmentC16794g2 == null || fragmentC16794g2.isRemoving()) {
                fragmentC16794g2 = new FragmentC16794g1();
                activity.getFragmentManager().beginTransaction().add(fragmentC16794g2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(fragmentC16794g2));
            return fragmentC16794g2;
        } catch (ClassCastException e10) {
            C3119f0.m13693a("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e10);
            return null;
        }
    }

    @Override // p516oe.InterfaceC16795h
    /* JADX INFO: renamed from: d */
    public final <T extends C16792g> T mo84078d(String str, Class<T> cls) {
        return (T) this.f87137a.m84085a(str, cls);
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f87137a.m84094j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p516oe.InterfaceC16795h
    /* JADX INFO: renamed from: f */
    public final void mo84079f(String str, C16792g c16792g) {
        this.f87137a.m84086b(str, c16792g);
    }

    @Override // p516oe.InterfaceC16795h
    /* JADX INFO: renamed from: i */
    public final Activity mo84080i() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f87137a.m84090f(i10, i11, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f87137a.m84087c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f87137a.m84093i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f87137a.m84089e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f87137a.m84091g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f87137a.m84088d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f87137a.m84092h();
    }
}
