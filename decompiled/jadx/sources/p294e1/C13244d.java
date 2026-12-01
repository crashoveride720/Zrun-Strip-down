package p294e1;

import com.baidu.p055ar.util.SystemInfoUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p023b1.C1449c;
import p023b1.C1455i;
import p319f1.C13478i;
import p319f1.C13484o;
import p614rp.C18227h;

/* JADX INFO: renamed from: e1.d */
/* JADX INFO: loaded from: classes.dex */
public class C13244d {

    /* JADX INFO: renamed from: b */
    public int f74432b;

    /* JADX INFO: renamed from: c */
    public boolean f74433c;

    /* JADX INFO: renamed from: d */
    public final C13245e f74434d;

    /* JADX INFO: renamed from: e */
    public final a f74435e;

    /* JADX INFO: renamed from: f */
    public C13244d f74436f;

    /* JADX INFO: renamed from: i */
    public C1455i f74439i;

    /* JADX INFO: renamed from: a */
    public HashSet<C13244d> f74431a = null;

    /* JADX INFO: renamed from: g */
    public int f74437g = 0;

    /* JADX INFO: renamed from: h */
    public int f74438h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: e1.d$a */
    public enum a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C13244d(C13245e c13245e, a aVar) {
        this.f74434d = c13245e;
        this.f74435e = aVar;
    }

    /* JADX INFO: renamed from: a */
    public boolean m71046a(C13244d c13244d, int i10) {
        return m71047b(c13244d, i10, Integer.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: b */
    public boolean m71047b(C13244d c13244d, int i10, int i11, boolean z10) {
        if (c13244d == null) {
            m71062q();
            return true;
        }
        if (!z10 && !m71061p(c13244d)) {
            return false;
        }
        this.f74436f = c13244d;
        if (c13244d.f74431a == null) {
            c13244d.f74431a = new HashSet<>();
        }
        HashSet<C13244d> hashSet = this.f74436f.f74431a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f74437g = i10;
        this.f74438h = i11;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public void m71048c(int i10, ArrayList<C13484o> arrayList, C13484o c13484o) {
        HashSet<C13244d> hashSet = this.f74431a;
        if (hashSet != null) {
            Iterator<C13244d> it = hashSet.iterator();
            while (it.hasNext()) {
                C13478i.m72146a(it.next().f74434d, i10, arrayList, c13484o);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public HashSet<C13244d> m71049d() {
        return this.f74431a;
    }

    /* JADX INFO: renamed from: e */
    public int m71050e() {
        if (this.f74433c) {
            return this.f74432b;
        }
        return 0;
    }

    /* JADX INFO: renamed from: f */
    public int m71051f() {
        C13244d c13244d;
        if (this.f74434d.m71114X() == 8) {
            return 0;
        }
        return (this.f74438h == Integer.MIN_VALUE || (c13244d = this.f74436f) == null || c13244d.f74434d.m71114X() != 8) ? this.f74437g : this.f74438h;
    }

    /* JADX INFO: renamed from: g */
    public final C13244d m71052g() {
        switch (this.f74435e) {
            case NONE:
            case BASELINE:
            case CENTER:
            case CENTER_X:
            case CENTER_Y:
                return null;
            case LEFT:
                return this.f74434d.f74487S;
            case TOP:
                return this.f74434d.f74489T;
            case RIGHT:
                return this.f74434d.f74483Q;
            case BOTTOM:
                return this.f74434d.f74485R;
            default:
                C18227h.m88594a(this.f74435e.name());
                return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public C13245e m71053h() {
        return this.f74434d;
    }

    /* JADX INFO: renamed from: i */
    public C1455i m71054i() {
        return this.f74439i;
    }

    /* JADX INFO: renamed from: j */
    public C13244d m71055j() {
        return this.f74436f;
    }

    /* JADX INFO: renamed from: k */
    public a m71056k() {
        return this.f74435e;
    }

    /* JADX INFO: renamed from: l */
    public boolean m71057l() {
        HashSet<C13244d> hashSet = this.f74431a;
        if (hashSet == null) {
            return false;
        }
        Iterator<C13244d> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m71052g().m71060o()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m71058m() {
        HashSet<C13244d> hashSet = this.f74431a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* JADX INFO: renamed from: n */
    public boolean m71059n() {
        return this.f74433c;
    }

    /* JADX INFO: renamed from: o */
    public boolean m71060o() {
        return this.f74436f != null;
    }

    /* JADX INFO: renamed from: p */
    public boolean m71061p(C13244d c13244d) {
        if (c13244d == null) {
            return false;
        }
        a aVarM71056k = c13244d.m71056k();
        a aVar = this.f74435e;
        if (aVarM71056k == aVar) {
            return aVar != a.BASELINE || (c13244d.m71053h().m71122b0() && m71053h().m71122b0());
        }
        switch (aVar) {
            case NONE:
            case CENTER_X:
            case CENTER_Y:
                return false;
            case LEFT:
            case RIGHT:
                boolean z10 = aVarM71056k == a.LEFT || aVarM71056k == a.RIGHT;
                if (c13244d.m71053h() instanceof C13248h) {
                    return z10 || aVarM71056k == a.CENTER_X;
                }
                return z10;
            case TOP:
            case BOTTOM:
                boolean z11 = aVarM71056k == a.TOP || aVarM71056k == a.BOTTOM;
                if (c13244d.m71053h() instanceof C13248h) {
                    return z11 || aVarM71056k == a.CENTER_Y;
                }
                return z11;
            case BASELINE:
                return (aVarM71056k == a.LEFT || aVarM71056k == a.RIGHT) ? false : true;
            case CENTER:
                return (aVarM71056k == a.BASELINE || aVarM71056k == a.CENTER_X || aVarM71056k == a.CENTER_Y) ? false : true;
            default:
                C18227h.m88594a(this.f74435e.name());
                return false;
        }
    }

    /* JADX INFO: renamed from: q */
    public void m71062q() {
        HashSet<C13244d> hashSet;
        C13244d c13244d = this.f74436f;
        if (c13244d != null && (hashSet = c13244d.f74431a) != null) {
            hashSet.remove(this);
            if (this.f74436f.f74431a.size() == 0) {
                this.f74436f.f74431a = null;
            }
        }
        this.f74431a = null;
        this.f74436f = null;
        this.f74437g = 0;
        this.f74438h = Integer.MIN_VALUE;
        this.f74433c = false;
        this.f74432b = 0;
    }

    /* JADX INFO: renamed from: r */
    public void m71063r() {
        this.f74433c = false;
        this.f74432b = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m71064s(C1449c c1449c) {
        C1455i c1455i = this.f74439i;
        if (c1455i == null) {
            this.f74439i = new C1455i(C1455i.a.UNRESTRICTED, null);
        } else {
            c1455i.m7734e();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m71065t(int i10) {
        this.f74432b = i10;
        this.f74433c = true;
    }

    public String toString() {
        return this.f74434d.m71175v() + SystemInfoUtil.COLON + this.f74435e.toString();
    }

    /* JADX INFO: renamed from: u */
    public void m71066u(int i10) {
        if (m71060o()) {
            this.f74438h = i10;
        }
    }
}
