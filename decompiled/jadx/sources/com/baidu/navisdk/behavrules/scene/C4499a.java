package com.baidu.navisdk.behavrules.scene;

import android.util.SparseArray;
import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.action.C4463a;
import com.baidu.navisdk.behavrules.action.InterfaceC4464b;
import com.baidu.navisdk.behavrules.condition.InterfaceC4476j;
import com.baidu.navisdk.behavrules.condition.InterfaceC4479m;
import com.baidu.navisdk.behavrules.util.C4506b;
import com.umeng.ccg.C11902a;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.scene.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4499a implements InterfaceC4501c {

    /* JADX INFO: renamed from: b */
    protected C4462a f21615b;

    /* JADX INFO: renamed from: c */
    public String f21616c;

    /* JADX INFO: renamed from: d */
    public String f21617d;

    /* JADX INFO: renamed from: f */
    private C4463a f21619f;

    /* JADX INFO: renamed from: g */
    protected String f21620g;

    /* JADX INFO: renamed from: h */
    protected String f21621h;

    /* JADX INFO: renamed from: i */
    protected String f21622i;

    /* JADX INFO: renamed from: j */
    protected int f21623j;

    /* JADX INFO: renamed from: l */
    protected InterfaceC4502d f21625l;

    /* JADX INFO: renamed from: m */
    private int f21626m;

    /* JADX INFO: renamed from: a */
    private SparseArray<Boolean> f21614a = new SparseArray<>();

    /* JADX INFO: renamed from: e */
    public List<InterfaceC4476j> f21618e = new ArrayList();

    /* JADX INFO: renamed from: k */
    private boolean f21624k = false;

    public C4499a(C4462a c4462a, InterfaceC4502d interfaceC4502d) {
        this.f21615b = c4462a;
        this.f21625l = interfaceC4502d;
    }

    /* JADX INFO: renamed from: a */
    public static C4499a m19822a(String str, String str2, C4462a c4462a, C4500b c4500b) {
        try {
            C4499a c4499a = new C4499a(c4462a, c4500b);
            JSONObject jSONObject = new JSONObject(str2);
            c4499a.f21616c = str;
            String strOptString = jSONObject.optString("scene_type", c4462a.m19755c());
            if (c4462a.m19758e() != null) {
                strOptString = c4462a.m19758e().mo19787a(strOptString);
            }
            c4499a.f21621h = strOptString;
            c4499a.f21617d = jSONObject.optString("statistics_key", c4499a.f21616c);
            c4499a.f21622i = jSONObject.optString("occur_type", c4462a.m19757d());
            c4499a.f21623j = jSONObject.optInt("invoke_page", c4462a.m19752b());
            c4499a.f21626m = jSONObject.optInt("sort", 0);
            C4463a c4463aM19763a = C4463a.m19763a(jSONObject.getString(C11902a.f67838w), c4499a.f21615b);
            if (c4463aM19763a == null) {
                return null;
            }
            c4499a.m19825a(c4463aM19763a);
            c4499a.f21620g = jSONObject.optString("voice_recinfo");
            return c4499a;
        } catch (JSONException e10) {
            C4506b.m19883b("BRuleScene", "parse(), key = " + str + " json = " + str2 + " e = " + e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m19823o() {
        for (int i10 = 0; i10 < this.f21614a.size(); i10++) {
            if (!this.f21614a.valueAt(i10).booleanValue()) {
                return false;
            }
        }
        return this.f21623j == -1 || this.f21614a.get(InterfaceC4501c.a.ENTER_PAGE.m19848a(), Boolean.FALSE).booleanValue();
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: b */
    public void mo19829b(InterfaceC4501c.a aVar) {
        this.f21614a.put(aVar.m19848a(), Boolean.FALSE);
        if (this.f21624k) {
            for (InterfaceC4476j interfaceC4476j : this.f21618e) {
                if (interfaceC4476j instanceof InterfaceC4479m) {
                    ((InterfaceC4479m) interfaceC4476j).mo19788a();
                }
            }
            C4506b.m19883b("BRuleScene", "stop() mSceneId = " + this.f21616c);
            this.f21624k = false;
        }
    }

    @Override // com.baidu.navisdk.behavrules.life.InterfaceC4498a
    /* JADX INFO: renamed from: c */
    public void mo19789c() {
        mo19826a(InterfaceC4501c.a.BY_SCENESET);
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: d */
    public void mo19830d() {
        for (InterfaceC4476j interfaceC4476j : this.f21618e) {
            if (interfaceC4476j != null) {
                interfaceC4476j.mo19776d();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m19831e() {
        if (this.f21615b.m19760f() != null) {
            this.f21615b.m19760f().m19863e(this.f21617d);
            this.f21615b.m19760f().m19872n(this.f21621h);
        }
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: f */
    public String mo19832f() {
        return this.f21621h;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: g */
    public String mo19833g() {
        return this.f21617d;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: h */
    public String mo19834h() {
        return this.f21620g;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: i */
    public C4463a mo19835i() {
        return this.f21619f;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: j */
    public int mo19836j() {
        return this.f21626m;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: k */
    public boolean mo19837k() {
        return this.f21624k;
    }

    /* JADX INFO: renamed from: l */
    public boolean m19838l() {
        InterfaceC4464b interfaceC4464bM19753b = this.f21615b.m19753b(this.f21619f.m19764a());
        if (interfaceC4464bM19753b == null) {
            return false;
        }
        Object objMo19391a = interfaceC4464bM19753b.mo19391a((InterfaceC4501c) this);
        if (interfaceC4464bM19753b.mo19394a(objMo19391a, this.f21615b.m19743a())) {
            interfaceC4464bM19753b.mo19393a(objMo19391a);
            return true;
        }
        C4506b.m19883b("BRuleScene", "handleAction() fixData error scene =" + this);
        return false;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: m */
    public String mo19839m() {
        return this.f21616c;
    }

    /* JADX INFO: renamed from: n */
    public EnumC4482d m19840n() {
        C4506b.m19883b("BRuleScene", "isAllMatched() mSceneId =" + this.f21616c);
        if (!this.f21624k) {
            C4506b.m19883b("BRuleScene", "isAllMatched() error, not running");
            return EnumC4482d.ERROR_WAIT;
        }
        EnumC4482d enumC4482dM19756d = this.f21615b.m19756d(this.f21622i);
        if (enumC4482dM19756d == null) {
            C4506b.m19882a("BRuleScene", "isAllMatched(), 当前场景的判断条件为空");
            return EnumC4482d.ERROR_RESETVALUE;
        }
        if (enumC4482dM19756d != EnumC4482d.SUCCESS) {
            return enumC4482dM19756d;
        }
        for (int i10 = 0; i10 < this.f21618e.size(); i10++) {
            EnumC4482d enumC4482dMo19777l = this.f21618e.get(i10).mo19777l();
            if (enumC4482dMo19777l != EnumC4482d.SUCCESS) {
                C4506b.m19883b("BRuleScene", "isAllMatched(), 策略不满足条件" + this.f21618e.get(i10));
                return enumC4482dMo19777l;
            }
        }
        return EnumC4482d.SUCCESS;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    public void run() {
        EnumC4482d enumC4482dM19840n = m19840n();
        C4506b.m19883b("BRuleScene", "run(), result = " + enumC4482dM19840n + " scene = " + this);
        if (enumC4482dM19840n == EnumC4482d.SUCCESS) {
            if (m19838l()) {
                m19831e();
            } else {
                mo19829b(InterfaceC4501c.a.BY_ERROR);
            }
            this.f21625l.mo19845a(this.f21621h);
            return;
        }
        if (enumC4482dM19840n == EnumC4482d.ERROR_STOP) {
            mo19829b(InterfaceC4501c.a.BY_ERROR);
            return;
        }
        if (enumC4482dM19840n == EnumC4482d.ERROR_RESETVALUE) {
            mo19830d();
        } else if (enumC4482dM19840n != EnumC4482d.ERROR_WAIT && enumC4482dM19840n == EnumC4482d.FALSE_MATCH_ONCE) {
            mo19829b(InterfaceC4501c.a.ENTER_PAGE);
        }
    }

    public String toString() {
        return "BNAsrScene{mSceneId='" + this.f21616c + "'}";
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: b */
    public C4462a mo19828b() {
        return this.f21615b;
    }

    @Override // com.baidu.navisdk.behavrules.life.InterfaceC4498a
    /* JADX INFO: renamed from: a */
    public void mo19788a() {
        mo19829b(InterfaceC4501c.a.BY_SCENESET);
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: a */
    public void mo19824a(int i10) {
        int i11 = this.f21623j;
        if (i10 != i11 && ((i10 <= 0 || (i10 & i11) == 0) && i11 != -1)) {
            mo19829b(InterfaceC4501c.a.ENTER_PAGE);
        } else {
            mo19826a(InterfaceC4501c.a.ENTER_PAGE);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19827a(List<InterfaceC4476j> list) {
        this.f21618e = list;
    }

    /* JADX INFO: renamed from: a */
    public void m19825a(C4463a c4463a) {
        this.f21619f = c4463a;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4501c
    /* JADX INFO: renamed from: a */
    public void mo19826a(InterfaceC4501c.a aVar) {
        this.f21614a.put(aVar.m19848a(), Boolean.TRUE);
        if (!this.f21624k && m19823o()) {
            for (InterfaceC4476j interfaceC4476j : this.f21618e) {
                if (interfaceC4476j instanceof InterfaceC4479m) {
                    ((InterfaceC4479m) interfaceC4476j).mo19789c();
                }
            }
            C4506b.m19883b("BRuleScene", "start() mSceneId = " + this.f21616c);
            this.f21624k = true;
        }
    }
}
