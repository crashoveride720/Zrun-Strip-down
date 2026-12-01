package com.baidu.navisdk.cmdrequest;

import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.framework.message.C4751a;
import com.baidu.navisdk.framework.message.bean.C4765m;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class HttpGetBase extends AbstractC4525a {

    /* JADX INFO: renamed from: c */
    protected JSONObject f21698c;

    public HttpGetBase() {
        new ArrayList();
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            this.f21705a.m20090a(C4537h.m20099b(1));
            return this.f21705a;
        }
        String strMo20043e = mo20043e();
        LogUtil.m37974e("HttpGetBase", "exec() url=" + strMo20043e);
        C4765m c4765m = new C4765m();
        try {
            c4765m.f22445b = System.currentTimeMillis();
            c4765m.f22448e = mo20043e();
            c4765m.f22446c = ((long) strMo20043e.getBytes(StandardCharsets.UTF_8).length) * 8;
        } catch (Exception unused) {
        }
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        C7328b.m38537a().mo18692a(mo20043e(), C7329c.m38542a(mo20042d()), new C4522a(c4765m), c7331e);
        if (!this.f21705a.m20093a()) {
            return this.f21705a;
        }
        C4751a.m21395a().m21396d(c4765m);
        mo20044f();
        if (this.f21705a.m20093a()) {
            mo20041c();
        } else {
            mo20054b();
        }
        return this.f21705a;
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: c */
    public void mo20041c() {
        C4538i c4538i = this.f21706b;
        if (c4538i.f21749f || c4538i.f21752i != 1) {
            return;
        }
        Message messageObtainMessage = c4538i.f21748e.obtainMessage(c4538i.f21750g);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f21698c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    /* JADX INFO: renamed from: d */
    public abstract List<InterfaceC7339m> mo20042d();

    /* JADX INFO: renamed from: e */
    public abstract String mo20043e();

    /* JADX INFO: renamed from: f */
    public void mo20044f() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.HttpGetBase$a */
    public class C4522a extends AbstractC7333g {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4765m f21699a;

        public C4522a(C4765m c4765m) {
            this.f21699a = c4765m;
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("HttpGetBase", "exec.ok statusCode=" + i10 + ", s=" + str);
            if (TextUtils.isEmpty(str)) {
                HttpGetBase.this.f21705a.m20090a(C4537h.m20098a(4));
                return;
            }
            try {
                this.f21699a.f22447d = ((long) str.getBytes(StandardCharsets.UTF_8).length) * 8;
            } catch (Exception unused) {
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                HttpGetBase httpGetBase = HttpGetBase.this;
                httpGetBase.f21698c = jSONObject;
                httpGetBase.f21705a.m20096c();
            } catch (JSONException unused2) {
                HttpGetBase.this.f21705a.m20090a(C4537h.m20098a(3));
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("HttpGetBase", "exec.err statusCode=" + i10 + ", s=" + str);
            HttpGetBase.this.f21705a.m20090a(C4537h.m20098a(5));
        }
    }
}
