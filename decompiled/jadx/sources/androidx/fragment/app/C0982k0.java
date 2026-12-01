package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC1062w0;
import androidx.lifecycle.C1015a1;
import androidx.lifecycle.C1068z0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.fragment.app.k0 */
/* JADX INFO: loaded from: classes.dex */
public final class C0982k0 extends AbstractC1062w0 {

    /* JADX INFO: renamed from: y */
    public static final C1068z0.c f4321y = new a();

    /* JADX INFO: renamed from: u */
    public final boolean f4325u;

    /* JADX INFO: renamed from: r */
    public final HashMap<String, Fragment> f4322r = new HashMap<>();

    /* JADX INFO: renamed from: s */
    public final HashMap<String, C0982k0> f4323s = new HashMap<>();

    /* JADX INFO: renamed from: t */
    public final HashMap<String, C1015a1> f4324t = new HashMap<>();

    /* JADX INFO: renamed from: v */
    public boolean f4326v = false;

    /* JADX INFO: renamed from: w */
    public boolean f4327w = false;

    /* JADX INFO: renamed from: x */
    public boolean f4328x = false;

    /* JADX INFO: renamed from: androidx.fragment.app.k0$a */
    public class a implements C1068z0.c {
        @Override // androidx.lifecycle.C1068z0.c
        public <T extends AbstractC1062w0> T create(Class<T> cls) {
            return new C0982k0(true);
        }
    }

    public C0982k0(boolean z10) {
        this.f4325u = z10;
    }

    /* JADX INFO: renamed from: g */
    public static C0982k0 m5044g(C1015a1 c1015a1) {
        return (C0982k0) new C1068z0(c1015a1, f4321y).m5379a(C0982k0.class);
    }

    /* JADX INFO: renamed from: O */
    public Collection<Fragment> m5045O() {
        return new ArrayList(this.f4322r.values());
    }

    /* JADX INFO: renamed from: P */
    public C1015a1 m5046P(Fragment fragment) {
        C1015a1 c1015a1 = this.f4324t.get(fragment.mWho);
        if (c1015a1 != null) {
            return c1015a1;
        }
        C1015a1 c1015a2 = new C1015a1();
        this.f4324t.put(fragment.mWho, c1015a2);
        return c1015a2;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m5047Q() {
        return this.f4326v;
    }

    /* JADX INFO: renamed from: R */
    public void m5048R(Fragment fragment) {
        if (this.f4328x) {
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f4322r.remove(fragment.mWho) == null || !FragmentManager.m4776L0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    /* JADX INFO: renamed from: S */
    public void m5049S(boolean z10) {
        this.f4328x = z10;
    }

    /* JADX INFO: renamed from: T */
    public boolean m5050T(Fragment fragment) {
        if (this.f4322r.containsKey(fragment.mWho)) {
            return this.f4325u ? this.f4326v : !this.f4327w;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m5051a(Fragment fragment) {
        if (this.f4328x) {
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f4322r.containsKey(fragment.mWho)) {
                return;
            }
            this.f4322r.put(fragment.mWho, fragment);
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5052b(Fragment fragment, boolean z10) {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        m5054d(fragment.mWho, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m5053c(String str, boolean z10) {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m5054d(str, z10);
    }

    /* JADX INFO: renamed from: d */
    public final void m5054d(String str, boolean z10) {
        C0982k0 c0982k0 = this.f4323s.get(str);
        if (c0982k0 != null) {
            if (z10) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c0982k0.f4323s.keySet());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    c0982k0.m5053c((String) it.next(), true);
                }
            }
            c0982k0.onCleared();
            this.f4323s.remove(str);
        }
        C1015a1 c1015a1 = this.f4324t.get(str);
        if (c1015a1 != null) {
            c1015a1.m5248a();
            this.f4324t.remove(str);
        }
    }

    /* JADX INFO: renamed from: e */
    public Fragment m5055e(String str) {
        return this.f4322r.get(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0982k0.class == obj.getClass()) {
            C0982k0 c0982k0 = (C0982k0) obj;
            if (this.f4322r.equals(c0982k0.f4322r) && this.f4323s.equals(c0982k0.f4323s) && this.f4324t.equals(c0982k0.f4324t)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public C0982k0 m5056f(Fragment fragment) {
        C0982k0 c0982k0 = this.f4323s.get(fragment.mWho);
        if (c0982k0 != null) {
            return c0982k0;
        }
        C0982k0 c0982k1 = new C0982k0(this.f4325u);
        this.f4323s.put(fragment.mWho, c0982k1);
        return c0982k1;
    }

    public int hashCode() {
        return (((this.f4322r.hashCode() * 31) + this.f4323s.hashCode()) * 31) + this.f4324t.hashCode();
    }

    @Override // androidx.lifecycle.AbstractC1062w0
    public void onCleared() {
        if (FragmentManager.m4776L0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f4326v = true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.f4322r.values().iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f4323s.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.f4324t.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
