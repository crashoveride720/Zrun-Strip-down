package p789zl;

import cm.AbstractC2273l0;
import p687vo.C19614g0;

/* JADX INFO: renamed from: zl.e0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21284e0 {

    /* JADX INFO: renamed from: a */
    public static final C21284e0 f103104a = new C21284e0();

    /* JADX INFO: renamed from: a */
    public final AbstractC2273l0 m99199a(String str) {
        str.getClass();
        if (C19614g0.m93895a0(str, "在进行中", false, 2, null)) {
            return AbstractC2273l0.a.f10206b;
        }
        if (C19614g0.m93895a0(str, "超时", false, 2, null)) {
            return AbstractC2273l0.d.f10209b;
        }
        if (C19614g0.m93895a0(str, "没有可用", false, 2, null)) {
            return AbstractC2273l0.b.f10207b;
        }
        return (C19614g0.m93895a0(str, "缺少定位权限", false, 2, null) || C19614g0.m93895a0(str, "权限异常", false, 2, null)) ? AbstractC2273l0.c.f10208b : new AbstractC2273l0.e(str);
    }
}
