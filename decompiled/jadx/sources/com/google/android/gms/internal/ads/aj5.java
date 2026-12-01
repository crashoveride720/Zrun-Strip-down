package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class aj5 {

    /* JADX INFO: renamed from: b */
    public static final aj5 f42804b = new zi5().m58716g();

    /* JADX INFO: renamed from: a */
    public final Map f42805a;

    /* JADX INFO: renamed from: a */
    public final Set m46292a() {
        return this.f42805a.keySet();
    }

    /* JADX INFO: renamed from: b */
    public final void m46293b(MediaFormat mediaFormat) {
        for (Map.Entry entry : this.f42805a.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value == null) {
                mediaFormat.setString(str, null);
            } else if (value instanceof Integer) {
                mediaFormat.setInteger(str, ((Integer) value).intValue());
            } else if (value instanceof Long) {
                mediaFormat.setLong(str, ((Long) value).longValue());
            } else if (value instanceof Float) {
                mediaFormat.setFloat(str, ((Float) value).floatValue());
            } else if (value instanceof String) {
                mediaFormat.setString(str, (String) value);
            } else if (value instanceof ByteBuffer) {
                mediaFormat.setByteBuffer(str, (ByteBuffer) value);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map m46294c() {
        return this.f42805a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof aj5) {
            return this.f42805a.equals(((aj5) obj).f42805a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f42805a.hashCode();
    }
}
