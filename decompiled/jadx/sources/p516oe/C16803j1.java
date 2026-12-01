package p516oe;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.baidu.p055ar.C3119f0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: oe.j1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C16803j1 extends Fragment implements InterfaceC16795h {

    /* JADX INFO: renamed from: e */
    public static final WeakHashMap f87153e = new WeakHashMap();

    /* JADX INFO: renamed from: d */
    public final C16800i1 f87154d = new C16800i1();

    /* JADX INFO: renamed from: k */
    public static C16803j1 m84100k(FragmentActivity fragmentActivity) {
        C16803j1 c16803j1;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        WeakHashMap weakHashMap = f87153e;
        WeakReference weakReference = (WeakReference) weakHashMap.get(fragmentActivity);
        if (weakReference != null && (c16803j1 = (C16803j1) weakReference.get()) != null) {
            return c16803j1;
        }
        try {
            C16803j1 c16803j2 = (C16803j1) supportFragmentManager.m4862k0("SLifecycleFragmentImpl");
            if (c16803j2 == null || c16803j2.isRemoving()) {
                c16803j2 = new C16803j1();
                supportFragmentManager.m4873p().m5116e(c16803j2, "SLifecycleFragmentImpl").mo4964i();
            }
            weakHashMap.put(fragmentActivity, new WeakReference(c16803j2));
            return c16803j2;
        } catch (ClassCastException e10) {
            C3119f0.m13693a("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
            return null;
        }
    }

    @Override // p516oe.InterfaceC16795h
    /* JADX INFO: renamed from: d */
    public final <T extends C16792g> T mo84078d(String str, Class<T> cls) {
        return (T) this.f87154d.m84085a(str, cls);
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f87154d.m84094j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p516oe.InterfaceC16795h
    /* JADX INFO: renamed from: f */
    public final void mo84079f(String str, C16792g c16792g) {
        this.f87154d.m84086b(str, c16792g);
    }

    @Override // p516oe.InterfaceC16795h
    /* JADX INFO: renamed from: i */
    public final Activity mo84080i() {
        return getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f87154d.m84090f(i10, i11, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f87154d.m84087c(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f87154d.m84093i();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f87154d.m84089e();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f87154d.m84091g(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f87154d.m84088d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f87154d.m84092h();
    }
}
