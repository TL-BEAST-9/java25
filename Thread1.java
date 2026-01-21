class Thread1
{
    public static void main(String[] args)
    {
        System.out.println("main Starts");
        Thread th = Thread.currentThread();
        System.out.println("Name:" + th.getName());
        System.out.println("isAlive:" + th.isAlive());
        System.out.println("Priority:" + th.getPriority());
        try
        {
            Thread.sleep(10000);
        }
        catch(InterruptedException e){}
        System.out.println("Thread:" + th);
        System.out.println("main Ends");
    }
}