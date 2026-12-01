package p624s8;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import p350g9.C13927d;
import p477m8.C15927i;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: s8.g */
/* JADX INFO: loaded from: classes3.dex */
public class C18423g<Data> implements InterfaceC18431o<File, Data> {

    /* JADX INFO: renamed from: a */
    public final d<Data> f93985a;

    /* JADX INFO: renamed from: s8.g$a */
    public static class a<Data> implements InterfaceC18432p<File, Data> {

        /* JADX INFO: renamed from: a */
        public final d<Data> f93986a;

        public a(d<Data> dVar) {
            this.f93986a = dVar;
        }

        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public final InterfaceC18431o<File, Data> mo89371d(C18435s c18435s) {
            return new C18423g(this.f93986a);
        }
    }

    /* JADX INFO: renamed from: s8.g$b */
    public static class b extends a<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: s8.g$b$a */
        public class a implements d<ParcelFileDescriptor> {
            @Override // p624s8.C18423g.d
            /* JADX INFO: renamed from: a */
            public Class<ParcelFileDescriptor> mo89402a() {
                return ParcelFileDescriptor.class;
            }

            @Override // p624s8.C18423g.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo89403b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // p624s8.C18423g.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor mo89404c(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    /* JADX INFO: renamed from: s8.g$c */
    public static final class c<Data> implements InterfaceC8217d<Data> {

        /* JADX INFO: renamed from: a */
        public final File f93987a;

        /* JADX INFO: renamed from: b */
        public final d<Data> f93988b;

        /* JADX INFO: renamed from: c */
        public Data f93989c;

        public c(File file, d<Data> dVar) {
            this.f93987a = file;
            this.f93988b = dVar;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<Data> mo43683a() {
            return this.f93988b.mo89402a();
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: b */
        public void mo43688b() {
            Data data = this.f93989c;
            if (data != null) {
                try {
                    this.f93988b.mo89403b(data);
                } catch (IOException unused) {
                }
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

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: e */
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super Data> aVar) {
            try {
                Data dataMo89404c = this.f93988b.mo89404c(this.f93987a);
                this.f93989c = dataMo89404c;
                aVar.mo43697f(dataMo89404c);
            } catch (FileNotFoundException e10) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e10);
                }
                aVar.mo43696c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: s8.g$d */
    public interface d<Data> {
        /* JADX INFO: renamed from: a */
        Class<Data> mo89402a();

        /* JADX INFO: renamed from: b */
        void mo89403b(Data data) throws IOException;

        /* JADX INFO: renamed from: c */
        Data mo89404c(File file) throws FileNotFoundException;
    }

    /* JADX INFO: renamed from: s8.g$e */
    public static class e extends a<InputStream> {

        /* JADX INFO: renamed from: s8.g$e$a */
        public class a implements d<InputStream> {
            @Override // p624s8.C18423g.d
            /* JADX INFO: renamed from: a */
            public Class<InputStream> mo89402a() {
                return InputStream.class;
            }

            @Override // p624s8.C18423g.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo89403b(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // p624s8.C18423g.d
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public InputStream mo89404c(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public C18423g(d<Data> dVar) {
        this.f93985a = dVar;
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<Data> mo89367b(File file, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(file), new c(file, this.f93985a));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(File file) {
        return true;
    }
}
