package p593r2;

import com.zijun.voicelib.llm.LlmConfig;
import java.nio.ByteBuffer;
import p631t2.C18643w0;

/* JADX INFO: renamed from: r2.e */
/* JADX INFO: loaded from: classes.dex */
public final class C17977e {
    /* JADX INFO: renamed from: a */
    public static boolean m87648a(InterfaceC17979g.a aVar) {
        if (aVar.f92267a == -1 || aVar.f92268b == -1) {
            return false;
        }
        int i10 = aVar.f92269c;
        return i10 == 2 || i10 == 4;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m87649b(InterfaceC17979g.a aVar, InterfaceC17979g.a aVar2) {
        return aVar.f92267a == aVar2.f92267a && m87648a(aVar) && m87648a(aVar2);
    }

    /* JADX INFO: renamed from: c */
    public static float m87650c(float f10) {
        return C18643w0.m90434m(f10 * (f10 < LlmConfig.TEMPERATURE_MIN ? 32768 : 32767), -32768.0f, 32767.0f);
    }

    /* JADX INFO: renamed from: d */
    public static float m87651d(ByteBuffer byteBuffer, boolean z10, boolean z11) {
        if (z11) {
            return z10 ? byteBuffer.getShort() : m87650c(byteBuffer.getFloat());
        }
        return z10 ? m87652e(byteBuffer.getShort()) : byteBuffer.getFloat();
    }

    /* JADX INFO: renamed from: e */
    public static float m87652e(short s10) {
        return s10 / (s10 < 0 ? 32768 : 32767);
    }

    /* JADX INFO: renamed from: f */
    public static ByteBuffer m87653f(ByteBuffer byteBuffer, InterfaceC17979g.a aVar, ByteBuffer byteBuffer2, InterfaceC17979g.a aVar2, C17983k c17983k, int i10, boolean z10, boolean z11) {
        boolean z12 = aVar.f92269c == 2;
        boolean z13 = aVar2.f92269c == 2;
        int iM87678h = c17983k.m87678h();
        int iM87680j = c17983k.m87680j();
        float[] fArr = new float[iM87678h];
        float[] fArr2 = new float[iM87680j];
        for (int i11 = 0; i11 < i10; i11++) {
            if (z10) {
                int iPosition = byteBuffer2.position();
                for (int i12 = 0; i12 < iM87680j; i12++) {
                    fArr2[i12] = m87651d(byteBuffer2, z13, z13);
                }
                byteBuffer2.position(iPosition);
            }
            for (int i13 = 0; i13 < iM87678h; i13++) {
                fArr[i13] = m87651d(byteBuffer, z12, z13);
            }
            for (int i14 = 0; i14 < iM87680j; i14++) {
                for (int i15 = 0; i15 < iM87678h; i15++) {
                    fArr2[i14] = fArr2[i14] + (fArr[i15] * c17983k.m87679i(i15, i14));
                }
                if (z13) {
                    byteBuffer2.putShort((short) C18643w0.m90434m(fArr2[i14], -32768.0f, 32767.0f));
                } else {
                    byteBuffer2.putFloat(z11 ? C18643w0.m90434m(fArr2[i14], -1.0f, 1.0f) : fArr2[i14]);
                }
                fArr2[i14] = 0.0f;
            }
        }
        return byteBuffer2;
    }
}
