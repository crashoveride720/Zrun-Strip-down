package p688vp;

import com.baidu.p057b.C3582i;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.C18133w;
import retrofit2.InterfaceC18116f;

/* JADX INFO: renamed from: vp.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19638a extends InterfaceC18116f.a {

    /* JADX INFO: renamed from: a */
    public final Gson f98210a;

    public C19638a(Gson gson) {
        this.f98210a = gson;
    }

    /* JADX INFO: renamed from: f */
    public static C19638a m94009f() {
        return m94010g(new Gson());
    }

    /* JADX INFO: renamed from: g */
    public static C19638a m94010g(Gson gson) {
        if (gson != null) {
            return new C19638a(gson);
        }
        C3582i.m15514a("gson == null");
        return null;
    }

    @Override // retrofit2.InterfaceC18116f.a
    /* JADX INFO: renamed from: c */
    public InterfaceC18116f<?, RequestBody> mo88292c(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, C18133w c18133w) {
        return new C19639b(this.f98210a, this.f98210a.getAdapter(TypeToken.get(type)));
    }

    @Override // retrofit2.InterfaceC18116f.a
    /* JADX INFO: renamed from: d */
    public InterfaceC18116f<ResponseBody, ?> mo88293d(Type type, Annotation[] annotationArr, C18133w c18133w) {
        return new C19640c(this.f98210a, this.f98210a.getAdapter(TypeToken.get(type)));
    }
}
