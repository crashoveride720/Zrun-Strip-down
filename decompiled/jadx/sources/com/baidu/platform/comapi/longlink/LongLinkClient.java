package com.baidu.platform.comapi.longlink;

import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.exception.InvalidComException;
import com.baidu.platform.comjni.base.longlink.NALongLink;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class LongLinkClient {

    /* JADX INFO: renamed from: a */
    private int f36733a;

    /* JADX INFO: renamed from: b */
    private long f36734b;

    /* JADX INFO: renamed from: c */
    private int f36735c;

    private LongLinkClient(long j10, int i10) {
        this.f36734b = j10;
        this.f36733a = i10;
    }

    public static LongLinkClient create() throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate);
        }
        throw new ComInitException("LongLink Component created failed!");
    }

    public synchronized int getRequestId() {
        return this.f36735c;
    }

    public boolean init(String str, String str2) throws InvalidComException {
        if (isValid()) {
            return NALongLink.init(this.f36734b, str, str2);
        }
        throw new InvalidComException();
    }

    public boolean isValid() {
        return this.f36734b != 0;
    }

    public synchronized boolean register(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.register(this.f36734b, this.f36733a, longLinkDataCallback);
    }

    public int release() {
        if (!isValid() || NALongLink.release(this.f36734b) > 0) {
            return -1;
        }
        this.f36734b = 0L;
        return -1;
    }

    public synchronized ELongLinkStatus sendData(byte[] bArr) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.f36735c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendData(this.f36734b, this.f36733a, this.f36735c, bArr)];
        eLongLinkStatus.setRequestId(this.f36735c);
        return eLongLinkStatus;
    }

    public synchronized ELongLinkStatus sendFileData(String str, ArrayList<LongLinkFileData> arrayList) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.f36735c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendFileData(this.f36734b, this.f36733a, this.f36735c, str, arrayList)];
        eLongLinkStatus.setRequestId(this.f36735c);
        return eLongLinkStatus;
    }

    public void setModuleId(int i10) {
        this.f36733a = i10;
    }

    public boolean start() throws InvalidComException {
        if (isValid()) {
            return NALongLink.start(this.f36734b);
        }
        throw new InvalidComException();
    }

    public void stop() throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        NALongLink.stop(this.f36734b);
    }

    public synchronized boolean unRegister(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.unRegister(this.f36734b, this.f36733a, longLinkDataCallback);
    }

    private LongLinkClient(long j10) {
        this.f36734b = j10;
    }

    public static LongLinkClient create(int i10) throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate, i10);
        }
        throw new ComInitException("LongLink Component created failed!");
    }
}
