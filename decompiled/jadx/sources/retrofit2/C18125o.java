package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import okhttp3.ResponseBody;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: retrofit2.o */
/* JADX INFO: loaded from: classes6.dex */
@IgnoreJRERequirement
public final class C18125o extends InterfaceC18116f.a {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC18116f.a f93088a = new C18125o();

    /* JADX INFO: renamed from: retrofit2.o$a */
    @IgnoreJRERequirement
    public static final class a<T> implements InterfaceC18116f<ResponseBody, Optional<T>> {

        /* JADX INFO: renamed from: a */
        public final InterfaceC18116f<ResponseBody, T> f93089a;

        public a(InterfaceC18116f<ResponseBody, T> interfaceC18116f) {
            this.f93089a = interfaceC18116f;
        }

        @Override // retrofit2.InterfaceC18116f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Optional<T> convert(ResponseBody responseBody) throws IOException {
            return Optional.ofNullable(this.f93089a.convert(responseBody));
        }
    }

    @Override // retrofit2.InterfaceC18116f.a
    /* JADX INFO: renamed from: d */
    public InterfaceC18116f<ResponseBody, ?> mo88293d(Type type, Annotation[] annotationArr, C18133w c18133w) {
        if (InterfaceC18116f.a.m88314b(type) != Optional.class) {
            return null;
        }
        return new a(c18133w.m88398h(InterfaceC18116f.a.m88313a(0, (ParameterizedType) type), annotationArr));
    }
}
