package com.baidu.navisdk.cmdrequest.commandparser;

import android.os.Message;
import com.baidu.navisdk.cmdrequest.C4535f;
import com.baidu.navisdk.cmdrequest.C4538i;
import com.baidu.navisdk.cmdrequest.C4539j;
import com.baidu.navisdk.cmdrequest.HttpPostDataBase;
import com.baidu.navisdk.util.common.LogUtil;
import com.baidu.navisdk.util.http.center.InterfaceC7339m;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CmdGeneralHttpPostDataFunc extends HttpPostDataBase {

    /* JADX INFO: renamed from: e */
    public static final String f21727e = "CmdGeneralHttpPostDataFunc";

    /* JADX INFO: renamed from: f */
    private static final HashMap<C4538i, InterfaceC4529a> f21728f = new HashMap<>();

    /* JADX INFO: renamed from: d */
    private InterfaceC4529a f21729d = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralHttpPostDataFunc$a */
    public interface InterfaceC4529a {
        /* JADX INFO: renamed from: a */
        List<InterfaceC7339m> mo20074a();

        /* JADX INFO: renamed from: b */
        String mo20075b();

        /* JADX INFO: renamed from: c */
        File mo20076c();

        int getRequestType();

        String getUrl();

        boolean parseResponseJSON(JSONObject jSONObject);
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostDataBase, com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        InterfaceC4529a interfaceC4529a = this.f21729d;
        if (interfaceC4529a == null || interfaceC4529a.getRequestType() == 1) {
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

    @Override // com.baidu.navisdk.cmdrequest.HttpPostDataBase, com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: c */
    public void mo20041c() {
        if (this.f21706b.f21749f) {
            return;
        }
        LogUtil.m37974e(f21727e, "exec() handleSuccess");
        C4538i c4538i = this.f21706b;
        Message messageObtainMessage = c4538i.f21748e.obtainMessage(c4538i.f21750g);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.obj = new C4539j(this.f21706b, this.f21703c);
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostDataBase
    /* JADX INFO: renamed from: d */
    public List<InterfaceC7339m> mo20048d() {
        InterfaceC4529a interfaceC4529a = this.f21729d;
        if (interfaceC4529a != null) {
            return interfaceC4529a.mo20074a();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostDataBase
    /* JADX INFO: renamed from: e */
    public File mo20049e() {
        InterfaceC4529a interfaceC4529a = this.f21729d;
        if (interfaceC4529a != null) {
            return interfaceC4529a.mo20076c();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostDataBase
    /* JADX INFO: renamed from: f */
    public String mo20050f() {
        InterfaceC4529a interfaceC4529a = this.f21729d;
        if (interfaceC4529a != null) {
            return interfaceC4529a.mo20075b();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostDataBase
    /* JADX INFO: renamed from: g */
    public String mo20051g() {
        InterfaceC4529a interfaceC4529a = this.f21729d;
        if (interfaceC4529a != null) {
            return interfaceC4529a.getUrl();
        }
        return null;
    }

    @Override // com.baidu.navisdk.cmdrequest.HttpPostDataBase
    /* JADX INFO: renamed from: h */
    public void mo20052h() {
        InterfaceC4529a interfaceC4529a = this.f21729d;
        if (interfaceC4529a != null) {
            interfaceC4529a.parseResponseJSON(this.f21703c);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m20073a(C4538i c4538i, InterfaceC4529a interfaceC4529a) {
        f21728f.put(c4538i, interfaceC4529a);
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: b */
    public void mo20055b(C4538i c4538i) {
        this.f21729d = f21728f.get(c4538i);
    }
}
