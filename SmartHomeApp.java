package SmartHomeApp;

class SmartDevice {
    
        private  final String deviceName;
        private  final int batteryLevel; 
    public SmartDevice(String NameOfDevice,int batteryLevel){
                    
                    if(batteryLevel<0 || batteryLevel>100){
                        throw new IllegalArgumentException("Battery level should be between 0 and 100!");
                    }

                    this.deviceName=NameOfDevice;
                    this.batteryLevel=batteryLevel;
                    System.out.println("Smart Device Created: " + deviceName + " with battery level: " + this.batteryLevel + "%");
    }

    public String getDeviceName(){
        return deviceName;
    }
    
    public int getBatteryLevel(){
        return batteryLevel;
    }

}

class EmailAlert implements NotificationChannel{
  @Override

 public void sendAlert(String msg){
    System.out.println("Sending Mail: " + msg);
 }
}

class SmsAlert implements NotificationChannel{
    @Override
    public void sendAlert(String msg){
        System.out.println("Sending Text Message : " + msg);
    }
}

class AutomationEngine{
   public void triggerSafetyCheck(SmartDevice sd,NotificationChannel channel){
    int batteryLevel = sd.getBatteryLevel();
    if(batteryLevel < 20){
        channel.sendAlert(sd.getDeviceName() + " battery is critically low at " + sd.getBatteryLevel() + "%");
    }
   }

}


public class SmartHomeApp{
    public static void main(String args[]){
        SmartDevice smokeDetector = new SmartDevice("Smoke Detector", 15);
        SmartDevice doorLock = new SmartDevice("Door Lock", 80);

        EmailAlert emailAlert = new EmailAlert();
        SmsAlert smsAlert = new SmsAlert();

        AutomationEngine engine = new AutomationEngine();
        engine.triggerSafetyCheck(smokeDetector, emailAlert); // Should trigger email alert
        engine.triggerSafetyCheck(doorLock, smsAlert); // Should not trigger any alert
    }
}