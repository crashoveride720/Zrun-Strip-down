package p510o8;

import com.bumptech.glide.C8202d;
import com.bumptech.glide.C8206h;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8218e;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.bouncycastle.math.C17283a;
import p477m8.C15927i;
import p477m8.InterfaceC15922d;
import p477m8.InterfaceC15924f;
import p477m8.InterfaceC15930l;
import p477m8.InterfaceC15931m;
import p555p8.InterfaceC17417b;
import p573q8.InterfaceC17637a;
import p624s8.InterfaceC18431o;
import p653u8.C18978d;

/* JADX INFO: renamed from: o8.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C16708g<Transcode> {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC18431o.a<?>> f86706a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public final List<InterfaceC15924f> f86707b = new ArrayList();

    /* JADX INFO: renamed from: c */
    public C8202d f86708c;

    /* JADX INFO: renamed from: d */
    public Object f86709d;

    /* JADX INFO: renamed from: e */
    public int f86710e;

    /* JADX INFO: renamed from: f */
    public int f86711f;

    /* JADX INFO: renamed from: g */
    public Class<?> f86712g;

    /* JADX INFO: renamed from: h */
    public RunnableC16709h.e f86713h;

    /* JADX INFO: renamed from: i */
    public C15927i f86714i;

    /* JADX INFO: renamed from: j */
    public Map<Class<?>, InterfaceC15931m<?>> f86715j;

    /* JADX INFO: renamed from: k */
    public Class<Transcode> f86716k;

    /* JADX INFO: renamed from: l */
    public boolean f86717l;

    /* JADX INFO: renamed from: m */
    public boolean f86718m;

    /* JADX INFO: renamed from: n */
    public InterfaceC15924f f86719n;

    /* JADX INFO: renamed from: o */
    public EnumC8205g f86720o;

    /* JADX INFO: renamed from: p */
    public AbstractC16711j f86721p;

    /* JADX INFO: renamed from: q */
    public boolean f86722q;

    /* JADX INFO: renamed from: r */
    public boolean f86723r;

    /* JADX INFO: renamed from: a */
    public void m83589a() {
        this.f86708c = null;
        this.f86709d = null;
        this.f86719n = null;
        this.f86712g = null;
        this.f86716k = null;
        this.f86714i = null;
        this.f86720o = null;
        this.f86715j = null;
        this.f86721p = null;
        this.f86706a.clear();
        this.f86717l = false;
        this.f86707b.clear();
        this.f86718m = false;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC17417b m83590b() {
        return this.f86708c.m43567b();
    }

    /* JADX INFO: renamed from: c */
    public List<InterfaceC15924f> m83591c() {
        if (!this.f86718m) {
            this.f86718m = true;
            this.f86707b.clear();
            List<InterfaceC18431o.a<?>> listM83595g = m83595g();
            int size = listM83595g.size();
            for (int i10 = 0; i10 < size; i10++) {
                InterfaceC18431o.a<?> aVar = listM83595g.get(i10);
                if (!this.f86707b.contains(aVar.f94018a)) {
                    this.f86707b.add(aVar.f94018a);
                }
                for (int i11 = 0; i11 < aVar.f94019b.size(); i11++) {
                    if (!this.f86707b.contains(aVar.f94019b.get(i11))) {
                        this.f86707b.add(aVar.f94019b.get(i11));
                    }
                }
            }
        }
        return this.f86707b;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC17637a m83592d() {
        return this.f86713h.mo83647a();
    }

    /* JADX INFO: renamed from: e */
    public AbstractC16711j m83593e() {
        return this.f86721p;
    }

    /* JADX INFO: renamed from: f */
    public int m83594f() {
        return this.f86711f;
    }

    /* JADX INFO: renamed from: g */
    public List<InterfaceC18431o.a<?>> m83595g() {
        if (!this.f86717l) {
            this.f86717l = true;
            this.f86706a.clear();
            List listM43588i = this.f86708c.m43574i().m43588i(this.f86709d);
            int size = listM43588i.size();
            for (int i10 = 0; i10 < size; i10++) {
                InterfaceC18431o.a<?> aVarMo89367b = ((InterfaceC18431o) listM43588i.get(i10)).mo89367b(this.f86709d, this.f86710e, this.f86711f, this.f86714i);
                if (aVarMo89367b != null) {
                    this.f86706a.add(aVarMo89367b);
                }
            }
        }
        return this.f86706a;
    }

    /* JADX INFO: renamed from: h */
    public <Data> C16721t<Data, ?, Transcode> m83596h(Class<Data> cls) {
        return this.f86708c.m43574i().m43587h(cls, this.f86712g, this.f86716k);
    }

    /* JADX INFO: renamed from: i */
    public Class<?> m83597i() {
        return this.f86709d.getClass();
    }

    /* JADX INFO: renamed from: j */
    public List<InterfaceC18431o<File, ?>> m83598j(File file) throws C8206h.c {
        return this.f86708c.m43574i().m43588i(file);
    }

    /* JADX INFO: renamed from: k */
    public C15927i m83599k() {
        return this.f86714i;
    }

    /* JADX INFO: renamed from: l */
    public EnumC8205g m83600l() {
        return this.f86720o;
    }

    /* JADX INFO: renamed from: m */
    public List<Class<?>> m83601m() {
        return this.f86708c.m43574i().m43589j(this.f86709d.getClass(), this.f86712g, this.f86716k);
    }

    /* JADX INFO: renamed from: n */
    public <Z> InterfaceC15930l<Z> m83602n(InterfaceC16723v<Z> interfaceC16723v) {
        return this.f86708c.m43574i().m43590k(interfaceC16723v);
    }

    /* JADX INFO: renamed from: o */
    public <T> InterfaceC8218e<T> m83603o(T t10) {
        return this.f86708c.m43574i().m43591l(t10);
    }

    /* JADX INFO: renamed from: p */
    public InterfaceC15924f m83604p() {
        return this.f86719n;
    }

    /* JADX INFO: renamed from: q */
    public <X> InterfaceC15922d<X> m83605q(X x10) throws C8206h.e {
        return this.f86708c.m43574i().m43592m(x10);
    }

    /* JADX INFO: renamed from: r */
    public Class<?> m83606r() {
        return this.f86716k;
    }

    /* JADX INFO: renamed from: s */
    public <Z> InterfaceC15931m<Z> m83607s(Class<Z> cls) {
        InterfaceC15931m<Z> interfaceC15931m = (InterfaceC15931m) this.f86715j.get(cls);
        if (interfaceC15931m == null) {
            for (Map.Entry<Class<?>, InterfaceC15931m<?>> entry : this.f86715j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    interfaceC15931m = (InterfaceC15931m) entry.getValue();
                    break;
                }
            }
        }
        if (interfaceC15931m != null) {
            return interfaceC15931m;
        }
        if (!this.f86715j.isEmpty() || !this.f86722q) {
            return C18978d.m92210a();
        }
        C17283a.m84787a("Missing transformation for ", cls, ". If you wish to ignore unknown resource types, use the optional transformation methods.");
        return null;
    }

    /* JADX INFO: renamed from: t */
    public int m83608t() {
        return this.f86710e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: u */
    public boolean m83609u(Class<?> cls) {
        return m83596h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: v */
    public <R> void m83610v(C8202d c8202d, Object obj, InterfaceC15924f interfaceC15924f, int i10, int i11, AbstractC16711j abstractC16711j, Class<?> cls, Class<R> cls2, EnumC8205g enumC8205g, C15927i c15927i, Map<Class<?>, InterfaceC15931m<?>> map, boolean z10, boolean z11, RunnableC16709h.e eVar) {
        this.f86708c = c8202d;
        this.f86709d = obj;
        this.f86719n = interfaceC15924f;
        this.f86710e = i10;
        this.f86711f = i11;
        this.f86721p = abstractC16711j;
        this.f86712g = cls;
        this.f86713h = eVar;
        this.f86716k = cls2;
        this.f86720o = enumC8205g;
        this.f86714i = c15927i;
        this.f86715j = map;
        this.f86722q = z10;
        this.f86723r = z11;
    }

    /* JADX INFO: renamed from: w */
    public boolean m83611w(InterfaceC16723v<?> interfaceC16723v) {
        return this.f86708c.m43574i().m43593n(interfaceC16723v);
    }

    /* JADX INFO: renamed from: x */
    public boolean m83612x() {
        return this.f86723r;
    }

    /* JADX INFO: renamed from: y */
    public boolean m83613y(InterfaceC15924f interfaceC15924f) {
        List<InterfaceC18431o.a<?>> listM83595g = m83595g();
        int size = listM83595g.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (listM83595g.get(i10).f94018a.equals(interfaceC15924f)) {
                return true;
            }
        }
        return false;
    }
}
