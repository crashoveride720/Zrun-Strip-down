package p743y0;

import java.util.Map;
import p739xn.C20221e0;
import p765yn.C20771a0;
import p769z0.C20933b;
import p769z0.C20934c;
import p769z0.C20935d;

/* JADX INFO: renamed from: y0.k */
/* JADX INFO: loaded from: classes.dex */
public class C20373k<K, V> {

    /* JADX INFO: renamed from: a */
    public int f100391a;

    /* JADX INFO: renamed from: b */
    public final C20934c<K, V> f100392b;

    /* JADX INFO: renamed from: c */
    public final C20933b f100393c;

    /* JADX INFO: renamed from: d */
    public int f100394d;

    /* JADX INFO: renamed from: e */
    public int f100395e;

    /* JADX INFO: renamed from: f */
    public int f100396f;

    /* JADX INFO: renamed from: g */
    public int f100397g;

    /* JADX INFO: renamed from: h */
    public int f100398h;

    /* JADX INFO: renamed from: i */
    public int f100399i;

    public C20373k(int i10) {
        this.f100391a = i10;
        if (!(i10 > 0)) {
            C20935d.m98114a("maxSize <= 0");
        }
        this.f100392b = new C20934c<>(0, 0.75f);
        this.f100393c = new C20933b();
    }

    /* JADX INFO: renamed from: a */
    public V mo73571a(K k10) {
        k10.getClass();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void mo73572b(boolean z10, K k10, V v10, V v11) {
        k10.getClass();
        v10.getClass();
    }

    /* JADX INFO: renamed from: c */
    public final void m96034c() {
        m96040i(-1);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: d */
    public final V m96035d(K k10) {
        V v10;
        k10.getClass();
        synchronized (this.f100393c) {
            V vM98109a = this.f100392b.m98109a(k10);
            if (vM98109a != null) {
                this.f100398h++;
                return vM98109a;
            }
            this.f100399i++;
            V vMo73571a = mo73571a(k10);
            if (vMo73571a == null) {
                return null;
            }
            synchronized (this.f100393c) {
                try {
                    this.f100396f++;
                    v10 = (V) this.f100392b.m98112d(k10, vMo73571a);
                    if (v10 != null) {
                        this.f100392b.m98112d(k10, v10);
                    } else {
                        this.f100394d += m96037f(k10, vMo73571a);
                        C20221e0 c20221e0 = C20221e0.f100007a;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (v10 != null) {
                mo73572b(false, k10, vMo73571a, v10);
                return v10;
            }
            m96040i(this.f100391a);
            return vMo73571a;
        }
    }

    /* JADX INFO: renamed from: e */
    public final V m96036e(K k10, V v10) {
        V vM98112d;
        k10.getClass();
        v10.getClass();
        synchronized (this.f100393c) {
            try {
                this.f100395e++;
                this.f100394d += m96037f(k10, v10);
                vM98112d = this.f100392b.m98112d(k10, v10);
                if (vM98112d != null) {
                    this.f100394d -= m96037f(k10, vM98112d);
                }
                C20221e0 c20221e0 = C20221e0.f100007a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (vM98112d != null) {
            mo73572b(false, k10, vM98112d, v10);
        }
        m96040i(this.f100391a);
        return vM98112d;
    }

    /* JADX INFO: renamed from: f */
    public final int m96037f(K k10, V v10) {
        int iM96039h = m96039h(k10, v10);
        if (!(iM96039h >= 0)) {
            C20935d.m98115b("Negative size: " + k10 + '=' + v10);
        }
        return iM96039h;
    }

    /* JADX INFO: renamed from: g */
    public final int m96038g() {
        int i10;
        synchronized (this.f100393c) {
            i10 = this.f100394d;
        }
        return i10;
    }

    /* JADX INFO: renamed from: h */
    public int m96039h(K k10, V v10) {
        k10.getClass();
        v10.getClass();
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public void m96040i(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f100393c) {
                try {
                    if (!(this.f100394d >= 0 && (!this.f100392b.m98111c() || this.f100394d == 0))) {
                        C20935d.m98115b("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.f100394d <= i10 || this.f100392b.m98111c()) {
                        break;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) C20771a0.m97533Y(this.f100392b.m98110b());
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    this.f100392b.m98113e((K) key);
                    this.f100394d -= m96037f(key, value);
                    this.f100397g++;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            mo73572b(true, key, value, null);
        }
    }

    public String toString() {
        String str;
        synchronized (this.f100393c) {
            try {
                int i10 = this.f100398h;
                int i11 = this.f100399i + i10;
                str = "LruCache[maxSize=" + this.f100391a + ",hits=" + this.f100398h + ",misses=" + this.f100399i + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
