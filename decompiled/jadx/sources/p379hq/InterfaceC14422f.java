package p379hq;

import java.util.Map;
import p379hq.AbstractC14426j;

/* JADX INFO: renamed from: hq.f */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC14422f<P extends AbstractC14426j<P>> {
    /* JADX INFO: renamed from: b */
    boolean mo75326b();

    /* JADX INFO: renamed from: c */
    P mo75327c(String str, Object obj);

    /* JADX INFO: renamed from: d */
    default P m75351d(Map<String, ?> map) {
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            mo75347l(entry.getKey(), entry.getValue());
        }
        return (P) this;
    }

    /* JADX INFO: renamed from: f */
    <T> P mo75329f(Class<? super T> cls, T t10);

    /* JADX INFO: renamed from: l */
    P mo75347l(String str, Object obj);

    P setUrl(String str);
}
