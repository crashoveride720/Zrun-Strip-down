package com.baidu.navisdk.module.brule;

import com.baidu.navisdk.behavrules.util.C4506b;
import com.baidu.navisdk.module.brule.business.C4989a;
import com.baidu.navisdk.util.common.EnumC7268i;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.c */
/* JADX INFO: loaded from: classes2.dex */
public class C4994c {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.c$a */
    public class a implements C4506b.a {
        @Override // com.baidu.navisdk.behavrules.util.C4506b.a
        /* JADX INFO: renamed from: a */
        public void mo19884a(String str, String str2) {
            EnumC7268i enumC7268i = EnumC7268i.BRULE;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e(str, str2);
            }
        }

        @Override // com.baidu.navisdk.behavrules.util.C4506b.a
        /* JADX INFO: renamed from: b */
        public void mo19885b(String str, String str2) {
            EnumC7268i enumC7268i = EnumC7268i.BRULE;
            if (enumC7268i.m38117c()) {
                enumC7268i.m38116c(str, str2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m22854a() {
        m22856c();
        m22855b();
    }

    /* JADX INFO: renamed from: b */
    private static void m22855b() {
        new C4989a().m22837a();
    }

    /* JADX INFO: renamed from: c */
    private static void m22856c() {
        C4506b.m19881a(new a());
    }
}
