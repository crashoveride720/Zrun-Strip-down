package com.artillery.wechat;

import java.io.File;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import p316eq.C13447c;
import p379hq.C14419c;

/* JADX INFO: renamed from: com.artillery.wechat.e */
/* JADX INFO: loaded from: classes.dex */
public class C2760e extends AbstractC2746d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2760e(C14419c c14419c) {
        super(c14419c);
        c14419c.getClass();
    }

    /* JADX INFO: renamed from: a */
    public final C2760e m11961a(File file, MediaType mediaType) {
        file.getClass();
        return m11962a(new C13447c(file, 0L, mediaType));
    }

    /* JADX INFO: renamed from: a */
    public final C2760e m11962a(RequestBody requestBody) {
        requestBody.getClass();
        ((C14419c) m11858h()).m75345B(requestBody);
        return this;
    }
}
