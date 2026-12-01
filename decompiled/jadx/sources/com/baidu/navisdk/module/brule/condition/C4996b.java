package com.baidu.navisdk.module.brule.condition;

import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.condition.AbstractC4472f;
import com.baidu.navisdk.behavrules.condition.InterfaceC4476j;
import com.baidu.navisdk.behavrules.condition.InterfaceC4477k;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.comapi.tts.TTSPlayerControl;
import com.baidu.navisdk.module.brule.business.util.C4993c;
import com.baidu.navisdk.util.common.EnumC7268i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.brule.condition.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4996b extends AbstractC4472f {

    /* JADX INFO: renamed from: d */
    protected int f23868d;

    /* JADX INFO: renamed from: e */
    private long f23869e;

    /* JADX INFO: renamed from: f */
    private int f23870f;

    /* JADX INFO: renamed from: com.baidu.navisdk.module.brule.condition.b$a */
    public static class a implements InterfaceC4477k {
        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4477k
        /* JADX INFO: renamed from: a */
        public InterfaceC4476j mo19783a(String str, InterfaceC4501c interfaceC4501c) {
            try {
                C4996b c4996b = new C4996b(interfaceC4501c);
                JSONObject jSONObject = new JSONObject(str);
                c4996b.f23868d = jSONObject.getInt("priority");
                c4996b.f23870f = jSONObject.optInt("overtime") * 1000;
                return c4996b;
            } catch (JSONException e10) {
                EnumC7268i enumC7268i = EnumC7268i.ASR;
                if (enumC7268i.m38123e()) {
                    enumC7268i.m38128g("behavRulesBNAsrProrityStratgy", "parse(), json = " + str + " scene = " + interfaceC4501c);
                }
                e10.printStackTrace();
                return null;
            }
        }
    }

    public C4996b(InterfaceC4501c interfaceC4501c) {
        super(interfaceC4501c);
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: l */
    public EnumC4482d mo19777l() {
        int i10 = this.f23868d;
        if (i10 == 1) {
            return EnumC4482d.SUCCESS;
        }
        if (i10 == 2) {
            if (!TTSPlayerControl.getTTSPlayStatus()) {
                return EnumC4482d.SUCCESS;
            }
            EnumC7268i enumC7268i = EnumC7268i.ASR;
            if (enumC7268i.m38120d()) {
                enumC7268i.m38122e("behavRulesBNAsrProrityStratgy", "isAllMatched(), 添加到TTS监听");
            }
            C4993c.m22846a().m22851b(this);
            return EnumC4482d.ERROR_WAIT;
        }
        if (i10 != 3) {
            if (i10 != 4) {
                return EnumC4482d.ERROR_STOP;
            }
            return (TTSPlayerControl.getTTSPlayStatus() || C4993c.m22848b() < 10) ? EnumC4482d.ERROR_RESETVALUE : EnumC4482d.SUCCESS;
        }
        if (!TTSPlayerControl.getTTSPlayStatus() && C4993c.m22848b() >= 10) {
            return EnumC4482d.SUCCESS;
        }
        EnumC7268i enumC7268i2 = EnumC7268i.ASR;
        if (enumC7268i2.m38120d()) {
            enumC7268i2.m38122e("behavRulesBNAsrProrityStratgy", "isAllMatched(), 下个诱导播报时间短, 添加到TTS监听");
        }
        if (C4993c.m22846a().m22850a(this)) {
            this.f23869e = System.currentTimeMillis();
        }
        return EnumC4482d.ERROR_WAIT;
    }

    @Override // com.baidu.navisdk.behavrules.condition.AbstractC4472f
    /* JADX INFO: renamed from: o */
    public void mo19778o() {
    }

    @Override // com.baidu.navisdk.behavrules.condition.AbstractC4472f
    /* JADX INFO: renamed from: p */
    public void mo19779p() {
        C4993c.m22846a().m22852c(this);
        C4993c.m22846a().m22853d(this);
    }

    /* JADX INFO: renamed from: q */
    public boolean m22858q() {
        return System.currentTimeMillis() - this.f23869e >= ((long) this.f23870f);
    }

    /* JADX INFO: renamed from: r */
    public void m22859r() {
        InterfaceC4501c interfaceC4501c = this.f21558a;
        if (interfaceC4501c != null) {
            interfaceC4501c.mo19830d();
        }
    }

    /* JADX INFO: renamed from: s */
    public void m22860s() {
        InterfaceC4501c interfaceC4501c = this.f21558a;
        if (interfaceC4501c == null || !interfaceC4501c.mo19837k()) {
            return;
        }
        this.f21558a.run();
    }
}
