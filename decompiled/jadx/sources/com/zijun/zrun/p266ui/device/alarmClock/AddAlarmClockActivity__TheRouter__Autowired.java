package com.zijun.zrun.p266ui.device.alarmClock;

import androidx.annotation.Keep;
import java.util.Iterator;
import nl.C16499b;
import p583qj.C17709h;
import p683vj.C19528b;
import p787zj.InterfaceC21255a;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class AddAlarmClockActivity__TheRouter__Autowired {
    public static final AddAlarmClockActivity__TheRouter__Autowired INSTANCE = new AddAlarmClockActivity__TheRouter__Autowired();
    private static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    private static final String THEROUTER_APT_VERSION = "1.3.1";

    private AddAlarmClockActivity__TheRouter__Autowired() {
    }

    public static final void autowiredInject(Object obj) {
        obj.getClass();
        if (obj instanceof AddAlarmClockActivity) {
            AddAlarmClockActivity addAlarmClockActivity = (AddAlarmClockActivity) obj;
            Iterator<InterfaceC21255a> it = C17709h.m86339g().iterator();
            it.getClass();
            while (it.hasNext()) {
                InterfaceC21255a next = it.next();
                next.getClass();
                InterfaceC21255a interfaceC21255a = next;
                try {
                    C16499b c16499b = (C16499b) interfaceC21255a.mo97283a("com.zijun.zrun.core.db.entities.AlarmClockEntity", addAlarmClockActivity, new C19528b("com.zijun.zrun.core.db.entities.AlarmClockEntity", "alarmClockEntity", 0, "", "com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity", "alarmClockEntity", false, "No desc."));
                    if (c16499b != null) {
                        addAlarmClockActivity.m67248h0(c16499b);
                    }
                } catch (Exception e10) {
                    if (C17709h.m86344l()) {
                        e10.printStackTrace();
                    }
                }
                try {
                    Boolean bool = (Boolean) interfaceC21255a.mo97283a("kotlin.Boolean", addAlarmClockActivity, new C19528b("kotlin.Boolean", "isUpdate", 0, "", "com.zijun.zrun.ui.device.alarmClock.AddAlarmClockActivity", "isUpdate", false, "No desc."));
                    if (bool != null) {
                        addAlarmClockActivity.m67250j0(bool.booleanValue());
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
