package p528op;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15512k0;
import kotlin.jvm.internal.C15526s;
import kp.AbstractC15557d;
import kp.AbstractC15565l;
import kp.InterfaceC15559f;
import mp.C16358x0;
import np.AbstractC16581b;
import np.AbstractC16596i0;
import np.AbstractC16597j;
import np.C16584c0;
import np.C16590f0;
import np.C16600k0;
import np.C16601l;
import p466lp.InterfaceC15832c;
import p765yn.C20795m0;
import p765yn.C20799o0;
import p765yn.C20801p0;

/* JADX INFO: renamed from: op.c0 */
/* JADX INFO: loaded from: classes5.dex */
public class C17009c0 extends AbstractC17008c {

    /* JADX INFO: renamed from: h */
    public final C16590f0 f87584h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC15559f f87585i;

    /* JADX INFO: renamed from: j */
    public int f87586j;

    /* JADX INFO: renamed from: k */
    public boolean f87587k;

    public /* synthetic */ C17009c0(AbstractC16581b abstractC16581b, C16590f0 c16590f0, String str, InterfaceC15559f interfaceC15559f, int i10, C15509j c15509j) {
        this(abstractC16581b, c16590f0, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : interfaceC15559f);
    }

    /* JADX INFO: renamed from: B0 */
    public final AbstractC16597j m84538B0(String str) {
        str.getClass();
        return (AbstractC16597j) mo84536y0().get(str);
    }

    @Override // p528op.AbstractC17008c
    /* JADX INFO: renamed from: C0 */
    public C16590f0 mo84536y0() {
        return this.f87584h;
    }

    /* JADX INFO: renamed from: D0 */
    public final boolean m84540D0(InterfaceC15559f interfaceC15559f, int i10) {
        boolean z10 = (mo83218d().m83165c().m83208j() || interfaceC15559f.mo79991j(i10) || !interfaceC15559f.mo79989h(i10).mo79983b()) ? false : true;
        this.f87587k = z10;
        return z10;
    }

    @Override // p528op.AbstractC17008c, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: E */
    public boolean mo80885E() {
        return !this.f87587k && super.mo80885E();
    }

