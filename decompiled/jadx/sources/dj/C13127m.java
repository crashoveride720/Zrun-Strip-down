package dj;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.widget.TextView;
import com.baidu.navisdk.jni.nativeif.JNISearchConst;
import com.yalantis.ucrop.R$string;
import java.util.regex.Pattern;
import p520oi.C16867a;

/* JADX INFO: renamed from: dj.m */
/* JADX INFO: loaded from: classes2.dex */
public class C13127m {
    /* JADX INFO: renamed from: a */
    public static String m70568a(String str, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(JNISearchConst.LAYER_ID_DIVIDER);
        sb2.append(i10);
        sb2.append("x");
        sb2.append(i11);
        return C13129o.m70581e(Integer.valueOf(Math.abs(m70570c(Integer.valueOf(sb2.hashCode())))));
    }

    @SuppressLint({"StringFormatMatches"})
    /* JADX INFO: renamed from: b */
    public static String m70569b(Context context, String str, int i10) {
        if (C16867a.m84266j(str)) {
            return context.getString(R$string.picture_message_video_max_num, Integer.valueOf(i10));
        }
        return C16867a.m84263g(str) ? context.getString(R$string.picture_message_audio_max_num, Integer.valueOf(i10)) : context.getString(R$string.picture_message_max_num, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: c */
    public static final int m70570c(Object obj) {
        if (obj == null) {
            return 0;
        }
        int iHashCode = obj.hashCode();
        return iHashCode ^ (iHashCode >>> 16);
    }

    /* JADX INFO: renamed from: d */
    public static String m70571d(String str) {
        return str.substring(0, str.lastIndexOf(".")) + JNISearchConst.LAYER_ID_DIVIDER + C13119e.m70501c() + str.substring(str.lastIndexOf("."));
    }

    /* JADX INFO: renamed from: e */
    public static String m70572e(String str, String str2) {
        return str.substring(0, str.lastIndexOf(".")) + str2;
    }

    /* JADX INFO: renamed from: f */
    public static int m70573f(String str) {
        if (Pattern.compile("^[-\\+]?[\\d]+$").matcher(str).matches()) {
            return Integer.valueOf(str).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public static void m70574g(TextView textView, int i10) {
        String strTrim = textView.getText().toString().trim();
        String string = i10 == C16867a.m84271o() ? textView.getContext().getString(R$string.picture_empty_audio_title) : textView.getContext().getString(R$string.picture_empty_title);
        String str = string + strTrim;
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new RelativeSizeSpan(0.8f), string.length(), str.length(), 33);
        textView.setText(spannableString);
    }
}
