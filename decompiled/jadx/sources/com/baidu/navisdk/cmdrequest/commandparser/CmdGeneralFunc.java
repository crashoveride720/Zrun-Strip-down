package com.baidu.navisdk.cmdrequest.commandparser;

import android.os.Message;
import com.baidu.navisdk.cmdrequest.AbstractC4525a;
import com.baidu.navisdk.cmdrequest.C4535f;
import com.baidu.navisdk.cmdrequest.C4538i;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class CmdGeneralFunc extends AbstractC4525a {

    /* JADX INFO: renamed from: d */
    private static final HashMap<C4538i, InterfaceC4528a> f21725d = new HashMap<>();

    /* JADX INFO: renamed from: c */
    private InterfaceC4528a f21726c = null;

    /* JADX INFO: renamed from: com.baidu.navisdk.cmdrequest.commandparser.CmdGeneralFunc$a */
    public interface InterfaceC4528a {
        /* JADX INFO: renamed from: a */
        C4535f m20072a();
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: a */
    public C4535f mo20040a() {
        InterfaceC4528a interfaceC4528a = this.f21726c;
        if (interfaceC4528a == null) {
            return null;
        }
        return interfaceC4528a.m20072a();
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

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: c */
    public void mo20041c() {
        C4538i c4538i = this.f21706b;
        if (c4538i.f21749f) {
            return;
        }
        Message messageObtainMessage = c4538i.f21748e.obtainMessage(c4538i.f21750g);
        messageObtainMessage.arg1 = 0;
        messageObtainMessage.sendToTarget();
        this.f21706b.f21749f = true;
    }

    @Override // com.baidu.navisdk.cmdrequest.AbstractC4525a
    /* JADX INFO: renamed from: b */
    public void mo20055b(C4538i c4538i) {
        this.f21726c = f21725d.get(c4538i);
    }
}
