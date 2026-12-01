package p671v2;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: v2.w */
/* JADX INFO: loaded from: classes.dex */
public final class C19199w {

    /* JADX INFO: renamed from: a */
    public final Map<String, String> f97094a = new HashMap();

    /* JADX INFO: renamed from: b */
    public Map<String, String> f97095b;

    /* JADX INFO: renamed from: a */
    public synchronized Map<String, String> m92729a() {
        try {
            if (this.f97095b == null) {
                this.f97095b = Collections.unmodifiableMap(new HashMap(this.f97094a));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f97095b;
    }
}
