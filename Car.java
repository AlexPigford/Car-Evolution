import java.util.*;
public class Car{
    double x,y;
    double angle;
    double speed;
    double maxSpeed;
    double acc;
    double maxAcc;
    double turnSpeed;
    double width, height;
    double breek;
    double friction;
    boolean crashed =false;
    Sensor f,fl,fr,l,r;
    NeuralNetwork n;
    double moved;
    double startX;
    double startY;
    boolean section1;
    boolean section2;
    boolean section3;
    boolean completed;
    public Car(double x, double y,double angle,double speed,double maxSpeed,double acc,double maxAcc,double turnSpeed,double width,double height,double friction,double breek){
        this.x = x;
        this.y = y;
        this.startX = x;
        this.startY = y;
        this.angle = angle;
        this.speed = speed;
        this.maxSpeed = maxSpeed;
        this.acc = acc;
        this.maxAcc = maxAcc;
        this.turnSpeed = turnSpeed;
        this.width = width;
        this.height = height;
        this.friction = friction;
        this.breek = breek;
        f = new Sensor(0,75);
        fl = new Sensor(Math.PI/4,75);
        fr = new Sensor(-Math.PI/4,75);
        l = new Sensor(Math.PI/2,75);
        r = new Sensor(-Math.PI/2,75);
        n = new NeuralNetwork(2);
        n.setAll(8,21,3);
    }
    public Car(double x,double y){
        this(x,y,Math.PI/2,0,5,0,2,.07,25,10,.05,2);
    }
    public Car(){
        this(0,0,Math.PI/2,0,10,0,5,.07,25,10,.05,2);
    }
    public void brake(double amount){
        amount = Math.max(0,amount);
        amount = Math.min(1,amount);
        speed-=amount*breek;
        speed=Math.max(speed,0);
    }
    public void force(double force){
        force = Math.max(0,force);
        force = Math.min(force,1);
        acc=force*maxAcc;
    }
    public void friction(){
        speed-=friction;
        speed= Math.max(speed,0);
    }
    public void accelerate(){
        speed+=acc;
        speed = Math.min(speed,maxSpeed);
    }
    public void turn(double amount){
        amount = Math.max(-1,amount);
        amount = Math.min(1,amount);
        angle+=turnSpeed*amount;
    }
    public void move(){
        x+=Math.cos(angle)*speed;
        y+=Math.sin(angle)*speed;
        moved+=speed;
    }
    public double[] calculate(Track t){
        double[] inputs = new double[8];
        inputs[0] = f.dist(this,t)/f.maxDist;
        inputs[1] = fl.dist(this,t)/fl.maxDist;
        inputs[2] = fr.dist(this,t)/fr.maxDist;
        inputs[3] = r.dist(this,t)/r.maxDist;
        inputs[4] = l.dist(this,t)/l.maxDist;
        inputs[5] = speed/maxSpeed;
        inputs[6] = Math.sin(angle);
        inputs[7] = Math.cos(angle);
        return n.calculate(inputs);
    }
    public boolean doAll(Track t){
        double[] ans = calculate(t);
        doAll(ans[0],1-2*ans[1],ans[2]);
        //System.out.println(t.section(x,y));
        if(y>startY && section1){
            completed = true;
        }
        if(t.section(x,y) == 1 && section3){
            section1 = true;
        }
        if(t.section(x,y) == 2){
            
            section2 =true;
        }
        if(t.section(x,y) == 3 && section2){
            section3 = true;
        }
        
        
        if(completed){
            System.out.println("did it");
        }
        crashed = t.hasCrashed(this);
        
        return completed;
    }
    public void setNet(NeuralNetwork n){
        this.n = n.clone();
    }
    public void mutate(){
        n.mutate(.5,.05);
    }
    public void mutate(double change, double rate){
        n.mutate(change,rate);
    }
    public double moved(Track t){
        if(completed){
            //return 1000000;
        }
        int s = t.section(x,y);
        if(s == 1){
            return y- startY;
        }
        if(s==2){
            return x-startX+1000;
        }
        if(s == 3){
            return startY- y+2000;
        }
        if(s==4){
            return startX-x+3000;
        }
        return -1;
    }
    public void reset(){
        section1 = false;
        section2 = false;
        section3 = false;
        completed = false;
        x = startX;
        y = startY;
        angle =Math.PI/2;
        moved = 0;
        crashed =false;
        acc = 0;
        speed = 0;
        
    }
    public void doAll(double force, double turn, double breek){
        if(crashed){
            return;
        }
        turn(turn);
        force(force);
        
        accelerate();
        brake(breek);
        friction();
        move();
    }
}