package p677v8;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;
import p477m8.C15927i;
import p477m8.InterfaceC15929k;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: v8.i */
/* JADX INFO: loaded from: classes3.dex */
public class C19253i implements InterfaceC15929k<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C19259o f97249a;

    public C19253i(C19259o c19259o) {
        this.f97249a = c19259o;
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC16723v<Bitmap> mo81379a(ByteBuffer byteBuffer, int i10, int i11, C15927i c15927i) throws IOException {
        return this.f97249a.m92987f(byteBuffer, i10, i11, c15927i);
    }

    @Override // p477m8.InterfaceC15929k
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo81380b(ByteBuffer byteBuffer, C15927i c15927i) {
        return this.f97249a.m92992q(byteBuffer);
    }
}
