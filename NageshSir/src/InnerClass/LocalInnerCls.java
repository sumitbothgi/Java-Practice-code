package InnerClass;

public class LocalInnerCls 
{
    public void demo() 
    {
        class localInner 
        {
            public void evenOdd() 
            {
                int a = 10;
                if (a % 2 == 0) 
                {
                    System.out.println("Even Number: " + a);
                }
                else 
                {
                    System.out.println("Odd Number: " + a);
                }
            }
        }

        localInner ref = new localInner();
        ref.evenOdd();
    }

    public static void main(String[] args) 
    {
        LocalInnerCls outer = new LocalInnerCls();
        outer.demo();
    }
}

