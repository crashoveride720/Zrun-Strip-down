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
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class HttpPostDataBase extends AbstractC4525a {

    /* JADX INFO: renamed from: c */
    protected JSONObject f21703c;

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            this.f21705a.m20090a(C4537h.m20099b(1));
            return this.f21705a;
        }
        LogUtil.m37974e("HttpPostFileBase", "exec() url=" + mo20051g());
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        c7331e.f35024b = mo20050f();
        c7331e.f35025c = mo20049e();
        C7328b.m38537a().mo18694b(mo20051g(), C7329c.m38542a(mo20048d()), new C4524a(), c7331e);
        if (!this.f21705a.m20093a()) {
            return this.f21705a;
        }
        mo20052h();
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
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f21703c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    /* JADX INFO: renamed from: d */
    public abstract List<InterfaceC7339m> mo20048d();

    /* JADX INFO: renamed from: e */
    public abstract File mo20049e();

    /* JADX INFO: renamed from: f */
    public abstract String mo20050f();

    /* JADX INFO: renamed from: g */
    public abstract String mo20051g();

    /* JADX INFO: renamed from: h */
    public void mo20052h() {
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.HttpPostDataBase$a */
    public class C4524a extends AbstractC7333g {
        public C4524a() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18937a(int i10, String str) {
            LogUtil.m37974e("HttpPostFileBase", "exec.ok statusCode=" + i10 + ", s=" + str);
            if (TextUtils.isEmpty(str)) {
                HttpPostDataBase.this.f21705a.m20090a(C4537h.m20098a(4));
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                HttpPostDataBase httpPostDataBase = HttpPostDataBase.this;
                httpPostDataBase.f21703c = jSONObject;
                httpPostDataBase.f21705a.m20096c();
            } catch (JSONException unused) {
                HttpPostDataBase.this.f21705a.m20090a(C4537h.m20098a(3));
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7333g
        /* JADX INFO: renamed from: a */
        public void mo18938a(int i10, String str, Throwable th2) {
            LogUtil.m37974e("HttpPostFileBase", "exec.err statusCode=" + i10 + ", s=" + str);
            HttpPostDataBase.this.f21705a.m20090a(C4537h.m20098a(5));
        }
    }
}
