public class TrafficLight {

    public String checkColor(double minutes){
       minutes = minutes % 5;
       if(minutes <3){
           return "Green";
       }else if(minutes <4){
           return "Yellow";
       }else {
           return "Red";
       }
    }

    public static void main(String[] args) {
        TrafficLight trafficLight = new TrafficLight();
        System.out.println(trafficLight.checkColor(5));
    }
}
