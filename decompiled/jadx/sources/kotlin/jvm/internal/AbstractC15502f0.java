package kotlin.jvm.internal;

import kotlin.reflect.InterfaceC15537c;
import kotlin.reflect.InterfaceC15545k;
import p614rp.C18237m;

/* JADX INFO: renamed from: kotlin.jvm.internal.f0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15502f0 extends AbstractC15499e implements InterfaceC15545k {

    /* JADX INFO: renamed from: b */
    public final boolean f83327b;

    public AbstractC15502f0(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, (i10 & 1) == 1);
        this.f83327b = (i10 & 2) == 2;
    }

    @Override // kotlin.jvm.internal.AbstractC15499e
    public InterfaceC15537c compute() {
        return this.f83327b ? this : super.compute();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC15502f0) {
            AbstractC15502f0 abstractC15502f0 = (AbstractC15502f0) obj;
            return getOwner().equals(abstractC15502f0.getOwner()) && getName().equals(abstractC15502f0.getName()) && getSignature().equals(abstractC15502f0.getSignature()) && C15526s.m79938b(getBoundReceiver(), abstractC15502f0.getBoundReceiver());
        }
        if (obj instanceof InterfaceC15545k) {
            return obj.equals(compute());
        }
        return false;
    }

    public int hashCode() {
        return (((getOwner().hashCode() * 31) + getName().hashCode()) * 31) + getSignature().hashCode();
    }

    @Override // kotlin.jvm.internal.AbstractC15499e
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public InterfaceC15545k getReflected() {
        if (!this.f83327b) {
            return (InterfaceC15545k) super.getReflected();
        }
        C18237m.m88688a("Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980");
        return null;
    }

    public String toString() {
        InterfaceC15537c interfaceC15537cCompute = compute();
        if (interfaceC15537cCompute != this) {
            return interfaceC15537cCompute.toString();
        }
        return "property " + getName() + " (Kotlin reflection is not available)";
    }
}
