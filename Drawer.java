import java.util.ArrayList;
import java.awt.*;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Drawer extends JPanel implements ActionListener{
    JFrame frame;
    Timer time;
    ArrayList<Car> cars;
    ArrayList<Car> dead;
    Track t;
    int ti;
    public Drawer(Track t){
        cars = new ArrayList<Car>();
        dead = new ArrayList<Car>();
        this.t = t;
        setBackground(Color.GREEN);
        frame = new JFrame("cars");
        frame.setSize(1000,800);
        frame.add(this);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        time = new Timer(1000/60,this);
        time.start();

        

        frame.setVisible(true);
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);

        g.setColor(Color.GRAY);
        int tx = convertX(-t.width/2);
        int ty = convertY(t.height/2);
        g.fillRect(tx,ty,(int)t.width,(int)t.height);
        tx = convertX(-t.width/2+t.thickness);
        ty = convertY(t.height/2-t.thickness);
        g.setColor(Color.GREEN);
        g.fillRect(tx,ty,(int)(t.width-2*t.thickness),(int)(t.height-2*t.thickness));
        for(Car c : cars){
            drawCar(g,c);
            drawSensor(g,c,t);
        }
    }

    public void drawSensor(Graphics g, Car c, Sensor s, Track t){
        double dist = s.dist(c,t);
        Color temp = g.getColor();
        g.setColor(Color.RED);
        g.drawLine(convertX(c.x),convertY(c.y),convertX(c.x+dist*Math.cos(c.angle+s.angle)),convertY(c.y+dist*Math.sin(c.angle+s.angle)));
        g.setColor(temp);
    }

    public void drawSensor(Graphics g, Car c, Track t){
        drawSensor(g,c,c.f,t);
        drawSensor(g,c,c.fl,t);
        drawSensor(g,c,c.fr,t);
        drawSensor(g,c,c.r,t);
        drawSensor(g,c,c.l,t);
    }

    public void drawCar(Graphics g, Car c){
        Graphics2D g2 = (Graphics2D)g.create();

        // Move origin to the car's center
        g2.translate(convertX(c.x), convertY(c.y));

        // Rotate around the car's center
        g2.rotate(-c.angle);

        // Draw the car centered at the origin
        g2.setColor(Color.BLUE);
        g2.fillRect(
            (int)(-c.width/2),
            (int)(-c.height/2),
            (int)c.width,
            (int)c.height
        );

        g2.dispose();
    }

    public int convertX(double point){
        return (int)point+500;
    }

    public int convertY(double point){
        return 400-(int)point;
    }

    public void actionPerformed(ActionEvent e){
        ti++;
        Car good = null;
        if(cars.isEmpty() && !dead.isEmpty()){
            ti=0;
            int b = 0;
            double bes = 0;
            for(int i = 0;i<dead.size();i++){
                if(dead.get(i).moved(t) > bes){
                    b=i;
                    bes = dead.get(i).moved(t);
                }
            }
            Car best = dead.get(b);
            
            dead.clear();
            addCarsM(best,.1,.1,10);
            addCarsM(best,.5,.5,40);
            addCarsM(best,.5,.1,25);
            addCarsM(best,1,1,25);
            System.out.println(best.moved(t));
            best.reset();
            cars.add(best);
        }
        else{
            for(Car c : cars){
                if(c.doAll(t)){
                    good = c;
                    break;
                }
            }
            if(good == null){
            for(int i = 0;i<cars.size();i++){
                if(ti > 50 && cars.get(i).moved<100){
                    cars.get(i).crashed = true;
                }
                if(ti > 50 && cars.get(i).moved<ti*3){
                        cars.get(i).crashed = true;
                        
                    }
                if(cars.get(i).crashed){
                    dead.add(cars.get(i));
                    cars.remove(i--);
                }
            }
        }
        else{
            dead.clear();
            dead.add(good);
            cars.clear();
        }
        }
        repaint();
    }
    
    public void addCarsM(Car c, double change,double rate, int amount){
        while(amount-->0){
            addCarM(c,change,rate);
        }
    }
    
    public void addCarM(Car c, double change, double rate){
        Car n = new Car(t.startX,t.startY);
        n.setNet(c.n);
        c.mutate(change,rate);
        cars.add(n);
    }
    
    public void addCarM(Car c){
        Car n = new Car(t.startX,t.startY);
        n.setNet(c.n);
        c.mutate();
        cars.add(n);
    }
    
    public void addAllCars(ArrayList<Car> cs){
        for(Car c : cs){
            addCar(c);
        }
    }
    
    public void addCar(Car c){
        cars.add(c);
    }
}