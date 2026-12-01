package com.baidu.navisdk.cmdrequest.commandparser;

import android.os.Message;
import com.baidu.navisdk.cmdrequest.C4535f;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.cmdrequest.HttpPostBase;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CmdGeneralHttpPostFunc extends HttpPostBase {

    /* JADX INFO: renamed from: e */
    public static final String f21730e = "CmdGeneralHttpPostFunc";

    /* JADX INFO: renamed from: f */
    private static final HashMap<C4538i, InterfaceC4530a> f21731f = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private InterfaceC4530a f21732d = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostFunc$a */
    public interface InterfaceC4530a {
        List<InterfaceC7339m> getRequestParams();

        int getRequestType();

        String getUrl();

        boolean parseResponseJSON(JSONObject jSONObject);
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostBase, com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        InterfaceC4530a interfaceC4530a = this.f21732d;
        if (interfaceC4530a == null || interfaceC4530a.getRequestType() == 1) {
            return super.mo20040a();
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
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostBase, com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: c */
    public void mo20041c() {
        if (this.f21706b.f21749f) {
            return;
        }
        LogUtil.m37974e(f21730e, "exec() handleSuccess");
        C4538i c4538i = this.f21706b;
        Message messageObtainMessage = c4538i.f21748e.obtainMessage(c4538i.f21750g);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f21701c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostBase
    /* JADX INFO: renamed from: d */
    public List<InterfaceC7339m> mo20045d() {
        InterfaceC4530a interfaceC4530a = this.f21732d;
        if (interfaceC4530a != null) {
            return interfaceC4530a.getRequestParams();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostBase
    /* JADX INFO: renamed from: e */
    public String mo20046e() {
        InterfaceC4530a interfaceC4530a = this.f21732d;
        if (interfaceC4530a != null) {
            return interfaceC4530a.getUrl();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostBase
    /* JADX INFO: renamed from: f */
    public void mo20047f() {
        InterfaceC4530a interfaceC4530a = this.f21732d;
        if (interfaceC4530a != null) {
            interfaceC4530a.parseResponseJSON(this.f21701c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20077a(C4538i c4538i, InterfaceC4530a interfaceC4530a) {
        f21731f.put(c4538i, interfaceC4530a);
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: b */
    public void mo20055b(C4538i c4538i) {
        this.f21732d = f21731f.get(c4538i);
    }
}
