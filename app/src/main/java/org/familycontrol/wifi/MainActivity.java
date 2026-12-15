package org.familycontrol.wifi;
import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.os.BatteryManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  LinearLayout layout=new LinearLayout(this); layout.setOrientation(1); layout.setPadding(32,48,32,32);
  TextView title=new TextView(this); title.setText("FamilyControl WiFi"); title.setTextSize(28); layout.addView(title);
  TextView info=new TextView(this); layout.addView(info);
  Button refresh=new Button(this); refresh.setText("Gerätestatus aktualisieren"); layout.addView(refresh);
  Runnable update=()->{ BatteryManager battery=(BatteryManager)getSystemService(BATTERY_SERVICE); info.setText("Modell: "+Build.MODEL+"\nAndroid: "+Build.VERSION.RELEASE+"\nAPI: "+Build.VERSION.SDK_INT+"\nAkku: "+battery.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)+" %\n\nDiagnoseversion: Keine Fernsteuerung oder Überwachung aktiv."); };
  refresh.setOnClickListener(v->update.run()); update.run(); setContentView(layout);
 }
}