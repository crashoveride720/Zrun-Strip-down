package com.artillery.wechat.model;

import androidx.annotation.Keep;
import com.baidu.navisdk.comapi.mapcontrol.BNDynamicOverlay;
import com.p259uc.crashsdk.export.LogType;
import kotlin.jvm.internal.C15509j;
import kotlin.jvm.internal.C15526s;
import kp.InterfaceC15559f;
import mp.C16340s2;
import mp.C16354w0;
import mp.C16360x2;
import p399ip.InterfaceC14675b;
import p399ip.InterfaceC14683j;
import p466lp.InterfaceC15833d;

/* JADX INFO: loaded from: classes.dex */
@Keep
@InterfaceC14683j
public final class AudioJson2TextBody {
    public static final Companion Companion = new Companion(null);
    public int channel;
    public String cuid;
    public Integer dev_pid;
    public String format;
    public String lan;
    public long len;
    public Integer lm_id;
    public int rate;
    public String speech;
    public String token;

    public /* synthetic */ AudioJson2TextBody(int i10, String str, long j10, String str2, int i11, int i12, String str3, Integer num, Integer num2, String str4, String str5, C16340s2 c16340s2) {
        if ((i10 & 1) == 0) {
            this.speech = "";
        } else {
            this.speech = str;
        }
        if ((i10 & 2) == 0) {
            this.len = 0L;
        } else {
            this.len = j10;
        }
        if ((i10 & 4) == 0) {
            this.format = "pcm";
        } else {
            this.format = str2;
        }
        if ((i10 & 8) == 0) {
            this.rate = 16000;
        } else {
            this.rate = i11;
        }
        if ((i10 & 16) == 0) {
            this.channel = 1;
        } else {
            this.channel = i12;
        }
        if ((i10 & 32) == 0) {
            this.cuid = "";
        } else {
            this.cuid = str3;
        }
        if ((i10 & 64) == 0) {
            this.dev_pid = null;
        } else {
            this.dev_pid = num;
        }
        if ((i10 & 128) == 0) {
            this.lm_id = null;
        } else {
            this.lm_id = num2;
        }
        if ((i10 & 256) == 0) {
            this.lan = null;
        } else {
            this.lan = str4;
        }
        if ((i10 & 512) == 0) {
            this.token = "";
        } else {
            this.token = str5;
        }
    }

