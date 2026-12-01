package p772z3;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p416jg.C14880c;
import p567q2.C17593z;
import p672v3.AbstractC19205c;
import p672v3.C19204b;

/* JADX INFO: renamed from: z3.a */
/* JADX INFO: loaded from: classes.dex */
public final class C21068a extends AbstractC19205c {

    /* JADX INFO: renamed from: c */
    public static final Pattern f102394c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a */
    public final CharsetDecoder f102395a = StandardCharsets.UTF_8.newDecoder();

    /* JADX INFO: renamed from: b */
    public final CharsetDecoder f102396b = StandardCharsets.ISO_8859_1.newDecoder();

    @Override // p672v3.AbstractC19205c
    /* JADX INFO: renamed from: b */
    public C17593z mo687b(C19204b c19204b, ByteBuffer byteBuffer) {
        String strM98421c = m98421c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM98421c == null) {
            return new C17593z(new C21070c(bArr, null, null));
        }
        Matcher matcher = f102394c.matcher(strM98421c);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strM77251e = C14880c.m77251e(strGroup);
                strM77251e.getClass();
                if (strM77251e.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strM77251e.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new C17593z(new C21070c(bArr, str, str2));
    }

    /* JADX INFO: renamed from: c */
    public final String m98421c(ByteBuffer byteBuffer) {
        try {
            String string = this.f102395a.decode(byteBuffer).toString();
            this.f102395a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f102395a.reset();
            byteBuffer.rewind();
            try {
                return this.f102396b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f102396b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th2) {
            this.f102395a.reset();
            byteBuffer.rewind();
            throw th2;
        }
    }
}
