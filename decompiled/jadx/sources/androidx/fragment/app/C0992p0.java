package androidx.fragment.app;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.C1061w;
import com.google.gson.C10591b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: androidx.fragment.app.p0 */
/* JADX INFO: loaded from: classes.dex */
public class C0992p0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList<Fragment> f4346a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public final HashMap<String, C0990o0> f4347b = new HashMap<>();

    /* JADX INFO: renamed from: c */
    public final HashMap<String, Bundle> f4348c = new HashMap<>();

    /* JADX INFO: renamed from: d */
    public C0982k0 f4349d;

    /* JADX INFO: renamed from: A */
    public void m5084A(C0982k0 c0982k0) {
        this.f4349d = c0982k0;
    }

    /* JADX INFO: renamed from: B */
    public Bundle m5085B(String str, Bundle bundle) {
        HashMap<String, Bundle> map = this.f4348c;
        return bundle != null ? map.put(str, bundle) : map.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public void m5086a(Fragment fragment) {
        if (this.f4346a.contains(fragment)) {
            C10591b.m61653a("Fragment already added: ", fragment);
            return;
        }
        synchronized (this.f4346a) {
            this.f4346a.add(fragment);
        }
        fragment.mAdded = true;
    }

    /* JADX INFO: renamed from: b */
    public void m5087b() {
        this.f4347b.values().removeAll(Collections.singleton(null));
    }

    /* JADX INFO: renamed from: c */
    public boolean m5088c(String str) {
        return this.f4347b.get(str) != null;
    }

    /* JADX INFO: renamed from: d */
    public void m5089d(int i10) {
        for (C0990o0 c0990o0 : this.f4347b.values()) {
            if (c0990o0 != null) {
                c0990o0.m5080t(i10);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m5090e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f4347b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (C0990o0 c0990o0 : this.f4347b.values()) {
                printWriter.print(str);
                if (c0990o0 != null) {
                    Fragment fragmentM5071k = c0990o0.m5071k();
                    printWriter.println(fragmentM5071k);
                    fragmentM5071k.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f4346a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = this.f4346a.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public Fragment m5091f(String str) {
        C0990o0 c0990o0 = this.f4347b.get(str);
        if (c0990o0 != null) {
            return c0990o0.m5071k();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public Fragment m5092g(int i10) {
        for (int size = this.f4346a.size() - 1; size >= 0; size--) {
            Fragment fragment = this.f4346a.get(size);
            if (fragment != null && fragment.mFragmentId == i10) {
                return fragment;
            }
        }
        for (C0990o0 c0990o0 : this.f4347b.values()) {
            if (c0990o0 != null) {
                Fragment fragmentM5071k = c0990o0.m5071k();
                if (fragmentM5071k.mFragmentId == i10) {
                    return fragmentM5071k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public Fragment m5093h(String str) {
        if (str != null) {
            for (int size = this.f4346a.size() - 1; size >= 0; size--) {
                Fragment fragment = this.f4346a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (C0990o0 c0990o0 : this.f4347b.values()) {
            if (c0990o0 != null) {
                Fragment fragmentM5071k = c0990o0.m5071k();
                if (str.equals(fragmentM5071k.mTag)) {
                    return fragmentM5071k;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public Fragment m5094i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (C0990o0 c0990o0 : this.f4347b.values()) {
            if (c0990o0 != null && (fragmentFindFragmentByWho = c0990o0.m5071k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public int m5095j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f4346a.indexOf(fragment);
        for (int i10 = iIndexOf - 1; i10 >= 0; i10--) {
            Fragment fragment2 = this.f4346a.get(i10);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f4346a.size()) {
                return -1;
            }
            Fragment fragment3 = this.f4346a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public List<C0990o0> m5096k() {
        ArrayList arrayList = new ArrayList();
        for (C0990o0 c0990o0 : this.f4347b.values()) {
            if (c0990o0 != null) {
                arrayList.add(c0990o0);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: l */
    public List<Fragment> m5097l() {
        ArrayList arrayList = new ArrayList();
        for (C0990o0 c0990o0 : this.f4347b.values()) {
            if (c0990o0 != null) {
                arrayList.add(c0990o0.m5071k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public HashMap<String, Bundle> m5098m() {
        return this.f4348c;
    }

    /* JADX INFO: renamed from: n */
    public C0990o0 m5099n(String str) {
        return this.f4347b.get(str);
    }

    /* JADX INFO: renamed from: o */
    public List<Fragment> m5100o() {
        ArrayList arrayList;
        if (this.f4346a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f4346a) {
            arrayList = new ArrayList(this.f4346a);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: p */
    public C0982k0 m5101p() {
        return this.f4349d;
    }

    /* JADX INFO: renamed from: q */
    public Bundle m5102q(String str) {
        return this.f4348c.get(str);
    }

    /* JADX INFO: renamed from: r */
    public void m5103r(C0990o0 c0990o0) {
        Fragment fragmentM5071k = c0990o0.m5071k();
        if (m5088c(fragmentM5071k.mWho)) {
            return;
        }
        this.f4347b.put(fragmentM5071k.mWho, c0990o0);
        if (fragmentM5071k.mRetainInstanceChangedWhileDetached) {
            boolean z10 = fragmentM5071k.mRetainInstance;
            C0982k0 c0982k0 = this.f4349d;
            if (z10) {
                c0982k0.m5051a(fragmentM5071k);
            } else {
                c0982k0.m5048R(fragmentM5071k);
            }
            fragmentM5071k.mRetainInstanceChangedWhileDetached = false;
        }
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentM5071k);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m5104s(C0990o0 c0990o0) {
        Fragment fragmentM5071k = c0990o0.m5071k();
        if (fragmentM5071k.mRetainInstance) {
            this.f4349d.m5048R(fragmentM5071k);
        }
        if (this.f4347b.get(fragmentM5071k.mWho) == c0990o0 && this.f4347b.put(fragmentM5071k.mWho, null) != null && FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentM5071k);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m5105t() {
        Iterator<Fragment> it = this.f4346a.iterator();
        while (it.hasNext()) {
            C0990o0 c0990o0 = this.f4347b.get(it.next().mWho);
            if (c0990o0 != null) {
                c0990o0.m5073m();
            }
        }
        for (C0990o0 c0990o1 : this.f4347b.values()) {
            if (c0990o1 != null) {
                c0990o1.m5073m();
                Fragment fragmentM5071k = c0990o1.m5071k();
                if (fragmentM5071k.mRemoving && !fragmentM5071k.isInBackStack()) {
                    if (fragmentM5071k.mBeingSaved && !this.f4348c.containsKey(fragmentM5071k.mWho)) {
                        m5085B(fragmentM5071k.mWho, c0990o1.m5078r());
                    }
                    m5104s(c0990o1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public void m5106u(Fragment fragment) {
        synchronized (this.f4346a) {
            this.f4346a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    /* JADX INFO: renamed from: v */
    public void m5107v() {
        this.f4347b.clear();
    }

    /* JADX INFO: renamed from: w */
    public void m5108w(List<String> list) {
        this.f4346a.clear();
        if (list != null) {
            for (String str : list) {
                Fragment fragmentM5091f = m5091f(str);
                if (fragmentM5091f == null) {
                    C1061w.m5370a("No instantiated fragment for (", str, ")");
                    return;
                }
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentM5091f);
                }
                m5086a(fragmentM5091f);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m5109x(HashMap<String, Bundle> map) {
        this.f4348c.clear();
        this.f4348c.putAll(map);
    }

    /* JADX INFO: renamed from: y */
    public ArrayList<String> m5110y() {
        ArrayList<String> arrayList = new ArrayList<>(this.f4347b.size());
        for (C0990o0 c0990o0 : this.f4347b.values()) {
            if (c0990o0 != null) {
                Fragment fragmentM5071k = c0990o0.m5071k();
                m5085B(fragmentM5071k.mWho, c0990o0.m5078r());
                arrayList.add(fragmentM5071k.mWho);
                if (FragmentManager.m4776L0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentM5071k + ": " + fragmentM5071k.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: z */
    public ArrayList<String> m5111z() {
        synchronized (this.f4346a) {
            try {
                if (this.f4346a.isEmpty()) {
                    return null;
                }
                ArrayList<String> arrayList = new ArrayList<>(this.f4346a.size());
                for (Fragment fragment : this.f4346a) {
                    arrayList.add(fragment.mWho);
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
