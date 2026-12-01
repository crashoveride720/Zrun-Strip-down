package com.baidu.platform.comapi.wnplatform.p210e;

import com.google.protobuf.micro.MessageMicro;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.platform.comapi.wnplatform.e.c */
/* JADX INFO: loaded from: classes3.dex */
public class C7802c implements InterfaceC7800a {

    /* JADX INFO: renamed from: a */
    private List<MessageMicro> f38041a;

    /* JADX INFO: renamed from: b */
    private int f38042b;

    /* JADX INFO: renamed from: c */
    private int f38043c;

    public C7802c(int i10, int i11, List<MessageMicro> list) {
        new ArrayList();
        this.f38043c = i10;
        this.f38042b = i11;
        this.f38041a = list;
    }

    /* JADX INFO: renamed from: a */
    public List<MessageMicro> m42020a() {
        return new ArrayList(this.f38041a);
    }
}
