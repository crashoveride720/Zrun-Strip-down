package jo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import no.InterfaceC16567l;
import p666uo.C19134r;
import p666uo.InterfaceC19125i;
import p739xn.C20221e0;

/* JADX INFO: renamed from: jo.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C15113q {
    /* JADX INFO: renamed from: a */
    public static final long m78138a(Reader reader, Writer writer, int i10) throws IOException {
        reader.getClass();
        writer.getClass();
        char[] cArr = new char[i10];
        int i11 = reader.read(cArr);
        long j10 = 0;
        while (i11 >= 0) {
            writer.write(cArr, 0, i11);
            j10 += (long) i11;
            i11 = reader.read(cArr);
        }
        return j10;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m78139b(Reader reader, Writer writer, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return m78138a(reader, writer, i10);
    }

    /* JADX INFO: renamed from: c */
    public static final void m78140c(Reader reader, InterfaceC16567l<? super String, C20221e0> interfaceC16567l) throws IllegalAccessException, IOException, InvocationTargetException {
        reader.getClass();
        interfaceC16567l.getClass();
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<String> it = m78141d(bufferedReader).iterator();
            while (it.hasNext()) {
                interfaceC16567l.invoke(it.next());
            }
            C20221e0 c20221e0 = C20221e0.f100007a;
            C15099c.m78093a(bufferedReader, null);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C15099c.m78093a(bufferedReader, th2);
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC19125i<String> m78141d(BufferedReader bufferedReader) {
        bufferedReader.getClass();
        return C19134r.m92582h(new C15111o(bufferedReader));
    }

    /* JADX INFO: renamed from: e */
    public static final String m78142e(Reader reader) {
        reader.getClass();
        StringWriter stringWriter = new StringWriter();
        m78139b(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }
}
