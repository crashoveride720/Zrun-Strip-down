package com.zijun.zrun.p266ui.device.record;

import androidx.annotation.Keep;
import java.util.Iterator;
import p583qj.C17709h;
import p683vj.C19528b;
import p787zj.InterfaceC21255a;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class RecordSummaryActivity__TheRouter__Autowired {
    public static final RecordSummaryActivity__TheRouter__Autowired INSTANCE = new RecordSummaryActivity__TheRouter__Autowired();
    private static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    private static final String THEROUTER_APT_VERSION = "1.3.1";

    private RecordSummaryActivity__TheRouter__Autowired() {
    }

    public static final void autowiredInject(Object obj) {
        obj.getClass();
        if (obj instanceof RecordSummaryActivity) {
            RecordSummaryActivity recordSummaryActivity = (RecordSummaryActivity) obj;
            Iterator<InterfaceC21255a> it = C17709h.m86339g().iterator();
            it.getClass();
            while (it.hasNext()) {
                InterfaceC21255a next = it.next();
                next.getClass();
                InterfaceC21255a interfaceC21255a = next;
                try {
                    Integer num = (Integer) interfaceC21255a.mo97283a("kotlin.Int", recordSummaryActivity, new C19528b("kotlin.Int", "functionType", 0, "", "com.zijun.zrun.ui.device.record.RecordSummaryActivity", "functionType", false, "No desc."));
                    if (num != null) {
                        recordSummaryActivity.m68321c0(num.intValue());
                    }
                } catch (Exception e10) {
                    if (C17709h.m86344l()) {
                        e10.printStackTrace();
                    }
                }
                try {
                    String str = (String) interfaceC21255a.mo97283a("kotlin.String", recordSummaryActivity, new C19528b("kotlin.String", "recordDuration", 0, "", "com.zijun.zrun.ui.device.record.RecordSummaryActivity", "recordDuration", false, "No desc."));
                    if (str != null) {
                        recordSummaryActivity.m68322d0(str);
                    }
                } catch (Exception e11) {
                    if (C17709h.m86344l()) {
                        e11.printStackTrace();
                    }
                }
                try {
                    String str2 = (String) interfaceC21255a.mo97283a("kotlin.String", recordSummaryActivity, new C19528b("kotlin.String", "recordFilePath", 0, "", "com.zijun.zrun.ui.device.record.RecordSummaryActivity", "recordFilePath", false, "No desc."));
                    if (str2 != null) {
                        recordSummaryActivity.m68323e0(str2);
                    }
                } catch (Exception e12) {
                    if (C17709h.m86344l()) {
                        e12.printStackTrace();
                    }
                }
                try {
                    String str3 = (String) interfaceC21255a.mo97283a("kotlin.String", recordSummaryActivity, new C19528b("kotlin.String", "recordId", 0, "", "com.zijun.zrun.ui.device.record.RecordSummaryActivity", "recordId", false, "No desc."));
                    if (str3 != null) {
                        recordSummaryActivity.m68324f0(str3);
                    }
                } catch (Exception e13) {
                    if (C17709h.m86344l()) {
                        e13.printStackTrace();
                    }
                }
                try {
                    String str4 = (String) interfaceC21255a.mo97283a("kotlin.String", recordSummaryActivity, new C19528b("kotlin.String", "recordTitle", 0, "", "com.zijun.zrun.ui.device.record.RecordSummaryActivity", "recordTitle", false, "No desc."));
                    if (str4 != null) {
                        recordSummaryActivity.m68325g0(str4);
                    }
                } catch (Exception e14) {
                    if (C17709h.m86344l()) {
                        e14.printStackTrace();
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
