package p528op;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15565l;
import kp.AbstractC15566m;
import kp.InterfaceC15559f;
import no.InterfaceC16556a;
import np.AbstractC16581b;
import np.C16600k0;
import np.InterfaceC16580a0;
import np.InterfaceC16582b0;
import np.InterfaceC16611v;
import p399ip.C14684k;
import p765yn.C20771a0;
import p765yn.C20795m0;

/* JADX INFO: renamed from: op.w */
/* JADX INFO: loaded from: classes5.dex */
public final class C17043w {

    /* JADX INFO: renamed from: a */
    public static final C17030n.a<Map<String, Integer>> f87665a = new C17030n.a<>();

    /* JADX INFO: renamed from: b */
    public static final C17030n.a<String[]> f87666b = new C17030n.a<>();

    /* JADX INFO: renamed from: a */
    public static Map m84631a(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b) {
        return m84632b(interfaceC15559f, abstractC16581b);
    }

    /* JADX INFO: renamed from: b */
    public static final Map<String, Integer> m84632b(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zM84634d = m84634d(abstractC16581b, interfaceC15559f);
        m84643m(interfaceC15559f, abstractC16581b);
        int iMo79986e = interfaceC15559f.mo79986e();
        for (int i10 = 0; i10 < iMo79986e; i10++) {
            List<Annotation> listMo79988g = interfaceC15559f.mo79988g(i10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo79988g) {
                if (obj instanceof InterfaceC16580a0) {
                    arrayList.add(obj);
                }
            }
            InterfaceC16580a0 interfaceC16580a0 = (InterfaceC16580a0) C20771a0.m97553s0(arrayList);
            if (interfaceC16580a0 != null && (strArrNames = interfaceC16580a0.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zM84634d) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        lowerCase2.getClass();
                    }
                    m84633c(linkedHashMap, interfaceC15559f, lowerCase2, i10);
                }
            }
            if (zM84634d) {
                lowerCase = interfaceC15559f.mo79987f(i10).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                m84633c(linkedHashMap, interfaceC15559f, lowerCase, i10);
            }
        }
        return linkedHashMap.isEmpty() ? C20795m0.m97642h() : linkedHashMap;
    }

    /* JADX INFO: renamed from: c */
    public static final void m84633c(Map<String, Integer> map, InterfaceC15559f interfaceC15559f, String str, int i10) {
        String str2 = C15526s.m79938b(interfaceC15559f.mo79985d(), AbstractC15565l.b.f83417a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        throw new C17040t("The suggested name '" + str + "' for " + str2 + ' ' + interfaceC15559f.mo79987f(i10) + " is already one of the names for " + str2 + ' ' + interfaceC15559f.mo79987f(((Number) C20795m0.m97643i(map, str)).intValue()) + " in " + interfaceC15559f);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m84634d(AbstractC16581b abstractC16581b, InterfaceC15559f interfaceC15559f) {
        return abstractC16581b.m83165c().m83206h() && C15526s.m79938b(interfaceC15559f.mo79985d(), AbstractC15565l.b.f83417a);
    }

    /* JADX INFO: renamed from: e */
    public static final Map<String, Integer> m84635e(final AbstractC16581b abstractC16581b, final InterfaceC15559f interfaceC15559f) {
        abstractC16581b.getClass();
        interfaceC15559f.getClass();
        return (Map) C16600k0.m83227a(abstractC16581b).m84602b(interfaceC15559f, f87665a, new InterfaceC16556a() { // from class: op.v
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return C17043w.m84631a(interfaceC15559f, abstractC16581b);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public static final C17030n.a<Map<String, Integer>> m84636f() {
        return f87665a;
    }

    /* JADX INFO: renamed from: g */
    public static final String m84637g(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b, int i10) {
        interfaceC15559f.getClass();
        abstractC16581b.getClass();
        m84643m(interfaceC15559f, abstractC16581b);
        return interfaceC15559f.mo79987f(i10);
    }

    /* JADX INFO: renamed from: h */
    public static final int m84638h(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b, String str) {
        interfaceC15559f.getClass();
        abstractC16581b.getClass();
        str.getClass();
        if (m84634d(abstractC16581b, interfaceC15559f)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return m84641k(interfaceC15559f, abstractC16581b, lowerCase);
        }
        m84643m(interfaceC15559f, abstractC16581b);
        int iMo79984c = interfaceC15559f.mo79984c(str);
        return (iMo79984c == -3 && abstractC16581b.m83165c().m83213o()) ? m84641k(interfaceC15559f, abstractC16581b, str) : iMo79984c;
    }

    /* JADX INFO: renamed from: i */
    public static final int m84639i(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b, String str, String str2) {
        interfaceC15559f.getClass();
        abstractC16581b.getClass();
        str.getClass();
        str2.getClass();
        int iM84638h = m84638h(interfaceC15559f, abstractC16581b, str);
        if (iM84638h != -3) {
            return iM84638h;
        }
        throw new C14684k(interfaceC15559f.mo79990i() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ int m84640j(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        return m84639i(interfaceC15559f, abstractC16581b, str, str2);
    }

    /* JADX INFO: renamed from: k */
    public static final int m84641k(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b, String str) {
        Integer num = m84635e(abstractC16581b, interfaceC15559f).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m84642l(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b) {
        interfaceC15559f.getClass();
        abstractC16581b.getClass();
        if (abstractC16581b.m83165c().m83209k()) {
            return true;
        }
        List<Annotation> annotations = interfaceC15559f.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator<T> it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof InterfaceC16611v) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static final InterfaceC16582b0 m84643m(InterfaceC15559f interfaceC15559f, AbstractC16581b abstractC16581b) {
        interfaceC15559f.getClass();
        abstractC16581b.getClass();
        if (C15526s.m79938b(interfaceC15559f.mo79985d(), AbstractC15566m.a.f83418a)) {
            abstractC16581b.m83165c().m83210l();
        }
        return null;
    }
}
