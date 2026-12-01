package p624s8;

import android.util.Base64;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import p350g9.C13927d;
import p477m8.C15927i;
import p477m8.EnumC15919a;
import p490n6.C16412h0;

/* JADX INFO: renamed from: s8.e */
/* JADX INFO: loaded from: classes3.dex */
public final class C18421e<Model, Data> implements InterfaceC18431o<Model, Data> {

    /* JADX INFO: renamed from: a */
    public final a<Data> f93969a;

    /* JADX INFO: renamed from: s8.e$a */
    public interface a<Data> {
        /* JADX INFO: renamed from: a */
        Class<Data> mo89381a();

        /* JADX INFO: renamed from: b */
        void mo89382b(Data data) throws IOException;

        /* JADX INFO: renamed from: c */
        Data mo89383c(String str) throws IllegalArgumentException;
    }

    /* JADX INFO: renamed from: s8.e$b */
    public static final class b<Data> implements InterfaceC8217d<Data> {

        /* JADX INFO: renamed from: a */
        public final String f93970a;

        /* JADX INFO: renamed from: b */
        public final a<Data> f93971b;

        /* JADX INFO: renamed from: c */
        public Data f93972c;

        public b(String str, a<Data> aVar) {
            this.f93970a = str;
            this.f93971b = aVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<Data> mo43683a() {
            return this.f93971b.mo89381a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
            try {
                this.f93971b.mo89382b(this.f93972c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: d */
        public EnumC15919a mo43690d() {
            return EnumC15919a.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super Data> aVar) {
            try {
                Data dataMo89383c = this.f93971b.mo89383c(this.f93970a);
                this.f93972c = dataMo89383c;
                aVar.mo43697f(dataMo89383c);
            } catch (IllegalArgumentException e10) {
                aVar.mo43696c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: s8.e$c */
    public static final class c<Model> implements InterfaceC18432p<Model, InputStream> {

        /* JADX INFO: renamed from: a */
        public final a<InputStream> f93973a = new a();

        /* JADX INFO: renamed from: s8.e$c$a */
        public class a implements a<InputStream> {
            public a() {
            }

            @Override // p624s8.C18421e.a
            /* JADX INFO: renamed from: a */
            public Class<InputStream> mo89381a() {
                return InputStream.class;
            }

            @Override // p624s8.C18421e.a
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo89382b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // p624s8.C18421e.a
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo89383c(String str) {
                if (!str.startsWith("data:image")) {
                    C16412h0.m82600a("Not a valid image data URL.");
                    return null;
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    C16412h0.m82600a("Missing comma in data URL.");
                    return null;
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                C16412h0.m82600a("Not a base64 image data URL.");
                return null;
            }
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<Model, InputStream> mo89371d(C18435s c18435s) {
            return new C18421e(this.f93973a);
        }
    }

    public C18421e(a<Data> aVar) {
        this.f93969a = aVar;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: a */
    public boolean mo89366a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: b */
    public InterfaceC18431o.a<Data> mo89367b(Model model, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(model), new b(model.toString(), this.f93969a));
    }
}
