package nc;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.icy.IcyInfo;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p416jg.C14880c;
import p416jg.C14882e;
import p437kc.AbstractC15291e;
import p437kc.C15289c;

/* JADX INFO: renamed from: nc.a */
/* JADX INFO: loaded from: classes3.dex */
public final class C16449a extends AbstractC15291e {

    /* JADX INFO: renamed from: c */
    public static final Pattern f85848c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a */
    public final CharsetDecoder f85849a = C14882e.f81050c.newDecoder();

    /* JADX INFO: renamed from: b */
    public final CharsetDecoder f85850b = C14882e.f81049b.newDecoder();

    @Override // p437kc.AbstractC15291e
    /* JADX INFO: renamed from: b */
    public Metadata mo79136b(C15289c c15289c, ByteBuffer byteBuffer) {
        String strM82710c = m82710c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strM82710c == null) {
            return new Metadata(new IcyInfo(bArr, null, null));
        }
        Matcher matcher = f85848c.matcher(strM82710c);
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
        return new Metadata(new IcyInfo(bArr, str, str2));
    }

    /* JADX INFO: renamed from: c */
    public final String m82710c(ByteBuffer byteBuffer) {
        try {
            String string = this.f85849a.decode(byteBuffer).toString();
            this.f85849a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f85849a.reset();
            byteBuffer.rewind();
            try {
                return this.f85850b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f85850b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th2) {
            this.f85849a.reset();
            byteBuffer.rewind();
            throw th2;
        }
    }
}
