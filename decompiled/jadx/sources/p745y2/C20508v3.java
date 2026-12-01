package p745y2;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p321f3.AbstractC13552v;
import p321f3.InterfaceC13503b1;
import p567q2.AbstractC17569k0;
import p567q2.C17548a;
import p631t2.C18643w0;

/* JADX INFO: renamed from: y2.v3 */
/* JADX INFO: loaded from: classes.dex */
public final class C20508v3 extends AbstractC20380a {

    /* JADX INFO: renamed from: h */
    public final int f101090h;

    /* JADX INFO: renamed from: i */
    public final int f101091i;

    /* JADX INFO: renamed from: j */
    public final int[] f101092j;

    /* JADX INFO: renamed from: k */
    public final int[] f101093k;

    /* JADX INFO: renamed from: l */
    public final AbstractC17569k0[] f101094l;

    /* JADX INFO: renamed from: m */
    public final Object[] f101095m;

    /* JADX INFO: renamed from: n */
    public final HashMap<Object, Integer> f101096n;

    /* JADX INFO: renamed from: y2.v3$a */
    public class a extends AbstractC13552v {

        /* JADX INFO: renamed from: f */
        public final AbstractC17569k0.c f101097f;

        public a(AbstractC17569k0 abstractC17569k0) {
            super(abstractC17569k0);
            this.f101097f = new AbstractC17569k0.c();
        }

        @Override // p321f3.AbstractC13552v, p567q2.AbstractC17569k0
        /* JADX INFO: renamed from: g */
        public AbstractC17569k0.b mo72298g(int i10, AbstractC17569k0.b bVar, boolean z10) {
            AbstractC17569k0.b bVarMo72298g = super.mo72298g(i10, bVar, z10);
            if (super.m85735n(bVarMo72298g.f89516c, this.f101097f).m85763f()) {
                bVarMo72298g.m85757t(bVar.f89514a, bVar.f89515b, bVar.f89516c, bVar.f89517d, bVar.f89518e, C17548a.f89363g, true);
                return bVarMo72298g;
            }
            bVarMo72298g.f89519f = true;
            return bVarMo72298g;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20508v3(AbstractC17569k0[] abstractC17569k0Arr, Object[] objArr, InterfaceC13503b1 interfaceC13503b1) {
        super(false, interfaceC13503b1);
        int i10 = 0;
        int length = abstractC17569k0Arr.length;
        this.f101094l = abstractC17569k0Arr;
        this.f101092j = new int[length];
        this.f101093k = new int[length];
        this.f101095m = objArr;
        this.f101096n = new HashMap<>();
        int length2 = abstractC17569k0Arr.length;
        int iMo72302p = 0;
        int iMo72299i = 0;
        int i11 = 0;
        while (i10 < length2) {
            AbstractC17569k0 abstractC17569k0 = abstractC17569k0Arr[i10];
            this.f101094l[i11] = abstractC17569k0;
            this.f101093k[i11] = iMo72302p;
            this.f101092j[i11] = iMo72299i;
            iMo72302p += abstractC17569k0.mo72302p();
            iMo72299i += this.f101094l[i11].mo72299i();
            this.f101096n.put(objArr[i11], Integer.valueOf(i11));
            i10++;
            i11++;
        }
        this.f101090h = iMo72302p;
        this.f101091i = iMo72299i;
    }

    /* JADX INFO: renamed from: G */
    public static AbstractC17569k0[] m96814G(Collection<? extends InterfaceC20408e3> collection) {
        AbstractC17569k0[] abstractC17569k0Arr = new AbstractC17569k0[collection.size()];
        Iterator<? extends InterfaceC20408e3> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            abstractC17569k0Arr[i10] = it.next().mo96331b();
            i10++;
        }
        return abstractC17569k0Arr;
    }

    /* JADX INFO: renamed from: H */
    public static Object[] m96815H(Collection<? extends InterfaceC20408e3> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends InterfaceC20408e3> it = collection.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            objArr[i10] = it.next().mo96330a();
            i10++;
        }
        return objArr;
    }

    @Override // p745y2.AbstractC20380a
    /* JADX INFO: renamed from: A */
    public int mo96159A(int i10) {
        return this.f101093k[i10];
    }

    @Override // p745y2.AbstractC20380a
    /* JADX INFO: renamed from: D */
    public AbstractC17569k0 mo96162D(int i10) {
        return this.f101094l[i10];
    }

    /* JADX INFO: renamed from: E */
    public C20508v3 m96816E(InterfaceC13503b1 interfaceC13503b1) {
        AbstractC17569k0[] abstractC17569k0Arr = new AbstractC17569k0[this.f101094l.length];
        int i10 = 0;
        while (true) {
            AbstractC17569k0[] abstractC17569k0Arr2 = this.f101094l;
            if (i10 >= abstractC17569k0Arr2.length) {
                return new C20508v3(abstractC17569k0Arr, this.f101095m, interfaceC13503b1);
            }
            abstractC17569k0Arr[i10] = new a(abstractC17569k0Arr2[i10]);
            i10++;
        }
    }

    /* JADX INFO: renamed from: F */
    public List<AbstractC17569k0> m96817F() {
        return Arrays.asList(this.f101094l);
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: i */
    public int mo72299i() {
        return this.f101091i;
    }

    @Override // p567q2.AbstractC17569k0
    /* JADX INFO: renamed from: p */
    public int mo72302p() {
        return this.f101090h;
    }

    @Override // p745y2.AbstractC20380a
    /* JADX INFO: renamed from: s */
    public int mo96163s(Object obj) {
        Integer num = this.f101096n.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p745y2.AbstractC20380a
    /* JADX INFO: renamed from: t */
    public int mo96164t(int i10) {
        return C18643w0.m90417f(this.f101092j, i10 + 1, false, false);
    }

    @Override // p745y2.AbstractC20380a
    /* JADX INFO: renamed from: u */
    public int mo96165u(int i10) {
        return C18643w0.m90417f(this.f101093k, i10 + 1, false, false);
    }

    @Override // p745y2.AbstractC20380a
    /* JADX INFO: renamed from: x */
    public Object mo96166x(int i10) {
        return this.f101095m[i10];
    }

    @Override // p745y2.AbstractC20380a
    /* JADX INFO: renamed from: z */
    public int mo96167z(int i10) {
        return this.f101092j[i10];
    }

    public C20508v3(Collection<? extends InterfaceC20408e3> collection, InterfaceC13503b1 interfaceC13503b1) {
        this(m96814G(collection), m96815H(collection), interfaceC13503b1);
    }
}
