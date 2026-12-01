package iq;

import java.io.IOException;
import java.lang.reflect.Type;
import okhttp3.Response;
import p444kq.C15569c;
import p444kq.C15581o;

/* JADX INFO: renamed from: iq.c */
/* JADX INFO: loaded from: classes6.dex */
public class C14699c<T> extends AbstractC14700d<T> {
    public C14699c(Type type) {
        super(type);
    }

    /* JADX INFO: renamed from: b */
    public static <T> InterfaceC14698b<T> m76350b(Type type) {
        Type typeM80070a = C15581o.m80070a(type);
        if (typeM80070a == null) {
            typeM80070a = type;
        }
        C14699c c14699c = new C14699c(typeM80070a);
        return typeM80070a == type ? c14699c : new C14697a(c14699c);
    }

    @Override // iq.InterfaceC14698b
    /* JADX INFO: renamed from: a */
    public T mo76348a(Response response) throws IOException {
        return (T) C15569c.m80011a(response, this.f80233a[0]);
    }
}
