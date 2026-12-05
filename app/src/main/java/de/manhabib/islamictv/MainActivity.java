package de.manhabib.islamictv;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(13,33,29);
    private static final int PANEL = Color.rgb(31,65,55);
    private static final int GOLD = Color.rgb(225,190,119);
    private static final int WHITE = Color.rgb(245,242,232);
    private TextView clock, date;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(42,28,42,24);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(24,58,48),BG,Color.rgb(8,24,22)}));
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView title = text("بيتي الإسلامي",30,GOLD,true);
        TextView sub = text("واجهة تلفزيونية إسلامية",15,WHITE,false);
        LinearLayout branding = new LinearLayout(this);
        branding.setOrientation(LinearLayout.VERTICAL);
        branding.addView(title); branding.addView(sub);
        header.addView(branding,new LinearLayout.LayoutParams(0,-2,1));
        LinearLayout timeBox = new LinearLayout(this);
        timeBox.setOrientation(LinearLayout.VERTICAL);
        timeBox.setGravity(Gravity.END);
        clock = text("--:--",34,GOLD,true);
        date = text("",15,WHITE,false);
        timeBox.addView(clock); timeBox.addView(date); header.addView(timeBox);
        root.addView(header);
        TextView prayer = text("مواقيت الصلاة  •  دورتموند",20,GOLD,true);
        root.addView(prayer);
        root.addView(text("سيتم ربط المواقيت والطقس بمصدر موثوق في إصدار لاحق.",15,WHITE,false));
        addRow(root,new String[]{"YouTube","YouTube Kids","البث التلفزيوني","HDMI"});
        addRow(root,new String[]{"القرآن الكريم","الأذكار","الخلفيات","إعدادات الأذان"});
        TextView footer = text("إصدار تجريبي 0.4  •  لا يستبدل واجهة TCL تلقائياً",12,Color.LTGRAY,false);
        footer.setGravity(Gravity.CENTER);
        root.addView(footer);
        setContentView(root);
        updateClock();
    }
    private void addRow(LinearLayout root,String[] labels) {
        LinearLayout row = new LinearLayout(this);
        for(String label:labels) {
            Button button = new Button(this);
            button.setText(label); button.setAllCaps(false); button.setTextColor(WHITE);
            button.setTextSize(16); button.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
            GradientDrawable bg = new GradientDrawable(); bg.setColor(PANEL); bg.setCornerRadius(16);
            button.setBackground(bg); button.setFocusable(true);
            button.setOnClickListener(v -> action(label));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0,68,1);
            lp.setMargins(5,8,5,8); row.addView(button,lp);
        }
        root.addView(row);
    }
    private void action(String label) {
        String pkg = label.equals("YouTube") ? "com.google.android.youtube.tv" :
                     label.equals("YouTube Kids") ? "com.google.android.youtube.tvkids" : null;
        if(pkg != null) {
            Intent i = getPackageManager().getLaunchIntentForPackage(pkg);
            if(i != null) { startActivity(i); return; }
            Toast.makeText(this,"التطبيق غير مثبت: "+label,Toast.LENGTH_SHORT).show(); return;
        }
        String body = label.equals("القرآن الكريم") ? "المحتوى القرآني المتاح حالياً أولي ومحدود." :
                      label.equals("الأذكار") ? "هذه صفحة أولية للأذكار، وستضاف المكتبة الكاملة لاحقاً." :
                      label.equals("الخلفيات") ? "اختر خلفية من الإعدادات عند اكتمال مكتبة الصور." :
                      label.equals("إعدادات الأذان") ? "الأذان والجدولة لم يتم تفعيلهما بعد. أذان الجامع الأموي لرمضان يحتاج ملفاً مرخصاً." :
                      "ربط Live TV وHDMI بواجهات TCL لم يُنفذ بعد.";
        new AlertDialog.Builder(this).setTitle(label).setMessage(body).setPositiveButton("إغلاق",null).show();
    }
    private void updateClock() {
        Date now = new Date();
        clock.setText(new SimpleDateFormat("HH:mm",Locale.GERMANY).format(now));
        date.setText(new SimpleDateFormat("EEEE، d MMMM yyyy",new Locale("ar")).format(now));
    }
    private TextView text(String s,int size,int color,boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL); if(bold)t.setTypeface(Typeface.DEFAULT,Typeface.BOLD);
        return t;
    }
}