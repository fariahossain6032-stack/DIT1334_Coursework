package Chapter1;

public class Light {package Chapter1;
//Light represents a single controllable light
public class Light {
 private boolean isOn;         // whether light is ON
 private int brightness;       // 0-100 brightness level

 public Light(int defaultBrightness) { // constructor sets default brightness
     this.isOn = false;       // initial off
     this.brightness = defaultBrightness;
 }

 public void turnOn() { this.isOn = true; } // turn light on
 public void turnOff() { this.isOn = false; } // turn off
 public void setBrightness(int value) { // set brightness safely
     if(value < 0) value = 0;
     if(value > 100) value = 100;
     this.brightness = value;
 }
 public String getStatus() { // return string representing current status
     return "ON: " + isOn + ", Brightness: " + brightness;
 }
}


}
