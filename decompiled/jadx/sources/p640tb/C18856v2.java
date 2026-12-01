package p640tb;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import p456ld.C15703m0;
import p603rc.InterfaceC18069k0;

/* JADX INFO: renamed from: tb.v2 */
/* JADX INFO: loaded from: classes3.dex */
public final class C18856v2 extends AbstractC18750a {

    /* JADX INFO: renamed from: f */
    public final int f95791f;

    /* JADX INFO: renamed from: g */
    public final int f95792g;

    /* JADX INFO: renamed from: h */
    public final int[] f95793h;

    /* JADX INFO: renamed from: i */
    public final int[] f95794i;

    /* JADX INFO: renamed from: j */
    public final AbstractC18809l3[] f95795j;

    /* JADX INFO: renamed from: k */
    public final Object[] f95796k;

    /* JADX INFO: renamed from: l */
    public final HashMap<Object, Integer> f95797l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18856v2(Collection<? extends InterfaceC18783g2> collection, InterfaceC18069k0 interfaceC18069k0) {
        super(false, interfaceC18069k0);
        int iMo88175t = 0;
        int size = collection.size();
        this.f95793h = new int[size];
        this.f95794i = new int[size];
        this.f95795j = new AbstractC18809l3[size];
        this.f95796k = new Object[size];
        this.f95797l = new HashMap<>();
        int iMo88172m = 0;
        int i10 = 0;
        for (InterfaceC18783g2 interfaceC18783g2 : collection) {
            this.f95795j[i10] = interfaceC18783g2.mo91137b();
            this.f95794i[i10] = iMo88175t;
            this.f95793h[i10] = iMo88172m;
            iMo88175t += this.f95795j[i10].mo88175t();
            iMo88172m += this.f95795j[i10].mo88172m();
            this.f95796k[i10] = interfaceC18783g2.mo91136a();
            this.f95797l.put(this.f95796k[i10], Integer.valueOf(i10));
            i10++;
        }
        this.f95791f = iMo88175t;
        this.f95792g = iMo88172m;
    }

    @Override // p640tb.AbstractC18750a
    /* JADX INFO: renamed from: C */
    public Object mo90912C(int i10) {
        return this.f95796k[i10];
    }

    @Override // p640tb.AbstractC18750a
    /* JADX INFO: renamed from: E */
    public int mo90913E(int i10) {
        return this.f95793h[i10];
    }

    @Override // p640tb.AbstractC18750a
    /* JADX INFO: renamed from: F */
    public int mo90914F(int i10) {
        return this.f95794i[i10];
    }

    @Override // p640tb.AbstractC18750a
    /* JADX INFO: renamed from: I */
    public AbstractC18809l3 mo90917I(int i10) {
        return this.f95795j[i10];
    }

    /* JADX INFO: renamed from: J */
    public List<AbstractC18809l3> m91604J() {
        return Arrays.asList(this.f95795j);
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: m */
    public int mo88172m() {
        return this.f95792g;
    }

    @Override // p640tb.AbstractC18809l3
    /* JADX INFO: renamed from: t */
    public int mo88175t() {
        return this.f95791f;
    }

    @Override // p640tb.AbstractC18750a
    /* JADX INFO: renamed from: x */
    public int mo90919x(Object obj) {
        Integer num = this.f95797l.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // p640tb.AbstractC18750a
    /* JADX INFO: renamed from: y */
    public int mo90920y(int i10) {
        return C15703m0.m80630h(this.f95793h, i10 + 1, false, false);
    }

    @Override // p640tb.AbstractC18750a
    /* JADX INFO: renamed from: z */
    public int mo90921z(int i10) {
        return C15703m0.m80630h(this.f95794i, i10 + 1, false, false);
    }
}
