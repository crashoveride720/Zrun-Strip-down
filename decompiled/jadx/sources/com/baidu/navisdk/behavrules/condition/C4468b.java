package com.baidu.navisdk.behavrules.condition;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.EnumC4482d;
import com.baidu.navisdk.behavrules.scene.InterfaceC4501c;
import com.baidu.navisdk.behavrules.util.C4506b;
import com.baidu.navisdk.behavrules.util.C4507c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4468b extends AbstractC4472f {

    /* JADX INFO: renamed from: d */
    protected int f21560d;

    /* JADX INFO: renamed from: e */
    protected int f21561e;

    /* JADX INFO: renamed from: f */
    protected List<C4469c> f21562f;

    /* JADX INFO: renamed from: g */
    private Runnable f21563g;

    /* JADX INFO: renamed from: h */
    private Runnable f21564h;

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4468b.this.mo19777l() == EnumC4482d.SUCCESS) {
                C4468b.this.m19781r();
            }
            C4468b c4468b = C4468b.this;
            if (c4468b.f21560d > 0) {
                c4468b.m19782s();
            }
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.b$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4468b.this.f21558a.run();
        }
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.condition.b$c */
    public static class c implements InterfaceC4477k {
        @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4477k
        /* JADX INFO: renamed from: a */
        public InterfaceC4476j mo19783a(String str, InterfaceC4501c interfaceC4501c) {
            C4469c c4469cM19784a;
            try {
                C4468b c4468b = new C4468b(interfaceC4501c);
                JSONObject jSONObject = new JSONObject(str);
                c4468b.f21561e = jSONObject.optInt("delay_notify", 0) * 1000;
                c4468b.f21560d = jSONObject.optInt("looper_time", -1) * 1000;
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, "delay_notify") && !TextUtils.equals(next, "looper_time") && (c4469cM19784a = C4469c.m19784a(next, jSONObject.getString(next), interfaceC4501c.mo19828b())) != null) {
                        c4468b.f21562f.add(c4469cM19784a);
                    }
                }
                return c4468b;
            } catch (JSONException e10) {
                C4506b.m19882a("BRuleDataCondition", "parse(), json = " + str + " e = " + e10);
                return null;
            }
        }
    }

    public C4468b(InterfaceC4501c interfaceC4501c) {
        super(interfaceC4501c);
        this.f21560d = -1;
        this.f21561e = 0;
        this.f21562f = new ArrayList();
        this.f21563g = new a();
        this.f21564h = new b();
    }

    @Override // com.baidu.navisdk.behavrules.condition.InterfaceC4476j
    /* JADX INFO: renamed from: l */
    public EnumC4482d mo19777l() {
        Iterator<C4469c> it = this.f21562f.iterator();
        while (it.hasNext()) {
            if (!it.next().m19785a()) {
                return EnumC4482d.FALSE;
            }
        }
        return EnumC4482d.SUCCESS;
    }

    @Override // com.baidu.navisdk.behavrules.condition.AbstractC4472f
    /* JADX INFO: renamed from: o */
    public void mo19778o() {
        if (this.f21560d == -2000) {
            return;
        }
        m19782s();
    }

    @Override // com.baidu.navisdk.behavrules.condition.AbstractC4472f
    /* JADX INFO: renamed from: p */
    public void mo19779p() {
        m19780q();
    }

    /* JADX INFO: renamed from: q */
    public void m19780q() {
        C4507c.m19886a().m19890b(this.f21563g);
    }

    /* JADX INFO: renamed from: r */
    public void m19781r() {
        C4507c.m19886a().m19889a(this.f21564h, this.f21561e);
    }

    /* JADX INFO: renamed from: s */
    public void m19782s() {
        C4507c.m19886a().m19891b(this.f21563g, this.f21560d);
    }
}
