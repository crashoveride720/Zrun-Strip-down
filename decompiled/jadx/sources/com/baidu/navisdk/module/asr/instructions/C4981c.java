package com.baidu.navisdk.module.asr.instructions;

import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.navisdk.asr.AbstractC4334a;
import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.asr.model.C4354a;
import com.baidu.navisdk.asr.sceneguide.C4360a;
import com.baidu.navisdk.asr.sceneguide.C4362c;
import com.baidu.navisdk.comapi.routeguide.BNRouteGuider;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.model.asr.C4866b;
import com.baidu.navisdk.module.asr.model.C4982a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4981c {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.c$a */
    public class a extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            return C4980b.m22794a(c4866b.f22941C0.f23032a, true);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.c$b */
    public class b extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4354a c4354aM19356k = new C4354a().m19335a("NaviPage", Long.valueOf(System.currentTimeMillis()), "").m19350e(C4982a.m22807c()).m19355j(C4982a.m22810f()).m19356k(c4866b.f23026z0);
            Boolean bool = Boolean.TRUE;
            String strM19339a = c4354aM19356k.m19334a(bool).m19357l(bool).m19339a();
            C4675a c4675aM22800b = C4980b.m22800b(c4866b.f22941C0.f23032a, true);
            c4675aM22800b.f22326e = strM19339a;
            return c4675aM22800b;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.c$c */
    public class c extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            return new C4675a.a().m21140b(c4866b.f22941C0.f23032a).m21137a("1216").m21145e(true).m21143c(true).m21142c(C4338e.m19198E().m19251l().mo19331b().m19356k(c4866b.f23026z0).m19357l(Boolean.TRUE).m19344c((Object) "scene_confirm").m19339a()).m21138a(true).m21144d(true).m21139a();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.c$d */
    public class d extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4360a c4360aM19396a = C4362c.m19395a().m19396a(c4866b.f23026z0);
            if (c4360aM19396a == null) {
                C4338e.m19198E().m19241d();
                return null;
            }
            C4338e.m19198E().m19228a(c4360aM19396a.m19388a());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.c$e */
    public class e extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4980b.m22796a("3.c.l.6");
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(c4866b.f23005p) && !TextUtils.equals(c4866b.f23005p, "当前")) {
                return C4980b.m22799b("暂不支持该指令");
            }
            BNRouteGuider.getInstance().getRouteInfoInUniform(39, bundle);
            String string = bundle.getString("content");
            if (TextUtils.isEmpty(string)) {
                string = "前方因车流量大导致拥堵，请小心驾驶";
            }
            return C4980b.m22799b(string);
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.instructions.c$f */
    public class f extends AbstractC4334a {
        @Override // com.baidu.navisdk.asr.AbstractC4334a
        /* JADX INFO: renamed from: a */
        public C4675a mo19188a(C4866b c4866b) {
            C4979a.m22790a().m22791a(c4866b.f23026z0);
            return C4980b.m22799b("好的，已为您开启小度唤醒");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m22801a() {
        new a().m19189a("common_speak_voice");
        new b().m19189a("common_speak_ask");
        new c().m19189a("common_speak_confirm");
        new d().m19189a("speak_again");
        new e().m19189a("jam_reason");
        new f().m19189a("xd_wakeup_setting");
    }
}
