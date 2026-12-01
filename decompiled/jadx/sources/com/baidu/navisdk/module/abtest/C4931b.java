package com.baidu.navisdk.module.abtest;

import android.os.Bundle;
import android.os.Looper;
import com.baidu.navisdk.framework.interfaces.InterfaceC4672a;
import com.baidu.navisdk.jni.nativecontrol.DefaultJniNavControl;
import com.baidu.navisdk.module.abtest.model.AbstractC4942k;
import com.baidu.navisdk.module.cloudconfig.C5045g;
import com.baidu.navisdk.module.statistics.abtest.AbstractC5337a;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.worker.AbstractC7421f;
import com.baidu.navisdk.util.worker.AbstractCallableC7422g;
import com.baidu.navisdk.util.worker.C7418c;
import com.baidu.navisdk.util.worker.C7420e;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4931b extends AbstractC5337a implements InterfaceC4672a {

    /* JADX INFO: renamed from: b */
    private static Object f23684b = new Object();

    /* JADX INFO: renamed from: a */
    private Map<Integer, AbstractC4942k> f23685a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.baidu.navisdk.module.abtest.b$a */
    public class a extends AbstractC7421f<String, String> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23686a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, int i10) {
            super(str, str2);
            this.f23686a = i10;
        }

        @Override // com.baidu.navisdk.util.worker.AbstractC7421f, com.baidu.navisdk.util.worker.AbstractCallableC7422g
        public String execute() {
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e(AbstractCallableC7422g.TAG, "removeDataOnMainThread->");
            }
            C4931b.this.m22585q(this.f23686a);
            return null;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m22583B() {
        try {
            mo21131a(new C5045g().m23265e());
        } catch (Exception e10) {
            if (LogUtil.LOGGABLE) {
                LogUtil.printException("ABTest_initABTestDataFromLocal", e10);
                e10.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m22585q(int i10) {
        this.f23685a.remove(Integer.valueOf(i10));
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4672a
    /* JADX INFO: renamed from: I */
    public void mo21130I() {
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ABTest", "onInit->");
        }
        m22583B();
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4672a
    /* JADX INFO: renamed from: a */
    public void mo21131a(JSONObject jSONObject) {
        boolean aBTestBuffer = DefaultJniNavControl.sInstance.setABTestBuffer(jSONObject == null ? "" : jSONObject.toString());
        if (LogUtil.LOGGABLE) {
            StringBuilder sb2 = new StringBuilder("onDataUpdate->abTestJson=");
            sb2.append(jSONObject == null ? "null" : jSONObject.toString());
            sb2.append(", result=");
            sb2.append(aBTestBuffer);
            LogUtil.m37974e("ABTest", sb2.toString());
        }
        Map<Integer, AbstractC4942k> map = this.f23685a;
        if (map == null || map.entrySet() == null || (r4 = this.f23685a.entrySet().iterator()) == null) {
            return;
        }
        for (Map.Entry<Integer, AbstractC4942k> entry : this.f23685a.entrySet()) {
            if (entry != null && entry.getValue() != null) {
                entry.getValue().mo22594r();
            }
        }
    }

    @Override // com.baidu.navisdk.module.statistics.abtest.AbstractC5337a, com.baidu.navisdk.framework.interfaces.InterfaceC4672a
    /* JADX INFO: renamed from: f */
    public Bundle mo21132f(int i10) {
        Bundle bundle = new Bundle();
        if (i10 > 0) {
            boolean aBTestResultById = DefaultJniNavControl.sInstance.getABTestResultById(i10, bundle);
            if (LogUtil.LOGGABLE) {
                LogUtil.m37974e("ABTest", "getABTestResultById->id=" + i10 + ", result=" + aBTestResultById + ", bundle=" + bundle);
            }
        }
        return bundle;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4672a
    /* JADX INFO: renamed from: h */
    public AbstractC4942k mo21133h(int i10) {
        AbstractC4942k abstractC4942kM22582a;
        AbstractC4942k abstractC4942k = this.f23685a.get(Integer.valueOf(i10));
        if (abstractC4942k != null) {
            return abstractC4942k;
        }
        synchronized (f23684b) {
            try {
                abstractC4942kM22582a = this.f23685a.get(Integer.valueOf(i10));
                if (abstractC4942kM22582a == null && (abstractC4942kM22582a = C4930a.m22582a(i10, this)) != null) {
                    this.f23685a.put(Integer.valueOf(i10), abstractC4942kM22582a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return abstractC4942kM22582a;
    }

    @Override // com.baidu.navisdk.framework.interfaces.InterfaceC4672a
    /* JADX INFO: renamed from: k */
    public void mo21134k(int i10) {
        this.f23685a.get(Integer.valueOf(i10)).m20614k();
    }

    @Override // com.baidu.navisdk.module.statistics.abtest.AbstractC5337a
    /* JADX INFO: renamed from: p */
    public void mo22586p(int i10) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            C7418c.m39119a().mo18732a((AbstractC7421f) new a("ABTestCenter_removeDataOnMainThread", null, i10), new C7420e(99, 0));
            return;
        }
        if (LogUtil.LOGGABLE) {
            LogUtil.m37974e("ABTestCenter", "removeDataOnMainThread->main thread");
        }
        m22585q(i10);
    }
}
