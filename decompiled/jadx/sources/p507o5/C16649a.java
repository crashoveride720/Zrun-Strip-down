package p507o5;

import java.io.IOException;
import p451l5.C15632a;
import p451l5.InterfaceC15633b;
import p451l5.InterfaceC15635d;
import p474m5.InterfaceC15907c;
import p687vo.C19620j0;

/* JADX INFO: renamed from: o5.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16649a implements InterfaceC15633b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15907c f86544a;

    public C16649a(InterfaceC15907c interfaceC15907c) {
        interfaceC15907c.getClass();
        this.f86544a = interfaceC15907c;
    }

    @Override // p451l5.InterfaceC15633b, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f86544a.close();
    }

    /* JADX INFO: renamed from: g */
    public final InterfaceC15907c m83460g() {
        return this.f86544a;
    }

    @Override // p451l5.InterfaceC15633b
    /* JADX INFO: renamed from: t */
    public boolean mo73561t() {
        return this.f86544a.mo75795t();
    }

    @Override // p451l5.InterfaceC15633b
    /* JADX INFO: renamed from: t1 */
    public InterfaceC15635d mo73562t1(String str) {
        str.getClass();
        if (this.f86544a.isOpen()) {
            return AbstractC16651c.f86546d.m83466a(this.f86544a, str);
        }
        C15632a.m80247b(21, "connection is closed");
        C19620j0.m93943a();
        return null;
    }
}
