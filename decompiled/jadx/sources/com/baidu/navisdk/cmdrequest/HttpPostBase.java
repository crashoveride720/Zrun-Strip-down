package com.baidu.navisdk.cmdrequest;

import android.os.Message;
import android.text.TextUtils;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.AbstractC7333g;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class HttpPostBase extends AbstractC4525a {

    /* JADX INFO: renamed from: c */
    protected JSONObject f21701c;

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            this.f21705a.m20090a(C4537h.m20099b(1));
            return this.f21705a;
        }
        LogUtil.m37974e("HttpCommandBase", "exec() url=" + mo20046e());
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        C7328b.m38537a().mo18694b(mo20046e(), C7329c.m38542a(mo20045d()), new C4523a(), c7331e);
        if (!this.f21705a.m20093a()) {
            return this.f21705a;
        }
        mo20047f();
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
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f21701c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    /* JADX INFO: renamed from: d */
    public abstract List<InterfaceC7339m> mo20045d();

    /* JADX INFO: renamed from: e */
    public abstract String mo20046e();

    /* JADX INFO: renamed from: f */
    public void mo20047f() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.HttpPostBase$a */
    public class C4523a extends AbstractC7333g {
        public C4523a() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("HttpCommandBase", "exec.ok statusCode=" + i10 + ", s=" + str);
            if (TextUtils.isEmpty(str)) {
                HttpPostBase.this.f21705a.m20090a(C4537h.m20098a(4));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                HttpPostBase httpPostBase = HttpPostBase.this;
                httpPostBase.f21701c = jSONObject;
                httpPostBase.f21705a.m20096c();
            } catch (JSONException unused) {
                HttpPostBase.this.f21705a.m20090a(C4537h.m20098a(3));
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("HttpCommandBase", "exec.err statusCode=" + i10 + ", s=" + str);
            HttpPostBase.this.f21705a.m20090a(C4537h.m20098a(5));
        }
    }
}
