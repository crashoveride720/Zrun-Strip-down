package p528op;

import kp.InterfaceC15559f;
import p739xn.C20224g;
import to.C18912h;

/* JADX INFO: renamed from: op.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C17041u {
    /* JADX INFO: renamed from: a */
    public static final C17036q m84620a(Number number, String str, String str2) {
        number.getClass();
        str.getClass();
        str2.getClass();
        return m84623d(-1, m84630k(number, str, str2));
    }

    /* JADX INFO: renamed from: b */
    public static final C17039s m84621b(Number number, String str) {
        number.getClass();
        str.getClass();
        return new C17039s("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m84628i(str, 0, 1, null)));
    }

    /* JADX INFO: renamed from: c */
    public static final C17039s m84622c(InterfaceC15559f interfaceC15559f) {
        interfaceC15559f.getClass();
        return new C17039s("Value of type '" + interfaceC15559f.mo79990i() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + interfaceC15559f.mo79985d() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: d */
    public static final C17036q m84623d(int i10, String str) {
        str.getClass();
        if (i10 >= 0) {
            str = "Unexpected JSON token at offset " + i10 + ": " + str;
        }
        return new C17036q(str);
    }

    /* JADX INFO: renamed from: e */
    public static final C17036q m84624e(int i10, String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return m84623d(i10, str + "\nJSON input: " + ((Object) m84627h(charSequence, i10)));
    }

    /* JADX INFO: renamed from: f */
    public static final Void m84625f(AbstractC17004a abstractC17004a, String str) {
        abstractC17004a.getClass();
        str.getClass();
        abstractC17004a.m84508y("Trailing comma before the end of JSON " + str, abstractC17004a.f87574a - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw new C20224g();
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Void m84626g(AbstractC17004a abstractC17004a, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "object";
        }
        return m84625f(abstractC17004a, str);
    }

    /* JADX INFO: renamed from: h */
    public static final CharSequence m84627h(CharSequence charSequence, int i10) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i10 != -1) {
                int i11 = i10 - 30;
                int i12 = i10 + 30;
                return (i11 <= 0 ? "" : ".....") + charSequence.subSequence(C18912h.m91892d(i11, 0), C18912h.m91896h(i12, charSequence.length())).toString() + (i12 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ CharSequence m84628i(CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -1;
        }
        return m84627h(charSequence, i10);
    }

    /* JADX INFO: renamed from: j */
    public static final Void m84629j(AbstractC17004a abstractC17004a, Number number) {
        abstractC17004a.getClass();
        number.getClass();
        AbstractC17004a.m84469z(abstractC17004a, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new C20224g();
    }

    /* JADX INFO: renamed from: k */
    public static final String m84630k(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m84628i(str2, 0, 1, null));
    }
}
