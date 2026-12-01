package com.watchchat.whatsapp.sdk.internal.obfuscated;

import android.content.Context;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.watchchat.whatsapp.sdk.WaEnvironment;
import com.watchchat.whatsapp.sdk.poc.NativeWaPoc;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.watchchat.whatsapp.sdk.internal.obfuscated.d0 */
/* JADX INFO: loaded from: classes5.dex */
public final class C12094d0 {

    /* JADX INFO: renamed from: a */
    public final C12103i f69085a;

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f69086b = new AtomicBoolean();

    public C12094d0(Context context, WaEnvironment waEnvironment) {
        this.f69085a = new C12103i(context, waEnvironment, false);
    }

    /* JADX INFO: renamed from: a */
    public final String m66511a(String str, String str2) throws Throwable {
        if (this.f69086b.get()) {
            return "{\"ok\":false,\"code\":\"E_EXISTING_SESSION_CANCELLED\"}";
        }
        String strNativePrepareExistingSession = NativeWaPoc.nativePrepareExistingSession(str, str2);
        JsonObject asJsonObject = JsonParser.parseString(strNativePrepareExistingSession).getAsJsonObject();
        if (!asJsonObject.has("ok") || !asJsonObject.get("ok").getAsBoolean()) {
            return strNativePrepareExistingSession;
        }
        try {
            if (this.f69086b.get()) {
                this.f69086b.set(true);
                NativeWaPoc.nativeCancelExistingSessionRestore(str);
                return "{\"ok\":false,\"code\":\"E_EXISTING_SESSION_CANCELLED\"}";
            }
            String strM66538d = this.f69085a.m66538d(str);
            if (!this.f69086b.get()) {
                return NativeWaPoc.nativeRestoreExistingSession(str, str2, strM66538d, asJsonObject.get("restoreId").getAsLong());
            }
            this.f69086b.set(true);
            NativeWaPoc.nativeCancelExistingSessionRestore(str);
            return "{\"ok\":false,\"code\":\"E_EXISTING_SESSION_CANCELLED\"}";
        } catch (LinkageError e10) {
            e = e10;
            try {
                this.f69086b.set(true);
                NativeWaPoc.nativeCancelExistingSessionRestore(str);
            } catch (LinkageError | RuntimeException unused) {
            }
            throw e;
        } catch (RuntimeException e11) {
            e = e11;
            this.f69086b.set(true);
            NativeWaPoc.nativeCancelExistingSessionRestore(str);
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m66510a(String str) {
        return NativeWaPoc.nativePollEvent(str);
    }
}
