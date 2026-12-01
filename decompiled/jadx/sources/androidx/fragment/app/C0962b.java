package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.AbstractC1035j;
import com.baidu.p057b.p058a.C3533o;
import java.io.PrintWriter;
import java.util.ArrayList;
import org.bouncycastle.math.C17283a;
import p614rp.C18229i;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.fragment.app.b */
/* JADX INFO: loaded from: classes.dex */
public final class C0962b extends AbstractC0994q0 implements FragmentManager.InterfaceC0953m {

    /* JADX INFO: renamed from: t */
    public final FragmentManager f4240t;

    /* JADX INFO: renamed from: u */
    public boolean f4241u;

    /* JADX INFO: renamed from: v */
    public int f4242v;

    /* JADX INFO: renamed from: w */
    public boolean f4243w;

    public C0962b(FragmentManager fragmentManager) {
        super(fragmentManager.m4895w0(), fragmentManager.m4901y0() != null ? fragmentManager.m4901y0().m4950f().getClassLoader() : null);
        this.f4242v = -1;
        this.f4243w = false;
        this.f4240t = fragmentManager;
    }

    /* JADX INFO: renamed from: A */
    public void m4956A(String str, PrintWriter printWriter, boolean z10) {
        String str2;
        if (z10) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f4360k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f4242v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f4241u);
            if (this.f4357h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f4357h));
            }
            if (this.f4353d != 0 || this.f4354e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4353d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4354e));
            }
            if (this.f4355f != 0 || this.f4356g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f4355f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f4356g));
            }
            if (this.f4361l != 0 || this.f4362m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4361l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f4362m);
            }
            if (this.f4363n != 0 || this.f4364o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f4363n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f4364o);
            }
        }
        if (this.f4352c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f4352c.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC0994q0.a aVar = this.f4352c.get(i10);
            switch (aVar.f4369a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f4369a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f4370b);
            if (z10) {
                if (aVar.f4372d != 0 || aVar.f4373e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4372d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4373e));
                }
                if (aVar.f4374f != 0 || aVar.f4375g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f4374f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f4375g));
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    public void m4957B() {
        int size = this.f4352c.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC0994q0.a aVar = this.f4352c.get(i10);
            Fragment fragment = aVar.f4370b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f4243w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f4357h);
                fragment.setSharedElementNames(this.f4365p, this.f4366q);
            }
            switch (aVar.f4369a) {
                case 1:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4884s1(fragment, false);
                    this.f4240t.m4858j(fragment);
                    break;
                case 2:
                default:
                    C3533o.m15302a("Unknown cmd: ", aVar.f4369a);
                    return;
                case 3:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4860j1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4806I0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4884s1(fragment, false);
                    this.f4240t.m4896w1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4900y(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4884s1(fragment, false);
                    this.f4240t.m4871o(fragment);
                    break;
                case 8:
                    this.f4240t.m4890u1(fragment);
                    break;
                case 9:
                    this.f4240t.m4890u1(null);
                    break;
                case 10:
                    this.f4240t.m4887t1(fragment, aVar.f4377i);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: C */
    public void m4958C() {
        for (int size = this.f4352c.size() - 1; size >= 0; size--) {
            AbstractC0994q0.a aVar = this.f4352c.get(size);
            Fragment fragment = aVar.f4370b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f4243w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.m4788o1(this.f4357h));
                fragment.setSharedElementNames(this.f4366q, this.f4365p);
            }
            switch (aVar.f4369a) {
                case 1:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4884s1(fragment, true);
                    this.f4240t.m4860j1(fragment);
                    break;
                case 2:
                default:
                    C3533o.m15302a("Unknown cmd: ", aVar.f4369a);
                    return;
                case 3:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4858j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4896w1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4884s1(fragment, true);
                    this.f4240t.m4806I0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4871o(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f4372d, aVar.f4373e, aVar.f4374f, aVar.f4375g);
                    this.f4240t.m4884s1(fragment, true);
                    this.f4240t.m4900y(fragment);
                    break;
                case 8:
                    this.f4240t.m4890u1(null);
                    break;
                case 9:
                    this.f4240t.m4890u1(fragment);
                    break;
                case 10:
                    this.f4240t.m4887t1(fragment, aVar.f4376h);
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    /* JADX INFO: renamed from: D */
    public Fragment m4959D(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i10 = 0;
        while (i10 < this.f4352c.size()) {
            AbstractC0994q0.a aVar = this.f4352c.get(i10);
            int i11 = aVar.f4369a;
            if (i11 == 1) {
                arrayList.add(aVar.f4370b);
            } else if (i11 == 2) {
                Fragment fragment3 = aVar.f4370b;
                int i12 = fragment3.mContainerId;
                boolean z10 = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.mContainerId == i12) {
                        if (fragment4 == fragment3) {
                            z10 = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.f4352c.add(i10, new AbstractC0994q0.a(9, fragment4, true));
                                i10++;
                                fragment2 = null;
                            }
                            AbstractC0994q0.a aVar2 = new AbstractC0994q0.a(3, fragment4, true);
                            aVar2.f4372d = aVar.f4372d;
                            aVar2.f4374f = aVar.f4374f;
                            aVar2.f4373e = aVar.f4373e;
                            aVar2.f4375g = aVar.f4375g;
                            this.f4352c.add(i10, aVar2);
                            arrayList.remove(fragment4);
                            i10++;
                        }
                    }
                }
                if (z10) {
                    this.f4352c.remove(i10);
                    i10--;
                } else {
                    aVar.f4369a = 1;
                    aVar.f4371c = true;
                    arrayList.add(fragment3);
                }
            } else if (i11 == 3 || i11 == 6) {
                arrayList.remove(aVar.f4370b);
                Fragment fragment5 = aVar.f4370b;
                if (fragment5 == fragment2) {
                    this.f4352c.add(i10, new AbstractC0994q0.a(9, fragment5));
                    i10++;
                    fragment2 = null;
                }
            } else if (i11 == 7) {
                arrayList.add(aVar.f4370b);
            } else if (i11 == 8) {
                this.f4352c.add(i10, new AbstractC0994q0.a(9, fragment2, true));
                aVar.f4371c = true;
                i10++;
                fragment2 = aVar.f4370b;
            }
            i10++;
        }
        return fragment2;
    }

    /* JADX INFO: renamed from: E */
    public String m4960E() {
        return this.f4360k;
    }

    /* JADX INFO: renamed from: F */
    public void m4961F() {
        if (this.f4368s != null) {
            for (int i10 = 0; i10 < this.f4368s.size(); i10++) {
                this.f4368s.get(i10).run();
            }
            this.f4368s = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX INFO: renamed from: G */
    public Fragment m4962G(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.f4352c.size() - 1; size >= 0; size--) {
            AbstractC0994q0.a aVar = this.f4352c.get(size);
            int i10 = aVar.f4369a;
            if (i10 == 1) {
                arrayList.remove(aVar.f4370b);
            } else if (i10 != 3) {
                switch (i10) {
                    case 6:
                        arrayList.add(aVar.f4370b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f4370b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f4370b;
                        break;
                    case 10:
                        aVar.f4377i = aVar.f4376h;
                        break;
                }
            } else {
                arrayList.add(aVar.f4370b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.InterfaceC0953m
    /* JADX INFO: renamed from: a */
    public boolean mo4940a(ArrayList<C0962b> arrayList, ArrayList<Boolean> arrayList2) {
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f4358i) {
            return true;
        }
        this.f4240t.m4855i(this);
        return true;
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: h */
    public int mo4963h() {
        return m4975y(false, true);
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: i */
    public int mo4964i() {
        return m4975y(true, true);
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: j */
    public void mo4965j() {
        m5119l();
        this.f4240t.m4846d0(this, false);
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: k */
    public void mo4966k() {
        m5119l();
        this.f4240t.m4846d0(this, true);
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: m */
    public void mo4967m(int i10, Fragment fragment, String str, int i11) {
        super.mo4967m(i10, fragment, str, i11);
        fragment.mFragmentManager = this.f4240t;
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: n */
    public AbstractC0994q0 mo4968n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f4240t) {
            return super.mo4968n(fragment);
        }
        C0959a.m4948a("Cannot hide Fragment attached to a different FragmentManager. Fragment ", fragment);
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: o */
    public boolean mo4969o() {
        return this.f4352c.isEmpty();
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: p */
    public AbstractC0994q0 mo4970p(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f4240t) {
            return super.mo4970p(fragment);
        }
        C0959a.m4948a("Cannot remove Fragment attached to a different FragmentManager. Fragment ", fragment);
        return null;
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: t */
    public AbstractC0994q0 mo4971t(Fragment fragment, AbstractC1035j.b bVar) {
        if (fragment.mFragmentManager != this.f4240t) {
            C18229i.m88596a("Cannot setMaxLifecycle for Fragment not attached to FragmentManager ", this.f4240t);
            return null;
        }
        if (bVar == AbstractC1035j.b.INITIALIZED && fragment.mState > -1) {
            C17283a.m84787a("Cannot set maximum Lifecycle to ", bVar, " after the Fragment has been created");
            return null;
        }
        if (bVar != AbstractC1035j.b.DESTROYED) {
            return super.mo4971t(fragment, bVar);
        }
        C17283a.m84787a("Cannot set maximum Lifecycle to ", bVar, ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
        return null;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f4242v >= 0) {
            sb2.append(" #");
            sb2.append(this.f4242v);
        }
        if (this.f4360k != null) {
            sb2.append(" ");
            sb2.append(this.f4360k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // androidx.fragment.app.AbstractC0994q0
    /* JADX INFO: renamed from: v */
    public AbstractC0994q0 mo4972v(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f4240t) {
            return super.mo4972v(fragment);
        }
        C0959a.m4948a("Cannot show Fragment attached to a different FragmentManager. Fragment ", fragment);
        return null;
    }

    /* JADX INFO: renamed from: w */
    public void m4973w(int i10) {
        if (this.f4358i) {
            if (FragmentManager.m4776L0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i10);
            }
            int size = this.f4352c.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC0994q0.a aVar = this.f4352c.get(i11);
                Fragment fragment = aVar.f4370b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i10;
                    if (FragmentManager.m4776L0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f4370b + " to " + aVar.f4370b.mBackStackNesting);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m4974x() {
        int size = this.f4352c.size() - 1;
        while (size >= 0) {
            AbstractC0994q0.a aVar = this.f4352c.get(size);
            if (aVar.f4371c) {
                if (aVar.f4369a == 8) {
                    aVar.f4371c = false;
                    this.f4352c.remove(size - 1);
                    size--;
                } else {
                    int i10 = aVar.f4370b.mContainerId;
                    aVar.f4369a = 2;
                    aVar.f4371c = false;
                    for (int i11 = size - 1; i11 >= 0; i11--) {
                        AbstractC0994q0.a aVar2 = this.f4352c.get(i11);
                        if (aVar2.f4371c && aVar2.f4370b.mContainerId == i10) {
                            this.f4352c.remove(i11);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* JADX INFO: renamed from: y */
    public int m4975y(boolean z10, boolean z11) {
        if (this.f4241u) {
            C18248r0.m88772a("commit already called");
            return 0;
        }
        if (FragmentManager.m4776L0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new C1006w0("FragmentManager"));
            m4976z("  ", printWriter);
            printWriter.close();
        }
        this.f4241u = true;
        if (this.f4358i) {
            this.f4242v = this.f4240t.m4867m();
        } else {
            this.f4242v = -1;
        }
        if (z11) {
            this.f4240t.m4840a0(this, z10);
        }
        return this.f4242v;
    }

    /* JADX INFO: renamed from: z */
    public void m4976z(String str, PrintWriter printWriter) {
        m4956A(str, printWriter, true);
    }
}
