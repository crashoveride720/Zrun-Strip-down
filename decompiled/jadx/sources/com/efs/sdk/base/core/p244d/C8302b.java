package com.efs.sdk.base.core.p244d;

import com.efs.sdk.base.core.config.GlobalInfo;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p239a.C8264a;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.record.AbsRecordLog;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.efs.sdk.base.core.d.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C8302b extends AbsRecordLog {

    /* JADX INFO: renamed from: a */
    private String f40187a;

    /* JADX INFO: renamed from: b */
    private String f40188b;

    /* JADX INFO: renamed from: c */
    private String f40189c;

    /* JADX INFO: renamed from: d */
    private String f40190d;

    /* JADX INFO: renamed from: e */
    private long f40191e;

    /* JADX INFO: renamed from: f */
    private long f40192f;

    public C8302b(String str, String str2, String str3) {
        super("wa");
        this.f40191e = 0L;
        this.f40192f = 0L;
        this.f40187a = str;
        this.f40188b = str2;
        this.f40190d = str3;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:SS", Locale.CHINA);
        C8264a.m43909a();
        this.f40189c = simpleDateFormat.format(new Date(C8264a.m43912b()));
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final byte[] generate() {
        String strGenerateString = generateString();
        if (ControllerCenter.getGlobalEnvStruct().isPrintLogDetail()) {
            Log.m44029i("efs.base", strGenerateString);
        }
        return strGenerateString.getBytes();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String generateString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lt=event`ev_ct=");
        sb2.append(this.f40187a);
        sb2.append("`ev_ac=");
        sb2.append(this.f40188b);
        sb2.append("`tm=");
        sb2.append(this.f40189c);
        sb2.append("`dn=");
        sb2.append(this.f40190d);
        sb2.append("`");
        for (Map.Entry<String, Object> entry : this.dataMap.entrySet()) {
            sb2.append(entry.getKey());
            sb2.append("=");
            sb2.append(entry.getValue());
            sb2.append("`");
        }
        return sb2.subSequence(0, sb2.length() - 1).toString();
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String getLinkId() {
        return "";
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final String getLinkKey() {
        return "";
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final long getLogBeginTime() {
        return this.f40191e;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final long getLogEndTime() {
        return this.f40192f;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final void insertGlobal(GlobalInfo globalInfo) {
        this.dataMap.putAll(globalInfo.getGlobalInfoMap());
        this.dataMap.putAll(ControllerCenter.getGlobalEnvStruct().getPublicParamMap());
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final void setLogBeginTime(long j10) {
        this.f40191e = j10;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public final void setLogEndTime(long j10) {
        this.f40192f = j10;
    }
}
