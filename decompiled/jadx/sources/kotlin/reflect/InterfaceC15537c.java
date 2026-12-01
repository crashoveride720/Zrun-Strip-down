package kotlin.reflect;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: kotlin.reflect.c */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC15537c<R> extends InterfaceC15536b {
    R call(Object... objArr);

    R callBy(Map<Object, ? extends Object> map);

    String getName();

    List<Object> getParameters();

    InterfaceC15546l getReturnType();

    List<InterfaceC15547m> getTypeParameters();

    EnumC15550p getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
