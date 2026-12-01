package p777z8;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import p365h9.C14186a;
import p477m8.C15927i;
import p477m8.EnumC15921c;
import p477m8.InterfaceC15930l;
import p510o8.InterfaceC16723v;

/* JADX INFO: renamed from: z8.d */
/* JADX INFO: loaded from: classes3.dex */
public class C21106d implements InterfaceC15930l<C21105c> {
    @Override // p477m8.InterfaceC15930l
    /* JADX INFO: renamed from: b */
    public EnumC15921c mo81381b(C15927i c15927i) {
        return EnumC15921c.SOURCE;
    }

    @Override // p477m8.InterfaceC15922d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo81364a(InterfaceC16723v<C21105c> interfaceC16723v, File file, C15927i c15927i) throws Throwable {
        try {
            C14186a.m74625f(interfaceC16723v.get().m98586c(), file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e10);
            return false;
        }
    }
}