    public static /* synthetic */ AudioJson2TextBody copy$default(AudioJson2TextBody audioJson2TextBody, String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = audioJson2TextBody.speech;
        }
        if ((i12 & 2) != 0) {
            j10 = audioJson2TextBody.len;
        }
        if ((i12 & 4) != 0) {
            str2 = audioJson2TextBody.format;
        }
        if ((i12 & 8) != 0) {
            i10 = audioJson2TextBody.rate;
        }
        if ((i12 & 16) != 0) {
            i11 = audioJson2TextBody.channel;
        }
        if ((i12 & 32) != 0) {
            str3 = audioJson2TextBody.cuid;
        }
        if ((i12 & 64) != 0) {
            num = audioJson2TextBody.dev_pid;
        }
        if ((i12 & 128) != 0) {
            num2 = audioJson2TextBody.lm_id;
        }
        if ((i12 & 256) != 0) {
            str4 = audioJson2TextBody.lan;
        }
        if ((i12 & 512) != 0) {
            str5 = audioJson2TextBody.token;
        }
        String str6 = str4;
        String str7 = str5;
        Integer num3 = num;
        Integer num4 = num2;
        return audioJson2TextBody.copy(str, j10, str2, i10, i11, str3, num3, num4, str6, str7);
    }

    public static final /* synthetic */ void write$Self$WeChat_release(AudioJson2TextBody audioJson2TextBody, InterfaceC15833d interfaceC15833d, InterfaceC15559f interfaceC15559f) {
        if (interfaceC15833d.mo80926i(interfaceC15559f, 0) || !C15526s.m79938b(audioJson2TextBody.speech, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 0, audioJson2TextBody.speech);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 1) || audioJson2TextBody.len != 0) {
            interfaceC15833d.mo80929l(interfaceC15559f, 1, audioJson2TextBody.len);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 2) || !C15526s.m79938b(audioJson2TextBody.format, "pcm")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 2, audioJson2TextBody.format);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 3) || audioJson2TextBody.rate != 16000) {
            interfaceC15833d.mo80932o(interfaceC15559f, 3, audioJson2TextBody.rate);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 4) || audioJson2TextBody.channel != 1) {
            interfaceC15833d.mo80932o(interfaceC15559f, 4, audioJson2TextBody.channel);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 5) || !C15526s.m79938b(audioJson2TextBody.cuid, "")) {
            interfaceC15833d.mo80917F(interfaceC15559f, 5, audioJson2TextBody.cuid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 6) || audioJson2TextBody.dev_pid != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 6, C16354w0.f85579a, audioJson2TextBody.dev_pid);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 7) || audioJson2TextBody.lm_id != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 7, C16354w0.f85579a, audioJson2TextBody.lm_id);
        }
        if (interfaceC15833d.mo80926i(interfaceC15559f, 8) || audioJson2TextBody.lan != null) {
            interfaceC15833d.mo80914B(interfaceC15559f, 8, C16360x2.f85588a, audioJson2TextBody.lan);
        }
        if (!interfaceC15833d.mo80926i(interfaceC15559f, 9) && C15526s.m79938b(audioJson2TextBody.token, "")) {
            return;
        }
        interfaceC15833d.mo80917F(interfaceC15559f, 9, audioJson2TextBody.token);
    }

    public final String component1() {
        return this.speech;
    }

    public final String component10() {
        return this.token;
    }

    public final long component2() {
        return this.len;
    }

    public final String component3() {
        return this.format;
    }

    public final int component4() {
        return this.rate;
    }

    public final int component5() {
        return this.channel;
    }

    public final String component6() {
        return this.cuid;
    }

    public final Integer component7() {
        return this.dev_pid;
    }

    public final Integer component8() {
        return this.lm_id;
    }

    public final String component9() {
        return this.lan;
    }

    public final AudioJson2TextBody copy(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        return new AudioJson2TextBody(str, j10, str2, i10, i11, str3, num, num2, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioJson2TextBody)) {
            return false;
        }
        AudioJson2TextBody audioJson2TextBody = (AudioJson2TextBody) obj;
        return C15526s.m79938b(this.speech, audioJson2TextBody.speech) && this.len == audioJson2TextBody.len && C15526s.m79938b(this.format, audioJson2TextBody.format) && this.rate == audioJson2TextBody.rate && this.channel == audioJson2TextBody.channel && C15526s.m79938b(this.cuid, audioJson2TextBody.cuid) && C15526s.m79938b(this.dev_pid, audioJson2TextBody.dev_pid) && C15526s.m79938b(this.lm_id, audioJson2TextBody.lm_id) && C15526s.m79938b(this.lan, audioJson2TextBody.lan) && C15526s.m79938b(this.token, audioJson2TextBody.token);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.speech.hashCode() * 31) + Long.hashCode(this.len)) * 31) + this.format.hashCode()) * 31) + Integer.hashCode(this.rate)) * 31) + Integer.hashCode(this.channel)) * 31) + this.cuid.hashCode()) * 31;
        Integer num = this.dev_pid;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.lm_id;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.lan;
        return ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.token.hashCode();
    }

    public String toString() {
        return "AudioJson2TextBody(speech=" + this.speech + ", len=" + this.len + ", format=" + this.format + ", rate=" + this.rate + ", channel=" + this.channel + ", cuid=" + this.cuid + ", dev_pid=" + this.dev_pid + ", lm_id=" + this.lm_id + ", lan=" + this.lan + ", token=" + this.token + ")";
    }

    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC14675b<AudioJson2TextBody> serializer() {
            return AudioJson2TextBody$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C15509j c15509j) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str) {
        this(str, 0L, (String) null, 0, 0, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 1022, (C15509j) null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10) {
        this(str, j10, (String) null, 0, 0, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 1020, (C15509j) null);
        str.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10, String str2) {
        this(str, j10, str2, 0, 0, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 1016, (C15509j) null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10, String str2, int i10) {
        this(str, j10, str2, i10, 0, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 1008, (C15509j) null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10, String str2, int i10, int i11) {
        this(str, j10, str2, i10, i11, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, BNDynamicOverlay.Key.ROUTE_EXPLAIN_BUBBLE, (C15509j) null);
        str.getClass();
        str2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10, String str2, int i10, int i11, String str3) {
        this(str, j10, str2, i10, i11, str3, (Integer) null, (Integer) null, (String) null, (String) null, 960, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num) {
        this(str, j10, str2, i10, i11, str3, num, (Integer) null, (String) null, (String) null, 896, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2) {
        this(str, j10, str2, i10, i11, str3, num, num2, (String) null, (String) null, LogType.UNEXP_OTHER, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioJson2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4) {
        this(str, j10, str2, i10, i11, str3, num, num2, str4, (String) null, 512, (C15509j) null);
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public AudioJson2TextBody() {
        this((String) null, 0L, (String) null, 0, 0, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, 1023, (C15509j) null);
    }

    public AudioJson2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str5.getClass();
        this.speech = str;
        this.len = j10;
        this.format = str2;
        this.rate = i10;
        this.channel = i11;
        this.cuid = str3;
        this.dev_pid = num;
        this.lm_id = num2;
        this.lan = str4;
        this.token = str5;
    }

    public /* synthetic */ AudioJson2TextBody(String str, long j10, String str2, int i10, int i11, String str3, Integer num, Integer num2, String str4, String str5, int i12, C15509j c15509j) {
        this((i12 & 1) != 0 ? "" : str, (i12 & 2) != 0 ? 0L : j10, (i12 & 4) != 0 ? "pcm" : str2, (i12 & 8) != 0 ? 16000 : i10, (i12 & 16) != 0 ? 1 : i11, (i12 & 32) != 0 ? "" : str3, (i12 & 64) != 0 ? null : num, (i12 & 128) != 0 ? null : num2, (i12 & 256) != 0 ? null : str4, (i12 & 512) != 0 ? "" : str5);
    }
}
