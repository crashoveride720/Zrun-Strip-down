package mp;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C15493b;
import kotlin.reflect.InterfaceC15538d;
import kp.InterfaceC15559f;
import p399ip.InterfaceC14675b;
import p765yn.C20792l;

/* JADX INFO: renamed from: mp.q2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C16330q2<ElementKlass, Element extends ElementKlass> extends AbstractC16353w<Element, Element[], ArrayList<Element>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC15538d<ElementKlass> f85541b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC15559f f85542c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16330q2(InterfaceC15538d<ElementKlass> interfaceC15538d, InterfaceC14675b<Element> interfaceC14675b) {
        super(interfaceC14675b, null);
        interfaceC15538d.getClass();
        interfaceC14675b.getClass();
        this.f85541b = interfaceC15538d;
        this.f85542c = new C16262d(interfaceC14675b.getDescriptor());
    }

    @Override // mp.AbstractC16353w, p399ip.InterfaceC14675b, p399ip.InterfaceC14685l, p399ip.InterfaceC14674a
    public InterfaceC15559f getDescriptor() {
        return this.f85542c;
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> mo82149b() {
        return new ArrayList<>();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public int mo82150c(ArrayList<Element> arrayList) {
        arrayList.getClass();
        return arrayList.size();
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo82151d(ArrayList<Element> arrayList, int i10) {
        arrayList.getClass();
        arrayList.ensureCapacity(i10);
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Iterator<Element> mo82152e(Element[] elementArr) {
        elementArr.getClass();
        return C15493b.m79878a(elementArr);
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public int mo82153f(Element[] elementArr) {
        elementArr.getClass();
        return elementArr.length;
    }

    @Override // mp.AbstractC16353w
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo82239o(ArrayList<Element> arrayList, int i10, Element element) {
        arrayList.getClass();
        arrayList.add(i10, element);
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ArrayList<Element> mo82158l(Element[] elementArr) {
        elementArr.getClass();
        return new ArrayList<>(C20792l.m97616c(elementArr));
    }

    @Override // mp.AbstractC16247a
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public Element[] mo82159m(ArrayList<Element> arrayList) {
        arrayList.getClass();
        return (Element[]) C16255b2.m82220q(arrayList, this.f85541b);
    }
}
