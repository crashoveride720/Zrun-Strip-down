package com.baidu.navisdk.module.brule.business.util;

import android.os.Message;
import com.baidu.navisdk.behavrules.event.C4489c;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.util.listener.C7354a;
import com.baidu.navisdk.util.worker.loop.HandlerC7426a;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.util.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4991a {

    /* JADX INFO: renamed from: c */
    private static C4991a f23858c;

    /* JADX INFO: renamed from: a */
    int f23859a = 4;

    /* JADX INFO: renamed from: b */
    private final HandlerC7426a f23860b = new a("behavRules");

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.business.util.a$a */
    public class a extends HandlerC7426a {
        public a(String str) {
            super(str);
        }

        @Override // com.baidu.navisdk.util.worker.loop.HandlerC7426a
        public void onMessage(Message message) {
            int i10 = message.arg1;
            if (message.what == 5556) {
                if (i10 == 1 || i10 == 3) {
                    if (C4991a.this.f23859a == 4) {
                        C4505a.m19873a().m19879a(new C4489c("asr_e_s_call_offhook"));
                    }
                } else if (i10 == 4 && C4991a.this.f23859a == 3) {
                    C4505a.m19873a().m19879a(new C4489c("asr_e_s_call_idle"));
                }
                C4991a.this.f23859a = i10;
            }
        }
    }

    private C4991a() {
    }

    /* JADX INFO: renamed from: c */
    public static C4991a m22843c() {
        if (f23858c == null) {
            f23858c = new C4991a();
        }
        return f23858c;
    }

    /* JADX INFO: renamed from: a */
    public void m22844a() {
        C7354a.m38622a(this.f23860b);
    }

    /* JADX INFO: renamed from: b */
    public void m22845b() {
        C7354a.m38626b(this.f23860b);
    }
}
