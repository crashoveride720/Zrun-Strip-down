package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: retrofit2.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C18122l {

    /* JADX INFO: renamed from: a */
    public final Method f93059a;

    /* JADX INFO: renamed from: b */
    public final List<?> f93060b;

    public C18122l(Method method, List<?> list) {
        this.f93059a = method;
        this.f93060b = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    public Method m88325a() {
        return this.f93059a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f93059a.getDeclaringClass().getName(), this.f93059a.getName(), this.f93060b);
    }
}
