package p698w8;

import com.bumptech.glide.load.data.InterfaceC8218e;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: w8.a */
/* JADX INFO: loaded from: classes3.dex */
public class C19681a implements InterfaceC8218e<ByteBuffer> {

    /* JADX INFO: renamed from: a */
    public final ByteBuffer f98340a;

    /* JADX INFO: renamed from: w8.a$a */
    public static class a implements InterfaceC8218e.a<ByteBuffer> {
        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: a */
        public Class<ByteBuffer> mo43680a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8218e.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC8218e<ByteBuffer> mo43681b(ByteBuffer byteBuffer) {
            return new C19681a(byteBuffer);
        }
    }

    public C19681a(ByteBuffer byteBuffer) {
        this.f98340a = byteBuffer;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8218e
    /* JADX INFO: renamed from: b */
    public void mo43678b() {
    }

    @Override // com.bumptech.glide.load.data.InterfaceC8218e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ByteBuffer mo43677a() {
        this.f98340a.position(0);
        return this.f98340a;
    }
}
