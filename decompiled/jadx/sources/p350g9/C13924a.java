package p350g9;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p365h9.C14197l;
import p477m8.InterfaceC15924f;

/* JADX INFO: renamed from: g9.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C13924a implements InterfaceC15924f {

    /* JADX INFO: renamed from: b */
    public final int f77233b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15924f f77234c;

    public C13924a(int i10, InterfaceC15924f interfaceC15924f) {
        this.f77233b = i10;
        this.f77234c = interfaceC15924f;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC15924f m73699a(Context context) {
        return new C13924a(context.getResources().getConfiguration().uiMode & 48, C13925b.m73702c(context));
    }

    @Override // p477m8.InterfaceC15924f
    public boolean equals(Object obj) {
        if (obj instanceof C13924a) {
            C13924a c13924a = (C13924a) obj;
            if (this.f77233b == c13924a.f77233b && this.f77234c.equals(c13924a.f77234c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p477m8.InterfaceC15924f
    public int hashCode() {
        return C14197l.m74674q(this.f77234c, this.f77233b);
    }

    @Override // p477m8.InterfaceC15924f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f77234c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f77233b).array());
    }
}
