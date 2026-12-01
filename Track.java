public class Track{
    double width, height;
    double thickness;
    double startX, startY;
    public Track(double width,double height,double thickness){
        this(width,height,thickness,-width/2+thickness/2,0);
    }
    public Track(double width, double height, double thickness,double startX,double startY){
        this.width = width;
        this.height = height;
        this.thickness = thickness;
        this.startX = startX;
        this.startY = startY;
    }
    public boolean isOnRoad(double x,double y){
        if(x>width/2 || x < -width/2){
            return false;
        }
        if(y < -height/2 || y > height/2){
            return false;
        }
        if(x<width/2-thickness && x > -width/2+thickness){
            if(y < height/2-thickness && y > -height/2+thickness){
                return false;
            }
        }
        return true;
    }
    public boolean hasCrashed(Car c){
        double dx = c.width/2;
        double dy = c.height/2;
        double x1 = c.x + dx*Math.cos(c.angle)-dy*Math.sin(c.angle);
        double x2 = c.x - dx*Math.cos(c.angle)-dy*Math.sin(c.angle);
        double x3 =c.x + dx*Math.cos(c.angle)+dy*Math.sin(c.angle);
        double x4 =c.x - dx*Math.cos(c.angle)+dy*Math.sin(c.angle);
        
        double y1 = c.y - dx*Math.sin(c.angle)+dy*Math.cos(c.angle);
        double y2 = c.y + dx*Math.sin(c.angle)+dy*Math.cos(c.angle);
        double y3 = c.y - dx*Math.sin(c.angle)-dy*Math.cos(c.angle);
        double y4 = c.y + dx*Math.sin(c.angle)-dy*Math.cos(c.angle);
        return (!isOnRoad(x1,y1) || !isOnRoad(x2,y2) || !isOnRoad(x3,y3) || !isOnRoad(x4,y4));
    }
    public int section(double x,double y){
        if(x<-width/2+thickness+10){
            return 1;
        }
        if(y>height/2-thickness-10){
            return 2;
        }
        if(x>width/2-thickness-10){
            return 3;
        }
        if(y<-height/2+thickness+10){
            return 4;
        }
        return -1;
    }
}