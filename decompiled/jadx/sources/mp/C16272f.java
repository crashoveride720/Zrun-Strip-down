package mp;

import java.util.ArrayList;
import java.util.List;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;

/* JADX INFO: renamed from: mp.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C16272f<E> extends AbstractC16357x<E, List<? extends E>, ArrayList<E>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15559f f85450b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16272f(InterfaceC14675b<E> interfaceC14675b) {
        super(interfaceC14675b);
        interfaceC14675b.getClass();
        this.f85450b = new C16267e(interfaceC14675b.getDescriptor());
    }

    @Override // mp.AbstractC16353w, p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85450b;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> mo82149b() {
        return new ArrayList<>();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public int mo82150c(ArrayList<E> arrayList) {
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo82151d(ArrayList<E> arrayList, int i10) {
        arrayList.getClass();
        arrayList.ensureCapacity(i10);
    }

    @Override // mp.AbstractC16353w
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo82239o(ArrayList<E> arrayList, int i10, E e10) {
        arrayList.getClass();
        arrayList.add(i10, e10);
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ArrayList<E> mo82158l(List<? extends E> list) {
        list.getClass();
        ArrayList<E> arrayList = list instanceof ArrayList ? (ArrayList) list : null;
        return arrayList == null ? new ArrayList<>(list) : arrayList;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public List<E> mo82159m(ArrayList<E> arrayList) {
        arrayList.getClass();
        return arrayList;
    }
}
