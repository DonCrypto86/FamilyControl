package org.familycontrol.wifi;
import android.app.Activity;
import android.os.Bundle;
import android.os.BatteryManager;
import android.content.SharedPreferences;
import android.widget.*;
import android.view.View;
public class MainActivity extends Activity {
 SharedPreferences prefs; LinearLayout layout; boolean es;
 @Override public void onCreate(Bundle state){super.onCreate(state);prefs=getSharedPreferences("family",MODE_PRIVATE);es=prefs.getBoolean("es",false);render();}
 String tr(String de,String sp){return es?sp:de;}
 void button(String label,Runnable action){Button b=new Button(this);b.setText(label);layout.addView(b);b.setOnClickListener(v->action.run());}
 void render(){
 ScrollView scroll=new ScrollView(this);layout=new LinearLayout(this);layout.setOrientation(1);layout.setPadding(32,48,32,32);scroll.addView(layout);setContentView(scroll);
 TextView title=new TextView(this);title.setText("FamilyControl");title.setTextSize(28);layout.addView(title);
 button(es?"Deutsch":"Español",()->{es=!es;prefs.edit().putBoolean("es",es).apply();render();});
 TextView info=new TextView(this);int limit=prefs.getInt("hours",0);info.setText(tr("Geplante tägliche Bildschirmzeit: ","Tiempo diario planificado: ")+(limit==0?tr("Unlimitiert","Sin límite"):limit+" h"));layout.addView(info);
 for(int i=1;i<=5;i++){final int h=i;button(i+" h",()->{prefs.edit().putInt("hours",h).apply();render();});}
 button(tr("Unlimitiert","Sin límite"),()->{prefs.edit().putInt("hours",0).apply();render();});
 TextView status=new TextView(this);BatteryManager battery=(BatteryManager)getSystemService(BATTERY_SERVICE);status.setText(tr("Akku: ","Batería: ")+battery.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)+" %\n"+tr("Lokaler Planer: Zeitlimits werden noch nicht erzwungen. Keine Fernsteuerung aktiv.","Planificador local: los límites aún no se aplican. Sin control remoto activo."));layout.addView(status);
 }
}