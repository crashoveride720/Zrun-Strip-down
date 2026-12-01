package kotlin.reflect;

import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C15526s;
import p739xn.C20231m;
import p765yn.C20804s;

/* JADX INFO: renamed from: kotlin.reflect.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C15551q implements TypeVariable<GenericDeclaration>, Type {

    /* JADX INFO: renamed from: a */
    public final InterfaceC15547m f83369a;

    public C15551q(InterfaceC15547m interfaceC15547m) {
        interfaceC15547m.getClass();
        this.f83369a = interfaceC15547m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) obj;
        return C15526s.m79938b(getName(), typeVariable.getName()) && C15526s.m79938b(getGenericDeclaration(), typeVariable.getGenericDeclaration());
    }

    @Override // java.lang.reflect.TypeVariable
    public Type[] getBounds() {
        List<InterfaceC15546l> upperBounds = this.f83369a.getUpperBounds();
        ArrayList arrayList = new ArrayList(C20804s.m97735v(upperBounds, 10));
        Iterator<T> it = upperBounds.iterator();
        while (it.hasNext()) {
            arrayList.add(C15552r.m79963c((InterfaceC15546l) it.next(), true));
        }
        return (Type[]) arrayList.toArray(new Type[0]);
    }

    @Override // java.lang.reflect.TypeVariable
    public GenericDeclaration getGenericDeclaration() {
        throw new C20231m("An operation is not implemented: ".concat("getGenericDeclaration() is not yet supported for type variables created from KType: " + this.f83369a));
    }

    @Override // java.lang.reflect.TypeVariable
    public String getName() {
        return this.f83369a.getName();
    }

    @Override // java.lang.reflect.Type
    public String getTypeName() {
        return getName();
    }

    public int hashCode() {
        return getName().hashCode() ^ getGenericDeclaration().hashCode();
    }

    public String toString() {
        return getTypeName();
    }
}
