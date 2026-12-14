
public class Buffer {
	
	private boolean isEmpty = true;
	
	private int value;

	public synchronized int getPari() {
		
		while(isEmpty || value % 2 == 1)
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
            	return -1;
			}
		
		isEmpty = true;
		int result = value;
		notifyAll();

		return result;
	}
	
	public synchronized int getDispari() {
		
		while(isEmpty || value % 2 == 0)
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
            	return -1;
			}
		
		isEmpty = true;
		int result = value;
		notifyAll();

		return result;
	}

	public synchronized void put(int value) {
		while(!isEmpty)
			try {
				wait();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				return;
			}
		
		this.value = value;
		this.isEmpty = false;
		notifyAll();
	}	

}
