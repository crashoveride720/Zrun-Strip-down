package kp;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.C15526s;
import mp.C16260c2;
import mp.C16295j2;
import mp.InterfaceC16312n;
import no.InterfaceC16556a;
import p739xn.C20228j;
import p739xn.C20238t;
import p739xn.InterfaceC20227i;
import p765yn.C20771a0;
import p765yn.C20781f0;
import p765yn.C20795m0;
import p765yn.C20796n;
import p765yn.C20804s;

/* JADX INFO: renamed from: kp.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15561h implements InterfaceC15559f, InterfaceC16312n {

    /* JADX INFO: renamed from: a */
    public final String f83398a;

    /* JADX INFO: renamed from: b */
    public final AbstractC15565l f83399b;

    /* JADX INFO: renamed from: c */
    public final int f83400c;

    /* JADX INFO: renamed from: d */
    public final List<Annotation> f83401d;

    /* JADX INFO: renamed from: e */
    public final Set<String> f83402e;

    /* JADX INFO: renamed from: f */
    public final String[] f83403f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC15559f[] f83404g;

    /* JADX INFO: renamed from: h */
    public final List<Annotation>[] f83405h;

    /* JADX INFO: renamed from: i */
    public final boolean[] f83406i;

    /* JADX INFO: renamed from: j */
    public final Map<String, Integer> f83407j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC15559f[] f83408k;

    /* JADX INFO: renamed from: l */
    public final InterfaceC20227i f83409l;

    public C15561h(String str, AbstractC15565l abstractC15565l, int i10, List<? extends InterfaceC15559f> list, C15554a c15554a) {
        str.getClass();
        abstractC15565l.getClass();
        list.getClass();
        c15554a.getClass();
        this.f83398a = str;
        this.f83399b = abstractC15565l;
        this.f83400c = i10;
        this.f83401d = c15554a.m79974c();
        this.f83402e = C20771a0.m97513B0(c15554a.m79977f());
        String[] strArr = (String[]) c15554a.m79977f().toArray(new String[0]);
        this.f83403f = strArr;
        this.f83404g = C16260c2.m82226b(c15554a.m79976e());
        this.f83405h = (List[]) c15554a.m79975d().toArray(new List[0]);
        this.f83406i = C20771a0.m97559y0(c15554a.m79978g());
        Iterable<C20781f0> iterableM97699o0 = C20796n.m97699o0(strArr);
        ArrayList arrayList = new ArrayList(C20804s.m97735v(iterableM97699o0, 10));
        for (C20781f0 c20781f0 : iterableM97699o0) {
            arrayList.add(C20238t.m95628a(c20781f0.m97594b(), Integer.valueOf(c20781f0.m97593a())));
        }
        this.f83407j = C20795m0.m97653s(arrayList);
        this.f83408k = C16260c2.m82226b(list);
        this.f83409l = C20228j.m95603a(new InterfaceC16556a() { // from class: kp.g
            @Override // no.InterfaceC16556a
            public final Object invoke() {
                return Integer.valueOf(C15561h.m79992k(this.f83397a));
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public static int m79992k(C15561h c15561h) {
        return C16295j2.m82321b(c15561h, c15561h.f83408k);
    }

    @Override // mp.InterfaceC16312n
    /* JADX INFO: renamed from: a */
    public Set<String> mo79993a() {
        return this.f83402e;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: b */
    public boolean mo79983b() {
        return super.mo79983b();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: c */
    public int mo79984c(String str) {
        str.getClass();
        Integer num = this.f83407j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: d */
    public AbstractC15565l mo79985d() {
        return this.f83399b;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: e */
    public int mo79986e() {
        return this.f83400c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15561h)) {
            return false;
        }
        InterfaceC15559f interfaceC15559f = (InterfaceC15559f) obj;
        if (!C15526s.m79938b(mo79990i(), interfaceC15559f.mo79990i()) || !Arrays.equals(this.f83408k, ((C15561h) obj).f83408k) || mo79986e() != interfaceC15559f.mo79986e()) {
            return false;
        }
        int iMo79986e = mo79986e();
        for (int i10 = 0; i10 < iMo79986e; i10++) {
            if (!C15526s.m79938b(mo79989h(i10).mo79990i(), interfaceC15559f.mo79989h(i10).mo79990i()) || !C15526s.m79938b(mo79989h(i10).mo79985d(), interfaceC15559f.mo79989h(i10).mo79985d())) {
                return false;
            }
        }
        return true;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: f */
    public String mo79987f(int i10) {
        return this.f83403f[i10];
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: g */
    public List<Annotation> mo79988g(int i10) {
        return this.f83405h[i10];
    }

    @Override // kp.InterfaceC15559f
    public List<Annotation> getAnnotations() {
        return this.f83401d;
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: h */
    public InterfaceC15559f mo79989h(int i10) {
        return this.f83404g[i10];
    }

    public int hashCode() {
        return m79994l();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: i */
    public String mo79990i() {
        return this.f83398a;
    }

    @Override // kp.InterfaceC15559f
    public boolean isInline() {
        return super.isInline();
    }

    @Override // kp.InterfaceC15559f
    /* JADX INFO: renamed from: j */
    public boolean mo79991j(int i10) {
        return this.f83406i[i10];
    }

    /* JADX INFO: renamed from: l */
    public final int m79994l() {
        return ((Number) this.f83409l.getValue()).intValue();
    }

    public String toString() {
        return C16295j2.m82322c(this);
    }
}
