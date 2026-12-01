package p359h3;

import android.content.Context;
import p321f3.C13527j1;
import p321f3.InterfaceC13505c0;
import p384i3.InterfaceC14466d;
import p567q2.AbstractC17569k0;
import p567q2.C17550b;
import p631t2.C18598a;
import p745y2.C20471p0;
import p745y2.InterfaceC20513w3;
import p745y2.InterfaceC20518x3;

/* JADX INFO: renamed from: h3.e0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC14121e0 {

    /* JADX INFO: renamed from: a */
    public b f77967a;

    /* JADX INFO: renamed from: b */
    public InterfaceC14466d f77968b;

    /* JADX INFO: renamed from: h3.e0$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        AbstractC14121e0 mo74375a(Context context);
    }

    /* JADX INFO: renamed from: h3.e0$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo74376a();

        /* JADX INFO: renamed from: c */
        default void mo74377c(InterfaceC20513w3 interfaceC20513w3) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC14466d m74367a() {
        return (InterfaceC14466d) C18598a.m90020i(this.f77968b);
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC20518x3.a mo74368b() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m74369d(b bVar, InterfaceC14466d interfaceC14466d) {
        C18598a.m90018g(this.f77967a == null);
        this.f77967a = bVar;
        this.f77968b = interfaceC14466d;
    }

    /* JADX INFO: renamed from: e */
    public final void m74370e() {
        b bVar = this.f77967a;
        if (bVar != null) {
            bVar.mo74376a();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m74371f(InterfaceC20513w3 interfaceC20513w3) {
        b bVar = this.f77967a;
        if (bVar != null) {
            bVar.mo74377c(interfaceC20513w3);
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean mo74372g() {
        return false;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo74351h(Object obj);

    /* JADX INFO: renamed from: i */
    public void mo74373i() {
        this.f77967a = null;
        this.f77968b = null;
    }

    /* JADX INFO: renamed from: j */
    public abstract C14123f0 mo74352j(InterfaceC20518x3[] interfaceC20518x3Arr, C13527j1 c13527j1, InterfaceC13505c0.b bVar, AbstractC17569k0 abstractC17569k0) throws C20471p0;

    /* JADX INFO: renamed from: k */
    public void mo74374k(C17550b c17550b) {
    }
}
