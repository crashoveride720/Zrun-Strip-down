package com.baidu.navisdk.cmdrequest.commandparser;

import android.os.Handler;
import android.os.Message;
import com.baidu.navisdk.cmdrequest.AbstractC4525a;
import com.baidu.navisdk.cmdrequest.C4535f;
import com.baidu.navisdk.cmdrequest.C4537h;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.cmdrequest.HttpGetBase;
import com.baidu.navisdk.framework.C4665a;
import com.baidu.navisdk.util.common.C7257c0;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.AbstractC7327a;
import com.baidu.navisdk.util.http.center.C7328b;
import com.baidu.navisdk.util.http.center.C7329c;
import com.baidu.navisdk.util.http.center.C7331e;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CmdGeneralHttpRequestFunc extends HttpGetBase {

    /* JADX INFO: renamed from: f */
    public static final String f21733f = "CmdGeneralHttpRequestFunc";

    /* JADX INFO: renamed from: g */
    private static final HashMap<C4538i, InterfaceC4532b> f21734g = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private InterfaceC4532b f21735d = null;

    /* JADX INFO: renamed from: e */
    byte[] f21736e = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc$b */
    public interface InterfaceC4532b {
        /* JADX INFO: renamed from: a */
        void mo20083a(byte[] bArr);

        List<InterfaceC7339m> getRequestParams();

        int getRequestType();

        String getUrl();

        boolean parseResponseJSON(JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: g */
    private C4535f m20082g() {
        InterfaceC4532b interfaceC4532b;
        if (!C7257c0.m38017d(C4665a.m20958c().m20959a())) {
            this.f21705a.m20090a(C4537h.m20099b(1));
            return this.f21705a;
        }
        LogUtil.m37974e(f21733f, "exec() url=" + mo20043e());
        C7331e c7331e = new C7331e();
        c7331e.f35023a = false;
        C7328b.m38537a().mo18692a(mo20043e(), C7329c.m38542a(mo20042d()), new C4531a(), c7331e);
        if (!this.f21705a.m20093a()) {
            return this.f21705a;
        }
        byte[] bArr = this.f21736e;
        if (bArr != null && (interfaceC4532b = this.f21735d) != null) {
            interfaceC4532b.mo20083a(bArr);
        }
        if (this.f21705a.m20093a()) {
            mo20041c();
        } else {
            mo20054b();
        }
        return this.f21705a;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpGetBase, com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        InterfaceC4532b interfaceC4532b = this.f21735d;
        if (interfaceC4532b == null || interfaceC4532b.getRequestType() == 1) {
            return super.mo20040a();
        }
        if (2 == this.f21735d.getRequestType()) {
            return m20082g();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: b */
    public void mo20054b() {
        C4538i c4538i = this.f21706b;
        if (c4538i.f21749f) {
            return;
        }
        Message messageObtainMessage = c4538i.f21748e.obtainMessage(c4538i.f21750g);
        messageObtainMessage.arg1 = this.f21705a.f21740a;
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f21698c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpGetBase, com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: c */
    public void mo20041c() {
        if (this.f21706b.f21749f) {
            return;
        }
        String str = f21733f;
        LogUtil.m37974e(str, "exec() handleSuccess");
        C4538i c4538i = this.f21706b;
        Handler handler = c4538i.f21748e;
        if (handler == null) {
            LogUtil.m37974e(str, "exec() handleSuccess -> mReqData.mHandler = null");
            return;
        }
        Message messageObtainMessage = handler.obtainMessage(c4538i.f21750g);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f21698c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpGetBase
    /* JADX INFO: renamed from: d */
    public List<InterfaceC7339m> mo20042d() {
        InterfaceC4532b interfaceC4532b = this.f21735d;
        if (interfaceC4532b != null) {
            return interfaceC4532b.getRequestParams();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpGetBase
    /* JADX INFO: renamed from: e */
    public String mo20043e() {
        InterfaceC4532b interfaceC4532b = this.f21735d;
        if (interfaceC4532b != null) {
            return interfaceC4532b.getUrl();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpGetBase
    /* JADX INFO: renamed from: f */
    public void mo20044f() {
        InterfaceC4532b interfaceC4532b = this.f21735d;
        if (interfaceC4532b != null) {
            interfaceC4532b.parseResponseJSON(this.f21698c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20079a(C4538i c4538i, InterfaceC4532b interfaceC4532b) {
        f21734g.put(c4538i, interfaceC4532b);
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: b */
    public void mo20055b(C4538i c4538i) {
        this.f21735d = f21734g.remove(c4538i);
    }

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpRequestFunc$a */
    public class C4531a extends AbstractC7327a {
        public C4531a() {
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19082a(int i10, byte[] bArr) {
            LogUtil.m37974e(CmdGeneralHttpRequestFunc.f21733f, "exec.ok statusCode=" + i10);
            CmdGeneralHttpRequestFunc cmdGeneralHttpRequestFunc = CmdGeneralHttpRequestFunc.this;
            if (bArr == null) {
                ((AbstractC4525a) cmdGeneralHttpRequestFunc).f21705a.m20090a(C4537h.m20098a(4));
            } else {
                cmdGeneralHttpRequestFunc.f21736e = bArr;
                ((AbstractC4525a) cmdGeneralHttpRequestFunc).f21705a.m20096c();
            }
        }

        @Override // com.baidu.navisdk.util.http.center.AbstractC7327a
        /* JADX INFO: renamed from: a */
        public void mo19083a(int i10, byte[] bArr, Throwable th2) {
            LogUtil.m37974e(CmdGeneralHttpRequestFunc.f21733f, "exec.err statusCode=" + i10);
            ((AbstractC4525a) CmdGeneralHttpRequestFunc.this).f21705a.m20090a(C4537h.m20098a(5));
        }
    }
}
