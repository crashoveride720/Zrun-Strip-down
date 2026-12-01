package p614rp;

import com.baidu.platform.comapi.map.MapBundleKey;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15512k0;
import p765yn.C20807v;

/* JADX INFO: renamed from: rp.t */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC18251t extends AbstractC18249s {

    /* JADX INFO: renamed from: e */
    public final AbstractC18249s f93400e;

    public AbstractC18251t(AbstractC18249s abstractC18249s) {
        abstractC18249s.getClass();
        this.f93400e = abstractC18249s;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: F */
    public List<C18238m0> mo88541F(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        List<C18238m0> listMo88541F = this.f93400e.mo88541F(m88788f0(c18238m0, "list", MapBundleKey.MapObjKey.OBJ_DIR));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo88541F.iterator();
        while (it.hasNext()) {
            arrayList.add(m88789h0((C18238m0) it.next(), "list"));
        }
        C20807v.m97738y(arrayList);
        return arrayList;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: W */
    public C18247r mo88542W(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        C18247r c18247rMo88542W = this.f93400e.mo88542W(m88788f0(c18238m0, "metadataOrNull", "path"));
        if (c18247rMo88542W == null) {
            return null;
        }
        return c18247rMo88542W.m88770e() == null ? c18247rMo88542W : C18247r.m88766b(c18247rMo88542W, false, false, m88789h0(c18247rMo88542W.m88770e(), "metadataOrNull"), null, null, null, null, null, 251, null);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: Z */
    public AbstractC18245q mo88543Z(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        return this.f93400e.mo88543Z(m88788f0(c18238m0, "openReadOnly", "file"));
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: c0 */
    public InterfaceC18258w0 mo85139c0(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        return this.f93400e.mo85139c0(m88788f0(c18238m0, "sink", "file"), z10);
    }

    @Override // p614rp.AbstractC18249s, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f93400e.close();
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: d */
    public InterfaceC18258w0 mo88544d(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        return this.f93400e.mo88544d(m88788f0(c18238m0, "appendingSink", "file"), z10);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e */
    public void mo88545e(C18238m0 c18238m0, C18238m0 c18238m1) throws IOException {
        c18238m0.getClass();
        c18238m1.getClass();
        this.f93400e.mo88545e(m88788f0(c18238m0, "atomicMove", "source"), m88788f0(c18238m1, "atomicMove", "target"));
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: e0 */
    public InterfaceC18262y0 mo88546e0(C18238m0 c18238m0) throws IOException {
        c18238m0.getClass();
        return this.f93400e.mo88546e0(m88788f0(c18238m0, "source", "file"));
    }

    /* JADX INFO: renamed from: f0 */
    public C18238m0 m88788f0(C18238m0 c18238m0, String str, String str2) {
        c18238m0.getClass();
        str.getClass();
        str2.getClass();
        return c18238m0;
    }

    /* JADX INFO: renamed from: h0 */
    public C18238m0 m88789h0(C18238m0 c18238m0, String str) {
        c18238m0.getClass();
        str.getClass();
        return c18238m0;
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: k */
    public void mo88550k(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        this.f93400e.mo88550k(m88788f0(c18238m0, "createDirectory", MapBundleKey.MapObjKey.OBJ_DIR), z10);
    }

    @Override // p614rp.AbstractC18249s
    /* JADX INFO: renamed from: n */
    public void mo88551n(C18238m0 c18238m0, boolean z10) throws IOException {
        c18238m0.getClass();
        this.f93400e.mo88551n(m88788f0(c18238m0, "delete", "path"), z10);
    }

    public String toString() {
        return C15512k0.m79893b(getClass()).mo79884h() + '(' + this.f93400e + ')';
    }
}
