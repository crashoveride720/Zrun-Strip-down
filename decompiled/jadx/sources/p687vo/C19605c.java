package p687vo;

import java.nio.charset.Charset;
import org.bouncycastle.i18n.LocalizedMessage;

/* JADX INFO: renamed from: vo.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C19605c {

    /* JADX INFO: renamed from: a */
    public static final C19605c f98121a = new C19605c();

    /* JADX INFO: renamed from: b */
    public static final Charset f98122b;

    /* JADX INFO: renamed from: c */
    public static final Charset f98123c;

    /* JADX INFO: renamed from: d */
    public static final Charset f98124d;

    /* JADX INFO: renamed from: e */
    public static final Charset f98125e;

    /* JADX INFO: renamed from: f */
    public static final Charset f98126f;

    /* JADX INFO: renamed from: g */
    public static final Charset f98127g;

    /* JADX INFO: renamed from: h */
    public static volatile Charset f98128h;

    /* JADX INFO: renamed from: i */
    public static volatile Charset f98129i;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        charsetForName.getClass();
        f98122b = charsetForName;
        Charset charsetForName2 = Charset.forName("UTF-16");
        charsetForName2.getClass();
        f98123c = charsetForName2;
        Charset charsetForName3 = Charset.forName("UTF-16BE");
        charsetForName3.getClass();
        f98124d = charsetForName3;
        Charset charsetForName4 = Charset.forName("UTF-16LE");
        charsetForName4.getClass();
        f98125e = charsetForName4;
        Charset charsetForName5 = Charset.forName("US-ASCII");
        charsetForName5.getClass();
        f98126f = charsetForName5;
        Charset charsetForName6 = Charset.forName(LocalizedMessage.DEFAULT_ENCODING);
        charsetForName6.getClass();
        f98127g = charsetForName6;
    }

    /* JADX INFO: renamed from: a */
    public final Charset m93806a() {
        Charset charset = f98129i;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32BE");
        charsetForName.getClass();
        f98129i = charsetForName;
        return charsetForName;
    }

    /* JADX INFO: renamed from: b */
    public final Charset m93807b() {
        Charset charset = f98128h;
        if (charset != null) {
            return charset;
        }
        Charset charsetForName = Charset.forName("UTF-32LE");
        charsetForName.getClass();
        f98128h = charsetForName;
        return charsetForName;
    }
}
