package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class zi5 {

    /* JADX INFO: renamed from: a */
    public final Map f61103a;

    /* JADX INFO: renamed from: a */
    public final zi5 m58710a(String str, int i10) {
        this.f61103a.put(str, Integer.valueOf(i10));
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final zi5 m58711b(String str, long j10) {
        this.f61103a.put(str, Long.valueOf(j10));
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final zi5 m58712c(String str, float f10) {
        this.f61103a.put(str, Float.valueOf(f10));
        return this;
    }

    /* JADX INFO: renamed from: d */
    public final zi5 m58713d(String str, String str2) {
        this.f61103a.put(str, str2);
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final zi5 m58714e(String str, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            this.f61103a.put(str, null);
            return this;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteBuffer.remaining());
        byteBufferAllocate.put(byteBuffer.duplicate());
        byteBufferAllocate.flip();
        this.f61103a.put(str, byteBufferAllocate);
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final zi5 m58715f(String str) {
        this.f61103a.remove(str);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final aj5 m58716g() {
        return new aj5(this.f61103a, null);
    }

    public zi5() {
        this.f61103a = new HashMap();
    }
}
