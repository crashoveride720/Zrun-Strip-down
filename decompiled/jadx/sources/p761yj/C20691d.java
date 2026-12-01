package p761yj;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.jvm.internal.C15526s;
import p683vj.C19528b;
import p687vo.C19614g0;
import p787zj.InterfaceC21255a;

/* JADX INFO: renamed from: yj.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C20691d implements InterfaceC21255a {
    @Override // p787zj.InterfaceC21255a
    /* JADX INFO: renamed from: a */
    public <T> T mo97283a(String str, Object obj, C19528b c19528b) {
        Bundle extras;
        Object obj2 = null;
        if (c19528b != null && c19528b.m93708a() == 0) {
            if (obj instanceof Activity) {
                Intent intent = ((Activity) obj).getIntent();
                if (intent != null && (extras = intent.getExtras()) != null) {
                    obj2 = extras.get(c19528b.m93709b());
                }
                return (T) m97284b(obj2, str);
            }
            if (obj instanceof Fragment) {
                Bundle arguments = ((Fragment) obj).getArguments();
                return (T) m97284b(arguments != null ? arguments.get(c19528b.m93709b()) : null, str);
            }
            if (obj instanceof androidx.fragment.app.Fragment) {
                Bundle arguments2 = ((androidx.fragment.app.Fragment) obj).getArguments();
                return (T) m97284b(arguments2 != null ? arguments2.get(c19528b.m93709b()) : null, str);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final <T> T m97284b(Object obj, String str) {
        Class clsM97288d;
        if (obj == 0 || str == null) {
            return null;
        }
        if (!C20692e.m97289e(obj.getClass().getName(), str)) {
            if (C15526s.m79938b(obj.getClass().getName(), "java.lang.String") || C15526s.m79938b(obj.getClass().getName(), "kotlin.String")) {
                try {
                    return (T) C20692e.m97291g(str, obj.toString());
                } catch (NumberFormatException unused) {
                }
            }
            if (!(obj instanceof Serializable) && !(obj instanceof Parcelable)) {
                if (C19614g0.m93893Z(obj.getClass().getName(), '$', false, 2, null)) {
                    Class clsM97288d2 = C20692e.m97288d(str);
                    if (C15526s.m79938b(clsM97288d2 != null ? clsM97288d2.getName() : null, obj.getClass().getName()) || ((clsM97288d = C20692e.m97288d(str)) != null && clsM97288d.isAssignableFrom(obj.getClass()))) {
                    }
                }
                return null;
            }
        }
        return obj;
    }
}
