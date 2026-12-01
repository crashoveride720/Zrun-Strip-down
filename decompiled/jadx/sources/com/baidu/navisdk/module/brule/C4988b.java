package com.baidu.navisdk.module.brule;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.condition.InterfaceC4471e;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.module.brule.condition.C4995a;
import com.baidu.navisdk.module.brule.condition.C4996b;
import com.baidu.navisdk.module.brule.matchpage.C4997a;
import com.baidu.navisdk.module.brule.matchpage.C4998b;
import com.baidu.navisdk.module.brule.matchpage.C4999c;
import com.baidu.navisdk.module.brule.matchpage.C5000d;
import com.baidu.navisdk.module.brule.matchpage.C5001e;
import com.baidu.navisdk.module.brule.matchpage.C5002f;
import com.baidu.navisdk.module.dynamicui.bubble.C5055a;
import com.baidu.navisdk.module.dynamicui.dialog.C5061a;
import com.baidu.navisdk.module.dynamicui.talos.C5076a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4988b {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.b$a */
    public class a implements InterfaceC4471e {
        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4471e
        /* JADX INFO: renamed from: a */
        public String mo19787a(String str) {
            if (TextUtils.equals(str, "0")) {
                return "common_type";
            }
            return TextUtils.equals(str, "1") ? "click_type" : str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4462a m22834a() {
        C4462a c4462a = new C4462a(C4665a.m20958c().m20959a());
        m22836b(c4462a);
        m22835a(c4462a);
        c4462a.m19750a(C4987a.m22820l());
        c4462a.m19751a("speak", new C4996b.a());
        c4462a.m19751a("scene_type", new C4995a());
        c4462a.m19744a(2);
        c4462a.m19761f("0");
        c4462a.m19759e("0");
        c4462a.m19746a(new a());
        return c4462a;
    }

    /* JADX INFO: renamed from: b */
    private static void m22836b(C4462a c4462a) {
        c4462a.m19749a(new C5000d());
        c4462a.m19748a(new C4997a());
        c4462a.m19748a(new C4999c());
        c4462a.m19748a(new C4998b());
        c4462a.m19748a(new C5001e());
        c4462a.m19748a(C5002f.m22861a());
        c4462a.m19748a(C5002f.m22862b());
        c4462a.m19748a(C5002f.m22864d());
        c4462a.m19748a(C5002f.m22863c());
    }

    /* JADX INFO: renamed from: a */
    private static void m22835a(C4462a c4462a) {
        c4462a.m19745a(new C5061a());
        c4462a.m19745a(new C5055a());
        c4462a.m19745a(new C5076a());
    }
}
