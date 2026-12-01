package p508o6;

import android.content.res.AssetFileDescriptor;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.C15526s;
import p029b7.C1536q;
import p614rp.AbstractC18249s;
import p614rp.C18238m0;

/* JADX INFO: renamed from: o6.o0 */
/* JADX INFO: loaded from: classes.dex */
public final class C16681o0 {
    /* JADX INFO: renamed from: a */
    public static AssetFileDescriptor m83520a(AssetFileDescriptor assetFileDescriptor) {
        return assetFileDescriptor;
    }

    /* JADX INFO: renamed from: b */
    public static final ImageDecoder.Source m83521b(InterfaceC16686t interfaceC16686t, C1536q c1536q, boolean z10) {
        C18238m0 c18238m0Mo83532m1;
        if (interfaceC16686t.getFileSystem() == AbstractC18249s.f93389b && (c18238m0Mo83532m1 = interfaceC16686t.mo83532m1()) != null) {
            return ImageDecoder.createSource(c18238m0Mo83532m1.toFile());
        }
        InterfaceC16686t.a aVarMo83533r = interfaceC16686t.mo83533r();
        if (aVarMo83533r instanceof C16652a) {
            return ImageDecoder.createSource(c1536q.m8121c().getAssets(), ((C16652a) aVarMo83533r).m83482a());
        }
        if ((aVarMo83533r instanceof C16660e) && Build.VERSION.SDK_INT >= 29) {
            try {
                final AssetFileDescriptor assetFileDescriptorM83493a = ((C16660e) aVarMo83533r).m83493a();
                Os.lseek(assetFileDescriptorM83493a.getFileDescriptor(), assetFileDescriptorM83493a.getStartOffset(), OsConstants.SEEK_SET);
                return ImageDecoder.createSource((Callable<AssetFileDescriptor>) new Callable() { // from class: o6.n0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return C16681o0.m83520a(assetFileDescriptorM83493a);
                    }
                });
            } catch (ErrnoException unused) {
                return null;
            }
        }
        if (aVarMo83533r instanceof C16688v) {
            C16688v c16688v = (C16688v) aVarMo83533r;
            if (C15526s.m79938b(c16688v.m83538a(), c1536q.m8121c().getPackageName())) {
                return ImageDecoder.createSource(c1536q.m8121c().getResources(), c16688v.m83539b());
            }
        }
        if (!(aVarMo83533r instanceof C16658d)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 30 || !z10 || ((C16658d) aVarMo83533r).m83491a().isDirect()) {
            return ImageDecoder.createSource(((C16658d) aVarMo83533r).m83491a());
        }
        return null;
    }
}
