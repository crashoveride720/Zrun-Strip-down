package com.efs.sdk.base.protocol;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbsLog implements ILogProtocol {

    /* JADX INFO: renamed from: cp */
    private String f40252cp = "none";

    /* JADX INFO: renamed from: de */
    private byte f40253de = 1;
    private String logType;

    public AbsLog(String str) {
        this.logType = str;
    }

    @Override // com.efs.sdk.base.protocol.ILogProtocol
    public String getLogType() {
        return this.logType;
    }

    public boolean isCp() {
        return !this.f40252cp.equals("none");
    }

    public boolean isDe() {
        return this.f40253de != 1;
    }

    public void setCp(String str) {
        this.f40252cp = str;
    }

    public void setDe(byte b10) {
        this.f40253de = b10;
    }
}
