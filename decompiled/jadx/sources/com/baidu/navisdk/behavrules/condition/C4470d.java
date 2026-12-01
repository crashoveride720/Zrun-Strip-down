package com.baidu.navisdk.behavrules.condition;

import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.behavrules.util.C4506b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.d */
/* JADX INFO: loaded from: classes2.dex */
public class C4470d extends AbstractC4467a {

    /* JADX INFO: renamed from: c */
    public int f21571c;

    /* JADX INFO: renamed from: d */
    public int f21572d;

    /* JADX INFO: renamed from: e */
    public int f21573e;

    /* JADX INFO: renamed from: f */
    public int f21574f;

    /* JADX INFO: renamed from: g */
    public int f21575g;

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.d$a */
    public static class a implements InterfaceC4477k {
        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4477k
        /* JADX INFO: renamed from: a */
        public InterfaceC4476j mo19783a(String str, InterfaceC4501c interfaceC4501c) {
            C4470d c4470d = new C4470d(interfaceC4501c);
            try {
                JSONObject jSONObject = new JSONObject(str);
                jSONObject.optInt("timediff", -1);
                c4470d.f21571c = jSONObject.optInt("one_day", -1);
                c4470d.f21575g = jSONObject.optInt("week", -1);
                c4470d.f21574f = jSONObject.optInt("one_month", -1);
                c4470d.f21572d = jSONObject.optInt("once_navi", -1);
                c4470d.f21573e = jSONObject.optInt("lifetime", -1);
                return c4470d;
            } catch (JSONException e10) {
                C4506b.m19883b("BRuleFreqStratgy", "parse(), json = " + str + " e = " + e10);
                return null;
            }
        }
    }

    public C4470d(InterfaceC4501c interfaceC4501c) {
        super(interfaceC4501c);
        this.f21571c = -1;
        this.f21572d = -1;
        this.f21573e = -1;
        this.f21574f = -1;
        this.f21575g = -1;
    }

    /* JADX INFO: renamed from: b */
    public boolean m19786b(int i10) {
        return i10 >= 0;
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: l */
    public EnumC4482d mo19777l() {
        if (this.f21558a == null) {
            return EnumC4482d.ERROR_STOP;
        }
        if (m19786b(this.f21572d) && this.f21559b.m19760f().m19868j(this.f21558a.mo19833g()) >= this.f21572d) {
            return EnumC4482d.FALSE_MATCH_ONCE;
        }
        if (m19786b(this.f21571c) && this.f21559b.m19760f().m19865g(this.f21558a.mo19833g()) >= this.f21571c) {
            return EnumC4482d.ERROR_STOP;
        }
        if (m19786b(this.f21575g) && this.f21559b.m19760f().m19870l(this.f21558a.mo19833g()) >= this.f21575g) {
            return EnumC4482d.ERROR_STOP;
        }
        if (!m19786b(this.f21574f) || this.f21559b.m19760f().m19867i(this.f21558a.mo19833g()) < this.f21574f) {
            return (!m19786b(this.f21573e) || this.f21559b.m19760f().m19866h(this.f21558a.mo19833g()) < this.f21573e) ? EnumC4482d.SUCCESS : EnumC4482d.ERROR_STOP;
        }
        return EnumC4482d.ERROR_STOP;
    }
}
