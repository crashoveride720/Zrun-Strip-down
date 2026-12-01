package p720x4;

import android.media.metrics.LogSessionId;
import android.view.Surface;
import androidx.media3.common.C1072a;

/* JADX INFO: renamed from: x4.g */
/* JADX INFO: loaded from: classes.dex */
public final class C19967g implements InterfaceC19977i.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19977i.a f99028a;

    /* JADX INFO: renamed from: b */
    public String f99029b;

    /* JADX INFO: renamed from: c */
    public String f99030c;

    public C19967g(InterfaceC19977i.a aVar) {
        this.f99028a = aVar;
    }

    @Override // p720x4.InterfaceC19977i.a
    /* JADX INFO: renamed from: a */
    public InterfaceC19977i mo94767a(C1072a c1072a, LogSessionId logSessionId) throws C20013q1 {
        InterfaceC19977i interfaceC19977iMo94767a = this.f99028a.mo94767a(c1072a, logSessionId);
        this.f99029b = interfaceC19977iMo94767a.getName();
        return interfaceC19977iMo94767a;
    }

    @Override // p720x4.InterfaceC19977i.a
    /* JADX INFO: renamed from: b */
    public InterfaceC19977i mo94768b(C1072a c1072a, Surface surface, boolean z10, LogSessionId logSessionId) throws C20013q1 {
        InterfaceC19977i interfaceC19977iMo94768b = this.f99028a.mo94768b(c1072a, surface, z10, logSessionId);
        this.f99030c = interfaceC19977iMo94768b.getName();
        return interfaceC19977iMo94768b;
    }

    /* JADX INFO: renamed from: c */
    public String m94769c() {
        return this.f99029b;
    }

    /* JADX INFO: renamed from: d */
    public String m94770d() {
        return this.f99030c;
    }
}
