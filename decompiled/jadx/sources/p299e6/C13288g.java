package p299e6;

import android.content.Context;
import android.os.Build;
import p276d6.C13017b;
import p324f6.C13582g;
import p362h6.C14170p;
import p431k6.InterfaceC15243a;
import p748y5.EnumC20543k;

/* JADX INFO: renamed from: e6.g */
/* JADX INFO: loaded from: classes.dex */
public class C13288g extends AbstractC13284c<C13017b> {
    public C13288g(Context context, InterfaceC15243a interfaceC15243a) {
        super(C13582g.m72688c(context, interfaceC15243a).m72691d());
    }

    @Override // p299e6.AbstractC13284c
    /* JADX INFO: renamed from: b */
    public boolean mo71542b(C14170p c14170p) {
        if (c14170p.f78232j.m96906b() != EnumC20543k.UNMETERED) {
            return Build.VERSION.SDK_INT >= 30 && c14170p.f78232j.m96906b() == EnumC20543k.TEMPORARILY_UNMETERED;
        }
        return true;
    }

    @Override // p299e6.AbstractC13284c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean mo71543c(C13017b c13017b) {
        return !c13017b.m70156a() || c13017b.m70157b();
    }
}