    @Override // p528op.AbstractC17008c, p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: a */
    public void mo80892a(InterfaceC15559f interfaceC15559f) {
        Set<String> setM97713h;
        interfaceC15559f.getClass();
        if (C17043w.m84642l(interfaceC15559f, mo83218d()) || (interfaceC15559f.mo79985d() instanceof AbstractC15557d)) {
            return;
        }
        C17043w.m84643m(interfaceC15559f, mo83218d());
        if (this.f87583g.m83213o()) {
            Set<String> setM82451a = C16358x0.m82451a(interfaceC15559f);
            Map map = (Map) C16600k0.m83227a(mo83218d()).m84601a(interfaceC15559f, C17043w.m84636f());
            Set setKeySet = map != null ? map.keySet() : null;
            if (setKeySet == null) {
                setKeySet = C20799o0.m97709d();
            }
            setM97713h = C20801p0.m97713h(setM82451a, setKeySet);
        } else {
            setM97713h = C16358x0.m82451a(interfaceC15559f);
        }
        for (String str : mo84536y0().keySet()) {
            if (!setM97713h.contains(str) && !C15526s.m79938b(str, m84535x0())) {
                throw C17041u.m84623d(-1, "Encountered an unknown key '" + str + "' at element: " + m82386h0() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) C17041u.m84628i(mo84536y0().toString(), 0, 1, null)));
            }
        }
    }

    @Override // p528op.AbstractC17008c, p466lp.InterfaceC15834e
    /* JADX INFO: renamed from: c */
    public InterfaceC15832c mo80893c(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        if (interfaceC15559f != this.f87585i) {
            return super.mo80893c(interfaceC15559f);
        }
        AbstractC16581b abstractC16581bMo83218d = mo83218d();
        AbstractC16597j abstractC16597jM84523l0 = m84523l0();
        String strMo79990i = this.f87585i.mo79990i();
        if (abstractC16597jM84523l0 instanceof C16590f0) {
            return new C17009c0(abstractC16581bMo83218d, (C16590f0) abstractC16597jM84523l0, m84535x0(), this.f87585i);
        }
        throw C17041u.m84624e(-1, "Expected " + C15512k0.m79893b(C16590f0.class).mo79884h() + ", but had " + C15512k0.m79893b(abstractC16597jM84523l0.getClass()).mo79884h() + " as the serialized body of " + strMo79990i + " at element: " + m82386h0(), abstractC16597jM84523l0.toString());
    }

    @Override // mp.AbstractC16324p1
    /* JADX INFO: renamed from: e0 */
    public String mo82383e0(InterfaceC15559f interfaceC15559f, int i10) {
        Object next;
        interfaceC15559f.getClass();
        C17043w.m84643m(interfaceC15559f, mo83218d());
        String strMo79987f = interfaceC15559f.mo79987f(i10);
        if (!this.f87583g.m83213o() || mo84536y0().keySet().contains(strMo79987f)) {
            return strMo79987f;
        }
        Map<String, Integer> mapM84635e = C17043w.m84635e(mo83218d(), interfaceC15559f);
        Iterator<T> it = mo84536y0().keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Integer num = mapM84635e.get((String) next);
            if (num != null && num.intValue() == i10) {
                break;
            }
        }
        String str = (String) next;
        return str != null ? str : strMo79987f;
    }

    @Override // p466lp.InterfaceC15832c
    /* JADX INFO: renamed from: g */
    public int mo80945g(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        while (this.f87586j < interfaceC15559f.mo79986e()) {
            int i10 = this.f87586j;
            this.f87586j = i10 + 1;
            String strMo82181Y = mo82181Y(interfaceC15559f, i10);
            int i11 = this.f87586j - 1;
            this.f87587k = false;
            if (mo84536y0().containsKey(strMo82181Y) || m84540D0(interfaceC15559f, i11)) {
                if (this.f87583g.m83205g()) {
                    AbstractC16581b abstractC16581bMo83218d = mo83218d();
                    boolean zMo79991j = interfaceC15559f.mo79991j(i11);
                    InterfaceC15559f interfaceC15559fMo79989h = interfaceC15559f.mo79989h(i11);
                    if (!zMo79991j || interfaceC15559fMo79989h.mo79983b() || !(m84538B0(strMo82181Y) instanceof C16584c0)) {
                        if (!C15526s.m79938b(interfaceC15559fMo79989h.mo79985d(), AbstractC15565l.b.f83417a) || (interfaceC15559fMo79989h.mo79983b() && (m84538B0(strMo82181Y) instanceof C16584c0))) {
                            return i11;
                        }
                        AbstractC16597j abstractC16597jM84538B0 = m84538B0(strMo82181Y);
                        AbstractC16596i0 abstractC16596i0 = abstractC16597jM84538B0 instanceof AbstractC16596i0 ? (AbstractC16596i0) abstractC16597jM84538B0 : null;
                        String strM83234g = abstractC16596i0 != null ? C16601l.m83234g(abstractC16596i0) : null;
                        if (strM83234g == null) {
                            return i11;
                        }
                        int iM84638h = C17043w.m84638h(interfaceC15559fMo79989h, abstractC16581bMo83218d, strM83234g);
                        boolean z10 = !abstractC16581bMo83218d.m83165c().m83208j() && interfaceC15559fMo79989h.mo79983b();
                        if (iM84638h != -3 || ((!zMo79991j && !z10) || m84540D0(interfaceC15559f, i11))) {
                        }
                    }
                }
                return i11;
            }
        }
        return -1;
    }

    @Override // p528op.AbstractC17008c
    /* JADX INFO: renamed from: k0 */
    public AbstractC16597j mo84522k0(String str) {
        str.getClass();
        return (AbstractC16597j) C20795m0.m97643i(mo84536y0(), str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17009c0(AbstractC16581b abstractC16581b, C16590f0 c16590f0, String str, InterfaceC15559f interfaceC15559f) {
        super(abstractC16581b, c16590f0, str, null);
        abstractC16581b.getClass();
        c16590f0.getClass();
        this.f87584h = c16590f0;
        this.f87585i = interfaceC15559f;
    }
}
