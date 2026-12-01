package com.baidu.platform.comapi.cache.p175sp;

import android.text.TextUtils;
import p614rp.C18246q0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbsStoreClient {

    /* JADX INFO: renamed from: a */
    private final SpStorageService f36685a;

    /* JADX INFO: renamed from: b */
    private final String f36686b;

    public AbsStoreClient(SpStorageConfig spStorageConfig, String str) {
        this.f36685a = SpStorageService.m40636a(spStorageConfig);
        this.f36686b = str;
    }

    /* JADX INFO: renamed from: a */
    private void m40633a() {
        if (TextUtils.isEmpty(this.f36686b)) {
            C18246q0.m88765a();
        }
    }

    public boolean readBoolean(boolean z10) {
        m40633a();
        return this.f36685a.m40643a(this.f36686b, z10);
    }

    public float readFloat(float f10) {
        m40633a();
        return this.f36685a.m40638a(this.f36686b, f10);
    }

    public int readInt(int i10) {
        m40633a();
        return this.f36685a.m40639a(this.f36686b, i10);
    }

    public long readLong(long j10) {
        m40633a();
        return this.f36685a.m40640a(this.f36686b, j10);
    }

    public String readString(String str) {
        m40633a();
        return this.f36685a.m40641a(this.f36686b, str);
    }

    public void remove() {
        m40633a();
        this.f36685a.m40642a(this.f36686b);
    }

    public void writeBoolean(boolean z10) {
        m40633a();
        this.f36685a.m40648b(this.f36686b, z10);
    }

    public void writeFloat(float f10) {
        m40633a();
        this.f36685a.m40644b(this.f36686b, f10);
    }

    public void writeInt(int i10) {
        m40633a();
        this.f36685a.m40645b(this.f36686b, i10);
    }

    public void writeLong(long j10) {
        m40633a();
        this.f36685a.m40646b(this.f36686b, j10);
    }

    public void writeString(String str) {
        m40633a();
        this.f36685a.m40647b(this.f36686b, str);
    }
}
