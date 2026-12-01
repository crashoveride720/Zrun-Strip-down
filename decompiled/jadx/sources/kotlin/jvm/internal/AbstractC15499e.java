package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.reflect.EnumC15550p;
import kotlin.reflect.InterfaceC15537c;
import kotlin.reflect.InterfaceC15540f;
import kotlin.reflect.InterfaceC15546l;
import kotlin.reflect.InterfaceC15547m;
import mo.C16246b;

/* JADX INFO: renamed from: kotlin.jvm.internal.e */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC15499e implements InterfaceC15537c, Serializable {
    public static final Object NO_RECEIVER = a.f83325a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC15537c reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.e$a */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a */
        public static final a f83325a = new a();
    }

    public AbstractC15499e(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC15537c compute() {
        InterfaceC15537c interfaceC15537c = this.reflected;
        if (interfaceC15537c != null) {
            return interfaceC15537c;
        }
        InterfaceC15537c interfaceC15537cComputeReflected = computeReflected();
        this.reflected = interfaceC15537cComputeReflected;
        return interfaceC15537cComputeReflected;
    }

    public abstract InterfaceC15537c computeReflected();

    @Override // kotlin.reflect.InterfaceC15536b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public String getName() {
        return this.name;
    }

    public InterfaceC15540f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? C15512k0.m79894c(cls) : C15512k0.m79893b(cls);
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    public InterfaceC15537c getReflected() {
        InterfaceC15537c interfaceC15537cCompute = compute();
        if (interfaceC15537cCompute != this) {
            return interfaceC15537cCompute;
        }
        throw new C16246b();
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public InterfaceC15546l getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public List<InterfaceC15547m> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public EnumC15550p getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // kotlin.reflect.InterfaceC15537c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    public AbstractC15499e(Object obj) {
        this(obj, null, null, null, false);
    }

    public AbstractC15499e() {
        this(NO_RECEIVER);
    }
}
