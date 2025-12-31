class GoodMorning extends Thread{
    public void run(){
        try{
            while(true){
                System.out.println("Good Morning");
                Thread.sleep(1000);
            }
        }
        catch(Exception e){}
    }
}

class Hello extends Thread{
    public void run(){
        try{
            while(true){
                System.out.println("Hello");
                Thread.sleep(2000);
            }
        }
        catch(Exception e){}
    }
}

class Welcome extends Thread{
    public void run(){
        try{
            while(true){
                System.out.println("Welcome");
                Thread.sleep(3000);
            }
        }
        catch(Exception e){}
    }
}

class Demo{
    public static void main(String[] args){
        

      GoodMorning g= new GoodMorning();
      Hello h = new Hello();
      Welcome w = new Welcome();
      g.start();
      h.start();
      w.start();
    }
}
