class Listening implements Runnable
{

    public void musicListening() 
    {
        for (int i = 1; i <= 10; i++) 
        {
            System.out.println("music listening Processing");
        }
    }

    public void run() 
    {
        musicListening();
    }
}