package com.zijun.zrun.p266ui.device.alarmClock;

import androidx.annotation.Keep;
import java.util.Iterator;
import p583qj.C17709h;
import p683vj.C19528b;
import p787zj.InterfaceC21255a;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class SelectRingActivity__TheRouter__Autowired {
    public static final SelectRingActivity__TheRouter__Autowired INSTANCE = new SelectRingActivity__TheRouter__Autowired();
    private static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    private static final String THEROUTER_APT_VERSION = "1.3.1";

    private SelectRingActivity__TheRouter__Autowired() {
    }

    public static final void autowiredInject(Object obj) {
        obj.getClass();
        if (obj instanceof SelectRingActivity) {
            SelectRingActivity selectRingActivity = (SelectRingActivity) obj;
            Iterator<InterfaceC21255a> it = C17709h.m86339g().iterator();
            it.getClass();
            while (it.hasNext()) {
                InterfaceC21255a next = it.next();
                next.getClass();
                InterfaceC21255a interfaceC21255a = next;
                try {
                    Integer num = (Integer) interfaceC21255a.mo97283a("kotlin.Int", selectRingActivity, new C19528b("kotlin.Int", "count", 0, "", "com.zijun.zrun.ui.device.alarmClock.SelectRingActivity", "count", false, "No desc."));
                    if (num != null) {
                        selectRingActivity.m67278R(num.intValue());
                    }
                } catch (Exception e10) {
                    if (C17709h.m86344l()) {
                        e10.printStackTrace();
                    }
                }
                try {
                    Integer num2 = (Integer) interfaceC21255a.mo97283a("kotlin.Int", selectRingActivity, new C19528b("kotlin.Int", "ringIndex", 0, "", "com.zijun.zrun.ui.device.alarmClock.SelectRingActivity", "ringIndex", false, "No desc."));
                    if (num2 != null) {
                        selectRingActivity.m67279S(num2.intValue());
                    }
                } catch (Exception e11) {
                    if (C17709h.m86344l()) {
                        e11.printStackTrace();
                    }
                }
            }
        }
    }

    public static final String getTAG() {
        return TAG;
    }

    public static /* synthetic */ void getTAG$annotations() {
    }

    public static final String getTHEROUTER_APT_VERSION() {
        return THEROUTER_APT_VERSION;
    }

    public static /* synthetic */ void getTHEROUTER_APT_VERSION$annotations() {
    }
}
