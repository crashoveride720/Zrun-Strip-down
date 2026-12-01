package p634t5;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p278d8.C13026c;
import p743y0.C20363a;

/* JADX INFO: renamed from: t5.b */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18691b {

    /* JADX INFO: renamed from: a */
    public final C20363a<String, Method> f94996a;

    /* JADX INFO: renamed from: b */
    public final C20363a<String, Method> f94997b;

    /* JADX INFO: renamed from: c */
    public final C20363a<String, Class> f94998c;

    public AbstractC18691b(C20363a<String, Method> c20363a, C20363a<String, Method> c20363a2, C20363a<String, Class> c20363a3) {
        this.f94996a = c20363a;
        this.f94997b = c20363a2;
        this.f94998c = c20363a3;
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo90719A(byte[] bArr);

    /* JADX INFO: renamed from: B */
    public void m90720B(byte[] bArr, int i10) {
        mo90755w(i10);
        mo90719A(bArr);
    }

    /* JADX INFO: renamed from: C */
    public abstract void mo90721C(CharSequence charSequence);

    /* JADX INFO: renamed from: D */
    public void m90722D(CharSequence charSequence, int i10) {
        mo90755w(i10);
        mo90721C(charSequence);
    }

    /* JADX INFO: renamed from: E */
    public abstract void mo90723E(int i10);

    /* JADX INFO: renamed from: F */
    public void m90724F(int i10, int i11) {
        mo90755w(i11);
        mo90723E(i10);
    }

    /* JADX INFO: renamed from: G */
    public abstract void mo90725G(Parcelable parcelable);

    /* JADX INFO: renamed from: H */
    public void m90726H(Parcelable parcelable, int i10) {
        mo90755w(i10);
        mo90725G(parcelable);
    }

    /* JADX INFO: renamed from: I */
    public abstract void mo90727I(String str);

    /* JADX INFO: renamed from: J */
    public void m90728J(String str, int i10) {
        mo90755w(i10);
        mo90727I(str);
    }

    /* JADX INFO: renamed from: K */
    public <T extends InterfaceC18693d> void m90729K(T t10, AbstractC18691b abstractC18691b) {
        try {
            m90737e(t10.getClass()).invoke(null, t10, abstractC18691b);
        } catch (ClassNotFoundException e10) {
            C13026c.m70180a("VersionedParcel encountered ClassNotFoundException", e10);
        } catch (IllegalAccessException e11) {
            C13026c.m70180a("VersionedParcel encountered IllegalAccessException", e11);
        } catch (NoSuchMethodException e12) {
            C13026c.m70180a("VersionedParcel encountered NoSuchMethodException", e12);
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            C13026c.m70180a("VersionedParcel encountered InvocationTargetException", e13);
        }
    }

    /* JADX INFO: renamed from: L */
    public void m90730L(InterfaceC18693d interfaceC18693d) {
        if (interfaceC18693d == null) {
            mo90727I(null);
            return;
        }
        m90732N(interfaceC18693d);
        AbstractC18691b abstractC18691bMo90734b = mo90734b();
        m90729K(interfaceC18693d, abstractC18691bMo90734b);
        abstractC18691bMo90734b.mo90733a();
    }

    /* JADX INFO: renamed from: M */
    public void m90731M(InterfaceC18693d interfaceC18693d, int i10) {
        mo90755w(i10);
        m90730L(interfaceC18693d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: N */
    public final void m90732N(InterfaceC18693d interfaceC18693d) {
        try {
            mo90727I(m90735c(interfaceC18693d.getClass()).getName());
        } catch (ClassNotFoundException e10) {
            C13026c.m70180a(interfaceC18693d.getClass().getSimpleName().concat(" does not have a Parcelizer"), e10);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo90733a();

    /* JADX INFO: renamed from: b */
    public abstract AbstractC18691b mo90734b();

    /* JADX INFO: renamed from: c */
    public final Class m90735c(Class<? extends InterfaceC18693d> cls) throws ClassNotFoundException {
        Class cls2 = this.f94998c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f94998c.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: d */
    public final Method m90736d(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f94996a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC18691b.class.getClassLoader()).getDeclaredMethod("read", AbstractC18691b.class);
        this.f94996a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: e */
    public final Method m90737e(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f94997b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM90735c = m90735c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM90735c.getDeclaredMethod("write", cls, AbstractC18691b.class);
        this.f94997b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: f */
    public boolean m90738f() {
        return false;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo90739g();

    /* JADX INFO: renamed from: h */
    public boolean m90740h(boolean z10, int i10) {
        return !mo90745m(i10) ? z10 : mo90739g();
    }

    /* JADX INFO: renamed from: i */
    public abstract byte[] mo90741i();

    /* JADX INFO: renamed from: j */
    public byte[] m90742j(byte[] bArr, int i10) {
        return !mo90745m(i10) ? bArr : mo90741i();
    }

    /* JADX INFO: renamed from: k */
    public abstract CharSequence mo90743k();

    /* JADX INFO: renamed from: l */
    public CharSequence m90744l(CharSequence charSequence, int i10) {
        return !mo90745m(i10) ? charSequence : mo90743k();
    }

    /* JADX INFO: renamed from: m */
    public abstract boolean mo90745m(int i10);

    /* JADX INFO: renamed from: n */
    public <T extends InterfaceC18693d> T m90746n(String str, AbstractC18691b abstractC18691b) {
        try {
            return (T) m90736d(str).invoke(null, abstractC18691b);
        } catch (ClassNotFoundException e10) {
            C13026c.m70180a("VersionedParcel encountered ClassNotFoundException", e10);
            return null;
        } catch (IllegalAccessException e11) {
            C13026c.m70180a("VersionedParcel encountered IllegalAccessException", e11);
            return null;
        } catch (NoSuchMethodException e12) {
            C13026c.m70180a("VersionedParcel encountered NoSuchMethodException", e12);
            return null;
        } catch (InvocationTargetException e13) {
            if (e13.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e13.getCause());
            }
            C13026c.m70180a("VersionedParcel encountered InvocationTargetException", e13);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    public abstract int mo90747o();

    /* JADX INFO: renamed from: p */
    public int m90748p(int i10, int i11) {
        return !mo90745m(i11) ? i10 : mo90747o();
    }

    /* JADX INFO: renamed from: q */
    public abstract <T extends Parcelable> T mo90749q();

    /* JADX INFO: renamed from: r */
    public <T extends Parcelable> T m90750r(T t10, int i10) {
        return !mo90745m(i10) ? t10 : (T) mo90749q();
    }

    /* JADX INFO: renamed from: s */
    public abstract String mo90751s();

    /* JADX INFO: renamed from: t */
    public String m90752t(String str, int i10) {
        return !mo90745m(i10) ? str : mo90751s();
    }

    /* JADX INFO: renamed from: u */
    public <T extends InterfaceC18693d> T m90753u() {
        String strMo90751s = mo90751s();
        if (strMo90751s == null) {
            return null;
        }
        return (T) m90746n(strMo90751s, mo90734b());
    }

    /* JADX INFO: renamed from: v */
    public <T extends InterfaceC18693d> T m90754v(T t10, int i10) {
        return !mo90745m(i10) ? t10 : (T) m90753u();
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo90755w(int i10);

    /* JADX INFO: renamed from: x */
    public void m90756x(boolean z10, boolean z11) {
    }

    /* JADX INFO: renamed from: y */
    public abstract void mo90757y(boolean z10);

    /* JADX INFO: renamed from: z */
    public void m90758z(boolean z10, int i10) {
        mo90755w(i10);
        mo90757y(z10);
    }
}
