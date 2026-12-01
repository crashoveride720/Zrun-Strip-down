package kp;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import p614rp.C18236l0;
import p765yn.C20803r;

/* JADX INFO: renamed from: kp.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15554a {

    /* JADX INFO: renamed from: a */
    public final String f83376a;

    /* JADX INFO: renamed from: b */
    public List<? extends Annotation> f83377b;

    /* JADX INFO: renamed from: c */
    public final List<String> f83378c;

    /* JADX INFO: renamed from: d */
    public final Set<String> f83379d;

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC15559f> f83380e;

    /* JADX INFO: renamed from: f */
    public final List<List<Annotation>> f83381f;

    /* JADX INFO: renamed from: g */
    public final List<Boolean> f83382g;

    public C15554a(String str) {
        str.getClass();
        this.f83376a = str;
        this.f83377b = C20803r.m97725l();
        this.f83378c = new ArrayList();
        this.f83379d = new HashSet();
        this.f83380e = new ArrayList();
        this.f83381f = new ArrayList();
        this.f83382g = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m79972b(C15554a c15554a, String str, InterfaceC15559f interfaceC15559f, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = C20803r.m97725l();
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        c15554a.m79973a(str, interfaceC15559f, list, z10);
    }

    /* JADX INFO: renamed from: a */
    public final void m79973a(String str, InterfaceC15559f interfaceC15559f, List<? extends Annotation> list, boolean z10) {
        str.getClass();
        interfaceC15559f.getClass();
        list.getClass();
        if (!this.f83379d.add(str)) {
            C18236l0.m88687a("Element with name '", str, "' is already registered in ", this.f83376a);
            return;
        }
        this.f83378c.add(str);
        this.f83380e.add(interfaceC15559f);
        this.f83381f.add(list);
        this.f83382g.add(Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: c */
    public final List<Annotation> m79974c() {
        return this.f83377b;
    }

    /* JADX INFO: renamed from: d */
    public final List<List<Annotation>> m79975d() {
        return this.f83381f;
    }

    /* JADX INFO: renamed from: e */
    public final List<InterfaceC15559f> m79976e() {
        return this.f83380e;
    }

    /* JADX INFO: renamed from: f */
    public final List<String> m79977f() {
        return this.f83378c;
    }

    /* JADX INFO: renamed from: g */
    public final List<Boolean> m79978g() {
        return this.f83382g;
    }

    /* JADX INFO: renamed from: h */
    public final void m79979h(List<? extends Annotation> list) {
        list.getClass();
        this.f83377b = list;
    }
}
