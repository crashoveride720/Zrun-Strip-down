package com.efs.sdk.base.core.model;

import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class LogDto {

    /* JADX INFO: renamed from: a */
    private C8308a f40211a;

    /* JADX INFO: renamed from: b */
    private C8309b f40212b = new C8309b();

    /* JADX INFO: renamed from: c */
    private byte[] f40213c;

    /* JADX INFO: renamed from: d */
    private File f40214d;

    public LogDto(String str, byte b10) {
        this.f40211a = new C8308a(str, b10);
    }

    /* JADX INFO: renamed from: a */
    private void m44019a() {
        if (getLogBodyType() == 0 && getData() != null) {
            this.f40211a.f40220f = getData().length;
        } else if (getLogBodyType() == 1 && getFile().exists()) {
            this.f40211a.f40220f = getFile().length();
        }
    }

    public static LogDto buildLogDto(ILogProtocol iLogProtocol) {
        LogDto logDto = null;
        try {
            LogDto logDto2 = new LogDto(iLogProtocol.getLogType(), iLogProtocol.getLogProtocol());
            try {
                int bodyType = iLogProtocol.getBodyType();
                if (bodyType != 0) {
                    if (bodyType == 1) {
                        logDto2.setLogBodyType(1);
                        logDto2.setFile(new File(iLogProtocol.getFilePath()));
                        return logDto2;
                    }
                    Log.m44037w("efs.base", "Can not support body type: " + iLogProtocol.getBodyType());
                    return logDto2;
                }
                logDto2.setLogBodyType(0);
                logDto2.setData(iLogProtocol.generate());
                if (Constants.LOG_TYPE_CODELOGPERF.equals(logDto2.getLogType())) {
                    logDto2.setUid(ControllerCenter.getGlobalEnvStruct().getLogUid());
                    logDto2.setDid(ControllerCenter.getGlobalEnvStruct().getLogDid());
                    logDto2.setBeginTime(iLogProtocol.getLogBeginTime());
                    logDto2.setEndTime(iLogProtocol.getLogEndTime());
                }
                return logDto2;
            } catch (Exception e10) {
                e = e10;
                logDto = logDto2;
                Log.m44026e("efs.base", "log send error", e);
                return logDto;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public long getBeginTime() {
        return this.f40211a.f40224j;
    }

    public long getBodySize() {
        m44019a();
        return this.f40211a.f40220f;
    }

    public String getCp() {
        return this.f40211a.f40218d;
    }

    public byte[] getData() {
        return this.f40213c;
    }

    public int getDe() {
        return this.f40211a.f40219e;
    }

    public String getDid() {
        return this.f40211a.f40223i;
    }

    public long getEndTime() {
        return this.f40211a.f40225k;
    }

    public File getFile() {
        return this.f40214d;
    }

    public int getLogBodyType() {
        return this.f40211a.f40217c;
    }

    public int getLogCnt() {
        return this.f40211a.f40221g;
    }

    public byte getLogProtocol() {
        return this.f40211a.f40216b;
    }

    public String getLogType() {
        return this.f40211a.f40215a;
    }

    public HttpResponse getResponseDto() {
        return this.f40212b.f40228c;
    }

    public String getUid() {
        return this.f40211a.f40222h;
    }

    public boolean isCp() {
        return !"none".equals(this.f40211a.f40218d);
    }

    public boolean isDe() {
        return 1 != this.f40211a.f40219e;
    }

    public boolean isLimitByFlow() {
        return this.f40212b.f40227b;
    }

    public boolean isSendImediately() {
        return this.f40212b.f40226a;
    }

    public void setBeginTime(long j10) {
        this.f40211a.f40224j = j10;
    }

    public void setCp(String str) {
        this.f40211a.f40218d = str;
    }

    public void setData(byte[] bArr) {
        this.f40213c = bArr;
        m44019a();
    }

    public void setDe(int i10) {
        this.f40211a.f40219e = i10;
        m44019a();
    }

    public void setDid(String str) {
        this.f40211a.f40223i = str;
    }

    public void setEndTime(long j10) {
        this.f40211a.f40225k = j10;
    }

    public void setFile(File file) {
        this.f40214d = file;
    }

    public void setLimitByFlow(boolean z10) {
        this.f40212b.f40227b = z10;
    }

    public void setLogBodyType(int i10) {
        this.f40211a.f40217c = i10;
    }

    public void setLogCnt(int i10) {
        this.f40211a.f40221g = i10;
    }

    public void setResponseDto(HttpResponse httpResponse) {
        this.f40212b.f40228c = httpResponse;
    }

    public void setSendImediately(boolean z10) {
        this.f40212b.f40226a = z10;
    }

    public void setUid(String str) {
        this.f40211a.f40222h = str;
    }
}
