package com.baidu.navisdk.comapi.tts;

import android.text.TextUtils;
import com.baidu.navisdk.jni.nativeif.JNIStatisticsControl;
import com.baidu.navisdk.util.common.EnumC7268i;
import com.baidu.navisdk.util.statistic.userop.C7411b;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4622d {

    /* JADX INFO: renamed from: a */
    private Map<String, String> f22087a = Collections.synchronizedMap(new LinkedHashMap());

    /* JADX INFO: renamed from: b */
    private TTSPlayerControl.InterfaceC4617f f22088b = new c();

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.d$a */
    public class a extends AbstractC7421f<d, String> {
        public a(String str, d dVar) {
            super(str, dVar);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (getInData() == null || TextUtils.isEmpty(getInData().f22096c)) {
                EnumC7268i.TTS.m38122e("add", "pStrTag is null");
                return null;
            }
            EnumC7268i.TTS.m38122e("TTSJniStat", "add, recordPstrTag = " + getInData().f22096c);
            C4622d.this.f22087a.put(getInData().f22095b, getInData().f22096c);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.d$b */
    public class b extends AbstractC7421f<d, String> {
        public b(String str, d dVar) {
            super(str, dVar);
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            EnumC7268i enumC7268i = EnumC7268i.TTS;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("TTSJniStat", "recordAddResult(),execute,speechInfo" + getInData());
            }
            if (getInData() == null || getInData().f22097d == 1) {
                return null;
            }
            if (C4622d.this.f22087a.containsKey(getInData().f22095b)) {
                C4622d c4622d = C4622d.this;
                c4622d.m20737a((String) c4622d.f22087a.get(getInData().f22095b), getInData().f22097d);
                C4622d.this.f22087a.remove(getInData().f22095b);
                return null;
            }
            if (!enumC7268i.m38120d()) {
                return null;
            }
            enumC7268i.m38122e("TTSJniStat", "recordAddResult(),execute,no speechId = " + getInData().f22095b);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.d$c */
    public class c extends TTSPlayerControl.C4618g {

        /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.d$c$a */
        public class a extends AbstractC7421f<String, String> {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ String f22092a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, String str3) {
                super(str, str2);
                this.f22092a = str3;
            }

            @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
            public String execute() {
                EnumC7268i enumC7268i = EnumC7268i.TTS;
                if (enumC7268i.m38120d()) {
                    enumC7268i.m38122e("TTSJniStat", "onPlayEnd speechId = " + this.f22092a + " statMap =" + C4622d.this.f22087a.toString());
                }
                if (!C4622d.this.f22087a.containsKey(this.f22092a)) {
                    if (enumC7268i.m38120d()) {
                        enumC7268i.m38122e("TTSJniStat", "onPlayEnd, speechId not contains = " + this.f22092a);
                    }
                    return null;
                }
                Iterator it = C4622d.this.f22087a.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    boolean zEquals = TextUtils.equals(str, this.f22092a);
                    c cVar = c.this;
                    if (zEquals) {
                        C4622d.this.m20737a(str2, 1);
                        break;
                    }
                    C4622d.this.m20737a(str2, 0);
                }
                return null;
            }
        }

        public c() {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        /* JADX INFO: renamed from: a */
        public void mo20693a(String str) {
        }

        @Override // com.baidu.navisdk.comapi.tts.TTSPlayerControl.InterfaceC4617f
        public void onPlayEnd(String str) {
            C7418c.m39119a().mo18734b(new a("TTSJniStat onPlayEnd", null, str), new C7420e(101, 0));
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.comapi.tts.d$d */
    public static class d {

        /* JADX INFO: renamed from: a */
        private String f22094a;

        /* JADX INFO: renamed from: b */
        private String f22095b;

        /* JADX INFO: renamed from: c */
        private String f22096c;

        /* JADX INFO: renamed from: d */
        private int f22097d;

        /* JADX INFO: renamed from: e */
        private int f22098e;

        public d(String str, String str2, String str3, int i10, int i11) {
            this.f22094a = str;
            this.f22095b = str2;
            this.f22096c = str3;
            this.f22097d = i10;
            this.f22098e = i11;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer("SpeechInfo{speech='");
            stringBuffer.append(this.f22094a);
            stringBuffer.append("', speechId='");
            stringBuffer.append(this.f22095b);
            stringBuffer.append("', pStrTag='");
            stringBuffer.append(this.f22096c);
            stringBuffer.append("', result=");
            stringBuffer.append(this.f22097d);
            stringBuffer.append(", bPreempt=");
            stringBuffer.append(this.f22098e);
            stringBuffer.append('}');
            return stringBuffer.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m20737a(String str, int i10) {
        EnumC7268i enumC7268i = EnumC7268i.TTS;
        if (enumC7268i.m38120d()) {
            enumC7268i.m38122e("TTSJniStat", "setJNIPlayResult, pstrTag:" + str + ",reason:" + i10);
        }
        if (i10 == 1) {
            JNIStatisticsControl.sInstance.setTTSTextPlayResult(str, "Success");
        } else {
            JNIStatisticsControl.sInstance.setTTSTextPlayResult(str, "Fail_" + i10);
        }
        C7411b.m39083r().m39089b("d.1.3.6");
    }

    /* JADX INFO: renamed from: b */
    public void m20740b(d dVar) {
        C7418c.m39119a().mo18734b(new b("TTSJniStat recordAddResult", dVar), new C7420e(101, 0));
    }

    /* JADX INFO: renamed from: a */
    public void m20738a() {
        TTSPlayerControl.addTTSPlayStateListener(this.f22088b);
    }

    /* JADX INFO: renamed from: a */
    public void m20739a(d dVar) {
        C7418c.m39119a().mo18734b(new a("TTSJniStat add", dVar), new C7420e(101, 0));
    }
}
