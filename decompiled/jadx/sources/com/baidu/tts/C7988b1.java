package com.baidu.tts;

import android.util.Log;
import java.io.File;

/* JADX INFO: renamed from: com.baidu.tts.b1 */
/* JADX INFO: loaded from: classes3.dex */
public class C7988b1 implements InterfaceC8121w0 {

    /* JADX INFO: renamed from: a */
    public File f38536a;

    /* JADX INFO: renamed from: c */
    public C7981a1 f38538c = new C7981a1(this);

    /* JADX INFO: renamed from: d */
    public C7995c1 f38539d = new C7995c1(this);

    /* JADX INFO: renamed from: b */
    public AbstractC8115v0 f38537b = this.f38538c;

    @Override // com.baidu.tts.InterfaceC8121w0
    /* JADX INFO: renamed from: a */
    public void mo42848a(Object obj, Object obj2, Object obj3) {
        int iMo42837a = this.f38537b.mo42837a((C8129x0) obj);
        if (iMo42837a < 0) {
            Log.e("StorageLoggerHandler", "write log failed! ret=" + iMo42837a);
        }
    }
}
