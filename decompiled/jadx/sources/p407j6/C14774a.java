package p407j6;

import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: j6.a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C14774a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m76580a(Object obj, Object obj2) throws TimeoutException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(obj);
        sb2.append((Object) " for ");
        sb2.append(obj2);
        throw new TimeoutException(sb2.toString());
    }
}
