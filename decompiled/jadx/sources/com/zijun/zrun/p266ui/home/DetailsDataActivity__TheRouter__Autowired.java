package com.zijun.zrun.p266ui.home;

import androidx.annotation.Keep;
import java.util.Iterator;
import p583qj.C17709h;
import p683vj.C19528b;
import p787zj.InterfaceC21255a;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class DetailsDataActivity__TheRouter__Autowired {
    public static final DetailsDataActivity__TheRouter__Autowired INSTANCE = new DetailsDataActivity__TheRouter__Autowired();
    private static final String TAG = "Created by kymjs, and KSP Version is 1.3.1.";
    private static final String THEROUTER_APT_VERSION = "1.3.1";

    private DetailsDataActivity__TheRouter__Autowired() {
    }

    public static final void autowiredInject(Object obj) {
        obj.getClass();
        if (obj instanceof DetailsDataActivity) {
            DetailsDataActivity detailsDataActivity = (DetailsDataActivity) obj;
            Iterator<InterfaceC21255a> it = C17709h.m86339g().iterator();
            it.getClass();
            while (it.hasNext()) {
                InterfaceC21255a next = it.next();
                next.getClass();
                try {
                    Integer num = (Integer) next.mo97283a("kotlin.Int", detailsDataActivity, new C19528b("kotlin.Int", "type", 0, "", "com.zijun.zrun.ui.home.DetailsDataActivity", "type", false, "No desc."));
                    if (num != null) {
                        detailsDataActivity.m68687g0(num.intValue());
                    }
                } catch (Exception e10) {
                    if (C17709h.m86344l()) {
                        e10.printStackTrace();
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
