public class MFD {

    private final Object monitor1 = new Object();
    private final Object monitor2 = new Object();

    public void print(int pages) {
        synchronized (monitor1) {
            try {
                for (int i = 0; i <= pages; i++) {
                        System.out.println(" Отпечатанно страниц: " + i);
                       Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public void scan(int pages) {
        synchronized (monitor2) {
            try {
                for (int i = 0; i <= pages; i++) {
                    System.out.println(" отсканированно страниц: " + i);
                       Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
