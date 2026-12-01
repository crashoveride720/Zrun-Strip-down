package okhttp3.internal.cache;

import java.io.IOException;
import kotlin.jvm.internal.AbstractC15528u;
import no.InterfaceC16567l;
import p739xn.C20221e0;

/* JADX INFO: loaded from: classes5.dex */
public final class DiskLruCache$Editor$newSink$1$1 extends AbstractC15528u implements InterfaceC16567l<IOException, C20221e0> {
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache.Editor this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Editor$newSink$1$1(DiskLruCache diskLruCache, DiskLruCache.Editor editor) {
        super(1);
        this.this$0 = diskLruCache;
        this.this$1 = editor;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IOException iOException) {
        iOException.getClass();
        DiskLruCache diskLruCache = this.this$0;
        DiskLruCache.Editor editor = this.this$1;
        synchronized (diskLruCache) {
            editor.detach$okhttp();
            C20221e0 c20221e0 = C20221e0.f100007a;
        }
    }

    @Override // no.InterfaceC16567l
    public /* bridge */ /* synthetic */ C20221e0 invoke(IOException iOException) {
        invoke2(iOException);
        return C20221e0.f100007a;
    }
}
