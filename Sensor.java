public class Sensor{
    double angle;
    double maxDist;
    double dist;
    public Sensor(double angle, double maxDist){
        this.angle = angle;
        this.maxDist = maxDist;
    }
    public double dist(Car c, Track t){
        double ang = angle+c.angle;
        dist = maxDist;
        for(double d = 0;d<maxDist;d+=.1){
            if(!t.isOnRoad(c.x+d*Math.cos(ang),c.y+d*Math.sin(ang))){
                dist = d-.1;
                break;
            }
        }
        
        return dist;
    }
}