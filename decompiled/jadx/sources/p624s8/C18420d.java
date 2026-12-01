package p624s8;

import android.util.Log;
import com.bumptech.glide.EnumC8205g;
import com.bumptech.glide.load.data.InterfaceC8217d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p350g9.C13927d;
import p365h9.C14186a;
import p477m8.C15927i;
import p477m8.EnumC15919a;

/* JADX INFO: renamed from: s8.d */
/* JADX INFO: loaded from: classes3.dex */
public class C18420d implements InterfaceC18431o<File, ByteBuffer> {

    /* JADX INFO: renamed from: s8.d$a */
    public static final class a implements InterfaceC8217d<ByteBuffer> {

        /* JADX INFO: renamed from: a */
        public final File f93968a;

        public a(File file) {
            this.f93968a = file;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8217d
        /* JADX INFO: renamed from: a */
        public Class<ByteBuffer> mo43683a() {
            return ByteBuffer.class;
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
        public void mo43691e(EnumC8205g enumC8205g, InterfaceC8217d.a<? super ByteBuffer> aVar) {
            try {
                aVar.mo43697f(C14186a.m74620a(this.f93968a));
            } catch (IOException e10) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e10);
                }
                aVar.mo43696c(e10);
            }
        }
    }

    /* JADX INFO: renamed from: s8.d$b */
    public static class b implements InterfaceC18432p<File, ByteBuffer> {
        @Override // p624s8.InterfaceC18432p
        /* JADX INFO: renamed from: d */
        public InterfaceC18431o<File, ByteBuffer> mo89371d(C18435s c18435s) {
            return new C18420d();
        }
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC18431o.a<ByteBuffer> mo89367b(File file, int i10, int i11, C15927i c15927i) {
        return new InterfaceC18431o.a<>(new C13927d(file), new a(file));
    }

    @Override // p624s8.InterfaceC18431o
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo89366a(File file) {
        return true;
    }
}
