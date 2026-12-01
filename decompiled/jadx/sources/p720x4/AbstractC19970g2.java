package p720x4;

import androidx.media3.common.C1072a;
import com.baidu.p055ar.arplay.core.message.ARPMessageType;
import java.nio.ByteBuffer;
import java.util.List;
import kg.AbstractC15357e0;
import kg.AbstractC15407z;
import p273d3.C12980o0;
import p567q2.C17549a0;
import p567q2.C17564i;
import p567q2.C17593z;
import p631t2.C18598a;
import p692w2.C19652f;
import p694w4.C19659c;

/* JADX INFO: renamed from: x4.g2 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC19970g2 {

    /* JADX INFO: renamed from: a */
    public final C19950c2 f99042a;

    /* JADX INFO: renamed from: b */
    public final int f99043b;

    /* JADX INFO: renamed from: c */
    public final C17593z f99044c;

    /* JADX INFO: renamed from: d */
    public boolean f99045d;

    public AbstractC19970g2(C1072a c1072a, C19950c2 c19950c2) {
        this.f99042a = c19950c2;
        this.f99044c = c1072a.f4701l;
        this.f99043b = C19961e3.m94736g(c1072a.f4704o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static String m94772j(C1072a c1072a, List<String> list) {
        boolean zM85626o = C17549a0.m85626o((String) C18598a.m90016e(c1072a.f4704o));
        AbstractC15357e0.a aVarMo79454a = new AbstractC15357e0.a().mo79454a(c1072a.f4704o);
        if (zM85626o) {
            aVarMo79454a.mo79454a("video/hevc").mo79454a("video/avc");
        }
        aVarMo79454a.m79457k(list);
        AbstractC15407z abstractC15407zMo79366e = aVarMo79454a.m79459m().mo79366e();
        for (int i10 = 0; i10 < abstractC15407zMo79366e.size(); i10++) {
            String str = (String) abstractC15407zMo79366e.get(i10);
            if (list.contains(str)) {
                if (zM85626o && C17564i.m85714i(c1072a.f4677E)) {
                    if (!C19989k1.m94865i(str, c1072a.f4677E).isEmpty()) {
                        return str;
                    }
                } else if (!C19989k1.m94864h(str).isEmpty()) {
                    return str;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m94773i() throws C20013q1 {
        if (!this.f99045d) {
            C1072a c1072aMo94747m = mo94747m();
            if (c1072aMo94747m == null) {
                return false;
            }
            if (this.f99044c != null) {
                c1072aMo94747m = c1072aMo94747m.m5405b().m5482r0(this.f99044c).m5454P();
            }
            if (!this.f99042a.m94695n(c1072aMo94747m.f4704o)) {
                String strM70050g = C12980o0.m70050g(c1072aMo94747m);
                if (this.f99042a.m94695n(strM70050g)) {
                    c1072aMo94747m = c1072aMo94747m.m5405b().m5489y0(strM70050g).m5454P();
                }
            }
            try {
                this.f99042a.m94684a(c1072aMo94747m);
                this.f99045d = true;
            } catch (C19659c e10) {
                throw C20013q1.m95012d(e10, ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE);
            } catch (C19950c2.a e11) {
                throw C20013q1.m95012d(e11, 7003);
            }
        }
        if (mo94748n()) {
            this.f99042a.m94687d(this.f99043b);
            return false;
        }
        C19652f c19652fMo94746l = mo94746l();
        if (c19652fMo94746l == null) {
            return false;
        }
        try {
            if (!this.f99042a.m94696o(this.f99043b, (ByteBuffer) C18598a.m90020i(c19652fMo94746l.f98245d), c19652fMo94746l.m94046n(), c19652fMo94746l.f98247f)) {
                return false;
            }
            mo94751r();
            return true;
        } catch (C19659c e12) {
            throw C20013q1.m95012d(e12, ARPMessageType.MSG_OPEN_OFFSCREEN_UPDATE);
        }
    }

    /* JADX INFO: renamed from: k */
    public abstract InterfaceC20037w1 mo94745k(C20047z c20047z, C1072a c1072a, int i10) throws C20013q1;

    /* JADX INFO: renamed from: l */
    public abstract C19652f mo94746l() throws C20013q1;

    /* JADX INFO: renamed from: m */
    public abstract C1072a mo94747m() throws C20013q1;

    /* JADX INFO: renamed from: n */
    public abstract boolean mo94748n();

    /* JADX INFO: renamed from: o */
    public final boolean m94774o() throws C20013q1 {
        if (m94773i()) {
            return true;
        }
        return !mo94748n() && mo94749p();
    }

    /* JADX INFO: renamed from: p */
    public boolean mo94749p() throws C20013q1 {
        return false;
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo94750q();

    /* JADX INFO: renamed from: r */
    public abstract void mo94751r() throws C20013q1;
}
