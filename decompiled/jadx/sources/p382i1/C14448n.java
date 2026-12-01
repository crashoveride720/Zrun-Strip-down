package p382i1;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.widget.RemoteViews;
import androidx.core.R$color;
import androidx.core.R$dimen;
import androidx.core.R$drawable;
import androidx.core.R$string;
import androidx.core.graphics.drawable.IconCompat;
import com.baidu.p057b.C3582i;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import java.util.ArrayList;
import java.util.Arrays;
import p402j1.C14715a;

/* JADX INFO: renamed from: i1.n */
/* JADX INFO: loaded from: classes.dex */
public class C14448n {

    /* JADX INFO: renamed from: i1.n$b */
    public static class b extends g {

        /* JADX INFO: renamed from: e */
        public IconCompat f79306e;

        /* JADX INFO: renamed from: f */
        public IconCompat f79307f;

        /* JADX INFO: renamed from: g */
        public boolean f79308g;

        /* JADX INFO: renamed from: h */
        public CharSequence f79309h;

        /* JADX INFO: renamed from: i */
        public boolean f79310i;

        /* JADX INFO: renamed from: i1.n$b$a */
        public static class a {
            /* JADX INFO: renamed from: a */
            public static void m75444a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: i1.n$b$b, reason: collision with other inner class name */
        public static class C21713b {
            /* JADX INFO: renamed from: a */
            public static void m75445a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            /* JADX INFO: renamed from: b */
            public static void m75446b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            /* JADX INFO: renamed from: c */
            public static void m75447c(Notification.BigPictureStyle bigPictureStyle, boolean z10) {
                bigPictureStyle.showBigPictureWhenCollapsed(z10);
            }
        }

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: b */
        public void mo75440b(InterfaceC14447m interfaceC14447m) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(interfaceC14447m.mo75425a()).setBigContentTitle(this.f79370b);
            IconCompat iconCompat = this.f79306e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C21713b.m75445a(bigContentTitle, this.f79306e.m3791o(interfaceC14447m instanceof C14450p ? ((C14450p) interfaceC14447m).m75506f() : null));
                } else if (iconCompat.m3784h() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f79306e.m3781e());
                }
            }
            if (this.f79308g) {
                if (this.f79307f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.m75444a(bigContentTitle, this.f79307f.m3791o(interfaceC14447m instanceof C14450p ? ((C14450p) interfaceC14447m).m75506f() : null));
                }
            }
            if (this.f79372d) {
                bigContentTitle.setSummaryText(this.f79371c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C21713b.m75447c(bigContentTitle, this.f79310i);
                C21713b.m75446b(bigContentTitle, this.f79309h);
            }
        }

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: c */
        public String mo75441c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        /* JADX INFO: renamed from: h */
        public b m75442h(Bitmap bitmap) {
            this.f79307f = bitmap == null ? null : IconCompat.m3777b(bitmap);
            this.f79308g = true;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public b m75443i(Bitmap bitmap) {
            this.f79306e = bitmap == null ? null : IconCompat.m3777b(bitmap);
            return this;
        }
    }

    /* JADX INFO: renamed from: i1.n$c */
    public static class c extends g {

        /* JADX INFO: renamed from: e */
        public CharSequence f79311e;

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: a */
        public void mo75448a(Bundle bundle) {
            super.mo75448a(bundle);
        }

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: b */
        public void mo75440b(InterfaceC14447m interfaceC14447m) {
            Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle(interfaceC14447m.mo75425a()).setBigContentTitle(this.f79370b).bigText(this.f79311e);
            if (this.f79372d) {
                bigTextStyleBigText.setSummaryText(this.f79371c);
            }
        }

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: c */
        public String mo75441c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        /* JADX INFO: renamed from: h */
        public c m75449h(CharSequence charSequence) {
            this.f79311e = e.m75451d(charSequence);
            return this;
        }
    }

    /* JADX INFO: renamed from: i1.n$d */
    public static final class d {
        /* JADX INFO: renamed from: a */
        public static Notification.BubbleMetadata m75450a(d dVar) {
            return null;
        }
    }

    /* JADX INFO: renamed from: i1.n$f */
    public static class f extends g {

        /* JADX INFO: renamed from: e */
        public int f79359e;

        /* JADX INFO: renamed from: f */
        public C14456v f79360f;

        /* JADX INFO: renamed from: g */
        public PendingIntent f79361g;

        /* JADX INFO: renamed from: h */
        public PendingIntent f79362h;

        /* JADX INFO: renamed from: i */
        public PendingIntent f79363i;

        /* JADX INFO: renamed from: j */
        public boolean f79364j;

        /* JADX INFO: renamed from: k */
        public Integer f79365k;

        /* JADX INFO: renamed from: l */
        public Integer f79366l;

        /* JADX INFO: renamed from: m */
        public IconCompat f79367m;

        /* JADX INFO: renamed from: n */
        public CharSequence f79368n;

        /* JADX INFO: renamed from: i1.n$f$a */
        public static class a {
            /* JADX INFO: renamed from: a */
            public static Notification.Builder m75482a(Notification.Builder builder, String str) {
                return builder.addPerson(str);
            }

            /* JADX INFO: renamed from: b */
            public static Notification.Builder m75483b(Notification.Builder builder, String str) {
                return builder.setCategory(str);
            }
        }

        /* JADX INFO: renamed from: i1.n$f$b */
        public static class b {
            /* JADX INFO: renamed from: a */
            public static Parcelable m75484a(Icon icon) {
                return icon;
            }

            /* JADX INFO: renamed from: b */
            public static void m75485b(Notification.Builder builder, Icon icon) {
                builder.setLargeIcon(icon);
            }
        }

        /* JADX INFO: renamed from: i1.n$f$c */
        public static class c {
            /* JADX INFO: renamed from: a */
            public static Notification.Builder m75486a(Notification.Builder builder, Person person) {
                return builder.addPerson(person);
            }

            /* JADX INFO: renamed from: b */
            public static Parcelable m75487b(Person person) {
                return person;
            }
        }

        /* JADX INFO: renamed from: i1.n$f$d */
        public static class d {
            /* JADX INFO: renamed from: a */
            public static Notification.CallStyle m75488a(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forIncomingCall(person, pendingIntent, pendingIntent2);
            }

            /* JADX INFO: renamed from: b */
            public static Notification.CallStyle m75489b(Person person, PendingIntent pendingIntent) {
                return Notification.CallStyle.forOngoingCall(person, pendingIntent);
            }

            /* JADX INFO: renamed from: c */
            public static Notification.CallStyle m75490c(Person person, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
                return Notification.CallStyle.forScreeningCall(person, pendingIntent, pendingIntent2);
            }

            /* JADX INFO: renamed from: d */
            public static Notification.CallStyle m75491d(Notification.CallStyle callStyle, int i10) {
                return callStyle.setAnswerButtonColorHint(i10);
            }

            /* JADX INFO: renamed from: e */
            public static Notification.CallStyle m75492e(Notification.CallStyle callStyle, int i10) {
                return callStyle.setDeclineButtonColorHint(i10);
            }

            /* JADX INFO: renamed from: f */
            public static Notification.CallStyle m75493f(Notification.CallStyle callStyle, boolean z10) {
                return callStyle.setIsVideo(z10);
            }

            /* JADX INFO: renamed from: g */
            public static Notification.CallStyle m75494g(Notification.CallStyle callStyle, Icon icon) {
                return callStyle.setVerificationIcon(icon);
            }

            /* JADX INFO: renamed from: h */
            public static Notification.CallStyle m75495h(Notification.CallStyle callStyle, CharSequence charSequence) {
                return callStyle.setVerificationText(charSequence);
            }
        }

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: a */
        public void mo75448a(Bundle bundle) {
            super.mo75448a(bundle);
            bundle.putInt("android.callType", this.f79359e);
            bundle.putBoolean("android.callIsVideo", this.f79364j);
            C14456v c14456v = this.f79360f;
            if (c14456v != null) {
                if (Build.VERSION.SDK_INT >= 28) {
                    bundle.putParcelable("android.callPerson", c.m75487b(c14456v.m75558h()));
                } else {
                    bundle.putParcelable("android.callPersonCompat", c14456v.m75559i());
                }
            }
            IconCompat iconCompat = this.f79367m;
            if (iconCompat != null) {
                bundle.putParcelable("android.verificationIcon", b.m75484a(iconCompat.m3791o(this.f79369a.f79333a)));
            }
            bundle.putCharSequence("android.verificationText", this.f79368n);
            bundle.putParcelable("android.answerIntent", this.f79361g);
            bundle.putParcelable("android.declineIntent", this.f79362h);
            bundle.putParcelable("android.hangUpIntent", this.f79363i);
            Integer num = this.f79365k;
            if (num != null) {
                bundle.putInt("android.answerColor", num.intValue());
            }
            Integer num2 = this.f79366l;
            if (num2 != null) {
                bundle.putInt("android.declineColor", num2.intValue());
            }
        }

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: b */
        public void mo75440b(InterfaceC14447m interfaceC14447m) {
            int i10 = Build.VERSION.SDK_INT;
            CharSequence charSequenceM75477i = null;
            callStyleM75488a = null;
            Notification.CallStyle callStyleM75488a = null;
            charSequenceM75477i = null;
            if (i10 < 31) {
                Notification.Builder builderMo75425a = interfaceC14447m.mo75425a();
                C14456v c14456v = this.f79360f;
                builderMo75425a.setContentTitle(c14456v != null ? c14456v.m75553c() : null);
                Bundle bundle = this.f79369a.f79315D;
                if (bundle != null && bundle.containsKey("android.text")) {
                    charSequenceM75477i = this.f79369a.f79315D.getCharSequence("android.text");
                }
                if (charSequenceM75477i == null) {
                    charSequenceM75477i = m75477i();
                }
                builderMo75425a.setContentText(charSequenceM75477i);
                C14456v c14456v2 = this.f79360f;
                if (c14456v2 != null) {
                    if (c14456v2.m75551a() != null) {
                        b.m75485b(builderMo75425a, this.f79360f.m75551a().m3791o(this.f79369a.f79333a));
                    }
                    C14456v c14456v3 = this.f79360f;
                    if (i10 >= 28) {
                        c.m75486a(builderMo75425a, c14456v3.m75558h());
                    } else {
                        a.m75482a(builderMo75425a, c14456v3.m75554d());
                    }
                }
                a.m75483b(builderMo75425a, "call");
                return;
            }
            int i11 = this.f79359e;
            if (i11 == 1) {
                callStyleM75488a = d.m75488a(this.f79360f.m75558h(), this.f79362h, this.f79361g);
            } else if (i11 == 2) {
                callStyleM75488a = d.m75489b(this.f79360f.m75558h(), this.f79363i);
            } else if (i11 == 3) {
                callStyleM75488a = d.m75490c(this.f79360f.m75558h(), this.f79363i, this.f79361g);
            } else if (Log.isLoggable("NotifCompat", 3)) {
                Log.d("NotifCompat", "Unrecognized call type in CallStyle: " + String.valueOf(this.f79359e));
            }
            if (callStyleM75488a != null) {
                callStyleM75488a.setBuilder(interfaceC14447m.mo75425a());
                Integer num = this.f79365k;
                if (num != null) {
                    d.m75491d(callStyleM75488a, num.intValue());
                }
                Integer num2 = this.f79366l;
                if (num2 != null) {
                    d.m75492e(callStyleM75488a, num2.intValue());
                }
                d.m75495h(callStyleM75488a, this.f79368n);
                IconCompat iconCompat = this.f79367m;
                if (iconCompat != null) {
                    d.m75494g(callStyleM75488a, iconCompat.m3791o(this.f79369a.f79333a));
                }
                d.m75493f(callStyleM75488a, this.f79364j);
            }
        }

        @Override // p382i1.C14448n.g
        /* JADX INFO: renamed from: c */
        public String mo75441c() {
            return "androidx.core.app.NotificationCompat$CallStyle";
        }

        /* JADX INFO: renamed from: h */
        public ArrayList<a> m75476h() {
            a aVarM75481m = m75481m();
            a aVarM75480l = m75480l();
            ArrayList<a> arrayList = new ArrayList<>(3);
            arrayList.add(aVarM75481m);
            ArrayList<a> arrayList2 = this.f79369a.f79334b;
            int i10 = 2;
            if (arrayList2 != null) {
                for (a aVar : arrayList2) {
                    if (aVar.m75437j()) {
                        arrayList.add(aVar);
                    } else if (!m75478j(aVar) && i10 > 1) {
                        arrayList.add(aVar);
                        i10--;
                    }
                    if (aVarM75480l != null && i10 == 1) {
                        arrayList.add(aVarM75480l);
                        i10--;
                    }
                }
            }
            if (aVarM75480l != null && i10 >= 1) {
                arrayList.add(aVarM75480l);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: i */
        public final String m75477i() {
            int i10 = this.f79359e;
            if (i10 == 1) {
                return this.f79369a.f79333a.getResources().getString(R$string.call_notification_incoming_text);
            }
            if (i10 == 2) {
                return this.f79369a.f79333a.getResources().getString(R$string.call_notification_ongoing_text);
            }
            if (i10 != 3) {
                return null;
            }
            return this.f79369a.f79333a.getResources().getString(R$string.call_notification_screening_text);
        }

        /* JADX INFO: renamed from: j */
        public final boolean m75478j(a aVar) {
            return aVar != null && aVar.m75430c().getBoolean("key_action_priority");
        }

        /* JADX INFO: renamed from: k */
        public final a m75479k(int i10, int i11, Integer num, int i12, PendingIntent pendingIntent) {
            if (num == null) {
                num = Integer.valueOf(C14715a.m76421b(this.f79369a.f79333a, i12));
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f79369a.f79333a.getResources().getString(i11));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), 0, spannableStringBuilder.length(), 18);
            a aVarM75438a = new a.C21712a(IconCompat.m3778c(this.f79369a.f79333a, i10), spannableStringBuilder, pendingIntent).m75438a();
            aVarM75438a.m75430c().putBoolean("key_action_priority", true);
            return aVarM75438a;
        }

        /* JADX INFO: renamed from: l */
        public final a m75480l() {
            int i10 = R$drawable.ic_call_answer_video;
            int i11 = R$drawable.ic_call_answer;
            PendingIntent pendingIntent = this.f79361g;
            if (pendingIntent == null) {
                return null;
            }
            boolean z10 = this.f79364j;
            return m75479k(z10 ? i10 : i11, z10 ? R$string.call_notification_answer_video_action : R$string.call_notification_answer_action, this.f79365k, R$color.call_notification_answer_color, pendingIntent);
        }

        /* JADX INFO: renamed from: m */
        public final a m75481m() {
            int i10 = R$drawable.ic_call_decline;
            PendingIntent pendingIntent = this.f79362h;
            Integer num = this.f79366l;
            return pendingIntent == null ? m75479k(i10, R$string.call_notification_hang_up_action, num, R$color.call_notification_decline_color, this.f79363i) : m75479k(i10, R$string.call_notification_decline_action, num, R$color.call_notification_decline_color, pendingIntent);
        }
    }

    /* JADX INFO: renamed from: i1.n$g */
    public static abstract class g {

        /* JADX INFO: renamed from: a */
        public e f79369a;

        /* JADX INFO: renamed from: b */
        public CharSequence f79370b;

        /* JADX INFO: renamed from: c */
        public CharSequence f79371c;

        /* JADX INFO: renamed from: d */
        public boolean f79372d = false;

        /* JADX INFO: renamed from: a */
        public void mo75448a(Bundle bundle) {
            if (this.f79372d) {
                bundle.putCharSequence("android.summaryText", this.f79371c);
            }
            CharSequence charSequence = this.f79370b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String strMo75441c = mo75441c();
            if (strMo75441c != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strMo75441c);
            }
        }

        /* JADX INFO: renamed from: b */
        public abstract void mo75440b(InterfaceC14447m interfaceC14447m);

        /* JADX INFO: renamed from: c */
        public abstract String mo75441c();

        /* JADX INFO: renamed from: d */
        public RemoteViews m75496d(InterfaceC14447m interfaceC14447m) {
            return null;
        }

        /* JADX INFO: renamed from: e */
        public RemoteViews m75497e(InterfaceC14447m interfaceC14447m) {
            return null;
        }

        /* JADX INFO: renamed from: f */
        public RemoteViews m75498f(InterfaceC14447m interfaceC14447m) {
            return null;
        }

        /* JADX INFO: renamed from: g */
        public void m75499g(e eVar) {
            if (this.f79369a != eVar) {
                this.f79369a = eVar;
                if (eVar != null) {
                    eVar.m75472v(this);
                }
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static Bundle m75426a(Notification notification) {
        return notification.extras;
    }

    /* JADX INFO: renamed from: b */
    public static Bitmap m75427b(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_width);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R$dimen.compat_notification_large_icon_max_height);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double dMin = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * dMin), (int) Math.ceil(((double) bitmap.getHeight()) * dMin), true);
    }

    /* JADX INFO: renamed from: i1.n$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public final Bundle f79284a;

        /* JADX INFO: renamed from: b */
        public IconCompat f79285b;

        /* JADX INFO: renamed from: c */
        public final C14458x[] f79286c;

        /* JADX INFO: renamed from: d */
        public final C14458x[] f79287d;

        /* JADX INFO: renamed from: e */
        public boolean f79288e;

        /* JADX INFO: renamed from: f */
        public boolean f79289f;

        /* JADX INFO: renamed from: g */
        public final int f79290g;

        /* JADX INFO: renamed from: h */
        public final boolean f79291h;

        /* JADX INFO: renamed from: i */
        @Deprecated
        public int f79292i;

        /* JADX INFO: renamed from: j */
        public CharSequence f79293j;

        /* JADX INFO: renamed from: k */
        public PendingIntent f79294k;

        /* JADX INFO: renamed from: l */
        public boolean f79295l;

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, C14458x[] c14458xArr, C14458x[] c14458xArr2, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
            this.f79289f = true;
            this.f79285b = iconCompat;
            if (iconCompat != null && iconCompat.m3784h() == 2) {
                this.f79292i = iconCompat.m3782f();
            }
            this.f79293j = e.m75451d(charSequence);
            this.f79294k = pendingIntent;
            this.f79284a = bundle == null ? new Bundle() : bundle;
            this.f79286c = c14458xArr;
            this.f79287d = c14458xArr2;
            this.f79288e = z10;
            this.f79290g = i10;
            this.f79289f = z11;
            this.f79291h = z12;
            this.f79295l = z13;
        }

        /* JADX INFO: renamed from: a */
        public PendingIntent m75428a() {
            return this.f79294k;
        }

        /* JADX INFO: renamed from: b */
        public boolean m75429b() {
            return this.f79288e;
        }

        /* JADX INFO: renamed from: c */
        public Bundle m75430c() {
            return this.f79284a;
        }

        /* JADX INFO: renamed from: d */
        public IconCompat m75431d() {
            int i10;
            if (this.f79285b == null && (i10 = this.f79292i) != 0) {
                this.f79285b = IconCompat.m3779d(null, "", i10);
            }
            return this.f79285b;
        }

        /* JADX INFO: renamed from: e */
        public C14458x[] m75432e() {
            return this.f79286c;
        }

        /* JADX INFO: renamed from: f */
        public int m75433f() {
            return this.f79290g;
        }

        /* JADX INFO: renamed from: g */
        public boolean m75434g() {
            return this.f79289f;
        }

        /* JADX INFO: renamed from: h */
        public CharSequence m75435h() {
            return this.f79293j;
        }

        /* JADX INFO: renamed from: i */
        public boolean m75436i() {
            return this.f79295l;
        }

        /* JADX INFO: renamed from: j */
        public boolean m75437j() {
            return this.f79291h;
        }

        /* JADX INFO: renamed from: i1.n$a$a, reason: collision with other inner class name */
        public static final class C21712a {

            /* JADX INFO: renamed from: a */
            public final IconCompat f79296a;

            /* JADX INFO: renamed from: b */
            public final CharSequence f79297b;

            /* JADX INFO: renamed from: c */
            public final PendingIntent f79298c;

            /* JADX INFO: renamed from: d */
            public boolean f79299d;

            /* JADX INFO: renamed from: e */
            public final Bundle f79300e;

            /* JADX INFO: renamed from: f */
            public ArrayList<C14458x> f79301f;

            /* JADX INFO: renamed from: g */
            public int f79302g;

            /* JADX INFO: renamed from: h */
            public boolean f79303h;

            /* JADX INFO: renamed from: i */
            public boolean f79304i;

            /* JADX INFO: renamed from: j */
            public boolean f79305j;

            public C21712a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, C14458x[] c14458xArr, boolean z10, int i10, boolean z11, boolean z12, boolean z13) {
                this.f79299d = true;
                this.f79303h = true;
                this.f79296a = iconCompat;
                this.f79297b = e.m75451d(charSequence);
                this.f79298c = pendingIntent;
                this.f79300e = bundle;
                this.f79301f = c14458xArr == null ? null : new ArrayList<>(Arrays.asList(c14458xArr));
                this.f79299d = z10;
                this.f79302g = i10;
                this.f79303h = z11;
                this.f79304i = z12;
                this.f79305j = z13;
            }

            /* JADX INFO: renamed from: a */
            public a m75438a() {
                m75439b();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList<C14458x> arrayList3 = this.f79301f;
                if (arrayList3 != null) {
                    for (C14458x c14458x : arrayList3) {
                        if (c14458x.m75571j()) {
                            arrayList.add(c14458x);
                        } else {
                            arrayList2.add(c14458x);
                        }
                    }
                }
                return new a(this.f79296a, this.f79297b, this.f79298c, this.f79300e, arrayList2.isEmpty() ? null : (C14458x[]) arrayList2.toArray(new C14458x[arrayList2.size()]), arrayList.isEmpty() ? null : (C14458x[]) arrayList.toArray(new C14458x[arrayList.size()]), this.f79299d, this.f79302g, this.f79303h, this.f79304i, this.f79305j);
            }

            /* JADX INFO: renamed from: b */
            public final void m75439b() {
                if (this.f79304i && this.f79298c == null) {
                    C3582i.m15514a("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C21712a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
                this(iconCompat, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        public a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i10 != 0 ? IconCompat.m3779d(null, "", i10) : null, charSequence, pendingIntent);
        }
    }

    /* JADX INFO: renamed from: i1.n$e */
    public static class e {

        /* JADX INFO: renamed from: A */
        public boolean f79312A;

        /* JADX INFO: renamed from: B */
        public boolean f79313B;

        /* JADX INFO: renamed from: C */
        public String f79314C;

        /* JADX INFO: renamed from: D */
        public Bundle f79315D;

        /* JADX INFO: renamed from: E */
        public int f79316E;

        /* JADX INFO: renamed from: F */
        public int f79317F;

        /* JADX INFO: renamed from: G */
        public Notification f79318G;

        /* JADX INFO: renamed from: H */
        public RemoteViews f79319H;

        /* JADX INFO: renamed from: I */
        public RemoteViews f79320I;

        /* JADX INFO: renamed from: J */
        public RemoteViews f79321J;

        /* JADX INFO: renamed from: K */
        public String f79322K;

        /* JADX INFO: renamed from: L */
        public int f79323L;

        /* JADX INFO: renamed from: M */
        public String f79324M;

        /* JADX INFO: renamed from: N */
        public long f79325N;

        /* JADX INFO: renamed from: O */
        public int f79326O;

        /* JADX INFO: renamed from: P */
        public int f79327P;

        /* JADX INFO: renamed from: Q */
        public boolean f79328Q;

        /* JADX INFO: renamed from: R */
        public Notification f79329R;

        /* JADX INFO: renamed from: S */
        public boolean f79330S;

        /* JADX INFO: renamed from: T */
        public Object f79331T;

        /* JADX INFO: renamed from: U */
        @Deprecated
        public ArrayList<String> f79332U;

        /* JADX INFO: renamed from: a */
        public Context f79333a;

        /* JADX INFO: renamed from: b */
        public ArrayList<a> f79334b;

        /* JADX INFO: renamed from: c */
        public ArrayList<C14456v> f79335c;

        /* JADX INFO: renamed from: d */
        public ArrayList<a> f79336d;

        /* JADX INFO: renamed from: e */
        public CharSequence f79337e;

        /* JADX INFO: renamed from: f */
        public CharSequence f79338f;

        /* JADX INFO: renamed from: g */
        public PendingIntent f79339g;

        /* JADX INFO: renamed from: h */
        public PendingIntent f79340h;

        /* JADX INFO: renamed from: i */
        public RemoteViews f79341i;

        /* JADX INFO: renamed from: j */
        public IconCompat f79342j;

        /* JADX INFO: renamed from: k */
        public CharSequence f79343k;

        /* JADX INFO: renamed from: l */
        public int f79344l;

        /* JADX INFO: renamed from: m */
        public int f79345m;

        /* JADX INFO: renamed from: n */
        public boolean f79346n;

        /* JADX INFO: renamed from: o */
        public boolean f79347o;

        /* JADX INFO: renamed from: p */
        public g f79348p;

        /* JADX INFO: renamed from: q */
        public CharSequence f79349q;

        /* JADX INFO: renamed from: r */
        public CharSequence f79350r;

        /* JADX INFO: renamed from: s */
        public CharSequence[] f79351s;

        /* JADX INFO: renamed from: t */
        public int f79352t;

        /* JADX INFO: renamed from: u */
        public int f79353u;

        /* JADX INFO: renamed from: v */
        public boolean f79354v;

        /* JADX INFO: renamed from: w */
        public String f79355w;

        /* JADX INFO: renamed from: x */
        public boolean f79356x;

        /* JADX INFO: renamed from: y */
        public String f79357y;

        /* JADX INFO: renamed from: z */
        public boolean f79358z;

        public e(Context context, String str) {
            this.f79334b = new ArrayList<>();
            this.f79335c = new ArrayList<>();
            this.f79336d = new ArrayList<>();
            this.f79346n = true;
            this.f79358z = false;
            this.f79316E = 0;
            this.f79317F = 0;
            this.f79323L = 0;
            this.f79326O = 0;
            this.f79327P = 0;
            Notification notification = new Notification();
            this.f79329R = notification;
            this.f79333a = context;
            this.f79322K = str;
            notification.when = System.currentTimeMillis();
            this.f79329R.audioStreamType = -1;
            this.f79345m = 0;
            this.f79332U = new ArrayList<>();
            this.f79328Q = true;
        }

        /* JADX INFO: renamed from: d */
        public static CharSequence m75451d(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, BmLocated.HALF_LEFT_TOP) : charSequence;
        }

        /* JADX INFO: renamed from: a */
        public e m75452a(int i10, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f79334b.add(new a(i10, charSequence, pendingIntent));
            return this;
        }

        /* JADX INFO: renamed from: b */
        public Notification m75453b() {
            return new C14450p(this).m75504c();
        }

        /* JADX INFO: renamed from: c */
        public Bundle m75454c() {
            if (this.f79315D == null) {
                this.f79315D = new Bundle();
            }
            return this.f79315D;
        }

        /* JADX INFO: renamed from: e */
        public e m75455e(boolean z10) {
            m75463m(16, z10);
            return this;
        }

        /* JADX INFO: renamed from: f */
        public e m75456f(String str) {
            this.f79314C = str;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public e m75457g(String str) {
            this.f79322K = str;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public e m75458h(PendingIntent pendingIntent) {
            this.f79339g = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public e m75459i(CharSequence charSequence) {
            this.f79338f = m75451d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: j */
        public e m75460j(CharSequence charSequence) {
            this.f79337e = m75451d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: k */
        public e m75461k(int i10) {
            Notification notification = this.f79329R;
            notification.defaults = i10;
            if ((i10 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        /* JADX INFO: renamed from: l */
        public e m75462l(PendingIntent pendingIntent) {
            this.f79329R.deleteIntent = pendingIntent;
            return this;
        }

        /* JADX INFO: renamed from: m */
        public final void m75463m(int i10, boolean z10) {
            Notification notification = this.f79329R;
            if (z10) {
                notification.flags = i10 | notification.flags;
            } else {
                notification.flags = (~i10) & notification.flags;
            }
        }

        /* JADX INFO: renamed from: n */
        public e m75464n(int i10) {
            this.f79327P = i10;
            return this;
        }

        /* JADX INFO: renamed from: o */
        public e m75465o(PendingIntent pendingIntent, boolean z10) {
            this.f79340h = pendingIntent;
            m75463m(128, z10);
            return this;
        }

        /* JADX INFO: renamed from: p */
        public e m75466p(Bitmap bitmap) {
            this.f79342j = bitmap == null ? null : IconCompat.m3777b(C14448n.m75427b(this.f79333a, bitmap));
            return this;
        }

        /* JADX INFO: renamed from: q */
        public e m75467q(boolean z10) {
            this.f79358z = z10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        public e m75468r(boolean z10) {
            m75463m(2, z10);
            return this;
        }

        /* JADX INFO: renamed from: s */
        public e m75469s(int i10) {
            this.f79345m = i10;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public e m75470t(boolean z10) {
            this.f79330S = z10;
            return this;
        }

        /* JADX INFO: renamed from: u */
        public e m75471u(int i10) {
            this.f79329R.icon = i10;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public e m75472v(g gVar) {
            if (this.f79348p != gVar) {
                this.f79348p = gVar;
                if (gVar != null) {
                    gVar.m75499g(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: w */
        public e m75473w(CharSequence charSequence) {
            this.f79329R.tickerText = m75451d(charSequence);
            return this;
        }

        /* JADX INFO: renamed from: x */
        public e m75474x(int i10) {
            this.f79317F = i10;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public e m75475y(long j10) {
            this.f79329R.when = j10;
            return this;
        }

        @Deprecated
        public e(Context context) {
            this(context, null);
        }
    }
}
