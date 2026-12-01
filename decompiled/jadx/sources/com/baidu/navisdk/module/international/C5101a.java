package com.baidu.navisdk.module.international;

import android.content.Context;
import com.baidu.navisdk.embed.C4662R;
import com.baidu.navisdk.model.modelfactory.C4924c;
import com.baidu.navisdk.model.modelfactory.C4927f;
import com.baidu.navisdk.p159ui.util.TipTool;
import com.baidu.navisdk.util.jar.JarUtils;

/* JADX INFO: renamed from: com.baidu.navisdk.module.international.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5101a {
    /* JADX INFO: renamed from: a */
    public static boolean m23461a(Context context) {
        if (!m23462b()) {
            return false;
        }
        TipTool.onCreateToastDialog(context, JarUtils.getResources().getString(C4662R.string.nsdk_string_global_not_support));
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m23462b() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        return (c4927f == null || c4927f.m22505f() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static int m23460a() {
        C4927f c4927f = (C4927f) C4924c.m22463a().m22466a("RoutePlanModel");
        if (c4927f == null) {
            return 0;
        }
        return c4927f.m22505f();
    }
}
