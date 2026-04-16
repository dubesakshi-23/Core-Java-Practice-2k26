import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class CustomPoolThreadExecutorDemo{
	public static void main(String x[]){
		int corePoolSize = 4;
		int maximumPoolSize = 4;
		long keepAliveTime = 5L;
		TimeUnit unit = TimeUnit.SECONDS;
		BlockingQueue<Runnable> workQueue = new ArrayBlockingQueue<>(2);
	
		ThreadFactory customThread = new ThreadFactory(){
			private final AtomicInteger threadCount = new AtomicInteger();
				
			@Override
			public Thread newThread(Runnable r){
				Thread t = new Thread(r);
				t.setName("MyPoolThread "+threadCount.getAndIncrement());
				return t;
			}
		};
		RejectedExecutionHandler customRejectionHandler = new RejectedExecutionHandler(){
			
			public void rejectedExecution (Runnable r, ThreadPoolExecutor executor)
			{
				System.out.println("Task "+r.toString()+" was rejected , pool may be full..");
			}
		};
		
		ThreadPoolExecutor executor = new ThreadPoolExecutor(corePoolSize, 
								maximumPoolSize, 
								keepAliveTime, 
								unit,
								workQueue, 
								customThread,
								customRejectionHandler);
								
		for(int i=1; i<=8; i++)
		{	int taskId=i;
			
			executor.execute(()->{
				System.out.println(Thread.currentThread().getName()+" is executing task "+taskId);
				try{
					Thread.sleep(2000);
				}
				catch(Exception e){
					System.out.println(e);
				}
			});
		}			
		
	}
}