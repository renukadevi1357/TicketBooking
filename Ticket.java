public abstract class Ticket extends BaseFunctions implements TicketInterface {


    public int bookTicket(int seat ){
        return getPrice()*seat;
    }
    public int bookTicket(int seat , int discount){
        int price= getPrice()*seat* discount/100;
        setPrice((price-discount));
        return getPrice();
    }

    public void cancelTicket(String cancel){
        System.out.println("TICKETS CANCELLED");
    }





}


