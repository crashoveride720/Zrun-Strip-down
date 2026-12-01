package com.baidu.navisdk.behavrules.condition;

import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.util.C4506b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4473g implements InterfaceC4478l {

    /* JADX INFO: renamed from: a */
    private String f21577a;

    /* JADX INFO: renamed from: b */
    private C4462a f21578b;

    /* JADX INFO: renamed from: c */
    public int f21579c = -1;

    /* JADX INFO: renamed from: d */
    public int f21580d = -1;

    /* JADX INFO: renamed from: e */
    public int f21581e = -1;

    /* JADX INFO: renamed from: f */
    public int f21582f = -1;

    /* JADX INFO: renamed from: g */
    public int f21583g = -1;

    /* JADX INFO: renamed from: h */
    public int f21584h = -1;

    public C4473g(String str, C4462a c4462a) {
        this.f21577a = str;
        this.f21578b = c4462a;
    }

    /* JADX INFO: renamed from: a */
    public static C4473g m19790a(String str, String str2, C4462a c4462a) {
        try {
            C4473g c4473g = new C4473g(str, c4462a);
            JSONObject jSONObject = new JSONObject(str2);
            c4473g.f21579c = jSONObject.optInt("timediff", -1) * 1000;
            c4473g.f21580d = jSONObject.optInt("one_day", -1);
            c4473g.f21584h = jSONObject.optInt("week", -1);
            c4473g.f21583g = jSONObject.optInt("one_month", -1);
            c4473g.f21581e = jSONObject.optInt("once_navi", -1);
            c4473g.f21582f = jSONObject.optInt("lifetime", -1);
            return c4473g;
        } catch (JSONException e10) {
            C4506b.m19882a("BRuleTypeFreqCondition", "updateItem(), json = " + str2 + " e = " + e10);
            return null;
        }
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: d */
    public void mo19776d() {
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4478l
    /* JADX INFO: renamed from: e */
    public String mo19793e() {
        return this.f21577a;
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: l */
    public EnumC4482d mo19777l() {
        if (!m19791a()) {
            C4506b.m19883b("BRuleTypeFreqCondition", "isAllMatched(), 不满足Type时间间隔");
            return EnumC4482d.ERROR_RESETVALUE;
        }
        if (m19792a(this.f21580d) && this.f21578b.m19760f().m19865g(this.f21577a) >= this.f21580d) {
            return EnumC4482d.ERROR_STOP;
        }
        if (m19792a(this.f21584h) && this.f21578b.m19760f().m19870l(this.f21577a) >= this.f21584h) {
            return EnumC4482d.ERROR_STOP;
        }
        if (m19792a(this.f21583g) && this.f21578b.m19760f().m19867i(this.f21577a) >= this.f21583g) {
            return EnumC4482d.ERROR_STOP;
        }
        if (!m19792a(this.f21581e) || this.f21578b.m19760f().m19868j(this.f21577a) < this.f21581e) {
            return (!m19792a(this.f21582f) || this.f21578b.m19760f().m19866h(this.f21577a) < this.f21582f) ? EnumC4482d.SUCCESS : EnumC4482d.ERROR_STOP;
        }
        return EnumC4482d.FALSE_MATCH_ONCE;
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4478l
    /* JADX INFO: renamed from: n */
    public int mo19794n() {
        return this.f21579c;
    }

    /* JADX INFO: renamed from: a */
    public boolean m19791a() {
        return !m19792a(this.f21579c) || System.currentTimeMillis() - this.f21578b.m19760f().m19869k(this.f21577a) >= ((long) this.f21579c);
    }

    /* JADX INFO: renamed from: a */
    public boolean m19792a(int i10) {
        return i10 >= 0;
    }
}
