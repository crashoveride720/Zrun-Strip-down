package com.baidu.navisdk.behavrules.condition;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.event.C4487a;
import com.baidu.navisdk.behavrules.event.C4488b;
import com.baidu.navisdk.behavrules.event.C4489c;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.behavrules.util.C4505a;
import com.baidu.navisdk.behavrules.util.C4506b;
import com.baidu.navisdk.behavrules.util.C4507c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.i */
/* JADX INFO: loaded from: classes2.dex */
public class C4475i extends AbstractC4472f implements C4505a.b {

    /* JADX INFO: renamed from: d */
    private int f21586d;

    /* JADX INFO: renamed from: e */
    private String[] f21587e;

    /* JADX INFO: renamed from: f */
    private int f21588f;

    /* JADX INFO: renamed from: g */
    private int f21589g;

    /* JADX INFO: renamed from: h */
    private long f21590h;

    /* JADX INFO: renamed from: i */
    private long f21591i;

    /* JADX INFO: renamed from: j */
    private long f21592j;

    /* JADX INFO: renamed from: k */
    private String[] f21593k;

    /* JADX INFO: renamed from: l */
    private Runnable f21594l;

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.i$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4475i.this.f21558a.run();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.i$b */
    public static class b implements InterfaceC4477k {
        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4477k
        /* JADX INFO: renamed from: a */
        public InterfaceC4476j mo19783a(String str, InterfaceC4501c interfaceC4501c) {
            try {
                C4475i c4475i = new C4475i(interfaceC4501c);
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString("op_seq");
                if (!TextUtils.isEmpty(strOptString)) {
                    c4475i.f21587e = strOptString.split(">");
                }
                c4475i.f21592j = jSONObject.optInt("delay_notify") * 1000;
                c4475i.f21588f = jSONObject.optInt("overtime", 0) * 1000;
                c4475i.f21589g = jSONObject.optInt("seq_overtime", 0) * 1000;
                String strOptString2 = jSONObject.optString("reset_event");
                if (!TextUtils.isEmpty(strOptString2)) {
                    c4475i.f21593k = strOptString2.split("\\|");
                }
                return c4475i;
            } catch (JSONException e10) {
                C4506b.m19882a("BRuleUserOpCondition", "parse(), json = " + str + " e = " + e10);
                return null;
            }
        }
    }

    public C4475i(InterfaceC4501c interfaceC4501c) {
        super(interfaceC4501c);
        this.f21586d = 0;
        this.f21590h = 0L;
        this.f21591i = 0L;
        this.f21592j = 0L;
        this.f21594l = new a();
    }

    @Override // com.baidu.navisdk.behavrules.condition.AbstractC4467a, com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: d */
    public void mo19776d() {
        this.f21590h = 0L;
        this.f21586d = 0;
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: l */
    public EnumC4482d mo19777l() {
        return this.f21586d >= this.f21587e.length ? EnumC4482d.SUCCESS : EnumC4482d.FALSE;
    }

    @Override // com.baidu.navisdk.behavrules.condition.AbstractC4472f
    /* JADX INFO: renamed from: o */
    public void mo19778o() {
        mo19776d();
        C4505a.m19873a().m19876a(this, C4489c.class, new Class[0]);
        C4505a.m19873a().m19876a(this, C4488b.class, new Class[0]);
    }

    @Override // com.baidu.navisdk.behavrules.util.C4505a.b
    public void onEvent(Object obj) {
        int i10;
        int i11;
        if (obj instanceof C4487a) {
            String strMo19839m = this.f21558a.mo19839m();
            String[] strArr = this.f21593k;
            if (strArr != null) {
                for (String str : strArr) {
                    if (TextUtils.equals(str, ((C4487a) obj).m19813a())) {
                        C4506b.m19883b("BRuleUserOpCondition", "onEvent() matchResetEvent sceneId =" + strMo19839m);
                        mo19776d();
                        return;
                    }
                }
            }
            String[] strArr2 = this.f21587e;
            if (strArr2 == null || strArr2.length <= this.f21586d) {
                C4506b.m19883b("BRuleUserOpCondition", "onEvent() error, mOpIndex = " + this.f21586d + " sceneId = " + strMo19839m);
                return;
            }
            if (TextUtils.equals(((C4487a) obj).m19813a(), this.f21587e[this.f21586d])) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i12 = this.f21586d;
                if (i12 != 0 && (i11 = this.f21588f) != 0 && jCurrentTimeMillis - this.f21590h >= i11) {
                    C4506b.m19882a("BRuleUserOpCondition", "onEvent() out OverTime, sceneId = " + strMo19839m);
                    mo19776d();
                } else if (i12 == 0 || (i10 = this.f21589g) == 0 || jCurrentTimeMillis - this.f21591i < i10) {
                    C4506b.m19882a("BRuleUserOpCondition", "onEvent() matched, sceneId = " + strMo19839m + " index = " + this.f21586d);
                    int i13 = this.f21586d;
                    if (i13 == 0) {
                        this.f21591i = jCurrentTimeMillis;
                    }
                    this.f21590h = jCurrentTimeMillis;
                    this.f21586d = i13 + 1;
                } else {
                    C4506b.m19882a("BRuleUserOpCondition", "onEvent() out SeqOverTime, sceneId = " + strMo19839m);
                    mo19776d();
                }
            }
            if (mo19777l() == EnumC4482d.SUCCESS) {
                C4507c.m19886a().m19889a(this.f21594l, this.f21592j);
            }
        }
    }

    @Override // com.baidu.navisdk.behavrules.condition.AbstractC4472f
    /* JADX INFO: renamed from: p */
    public void mo19779p() {
        mo19776d();
        C4505a.m19873a().m19875a((C4505a.b) this);
        C4507c.m19886a().m19888a(this.f21594l);
    }
}
