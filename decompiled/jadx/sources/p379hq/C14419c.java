package p379hq;

import com.baidu.p057b.C3582i;
import okhttp3.RequestBody;

/* JADX INFO: renamed from: hq.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C14419c extends AbstractC14417a<C14419c> {

    /* JADX INFO: renamed from: j */
    public Object f79239j;

    /* JADX INFO: renamed from: k */
    public RequestBody f79240k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14419c(String str, EnumC14425i enumC14425i) {
        super(str, enumC14425i);
        str.getClass();
        enumC14425i.getClass();
    }

    @Override // p379hq.InterfaceC14422f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C14419c mo75347l(String str, Object obj) {
        str.getClass();
        obj.getClass();
        return this;
    }

    /* JADX INFO: renamed from: B */
    public final C14419c m75345B(RequestBody requestBody) {
        requestBody.getClass();
        this.f79240k = requestBody;
        this.f79239j = null;
        return this;
    }

    @Override // p379hq.InterfaceC14423g
    /* JADX INFO: renamed from: h */
    public RequestBody mo75346h() {
        Object obj = this.f79239j;
        if (obj != null) {
            this.f79240k = m75335r(obj);
        }
        RequestBody requestBody = this.f79240k;
        if (requestBody != null) {
            return requestBody;
        }
        C3582i.m15514a("requestBody cannot be null, please call the setBody series methods");
        return null;
    }
}
