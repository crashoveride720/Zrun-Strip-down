package p299e6;

import android.content.Context;
import p276d6.C13017b;
import p324f6.C13582g;
import p362h6.C14170p;
import p431k6.InterfaceC15243a;
import p748y5.AbstractC20542j;
import p748y5.EnumC20543k;

/* JADX INFO: renamed from: e6.f */
/* JADX INFO: loaded from: classes.dex */
public class C13287f extends AbstractC13284c<C13017b> {

    /* JADX INFO: renamed from: e */
    public static final String f74900e = AbstractC20542j.m96938f("NetworkNotRoamingCtrlr");

    public C13287f(Context context, InterfaceC15243a interfaceC15243a) {
        super(C13582g.m72688c(context, interfaceC15243a).m72691d());
    }

    @Override // p299e6.AbstractC13284c
    /* JADX INFO: renamed from: b */
    public boolean mo71542b(C14170p c14170p) {
        return c14170p.f78232j.m96906b() == EnumC20543k.NOT_ROAMING;
    }

    @Override // p299e6.AbstractC13284c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean mo71543c(C13017b c13017b) {
        return (c13017b.m70156a() && c13017b.m70158c()) ? false : true;
    }
}
