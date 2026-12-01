import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        Track t = new Track(800,400,150);
        ArrayList<Car> cs = new ArrayList<Car>();
        ArrayList<Car> dead = new ArrayList<Car>();

        for(int i = 0;i<100;i++){
            cs.add(new Car(t.startX,t.startY));
        }
        for(int i = 0;i<100;i++){
            int ti = 0;
            Car good = null;
            while(!cs.isEmpty()){
                ti++;
                
                for(Car c : cs){
                    if(c.doAll(t)){
                        good = c;
                    }
                    if(good!= null){
                        break;
                    }
                }
                if(good!=null){
                    break;
                }
                for(int j = 0;j<cs.size();j++){
                    if(ti > 50 && cs.get(j).moved<100){
                        cs.get(j).crashed = true;
                    }
                    if(ti > 50 && cs.get(j).moved<ti*3){
                        cs.get(j).crashed = true;
                        cs.get(j).moved = 0;
                    }
                    if(cs.get(j).crashed){
                        dead.add(cs.get(j));
                        cs.remove(j--);
                    }
                    
                }
            
            }
            int b = 0;
            double bes = 0;
            for(int j = 0;j<dead.size();j++){
                if(dead.get(j).moved(t) > bes){
                    b=j;
                    bes = dead.get(j).moved(t);
                }
            }
            Car best = null;
            if(good != null){
                best = good;
                break;
            }
            best = dead.get(b);
            
            dead.clear();
            //for(int j = 0;j<10;j++){
            //    cs.add(new Car(t.startX,t.startY));
            //    cs.get(j).setNet(best.n);
            //    cs.get(j).mutate(.1,.1);
            //}
            /*
            for(int j = 0;j<49;j++){

                cs.add(new Car(t.startX,t.startY));
                cs.get(j).setNet(best.n);
                cs.get(j).mutate();
            }
            for(int j = 0;j<12;j++){
                cs.add(new Car(t.startX,t.startY));
                cs.get(j+87).setNet(best.n);
                cs.get(j+87).mutate(.1,1);
            }
            */
            addCarsM(best,.1,.1,10,t,cs);
            addCarsM(best,.5,.5,40,t,cs);
            addCarsM(best,.5,.1,25,t,cs);
            addCarsM(best,1,1,25,t,cs);
            
                
            
            
            System.out.println(best.moved(t));
            best.reset();
            cs.add(best);
        }
        //Car c = new Car(t.startX,t.startY);
        Drawer d = new Drawer(t);
        //Drawer d2 = new Drawer(new Track(500,500,50));
        d.addAllCars(cs);
        //d2.addAllCars(cs);
        //for(int i = 0;i<100;i++){
        //   d.addCar(new Car(t.startX,t.startY));
        //}
    }
    public static void addCarsM(Car c, double change,double rate, int amount,Track t,ArrayList<Car> cars){
        while(amount-->0){
            addCarM(c,change,rate,t,cars);
        }
    }
    
    public static void addCarM(Car c, double change, double rate,Track t,ArrayList<Car> cars){
        Car n = new Car(t.startX,t.startY);
        n.setNet(c.n);
        c.mutate(change,rate);
        cars.add(n);
    }
    
    public static void addCarM(Car c,Track t,ArrayList<Car> cars){
        Car n = new Car(t.startX,t.startY);
        n.setNet(c.n);
        c.mutate();
        cars.add(n);
    }
}