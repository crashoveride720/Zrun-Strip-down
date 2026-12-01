package mp;

import com.baidu.p055ar.C2968b0;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.reflect.C15548n;
import kotlin.reflect.InterfaceC15538d;
import kotlin.reflect.InterfaceC15539e;
import kotlin.reflect.InterfaceC15546l;
import kotlin.reflect.InterfaceC15547m;
import kp.InterfaceC15559f;
import p399ip.C14684k;
import p614rp.C18230i0;

/* JADX INFO: renamed from: mp.c2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16260c2 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC15559f[] f85430a = new InterfaceC15559f[0];

    /* JADX INFO: renamed from: a */
    public static final Set<String> m82225a(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        if (interfaceC15559f instanceof InterfaceC16312n) {
            return ((InterfaceC16312n) interfaceC15559f).mo79993a();
        }
        HashSet hashSet = new HashSet(interfaceC15559f.mo79986e());
        int iMo79986e = interfaceC15559f.mo79986e();
        for (int i10 = 0; i10 < iMo79986e; i10++) {
            hashSet.add(interfaceC15559f.mo79987f(i10));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC15559f[] m82226b(List<? extends InterfaceC15559f> list) {
        InterfaceC15559f[] interfaceC15559fArr;
        List<? extends InterfaceC15559f> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            list = null;
        }
        return (list == null || (interfaceC15559fArr = (InterfaceC15559f[]) list.toArray(new InterfaceC15559f[0])) == null) ? f85430a : interfaceC15559fArr;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC15538d<Object> m82227c(InterfaceC15546l interfaceC15546l) {
        interfaceC15546l.getClass();
        InterfaceC15539e interfaceC15539eMo79933e = interfaceC15546l.mo79933e();
        if (interfaceC15539eMo79933e instanceof InterfaceC15538d) {
            return (InterfaceC15538d) interfaceC15539eMo79933e;
        }
        if (!(interfaceC15539eMo79933e instanceof InterfaceC15547m)) {
            C2968b0.m13077a("Only KClass supported as classifier, got ", interfaceC15539eMo79933e);
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + interfaceC15539eMo79933e + " from generic non-reified function. Such functionality cannot be supported because " + interfaceC15539eMo79933e + " is erased, either specify serializer explicitly or make calling function inline with reified " + interfaceC15539eMo79933e + '.');
    }

    /* JADX INFO: renamed from: d */
    public static final String m82228d(String str) {
        str.getClass();
        return "Serializer for class '" + str + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }

    /* JADX INFO: renamed from: e */
    public static final String m82229e(InterfaceC15538d<?> interfaceC15538d) {
        interfaceC15538d.getClass();
        String strMo79884h = interfaceC15538d.mo79884h();
        if (strMo79884h == null) {
            strMo79884h = "<local class name not available>";
        }
        return m82228d(strMo79884h);
    }

    /* JADX INFO: renamed from: f */
    public static final Void m82230f(InterfaceC15538d<?> interfaceC15538d) {
        interfaceC15538d.getClass();
        throw new C14684k(m82229e(interfaceC15538d));
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC15546l m82231g(C15548n c15548n) {
        c15548n.getClass();
        InterfaceC15546l interfaceC15546lM79956c = c15548n.m79956c();
        if (interfaceC15546lM79956c != null) {
            return interfaceC15546lM79956c;
        }
        C18230i0.m88597a("Star projections in type arguments are not allowed, but had ", c15548n.m79956c());
        return null;
    }
}
