package mx.solecito.dinerito;
import android.app.PendingIntent;
import android.appwidget.*;
import android.content.*;
import android.widget.RemoteViews;
import org.json.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class Balance extends AppWidgetProvider {
    static String load(Context c) {
        return c.getSharedPreferences("solo",0).getString("db","{\"rows\":[],\"plans\":{}}");
    }
    static String cash(long v) {
        return String.format(Locale.US,v%100==0?"$%,.0f":"$%,.2f",v/100.0);
    }
    static PendingIntent tap(Context c,boolean add) {
        Intent i=new Intent(c,Main.class).putExtra("add",add);
        return PendingIntent.getActivity(c,add?1:0,i,PendingIntent.FLAG_IMMUTABLE|PendingIntent.FLAG_UPDATE_CURRENT);
    }
    static void refresh(Context c) {
        AppWidgetManager mgr=AppWidgetManager.getInstance(c);
        ComponentName provider=new ComponentName(c,Balance.class);
        if(mgr.getAppWidgetIds(provider).length==0)return;
        RemoteViews v=new RemoteViews(c.getPackageName(),R.layout.widget);
        try {
            String month=new SimpleDateFormat("yyyy-MM",Locale.US).format(new Date());
            JSONObject db=new JSONObject(load(c)),p=db.getJSONObject("plans").optJSONObject(month);
            if(p==null)p=new JSONObject();
            long saved=p.optLong("s"),goal=p.optLong("g"),income=p.optLong("b");
            long limit=income-Math.max(goal,saved),spent=0;
            JSONArray rows=db.getJSONArray("rows");
            for(int i=0;i<rows.length();i++) {
                JSONObject r=rows.getJSONObject(i);
                if(r.optString("date").startsWith(month))spent+=r.getLong("v");
            }
            boolean plan=income>0;
            int percent=!plan?0:limit<=0?100:(int)Math.min(100,100.0*spent/limit);
            String label=!plan?"Gastado":spent>limit?"Exceso":percent==100?"Límite alcanzado":"Disponible";
            v.setTextViewText(R.id.title,"Solecito · "+label);
            v.setTextColor(R.id.title,percent>=90?0xffaa2042:percent>=80?0xff994400:0xff702662);
            v.setTextViewText(R.id.value,cash(plan?Math.abs(limit-spent):spent));
            v.setProgressBar(R.id.bar,100,percent,false);
            v.setViewVisibility(R.id.bar,plan?0:8);
            v.setTextViewText(R.id.info,(plan?percent+"% usado · ":"")+"Ahorro "+cash(saved)+(goal>0?" de "+cash(goal):""));
        } catch(JSONException e) {v.setTextViewText(R.id.value,"Abrir Solecito");}
        v.setOnClickPendingIntent(R.id.card,tap(c,false));
        v.setOnClickPendingIntent(R.id.add,tap(c,true));
        mgr.updateAppWidget(provider,v);
    }
    @Override public void onReceive(Context c,Intent i){refresh(c);}
}
