package com.baidu.navisdk.module.asr;

import com.baidu.navisdk.asr.C4338e;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;

/* JADX INFO: renamed from: com.baidu.navisdk.module.asr.h */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class C4978h {

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.h$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f23841a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Runnable runnable) {
            super(str, str2);
            this.f23841a = runnable;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            this.f23841a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.module.asr.h$b */
    public class b extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f23842a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Runnable runnable) {
            super(str, str2);
            this.f23842a = runnable;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            this.f23842a.run();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m22786a(String str, Runnable runnable) {
        C7418c.m39119a().mo39126c(new a("XDVoice-" + str, null, runnable), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: b */
    public static void m22788b(String str, Runnable runnable) {
        C7418c.m39119a().mo18732a((AbstractC7421f) new b("XDVoice-" + str, null, runnable), new C7420e(2, 0));
    }

    /* JADX INFO: renamed from: c */
    public static void m22789c(String str) {
        C4338e.m19198E().m19241d();
        m22787b(str);
    }

    /* JADX INFO: renamed from: a */
    public static void m22785a(String str) {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("XDVoice", str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m22787b(String str) {
        TTSPlayerControl.playXDTTSText(str, 1);
    }
}
