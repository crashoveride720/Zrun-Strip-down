package p396ii;

import p608ri.InterfaceC18149c;

/* JADX INFO: renamed from: ii.b */
/* JADX INFO: loaded from: classes2.dex */
public class C14631b implements InterfaceC14630a {

    /* JADX INFO: renamed from: b */
    public static C14631b f80088b;

    /* JADX INFO: renamed from: a */
    public InterfaceC14630a f80089a;

    /* JADX INFO: renamed from: b */
    public static C14631b m76174b() {
        if (f80088b == null) {
            synchronized (C14631b.class) {
                try {
                    if (f80088b == null) {
                        f80088b = new C14631b();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f80088b;
    }

    @Override // p396ii.InterfaceC14630a
    /* JADX INFO: renamed from: a */
    public InterfaceC18149c mo76173a() {
        InterfaceC14630a interfaceC14630a = this.f80089a;
        if (interfaceC14630a == null) {
            return null;
        }
        interfaceC14630a.mo76173a();
        return null;
    }
}
