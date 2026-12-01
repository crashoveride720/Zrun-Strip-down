package com.baidu.navisdk.behavrules.scene;

import android.text.TextUtils;
import com.baidu.navisdk.behavrules.C4462a;
import com.baidu.navisdk.behavrules.C4466c;
import com.baidu.navisdk.behavrules.util.C4506b;
import com.baidu.navisdk.behavrules.util.C4507c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.behavrules.scene.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4500b implements InterfaceC4502d {

    /* JADX INFO: renamed from: a */
    public String f21627a;

    /* JADX INFO: renamed from: b */
    public String f21628b;

    /* JADX INFO: renamed from: d */
    private C4462a f21630d;

    /* JADX INFO: renamed from: c */
    private List<InterfaceC4501c> f21629c = new ArrayList();

    /* JADX INFO: renamed from: e */
    private boolean f21631e = false;

    /* JADX INFO: renamed from: com.baidu.navisdk.behavrules.scene.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f21632a;

        public a(String str) {
            this.f21632a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4506b.m19883b("BRuleSceneSet", "resumeScenies() sceneType = " + this.f21632a);
            for (InterfaceC4501c interfaceC4501c : C4500b.this.f21629c) {
                if (TextUtils.equals(this.f21632a, interfaceC4501c.mo19832f())) {
                    interfaceC4501c.mo19826a(InterfaceC4501c.a.TIME_DIFF);
                }
            }
        }
    }

    public C4500b(C4462a c4462a) {
        this.f21630d = c4462a;
    }

    @Override // com.baidu.navisdk.behavrules.scene.InterfaceC4502d
    /* JADX INFO: renamed from: a */
    public void mo19845a(String str) {
        int iM19742a = this.f21630d.m19742a(str);
        C4506b.m19883b("BRuleSceneSet", "pauseSceines(),id = " + this.f21627a + "sceneType = " + str + " timeDiff = " + iM19742a);
        if (iM19742a == 0) {
            return;
        }
        for (InterfaceC4501c interfaceC4501c : this.f21629c) {
            if (TextUtils.equals(str, interfaceC4501c.mo19832f())) {
                interfaceC4501c.mo19829b(InterfaceC4501c.a.TIME_DIFF);
            }
        }
        C4507c.m19886a().m19889a(new a(str), iM19742a);
    }

    /* JADX INFO: renamed from: b */
    public C4462a m19846b() {
        return this.f21630d;
    }

    @Override // com.baidu.navisdk.behavrules.life.InterfaceC4498a
    /* JADX INFO: renamed from: c */
    public void mo19789c() {
        if (this.f21631e) {
            return;
        }
        Iterator<InterfaceC4501c> it = this.f21629c.iterator();
        while (it.hasNext()) {
            it.next().mo19789c();
        }
        C4506b.m19883b("BRuleSceneSet", "will running id = " + this.f21627a + " mSeneies = " + this.f21629c);
        C4466c.m19769c().m19773a(this);
        this.f21631e = true;
    }

    /* JADX INFO: renamed from: e */
    public List<InterfaceC4501c> m19847e() {
        return this.f21629c;
    }

    @Override // com.baidu.navisdk.behavrules.life.InterfaceC4498a
    /* JADX INFO: renamed from: a */
    public void mo19788a() {
        if (this.f21631e) {
            Iterator<InterfaceC4501c> it = this.f21629c.iterator();
            while (it.hasNext()) {
                it.next().mo19788a();
            }
            C4506b.m19883b("BRuleSceneSet", "stop id = " + this.f21627a + " mSeneies = " + this.f21629c);
            C4466c.m19769c().m19775b(this);
            this.f21631e = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19843a(int i10) {
        List<InterfaceC4501c> listM19847e = m19847e();
        if (listM19847e != null) {
            Iterator<InterfaceC4501c> it = listM19847e.iterator();
            while (it.hasNext()) {
                it.next().mo19824a(i10);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m19844a(InterfaceC4501c interfaceC4501c) {
        this.f21629c.add(interfaceC4501c);
    }

    /* JADX INFO: renamed from: a */
    public static C4500b m19841a(String str, C4462a c4462a) {
        try {
            C4500b c4500b = new C4500b(c4462a);
            JSONObject jSONObject = new JSONObject(str);
            c4500b.f21627a = jSONObject.optString("id", "naviVoice");
            c4500b.f21628b = jSONObject.optString("version", "1");
            return c4500b;
        } catch (JSONException e10) {
            C4506b.m19882a("BRuleSceneSet", "parseBNAsrSceneSet(), json = " + str + " e = " + e10);
            return null;
        }
    }
}
