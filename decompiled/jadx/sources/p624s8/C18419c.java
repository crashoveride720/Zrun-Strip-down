package p624s8;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p365h9.C14186a;
import p477m8.C15927i;
import p477m8.InterfaceC15922d;

/* JADX INFO: renamed from: s8.c */
/* JADX INFO: loaded from: classes3.dex */
public class C18419c implements InterfaceC15922d<ByteBuffer> {
    @Override // p477m8.InterfaceC15922d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo81364a(ByteBuffer byteBuffer, File file, C15927i c15927i) throws Throwable {
        try {
            C14186a.m74625f(byteBuffer, file);
            return true;
        } catch (IOException e10) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e10);
            return false;
        }
    }
}
