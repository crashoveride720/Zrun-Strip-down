package com.baidu.navisdk.asr;

import android.os.Looper;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.interfaces.asr.C4675a;
import com.baidu.navisdk.module.cloudconfig.C5044f;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import com.hjq.permissions.Permission;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.navisdk.asr.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4342i {

    /* JADX INFO: renamed from: a */
    private static final List<String> f21313a;

    /* JADX INFO: renamed from: com.baidu.navisdk.asr.i$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Runnable f21314a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, Runnable runnable) {
            super(str, str2);
            this.f21314a = runnable;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            this.f21314a.run();
            return null;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f21313a = arrayList;
        arrayList.add("ugc_verify_common");
        arrayList.add("ugc_construct_verify");
        arrayList.add("ugc_doubt_break_verify");
        arrayList.add("ugc_door_yaw_verify");
        arrayList.add("ugc_verify_sample_without_ui");
        arrayList.add("ugc_event_verify");
        arrayList.add("ugc_cause_2");
    }

    /* JADX INFO: renamed from: a */
    public static void m19271a(Runnable runnable) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            runnable.run();
        } else {
            C7418c.m39119a().mo18732a((AbstractC7421f) new a("Asr-UI", null, runnable), new C7420e(2, 0));
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19273b() {
        try {
            return C4665a.m20958c().m20959a().checkSelfPermission(Permission.RECORD_AUDIO) == 0;
        } catch (Exception e10) {
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38123e()) {
                enumC7268i.m38128g("XDVoiceBNAsrUtils", "isHasRecordAudioPermission() error, e =" + e10.toString());
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static boolean m19275c() {
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static void m19276d() {
        EnumC7268i enumC7268i = EnumC7268i.ASR;
        if (enumC7268i.m38123e()) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length >= 5) {
                enumC7268i.m38106a("XDVoice", "XD", "XDCallStack", Arrays.asList(stackTrace).subList(2, 5));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4675a m19270a(String str) {
        if (TextUtils.isEmpty(str)) {
            C4338e.m19198E().m19241d();
            return null;
        }
        return C4340g.m19267a(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m19272a() {
        return C4338e.m19198E().m19258s() && C5044f.m23195c().f24119c.f24321v == 0 && m19273b() && !m19275c();
    }

    /* JADX INFO: renamed from: b */
    public static boolean m19274b(String str) {
        return f21313a.contains(str);
    }
}
