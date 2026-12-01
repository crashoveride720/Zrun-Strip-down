package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p518og.InterfaceFutureC16850n;

/* JADX INFO: loaded from: classes4.dex */
public final class uu3 extends sv3 {

    /* JADX INFO: renamed from: f */
    public final Map f58118f;

    /* JADX INFO: renamed from: g */
    public final Context f58119g;

    /* JADX INFO: renamed from: h */
    public final oq3 f58120h;

    /* JADX INFO: renamed from: i */
    public final a34 f58121i;

    /* JADX INFO: renamed from: j */
    public final long f58122j;

    /* JADX INFO: renamed from: k */
    public final long f58123k;

    public uu3(C9497to c9497to, ju3 ju3Var, Map map, Context context, oq3 oq3Var, np3 np3Var, a34 a34Var) {
        super("kXv0ENGOypCSvw/QoVNHw70O+PaytBAWRDd5U4noknAjfuV1QTZ/52HgaGUZXFee", "O9fx1nhHvikvIrQ//tjUB0SSdZu8nQq/4KiqLm3acrQ=", c9497to, ju3Var, a34Var.m46005a(113));
        this.f58119g = context;
        this.f58118f = map;
        this.f58120h = oq3Var;
        this.f58121i = a34Var;
        this.f58122j = np3Var.m53551I0();
        this.f58123k = np3Var.m53552J0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.sv3
    /* JADX INFO: renamed from: a */
    public final void mo47367a(Method method, C9497to c9497to) throws IllegalAccessException, InvocationTargetException {
        String strEncodeToString;
        C9572vp c9572vp;
        Object[] objArr = (Object[]) method.invoke("", this.f58119g, Integer.valueOf(this.f58120h.ordinal()));
        objArr.getClass();
        String strM57101h1 = "E";
        try {
            InterfaceFutureC16850n interfaceFutureC16850n = (InterfaceFutureC16850n) this.f58118f.get("gs");
            if (interfaceFutureC16850n != null && ((Build.VERSION.SDK_INT < 31 || interfaceFutureC16850n.isDone()) && (c9572vp = (C9572vp) interfaceFutureC16850n.get(this.f58122j, TimeUnit.MILLISECONDS)) != null && c9572vp.m57101h1().length() > 1)) {
                strM57101h1 = c9572vp.m57101h1();
            }
        } catch (ClassCastException | ExecutionException unused) {
        } catch (InterruptedException unused2) {
            Thread.currentThread().interrupt();
        } catch (TimeoutException unused3) {
            this.f58121i.m46006b(128);
        }
        if (strM57101h1.equals("E")) {
            try {
                InterfaceFutureC16850n interfaceFutureC16850n2 = (InterfaceFutureC16850n) this.f58118f.get("ai");
                if (interfaceFutureC16850n2 != null) {
                    String str = (String) interfaceFutureC16850n2.get(this.f58123k, TimeUnit.MILLISECONDS);
                    if (!y64.m58147c(str)) {
                        strM57101h1 = str;
                    }
                }
            } catch (ClassCastException | ExecutionException unused4) {
            } catch (InterruptedException unused5) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused6) {
                this.f58121i.m46006b(129);
            }
        }
        Boolean bool = (Boolean) objArr[5];
        Long l10 = (Long) objArr[6];
        synchronized (c9497to) {
            try {
                Object obj = objArr[4];
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    strEncodeToString = Base64.encodeToString(jc4.m51257l().mo50673g().m51258h(bArr, 0, bArr.length).getBytes(StandardCharsets.UTF_8), 11);
                } else {
                    strEncodeToString = (String) obj;
                }
                c9497to.m56231H0(((Long) objArr[0]).longValue());
                c9497to.m56229G0((String) objArr[1]);
                c9497to.m56222D((String) objArr[2]);
                c9497to.m56224E((String) objArr[3]);
                c9497to.m56221C0(strEncodeToString);
                c9497to.m56219B0(strM57101h1);
                if (bool != null) {
                    c9497to.m56254a0(bool.booleanValue() ? EnumC9015gq.ENUM_TRUE : EnumC9015gq.ENUM_FALSE);
                }
                if (l10 != null) {
                    EnumC9015gq enumC9015gqM49834a = EnumC9015gq.m49834a(l10.intValue());
                    if (enumC9015gqM49834a == null) {
                        throw null;
                    }
                    c9497to.m56267n0(enumC9015gqM49834a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
