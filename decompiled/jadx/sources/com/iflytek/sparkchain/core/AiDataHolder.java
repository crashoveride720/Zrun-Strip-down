package com.iflytek.sparkchain.core;

import android.util.Log;
import com.iflytek.sparkchain.core.AbstractC10773a;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AiDataHolder<T, O extends AbstractC10773a> {
    protected ByteBuffer buffer;
    protected int handle;
    private final String key;
    protected O object;
    protected EnumC10777b from = EnumC10777b.MEM;
    private AiStatus status = AiStatus.BEGIN;
    private boolean updated = false;
    protected boolean isData = false;

    public AiDataHolder(O o10, String str) {
        this.key = str;
        this.object = o10;
        o10.ref(this);
        this.handle = AiBuilder.getAtomicHandle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private T response() {
        return this;
    }

    private void sync(int i10) {
        if (this.isData) {
            sync(this.handle, "status", Integer.valueOf(this.status.getValue()));
        }
        paramSync(this.handle);
        if (this.buffer != null) {
            int value = type().getValue();
            Log.i("DataHolder", "type=" + value);
            AiHelper.getInst().newDirectBuffer((long) i10, this.key, this.buffer, this.from.getValue(), value, this.status.getValue(), this.buffer.capacity());
        }
    }

    public T begin() {
        this.status = (AiStatus) update(this.status, AiStatus.BEGIN);
        return response();
    }

    public T cont() {
        this.status = (AiStatus) update(this.status, AiStatus.CONTINUE);
        return response();
    }

    public T data(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.buffer;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.buffer = byteBuffer;
        this.isData = true;
        return response();
    }

    public T end() {
        this.status = (AiStatus) update(this.status, AiStatus.END);
        return response();
    }

    public T file(String str) {
        this.from = EnumC10777b.FILE;
        return data(str);
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        AiHelper.getInst().delBuilder(this.handle);
    }

    public T once() {
        this.status = (AiStatus) update(this.status, AiStatus.ONCE);
        return response();
    }

    public abstract void paramSync(int i10);

    public T status(AiStatus aiStatus) {
        this.status = (AiStatus) update(this.status, aiStatus);
        return response();
    }

    public void syncCtrl(int i10) {
        sync(i10);
        AiHelper.getInst().newBuilder(i10, this.key, this.handle);
    }

    public void syncDesc(int i10) {
        sync(i10);
        AiHelper.getInst().newDesc(i10, this.key, this.handle);
    }

    public abstract EnumC10778c type();

    public <P> P update(P p10, P p11) {
        if (p10 != p11) {
            this.updated = true;
        }
        return p11;
    }

    public O valid() {
        if (this.isData && this.buffer == null) {
            throw new InvalidParameterException();
        }
        return this.object;
    }

    public T file(ByteBuffer byteBuffer) {
        this.from = EnumC10777b.FILE;
        return data(byteBuffer);
    }

    public T file(byte[] bArr) {
        this.from = EnumC10777b.FILE;
        return data(bArr);
    }

    public T data(String str) {
        return data(str.getBytes());
    }

    public T data(byte[] bArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        return data(byteBufferAllocateDirect);
    }

    public void sync(int i10, String str, Boolean bool) {
        AiHelper.getInst().newBoolean(i10, str, bool.booleanValue());
    }

    public void sync(int i10, String str, Double d10) {
        AiHelper.getInst().newDouble(i10, str, d10.doubleValue());
    }

    public void sync(int i10, String str, Integer num) {
        AiHelper.getInst().newInteger(i10, str, num.intValue());
    }

    public void sync(int i10, String str, byte[] bArr) {
        AiHelper.getInst().newBuffer(i10, str, bArr, EnumC10777b.MEM.getValue(), EnumC10778c.OTHER.getValue(), AiStatus.ONCE.getValue());
    }
}
