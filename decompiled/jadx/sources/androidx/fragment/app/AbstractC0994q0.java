package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC1035j;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import p403j2.C14721c;
import p490n6.C16412h0;
import p588qo.C17791b;
import p614rp.C18248r0;

/* JADX INFO: renamed from: androidx.fragment.app.q0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0994q0 {

    /* JADX INFO: renamed from: a */
    public final C1011z f4350a;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f4351b;

    /* JADX INFO: renamed from: d */
    public int f4353d;

    /* JADX INFO: renamed from: e */
    public int f4354e;

    /* JADX INFO: renamed from: f */
    public int f4355f;

    /* JADX INFO: renamed from: g */
    public int f4356g;

    /* JADX INFO: renamed from: h */
    public int f4357h;

    /* JADX INFO: renamed from: i */
    public boolean f4358i;

    /* JADX INFO: renamed from: k */
    public String f4360k;

    /* JADX INFO: renamed from: l */
    public int f4361l;

    /* JADX INFO: renamed from: m */
    public CharSequence f4362m;

    /* JADX INFO: renamed from: n */
    public int f4363n;

    /* JADX INFO: renamed from: o */
    public CharSequence f4364o;

    /* JADX INFO: renamed from: p */
    public ArrayList<String> f4365p;

    /* JADX INFO: renamed from: q */
    public ArrayList<String> f4366q;

    /* JADX INFO: renamed from: s */
    public ArrayList<Runnable> f4368s;

    /* JADX INFO: renamed from: c */
    public ArrayList<a> f4352c = new ArrayList<>();

    /* JADX INFO: renamed from: j */
    public boolean f4359j = true;

    /* JADX INFO: renamed from: r */
    public boolean f4367r = false;

    public AbstractC0994q0(C1011z c1011z, ClassLoader classLoader) {
        this.f4350a = c1011z;
        this.f4351b = classLoader;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC0994q0 m5113b(int i10, Fragment fragment) {
        mo4967m(i10, fragment, null, 1);
        return this;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC0994q0 m5114c(int i10, Fragment fragment, String str) {
        mo4967m(i10, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC0994q0 m5115d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        fragment.mInDynamicContainer = true;
        return m5114c(viewGroup.getId(), fragment, str);
    }

    /* JADX INFO: renamed from: e */
    public AbstractC0994q0 m5116e(Fragment fragment, String str) {
        mo4967m(0, fragment, str, 1);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public void m5117f(a aVar) {
        this.f4352c.add(aVar);
        aVar.f4372d = this.f4353d;
        aVar.f4373e = this.f4354e;
        aVar.f4374f = this.f4355f;
        aVar.f4375g = this.f4356g;
    }

    /* JADX INFO: renamed from: g */
    public AbstractC0994q0 m5118g(String str) {
        if (!this.f4359j) {
            C18248r0.m88772a("This FragmentTransaction is not allowed to be added to the back stack.");
            return null;
        }
        this.f4358i = true;
        this.f4360k = str;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public abstract int mo4963h();

    /* JADX INFO: renamed from: i */
    public abstract int mo4964i();

    /* JADX INFO: renamed from: j */
    public abstract void mo4965j();

    /* JADX INFO: renamed from: k */
    public abstract void mo4966k();

    /* JADX INFO: renamed from: l */
    public AbstractC0994q0 m5119l() {
        if (this.f4358i) {
            C18248r0.m88772a("This transaction is already being added to the back stack");
            return null;
        }
        this.f4359j = false;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public void mo4967m(int i10, Fragment fragment, String str, int i11) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            C14721c.m76439e(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            C17791b.m87018a("Fragment ", cls.getCanonicalName(), " must be a public static class to be  properly recreated from instance state.");
            return;
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb2 = new StringBuilder("Can't change tag of fragment ");
                sb2.append(fragment);
                String str4 = fragment.mTag;
                sb2.append(": was ");
                sb2.append(str4);
                sb2.append(" now ");
                sb2.append(str);
                throw new IllegalStateException(sb2.toString());
            }
            fragment.mTag = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                C0989o.m5060a("Can't add fragment ", fragment, " with tag ", str, " to container view with no id");
                return;
            }
            int i12 = fragment.mFragmentId;
            if (i12 != 0 && i12 != i10) {
                StringBuilder sb3 = new StringBuilder("Can't change container ID of fragment ");
                sb3.append(fragment);
                int i13 = fragment.mFragmentId;
                sb3.append(": was ");
                sb3.append(i13);
                sb3.append(" now ");
                sb3.append(i10);
                throw new IllegalStateException(sb3.toString());
            }
            fragment.mFragmentId = i10;
            fragment.mContainerId = i10;
        }
        m5117f(new a(i11, fragment));
    }

    /* JADX INFO: renamed from: n */
    public AbstractC0994q0 mo4968n(Fragment fragment) {
        m5117f(new a(4, fragment));
        return this;
    }

    /* JADX INFO: renamed from: o */
    public abstract boolean mo4969o();

    /* JADX INFO: renamed from: p */
    public AbstractC0994q0 mo4970p(Fragment fragment) {
        m5117f(new a(3, fragment));
        return this;
    }

    /* JADX INFO: renamed from: q */
    public AbstractC0994q0 m5120q(int i10, Fragment fragment) {
        return m5121r(i10, fragment, null);
    }

    /* JADX INFO: renamed from: r */
    public AbstractC0994q0 m5121r(int i10, Fragment fragment, String str) {
        if (i10 != 0) {
            mo4967m(i10, fragment, str, 2);
            return this;
        }
        C16412h0.m82600a("Must use non-zero containerViewId");
        return null;
    }

    /* JADX INFO: renamed from: s */
    public AbstractC0994q0 m5122s(boolean z10, Runnable runnable) {
        if (!z10) {
            m5119l();
        }
        if (this.f4368s == null) {
            this.f4368s = new ArrayList<>();
        }
        this.f4368s.add(runnable);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AbstractC0994q0 mo4971t(Fragment fragment, AbstractC1035j.b bVar) {
        m5117f(new a(10, fragment, bVar));
        return this;
    }

    /* JADX INFO: renamed from: u */
    public AbstractC0994q0 m5123u(boolean z10) {
        this.f4367r = z10;
        return this;
    }

    /* JADX INFO: renamed from: v */
    public AbstractC0994q0 mo4972v(Fragment fragment) {
        m5117f(new a(5, fragment));
        return this;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.q0$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f4369a;

        /* JADX INFO: renamed from: b */
        public Fragment f4370b;

        /* JADX INFO: renamed from: c */
        public boolean f4371c;

        /* JADX INFO: renamed from: d */
        public int f4372d;

        /* JADX INFO: renamed from: e */
        public int f4373e;

        /* JADX INFO: renamed from: f */
        public int f4374f;

        /* JADX INFO: renamed from: g */
        public int f4375g;

        /* JADX INFO: renamed from: h */
        public AbstractC1035j.b f4376h;

        /* JADX INFO: renamed from: i */
        public AbstractC1035j.b f4377i;

        public a(int i10, Fragment fragment) {
            this.f4369a = i10;
            this.f4370b = fragment;
            this.f4371c = false;
            AbstractC1035j.b bVar = AbstractC1035j.b.RESUMED;
            this.f4376h = bVar;
            this.f4377i = bVar;
        }

        public a() {
        }

        public a(int i10, Fragment fragment, boolean z10) {
            this.f4369a = i10;
            this.f4370b = fragment;
            this.f4371c = z10;
            AbstractC1035j.b bVar = AbstractC1035j.b.RESUMED;
            this.f4376h = bVar;
            this.f4377i = bVar;
        }

        public a(int i10, Fragment fragment, AbstractC1035j.b bVar) {
            this.f4369a = i10;
            this.f4370b = fragment;
            this.f4371c = false;
            this.f4376h = fragment.mMaxState;
            this.f4377i = bVar;
        }
    }
}
