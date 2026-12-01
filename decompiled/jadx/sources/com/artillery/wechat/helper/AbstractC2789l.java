package com.artillery.wechat.helper;

import com.artillery.wechat.model.WxAccountStatus;
import kotlin.jvm.internal.C15526s;
import no.InterfaceC16556a;
import p687vo.C19614g0;

/* JADX INFO: renamed from: com.artillery.wechat.helper.l */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2789l {
    /* JADX INFO: renamed from: a */
    public static final boolean m12304a(C2813x c2813x, long j10, String str, InterfaceC16556a interfaceC16556a) {
        boolean z10;
        c2813x.getClass();
        str.getClass();
        interfaceC16556a.getClass();
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            if (c2813x.m12507b(j10) && C15526s.m79938b(AbstractC2799q.m12386e(), C19614g0.m93920m1(str).toString())) {
                c2813x.m12508c();
                AbstractC2799q.m12401l(str);
                AbstractC2799q.m12399k();
                AbstractC2799q.m12400l();
                c2767a.m11994a(WxAccountStatus.IDLE);
                interfaceC16556a.invoke();
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m12306b(C2813x c2813x, long j10, String str, InterfaceC16556a interfaceC16556a) {
        boolean z10;
        c2813x.getClass();
        str.getClass();
        interfaceC16556a.getClass();
        C2767a c2767a = C2767a.f13136a;
        synchronized (c2767a.m12000d()) {
            if (c2813x.m12507b(j10) && C15526s.m79938b(AbstractC2799q.m12386e(), C19614g0.m93920m1(str).toString())) {
                c2813x.m12508c();
                AbstractC2799q.m12393h(str);
                AbstractC2799q.m12400l();
                c2767a.m11994a(WxAccountStatus.UNKNOWN);
                interfaceC16556a.invoke();
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m12305a(String str, String str2, InterfaceC16556a interfaceC16556a, InterfaceC16556a interfaceC16556a2, InterfaceC16556a interfaceC16556a3, InterfaceC16556a interfaceC16556a4, InterfaceC16556a interfaceC16556a5, InterfaceC16556a interfaceC16556a6, InterfaceC16556a interfaceC16556a7, InterfaceC16556a interfaceC16556a8) {
        interfaceC16556a.getClass();
        interfaceC16556a2.getClass();
        interfaceC16556a3.getClass();
        interfaceC16556a4.getClass();
        interfaceC16556a5.getClass();
        interfaceC16556a6.getClass();
        interfaceC16556a7.getClass();
        interfaceC16556a8.getClass();
        if (str != null && !C19614g0.m93923o0(str)) {
            return false;
        }
        if (str2 != null && !C19614g0.m93923o0(str2)) {
            return false;
        }
        interfaceC16556a.invoke();
        interfaceC16556a2.invoke();
        interfaceC16556a3.invoke();
        interfaceC16556a4.invoke();
        interfaceC16556a5.invoke();
        interfaceC16556a6.invoke();
        interfaceC16556a7.invoke();
        interfaceC16556a8.invoke();
        return true;
    }
}
