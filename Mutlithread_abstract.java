class Process extends Thread
{
  public void run()
  {
      for(int i = 1; i < 5; i++ )
      {
        System.out.println("Laps:" + i);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }
      }
  }
}

class Multithread_abstract
{
  public static void main(String[] args)
  {
    Process p = new Process();
    p.start();

    for(int i = 1; i < 15; i++ )
    {
      System.out.println("Headcount:" + i);
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        System.out.println(e);
      }
    }
  }
}

        