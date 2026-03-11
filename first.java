class first{
    public static void main(String []args){
        //widening
        int a=10;
        double b=a;
        System.out.println("widening: "+b);
        //narrowing
        double c=10.5;
        int d=(int)c;
        System.out.println("narrowing: "+d);
    }
}

        // byte a,b,c;
        // a=b=c=10;
        // b=(byte) (b+1);
        // c+=1;
        // a++;
        // System.out.println(a+" "+b+" "+c);
        
        
        // boolean b=true;
        // b++;
        // System.out.println(b);
