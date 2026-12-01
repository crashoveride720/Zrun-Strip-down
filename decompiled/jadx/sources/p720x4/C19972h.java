package p720x4;

import android.media.metrics.LogSessionId;
import androidx.media3.common.C1072a;

/* JADX INFO: renamed from: x4.h */
/* JADX INFO: loaded from: classes.dex */
public final class C19972h implements InterfaceC19977i.b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC19977i.b f99069a;

    /* JADX INFO: renamed from: b */
    public String f99070b;

    /* JADX INFO: renamed from: c */
    public String f99071c;

    public C19972h(InterfaceC19977i.b bVar) {
        this.f99069a = bVar;
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: a */
    public boolean mo94781a() {
        return this.f99069a.mo94781a();
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: b */
    public InterfaceC19977i mo94782b(C1072a c1072a, LogSessionId logSessionId) throws C20013q1 {
        InterfaceC19977i interfaceC19977iMo94782b = this.f99069a.mo94782b(c1072a, logSessionId);
        this.f99071c = interfaceC19977iMo94782b.getName();
        return interfaceC19977iMo94782b;
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: c */
    public boolean mo94783c() {
        return this.f99069a.mo94783c();
    }

    @Override // p720x4.InterfaceC19977i.b
    /* JADX INFO: renamed from: d */
    public InterfaceC19977i mo94784d(C1072a c1072a, LogSessionId logSessionId) throws C20013q1 {
        InterfaceC19977i interfaceC19977iMo94784d = this.f99069a.mo94784d(c1072a, logSessionId);
        this.f99070b = interfaceC19977iMo94784d.getName();
        return interfaceC19977iMo94784d;
    }

    /* JADX INFO: renamed from: e */
    public String m94785e() {
        return this.f99070b;
    }

    /* JADX INFO: renamed from: f */
    public String m94786f() {
        return this.f99071c;
    }
}
