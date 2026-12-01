package com.google.android.gms.internal.ads;

import com.baidu.p055ar.C3119f0;
import com.google.android.gms.internal.ads.d95;
import com.google.android.gms.internal.ads.l95;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p278d8.C13026c;
import p614rp.C18248r0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l95<MessageT extends l95<MessageT, BuilderT>, BuilderT extends d95<MessageT, BuilderT>> extends k75<MessageT, BuilderT> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static final ConcurrentMap<Class<?>, Object> zzd = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzc = -1;
    protected ub5 zzt = ub5.m56498a();

    /* JADX INFO: renamed from: A */
    public static <T extends l95<T, ?>> T m52170A(T t10, c85 c85Var) throws ca5 {
        t85 t85Var = t85.f56896b;
        int i10 = o75.f53717a;
        T t11 = (T) m52171B(t10, c85Var, t85.f56897c);
        m52183d0(t11);
        return t11;
    }

    /* JADX INFO: renamed from: B */
    public static <T extends l95<T, ?>> T m52171B(T t10, c85 c85Var, t85 t85Var) throws ca5 {
        T t11 = (T) m52184e0(t10, c85Var, t85Var);
        m52183d0(t11);
        return t11;
    }

    /* JADX INFO: renamed from: C */
    public static <T extends l95<T, ?>> T m52172C(T t10, byte[] bArr) throws ca5 {
        int length = bArr.length;
        t85 t85Var = t85.f56896b;
        int i10 = o75.f53717a;
        T t11 = (T) m52182c0(t10, bArr, 0, length, t85.f56897c);
        m52183d0(t11);
        return t11;
    }

    /* JADX INFO: renamed from: D */
    public static <T extends l95<T, ?>> T m52173D(T t10, byte[] bArr, t85 t85Var) throws ca5 {
        T t11 = (T) m52182c0(t10, bArr, 0, bArr.length, t85Var);
        m52183d0(t11);
        return t11;
    }

    /* JADX INFO: renamed from: E */
    public static <T extends l95<T, ?>> T m52174E(T t10, InputStream inputStream) throws ca5 {
        i85 i85VarM50646f = i85.m50646f(inputStream, 4096);
        t85 t85Var = t85.f56896b;
        int i10 = o75.f53717a;
        T t11 = (T) m52192z(t10, i85VarM50646f, t85.f56897c);
        m52183d0(t11);
        return t11;
    }

    /* JADX INFO: renamed from: F */
    public static <T extends l95<T, ?>> T m52175F(T t10, InputStream inputStream, t85 t85Var) throws ca5 {
        T t11 = (T) m52192z(t10, i85.m50646f(inputStream, 4096), t85Var);
        m52183d0(t11);
        return t11;
    }

    /* JADX INFO: renamed from: T */
    public static <T extends l95<T, ?>> ya5<T> m52176T(Class<T> cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            m52177U(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            C18248r0.m88772a("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof ya5) {
            return (ya5) obj;
        }
        e95 e95Var = new e95((l95) obj);
        return concurrentMap.replace((Class<?>) cls, obj, e95Var) ? e95Var : (ya5) concurrentMap.get(cls);
    }

    /* JADX INFO: renamed from: U */
    public static <T extends l95> T m52177U(Class<T> cls) {
        ConcurrentMap<Class<?>, Object> concurrentMap = zzd;
        Object objM48137z = concurrentMap.get(cls);
        if (objM48137z == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                objM48137z = concurrentMap.get(cls);
            } catch (ClassNotFoundException e10) {
                C3119f0.m13693a("Class initialization cannot fail.", e10);
                return null;
            }
        }
        if (objM48137z == null) {
            objM48137z = ((d95) ((l95) ac5.m46169a(cls)).mo46167a0(k95.NEW_BUILDER, null, null)).m48137z();
            if (objM48137z == null) {
                C11759a0.m64510a();
                return null;
            }
            concurrentMap.put(cls, objM48137z);
        }
        return objM48137z instanceof l95 ? (T) objM48137z : (T) ((e95) objM48137z).m48641c();
    }

    /* JADX INFO: renamed from: V */
    public static <T extends l95<T, ?>> void m52178V(Class<T> cls, T t10) {
        t10.m52211q();
        zzd.put(cls, t10);
    }

    /* JADX INFO: renamed from: X */
    public static Object m52179X(ra5 ra5Var, String str, Object[] objArr) {
        return new cb5(ra5Var, str, objArr);
    }

    /* JADX INFO: renamed from: b0 */
    public static final <T extends l95<T, ?>> boolean m52181b0(T t10, boolean z10) {
        Object objMo46167a0 = t10.mo46167a0(k95.GET_MEMOIZED_IS_INITIALIZED, null, null);
        if (objMo46167a0 == null) {
            return true;
        }
        if (objMo46167a0 instanceof Byte) {
            byte bByteValue = ((Byte) objMo46167a0).byteValue();
            if (bByteValue == 1) {
                return true;
            }
            if (bByteValue == 0) {
                return false;
            }
        }
        boolean zMo50305e = ab5.m46159a().m46160b(t10.getClass()).mo50305e(t10);
        if (z10) {
            t10.mo46167a0(k95.SET_MEMOIZED_IS_INITIALIZED, true != zMo50305e ? null : t10, null);
        }
        return zMo50305e;
    }

    /* JADX INFO: renamed from: c0 */
    public static <T extends l95<T, ?>> T m52182c0(T t10, byte[] bArr, int i10, int i11, t85 t85Var) throws ca5 {
        if (i11 == 0) {
            return t10;
        }
        T t11 = (T) t10.m52198L();
        try {
            hb5 hb5VarM46160b = ab5.m46159a().m46160b(t11.getClass());
            hb5VarM46160b.mo50302b(t11, bArr, i10, i10 + i11, new p75(t85Var));
            hb5VarM46160b.mo50307g(t11);
            return t11;
        } catch (ca5 e10) {
            if (e10.m47706b()) {
                throw new ca5(e10);
            }
            throw e10;
        } catch (sb5 e11) {
            throw e11.m55614a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof ca5) {
                throw ((ca5) e12.getCause());
            }
            throw new ca5(e12);
        } catch (IndexOutOfBoundsException unused) {
            q75.m54621a("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    /* JADX INFO: renamed from: d0 */
    public static <T extends l95<T, ?>> T m52183d0(T t10) throws ca5 {
        if (t10 == null || t10.mo48126b()) {
            return t10;
        }
        throw t10.m51691m().m55614a();
    }

    /* JADX INFO: renamed from: e0 */
    public static <T extends l95<T, ?>> T m52184e0(T t10, c85 c85Var, t85 t85Var) throws ca5 {
        i85 i85VarMo46105z = c85Var.mo46105z();
        T t11 = (T) m52192z(t10, i85VarMo46105z, t85Var);
        i85VarMo46105z.mo48611l(0);
        return t11;
    }

    /* JADX INFO: renamed from: s */
    public static Object m52185s(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            C13026c.m70180a("Couldn't use Java reflection to implement protocol message reflection.", e10);
            return null;
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            C13026c.m70180a("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    public static t95 m52186t() {
        return m95.m52745h();
    }

    /* JADX INFO: renamed from: u */
    public static t95 m52187u(t95 t95Var) {
        int size = t95Var.size();
        return t95Var.mo46118d(size + size);
    }

    /* JADX INFO: renamed from: v */
    public static v95 m52188v() {
        return ja5.m51206j();
    }

    /* JADX INFO: renamed from: w */
    public static v95 m52189w(v95 v95Var) {
        int size = v95Var.size();
        return v95Var.mo46118d(size + size);
    }

    /* JADX INFO: renamed from: x */
    public static <E> w95<E> m52190x() {
        return bb5.m46904h();
    }

    /* JADX INFO: renamed from: y */
    public static <E> w95<E> m52191y(w95<E> w95Var) {
        int size = w95Var.size();
        return w95Var.mo46118d(size + size);
    }

    /* JADX INFO: renamed from: z */
    public static <T extends l95<T, ?>> T m52192z(T t10, i85 i85Var, t85 t85Var) throws ca5 {
        T t11 = (T) t10.m52198L();
        try {
            hb5 hb5VarM46160b = ab5.m46159a().m46160b(t11.getClass());
            hb5VarM46160b.mo50304d(t11, j85.m51137y(i85Var), t85Var);
            hb5VarM46160b.mo50307g(t11);
            return t11;
        } catch (ca5 e10) {
            if (e10.m47706b()) {
                throw new ca5(e10);
            }
            throw e10;
        } catch (sb5 e11) {
            throw e11.m55614a();
        } catch (IOException e12) {
            if (e12.getCause() instanceof ca5) {
                throw ((ca5) e12.getCause());
            }
            throw new ca5(e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof ca5) {
                throw ((ca5) e13.getCause());
            }
            throw e13;
        }
    }

    /* JADX INFO: renamed from: G */
    public final void m52193G(int i10) {
        this.zzq = i10;
    }

    /* JADX INFO: renamed from: H */
    public final void m52194H() {
        this.zzq = 0;
    }

    /* JADX INFO: renamed from: I */
    public final boolean m52195I() {
        return m52212r() == 0;
    }

    @Override // com.google.android.gms.internal.ads.sa5
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public final MessageT mo52208h() {
        return (MessageT) m52177U(getClass());
    }

    @Override // com.google.android.gms.internal.ads.ra5
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final BuilderT mo52157a() {
        return (BuilderT) mo46167a0(k95.NEW_BUILDER, null, null);
    }

    /* JADX INFO: renamed from: L */
    public final MessageT m52198L() {
        return (MessageT) mo46167a0(k95.NEW_MUTABLE_INSTANCE, null, null);
    }

    /* JADX INFO: renamed from: M */
    public final int m52199M() {
        return ab5.m46159a().m46160b(getClass()).mo50303c(this);
    }

    /* JADX INFO: renamed from: N */
    public final void m52200N() {
        ab5.m46159a().m46160b(getClass()).mo50307g(this);
        m52211q();
    }

    /* JADX INFO: renamed from: O */
    public final <Message2T extends l95<Message2T, Builder2T>, Builder2T extends d95<Message2T, Builder2T>> Builder2T m52201O() {
        return (Builder2T) mo46167a0(k95.NEW_BUILDER, null, null);
    }

    /* JADX INFO: renamed from: P */
    public final <Message2T extends l95<Message2T, Builder2T>, Builder2T extends d95<Message2T, Builder2T>> Builder2T m52202P(Message2T message2t) {
        Builder2T builder2t = (Builder2T) m52201O();
        builder2t.m48134w(message2t);
        return builder2t;
    }

    /* JADX INFO: renamed from: Q */
    public final BuilderT m52203Q() {
        BuilderT buildert = (BuilderT) mo46167a0(k95.NEW_BUILDER, null, null);
        buildert.m48134w(this);
        return buildert;
    }

    /* JADX INFO: renamed from: R */
    public final void m52204R() {
        mo51689k(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: S */
    public final Object m52205S() throws Exception {
        return mo46167a0(k95.BUILD_MESSAGE_INFO, null, null);
    }

    /* JADX INFO: renamed from: Z */
    public final int m52206Z(hb5<?> hb5Var) {
        if (hb5Var != null) {
            return hb5Var.mo50301a(this);
        }
        return ab5.m46159a().m46160b(getClass()).mo50301a(this);
    }

    /* JADX INFO: renamed from: a0 */
    public abstract Object mo46167a0(k95 k95Var, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.ads.sa5
    /* JADX INFO: renamed from: b */
    public final boolean mo48126b() {
        return m52181b0(this, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return ab5.m46159a().m46160b(getClass()).mo50309i(this, (l95) obj);
    }

    @Override // com.google.android.gms.internal.ads.ra5
    /* JADX INFO: renamed from: f */
    public void mo52158f(o85 o85Var) throws IOException {
        ab5.m46159a().m46160b(getClass()).mo50308h(this, p85.m54144n(o85Var));
    }

    @Override // com.google.android.gms.internal.ads.ra5
    /* JADX INFO: renamed from: g */
    public int mo52207g() {
        return mo51690l(null);
    }

    public int hashCode() {
        if (m52210p()) {
            return m52199M();
        }
        if (m52195I()) {
            m52193G(m52199M());
        }
        return m52212r();
    }

    @Override // com.google.android.gms.internal.ads.ra5
    /* JADX INFO: renamed from: i */
    public final ya5<MessageT> mo52209i() {
        return m52176T(getClass());
    }

    @Override // com.google.android.gms.internal.ads.k75
    /* JADX INFO: renamed from: j */
    public final int mo51688j() {
        return this.zzc & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.k75
    /* JADX INFO: renamed from: k */
    public void mo51689k(int i10) {
        if (i10 >= 0) {
            this.zzc = i10 | (this.zzc & Integer.MIN_VALUE);
        } else {
            qq2.m54794a(String.valueOf(i10).length() + 42, "serialized size must be non-negative, was ", i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.k75
    /* JADX INFO: renamed from: l */
    public int mo51690l(hb5 hb5Var) {
        if (m52210p()) {
            int iM52206Z = m52206Z(hb5Var);
            if (iM52206Z >= 0) {
                return iM52206Z;
            }
            qq2.m54794a(String.valueOf(iM52206Z).length() + 42, "serialized size must be non-negative, was ", iM52206Z);
            return 0;
        }
        if (mo51688j() != Integer.MAX_VALUE) {
            return mo51688j();
        }
        int iM52206Z2 = m52206Z(hb5Var);
        mo51689k(iM52206Z2);
        return iM52206Z2;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m52210p() {
        return this.zzc < 0;
    }

    /* JADX INFO: renamed from: q */
    public final void m52211q() {
        this.zzc &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: r */
    public final int m52212r() {
        return this.zzq;
    }

    public String toString() {
        return ta5.m56063a(this, super.toString());
    }
}
