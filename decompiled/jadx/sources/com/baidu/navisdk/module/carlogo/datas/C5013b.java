package com.baidu.navisdk.module.carlogo.datas;

import com.baidu.navisdk.module.carlogo.listeners.InterfaceC5021d;

/* JADX INFO: renamed from: com.baidu.navisdk.module.carlogo.datas.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5013b {

    /* JADX INFO: renamed from: a */
    public boolean f23974a;

    /* JADX INFO: renamed from: b */
    public InterfaceC5021d f23975b;

    /* JADX INFO: renamed from: c */
    public int f23976c;

    /* JADX INFO: renamed from: d */
    public String f23977d;

    public C5013b(boolean z10, int i10, InterfaceC5021d interfaceC5021d, String str) {
        this.f23974a = z10;
        this.f23975b = interfaceC5021d;
        this.f23977d = str;
        this.f23976c = 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5013b.class != obj.getClass()) {
            return false;
        }
        C5013b c5013b = (C5013b) obj;
        if (this.f23975b.equals(c5013b.f23975b)) {
            return this.f23977d.equals(c5013b.f23977d);
        }
        return false;
    }

    public int hashCode() {
        return (this.f23975b.hashCode() * 31) + this.f23977d.hashCode();
    }

    public String toString() {
        return "ThreeDDownloadRequest{isNeedProgress=" + this.f23974a + ", downloadZipFileListener=" + this.f23975b + ", currentProgress=" + this.f23976c + ", url='" + this.f23977d + "'}";
    }

    public C5013b() {
        this.f23974a = true;
        this.f23976c = 0;
    }
}
