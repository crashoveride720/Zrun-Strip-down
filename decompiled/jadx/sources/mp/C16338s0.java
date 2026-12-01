package mp;

import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p466lp.InterfaceC15834e;
import p466lp.InterfaceC15835f;

/* JADX INFO: renamed from: mp.s0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16338s0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: mp.s0$a */
    public static final class a<T> implements InterfaceC16308m0<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC14675b<T> f85556a;

        public a(InterfaceC14675b<T> interfaceC14675b) {
            this.f85556a = interfaceC14675b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // mp.InterfaceC16308m0
        public InterfaceC14675b<?>[] childSerializers() {
            return new InterfaceC14675b[]{this.f85556a};
        }

        @Override // p399ip.InterfaceC14674a
        public T deserialize(InterfaceC15834e interfaceC15834e) {
            interfaceC15834e.getClass();
            throw new IllegalStateException("unsupported");
        }

        @Override // p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
        public InterfaceC15559f getDescriptor() {
            throw new IllegalStateException("unsupported");
        }

        @Override // p399ip.InterfaceC14685l
        public void serialize(InterfaceC15835f interfaceC15835f, T t10) {
            interfaceC15835f.getClass();
            throw new IllegalStateException("unsupported");
        }

        @Override // mp.InterfaceC16308m0
        public InterfaceC14675b<?>[] typeParametersSerializers() {
            return super.typeParametersSerializers();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final <T> InterfaceC15559f m82420a(String str, InterfaceC14675b<T> interfaceC14675b) {
        str.getClass();
        interfaceC14675b.getClass();
        return new C16333r0(str, new a(interfaceC14675b));
    }
}
