package samuelpalmer.foregroundservicewithoutnotificationicon;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;


public class NotificationHidingService extends Service {

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(1, new Notification.Builder(this)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("title")
                .setContentText("text")
                .getNotification());

        stopForeground(true);

        stopSelf();

        return super.onStartCommand(intent, flags, startId);
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

}
