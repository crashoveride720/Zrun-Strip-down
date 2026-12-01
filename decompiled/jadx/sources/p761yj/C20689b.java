package p761yj;

import java.lang.ref.SoftReference;
import p683vj.C19528b;
import p683vj.C19533g;
import p787zj.InterfaceC21255a;

/* JADX INFO: renamed from: yj.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C20689b implements InterfaceC21255a {
    @Override // p787zj.InterfaceC21255a
    /* JADX INFO: renamed from: a */
    public <T> T mo97283a(String str, Object obj, C19528b c19528b) {
        SoftReference<Object> softReferenceRemove;
        if (c19528b == null || c19528b.m93708a() != 0 || !C19533g.m93751h().keySet().contains(c19528b.m93709b()) || (softReferenceRemove = C19533g.m93751h().remove(c19528b.m93709b())) == null) {
            return null;
        }
        return (T) softReferenceRemove.get();
    }
}
