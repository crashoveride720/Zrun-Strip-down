package com.baidu.tts;

import com.baidu.tts.jni.TtsLogLoad;

/* JADX INFO: renamed from: com.baidu.tts.h2 */
/* JADX INFO: loaded from: classes3.dex */
public class C8031h2 implements C8038i2.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C8038i2.a f38856a;

    public C8031h2(C8038i2.a aVar) {
        this.f38856a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public String m42929a(boolean z10) throws Exception {
        C8038i2.d dVar;
        if (!z10) {
            C8038i2.m42948a().getClass();
            C8038i2.f38877j = false;
            return null;
        }
        C8038i2.m42948a().getClass();
        C8038i2.f38877j = true;
        String path = C8038i2.this.f38880a.getCacheDir().getPath();
        C8038i2.this.getClass();
        TtsLogLoad.initLocalTtsWpData(path, 30000, false, true, false, true, true);
        C8038i2.a aVar = this.f38856a;
        if (!aVar.f38888b || (dVar = aVar.f38889c) == null) {
            return null;
        }
        C8038i2.b bVar = (C8038i2.b) dVar;
        C8038i2.this.m42956b(bVar.f38892a, bVar.f38893b, bVar.f38894c, bVar.f38895d, bVar.f38896e);
        return null;
    }
}
