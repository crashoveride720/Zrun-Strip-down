package com.google.android.gms.internal.consent_sdk;

import com.baidu.p055ar.C3119f0;
import com.google.android.gms.internal.consent_sdk.AbstractC10233yf;
import com.google.android.gms.internal.consent_sdk.C10173vf;
import com.google.gson.C10590a;
import com.umeng.analytics.pro.C11759a0;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p278d8.C13026c;

/* JADX INFO: renamed from: com.google.android.gms.internal.consent_sdk.yf */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10233yf<MessageType extends AbstractC10233yf<MessageType, BuilderType>, BuilderType extends C10173vf<MessageType, BuilderType>> extends AbstractC9952ke<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected C9814di zzc = C9814di.m58960c();

    /* JADX INFO: renamed from: i */
    public static final boolean m59473i(AbstractC10233yf abstractC10233yf, boolean z10) {
        byte bByteValue = ((Byte) abstractC10233yf.mo58869h(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo59026g = C9935jh.m59134a().m59135b(abstractC10233yf.getClass()).mo59026g(abstractC10233yf);
        if (z10) {
            abstractC10233yf.mo58869h(2, true != zMo59026g ? null : abstractC10233yf, null);
        }
        return zMo59026g;
    }

    /* JADX INFO: renamed from: l */
    public static AbstractC10233yf m59474l(Class cls) {
        Map map = zzb;
        AbstractC10233yf abstractC10233yf = (AbstractC10233yf) map.get(cls);
        if (abstractC10233yf == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC10233yf = (AbstractC10233yf) map.get(cls);
            } catch (ClassNotFoundException e10) {
                C3119f0.m13693a("Class initialization cannot fail.", e10);
                return null;
            }
        }
        if (abstractC10233yf != null) {
            return abstractC10233yf;
        }
        AbstractC10233yf abstractC10233yf2 = (AbstractC10233yf) ((AbstractC10233yf) C9936ji.m59150j(cls)).mo58869h(6, null, null);
        if (abstractC10233yf2 != null) {
            map.put(cls, abstractC10233yf2);
            return abstractC10233yf2;
        }
        C11759a0.m64510a();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static InterfaceC9791cg m59475o() {
        return C10253zf.m59499h();
    }

    /* JADX INFO: renamed from: p */
    public static InterfaceC9812dg m59476p() {
        return C9955kh.m59176g();
    }

    /* JADX INFO: renamed from: q */
    public static Object m59477q(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: r */
    public static Object m59478r(InterfaceC9792ch interfaceC9792ch, String str, Object[] objArr) {
        return new C9975lh(interfaceC9792ch, str, objArr);
    }

    /* JADX INFO: renamed from: u */
    public static void m59479u(Class cls, AbstractC10233yf abstractC10233yf) {
        abstractC10233yf.m59487t();
        zzb.put(cls, abstractC10233yf);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9813dh
    /* JADX INFO: renamed from: K0 */
    public final /* synthetic */ InterfaceC9792ch mo58958K0() {
        return (AbstractC10233yf) mo58869h(6, null, null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9792ch
    /* JADX INFO: renamed from: O0 */
    public final int mo58938O0() {
        if (m59481f()) {
            int iM59482g = m59482g(null);
            if (iM59482g >= 0) {
                return iM59482g;
            }
            C10590a.m61652a("serialized size must be non-negative, was ", iM59482g);
            return 0;
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iM59482g2 = m59482g(null);
        if (iM59482g2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iM59482g2;
            return iM59482g2;
        }
        C10590a.m61652a("serialized size must be non-negative, was ", iM59482g2);
        return 0;
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9813dh
    /* JADX INFO: renamed from: P0 */
    public final boolean mo58959P0() {
        return m59473i(this, true);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9792ch
    /* JADX INFO: renamed from: a */
    public final void mo58939a(AbstractC9853ff abstractC9853ff) throws IOException {
        C9935jh.m59134a().m59135b(getClass()).mo59025f(this, C9874gf.m59061K(abstractC9853ff));
    }

    @Override // com.google.android.gms.internal.consent_sdk.AbstractC9952ke
    /* JADX INFO: renamed from: c */
    public final int mo59175c(InterfaceC10015nh interfaceC10015nh) {
        if (m59481f()) {
            int iMo59020a = interfaceC10015nh.mo59020a(this);
            if (iMo59020a >= 0) {
                return iMo59020a;
            }
            C10590a.m61652a("serialized size must be non-negative, was ", iMo59020a);
            return 0;
        }
        int i10 = this.zzd & Integer.MAX_VALUE;
        if (i10 != Integer.MAX_VALUE) {
            return i10;
        }
        int iMo59020a2 = interfaceC10015nh.mo59020a(this);
        if (iMo59020a2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iMo59020a2;
            return iMo59020a2;
        }
        C10590a.m61652a("serialized size must be non-negative, was ", iMo59020a2);
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m59480d(int i10) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return C9935jh.m59134a().m59135b(getClass()).mo59024e(this, (AbstractC10233yf) obj);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m59481f() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m59482g(InterfaceC10015nh interfaceC10015nh) {
        return C9935jh.m59134a().m59135b(getClass()).mo59020a(this);
    }

    /* JADX INFO: renamed from: h */
    public abstract Object mo58869h(int i10, Object obj, Object obj2);

    public final int hashCode() {
        if (m59481f()) {
            return m59483j();
        }
        int i10 = this.zza;
        if (i10 != 0) {
            return i10;
        }
        int iM59483j = m59483j();
        this.zza = iM59483j;
        return iM59483j;
    }

    /* JADX INFO: renamed from: j */
    public final int m59483j() {
        return C9935jh.m59134a().m59135b(getClass()).mo59021b(this);
    }

    /* JADX INFO: renamed from: k */
    public final C10173vf m59484k() {
        return (C10173vf) mo58869h(5, null, null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.InterfaceC9792ch
    /* JADX INFO: renamed from: m */
    public final /* synthetic */ InterfaceC9771bh mo58940m() {
        return (C10173vf) mo58869h(5, null, null);
    }

    /* JADX INFO: renamed from: n */
    public final AbstractC10233yf m59485n() {
        return (AbstractC10233yf) mo58869h(4, null, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m59486s() {
        C9935jh.m59134a().m59135b(getClass()).mo59023d(this);
        m59487t();
    }

    /* JADX INFO: renamed from: t */
    public final void m59487t() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final String toString() {
        return C9834eh.m58989a(this, super.toString());
    }
}
