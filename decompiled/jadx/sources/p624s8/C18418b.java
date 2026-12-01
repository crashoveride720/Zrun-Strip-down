package p624s8;

import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p350g9.C13927d;
import p477m8.C15927i;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: s8.b */
/* JADX INFO: loaded from: classes3.dex */
public class C18418b<Data> implements InterfaceC18431o<byte[], Data> {

    /* JADX INFO: renamed from: a */
    public final b<Data> f93963a;

    /* JADX INFO: renamed from: s8.b$a */
    public static class a implements InterfaceC18432p<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: s8.b$a$a, reason: collision with other inner class name */
        public class C21775a implements b<ByteBuffer> {
            public C21775a() {
            }

            @Override // p624s8.C18418b.b
            /* JADX INFO: renamed from: a */
            public Class<ByteBuffer> mo89374a() {
                return ByteBuffer.class;
            }

            @Override // p624s8.C18418b.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer mo89375b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<byte[], ByteBuffer> mo89371d(C18435s c18435s) {
            return new C18418b(new C21775a());
        }
    }

    /* JADX INFO: renamed from: s8.b$b */
    public interface b<Data> {
        /* JADX INFO: renamed from: a */
        Class<Data> mo89374a();

        /* JADX INFO: renamed from: b */
        Data mo89375b(byte[] bArr);
    }

    /* JADX INFO: renamed from: s8.b$c */
    public static class c<Data> implements InterfaceC8217d<Data> {

        /* JADX INFO: renamed from: a */
        public final byte[] f93965a;

        /* JADX INFO: renamed from: b */
        public final b<Data> f93966b;

        public c(byte[] bArr, b<Data> bVar) {
            this.f93965a = bArr;
            this.f93966b = bVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<Data> mo43683a() {
            return this.f93966b.mo89374a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: d */
        public EnumC15919a mo43690d() {
            return EnumC15919a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super Data> aVar) {
            aVar.mo43697f(this.f93966b.mo89375b(this.f93965a));
        }
    }

    /* JADX INFO: renamed from: s8.b$d */
    public static class d implements InterfaceC18432p<byte[], InputStream> {

        /* JADX INFO: renamed from: s8.b$d$a */
        public class a implements b<InputStream> {
            public a() {
            }

            @Override // p624s8.C18418b.b
            /* JADX INFO: renamed from: a */
            public Class<InputStream> mo89374a() {
                return InputStream.class;
            }

            @Override // p624s8.C18418b.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream mo89375b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<byte[], InputStream> mo89371d(C18435s c18435s) {
            return new C18418b(new a());
        }
    }

    public C18418b(b<Data> bVar) {
        this.f93963a = bVar;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<Data> mo89367b(byte[] bArr, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(bArr), new c(bArr, this.f93963a));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(byte[] bArr) {
        return true;
    }
}
