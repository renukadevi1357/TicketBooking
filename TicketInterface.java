public interface TicketInterface extends BaseFunctionsInterface {
    public int bookTicket(int seat);
    public void cancelTicket(String cancel);
    public int bookTicket(int seat , int discount);
}
