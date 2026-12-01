package p379hq;

import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: renamed from: hq.g */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC14423g {
    /* JADX INFO: renamed from: a */
    Headers mo75325a();

    /* JADX INFO: renamed from: e */
    String mo75328e();

    /* JADX INFO: renamed from: g */
    Request mo75330g();

    EnumC14425i getMethod();

    /* JADX INFO: renamed from: h */
    RequestBody mo75346h();

    /* JADX INFO: renamed from: i */
    default RequestBody mo75324i() {
        return mo75346h();
    }

    /* JADX INFO: renamed from: j */
    HttpUrl mo75331j();
}
